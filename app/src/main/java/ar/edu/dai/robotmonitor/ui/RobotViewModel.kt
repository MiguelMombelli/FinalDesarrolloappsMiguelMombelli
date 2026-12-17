package ar.edu.dai.robotmonitor.ui

import android.content.Context
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import ar.edu.dai.robotmonitor.AppContainer
import ar.edu.dai.robotmonitor.data.FleetSnapshot
import ar.edu.dai.robotmonitor.data.OperationOutcome
import ar.edu.dai.robotmonitor.data.Robot
import ar.edu.dai.robotmonitor.data.RobotRepository
import ar.edu.dai.robotmonitor.data.describirError
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface OperationState {
    data object InProgress : OperationState
    data class Accepted(val detail: String) : OperationState
    data class Rejected(val detail: String) : OperationState
    data class Unknown(val reason: String) : OperationState
}

sealed interface FleetStatus {
    data object InitialLoading : FleetStatus
    data class ErrorNoData(val message: String) : FleetStatus
    data object ConfirmedEmpty : FleetStatus
    data object WithData : FleetStatus
}

data class RobotItemUi(
    val robot: Robot,
    val ageSeconds: Long,
    val operation: OperationState?,
    val blockReason: String?
) {
    val canRequest: Boolean get() = blockReason == null
}

data class OperatorUi(val loading: Boolean = false, val message: String = "Sin consulta")

data class RobotUiState(
    val status: FleetStatus = FleetStatus.InitialLoading,
    val refreshing: Boolean = false,
    val errorWithStoredData: String? = null,
    val lastSuccessAt: Long? = null,
    val totalRobots: Int = 0,
    val visibleRobots: List<RobotItemUi> = emptyList(),
    val criticalOnly: Boolean = false,
    val search: String = "",
    val operator: OperatorUi = OperatorUi(),
    val notice: String? = null
)

private sealed interface RefreshState {
    data object Idle : RefreshState
    data object Loading : RefreshState
    data class Failed(val message: String) : RefreshState
}

private data class Extras(val operator: OperatorUi, val notice: String?, val now: Long)

class RobotViewModel(
    private val repository: RobotRepository,
    private val savedState: SavedStateHandle,
    private val clock: () -> Long = { System.currentTimeMillis() }
) : ViewModel() {

    private val criticalOnly: StateFlow<Boolean> = savedState.getStateFlow(KEY_CRITICAL, false)
    private val search: StateFlow<String> = savedState.getStateFlow(KEY_SEARCH, "")

    private val refresh = MutableStateFlow<RefreshState>(RefreshState.Idle)
    private val operations = MutableStateFlow<Map<String, OperationState>>(emptyMap())
    private val operator = MutableStateFlow(OperatorUi())
    private val notice = MutableStateFlow<String?>(null)

    private val ticker = flow {
        while (true) {
            emit(clock())
            delay(1_000)
        }
    }

    private val fleet: StateFlow<FleetSnapshot?> =
        repository.fleet.stateIn(viewModelScope, SharingStarted.Eagerly, null)

    private val filtros = combine(criticalOnly, search) { c, s -> c to s }
    private val extras = combine(operator, notice, ticker) { o, n, t -> Extras(o, n, t) }

    val uiState: StateFlow<RobotUiState> = combine(
        fleet, refresh, operations, filtros, extras
    ) { snapshot, refreshState, ops, (critical, query), ex ->
        buildState(snapshot, refreshState, ops, critical, query, ex)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), RobotUiState())

    init {
        actualizar() // carga inicial, una sola vez por ViewModel
    }

    private fun buildState(
        snapshot: FleetSnapshot?,
        refreshState: RefreshState,
        ops: Map<String, OperationState>,
        critical: Boolean,
        query: String,
        ex: Extras
    ): RobotUiState {
        val synced = snapshot?.lastSuccessAt != null
        val failure = (refreshState as? RefreshState.Failed)?.message
        val robots = snapshot?.robots.orEmpty()
        val status = when {
            !synced && failure != null -> FleetStatus.ErrorNoData(failure)
            !synced -> FleetStatus.InitialLoading
            robots.isEmpty() -> FleetStatus.ConfirmedEmpty
            else -> FleetStatus.WithData
        }
        val q = query.trim()
        val visibles = robots
            .filter { !critical || it.isCritical }
            .filter { q.isEmpty() || it.name.contains(q, ignoreCase = true) || it.id.contains(q, ignoreCase = true) }
            .map { r ->
                val op = ops[r.id]
                RobotItemUi(
                    robot = r,
                    ageSeconds = ((ex.now - r.updatedAt) / 1000).coerceAtLeast(0),
                    operation = op,
                    blockReason = motivoBloqueo(r, op, ex.now)
                )
            }
        return RobotUiState(
            status = status,
            refreshing = refreshState is RefreshState.Loading,
            errorWithStoredData = if (synced) failure else null,
            lastSuccessAt = snapshot?.lastSuccessAt,
            totalRobots = robots.size,
            visibleRobots = visibles,
            criticalOnly = critical,
            search = query,
            operator = ex.operator,
            notice = ex.notice
        )
    }

    fun actualizar() {
        if (refresh.value is RefreshState.Loading) return
        refresh.value = RefreshState.Loading
        viewModelScope.launch {
            refresh.value = repository.actualizarFlota().fold(
                onSuccess = { RefreshState.Idle },
                onFailure = { RefreshState.Failed(describirError(it)) }
            )
        }
    }

    fun cambiarFiltroCritico(v: Boolean) {
        savedState[KEY_CRITICAL] = v
    }

    fun cambiarBusqueda(t: String) {
        savedState[KEY_SEARCH] = t
    }

    fun solicitarOperacion(id: String) {
        val robot = fleet.value?.robots?.firstOrNull { it.id == id }
        if (robot == null) {
            notice.value = "No se puede solicitar en $id: robot no disponible"
            return
        }
        val reason = motivoBloqueo(robot, operations.value[id], clock())
        if (reason != null) {
            notice.value = "No se puede solicitar en $id: $reason"
            return
        }
        notice.value = null
        operations.update { it + (id to OperationState.InProgress) }
        // Sin reintentos automáticos: el resultado queda hasta una nueva acción del usuario.
        viewModelScope.launch {
            val state = when (val outcome = repository.solicitarOperacion(id)) {
                is OperationOutcome.Accepted -> OperationState.Accepted(outcome.detail)
                is OperationOutcome.Rejected -> OperationState.Rejected(outcome.detail)
                is OperationOutcome.Unknown -> OperationState.Unknown(outcome.reason)
            }
            operations.update { it + (id to state) }
        }
    }

    fun consultarOperador() {
        if (operator.value.loading) return
        operator.value = operator.value.copy(loading = true)
        viewModelScope.launch {
            val message = try {
                repository.consultarOperador()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                "No se pudo consultar el operador."
            }
            operator.value = OperatorUi(loading = false, message = message)
        }
    }

    companion object {
        private const val KEY_CRITICAL = "critical_only"
        private const val KEY_SEARCH = "search"

        fun motivoBloqueo(robot: Robot, op: OperationState?, now: Long): String? = when {
            op is OperationState.InProgress -> "ya hay una solicitud en curso para este robot"
            robot.status != "IDLE" -> "estado ${robot.status} (se requiere IDLE)"
            robot.battery < 20 -> "batería ${robot.battery}% (mínimo 20%)"
            now - robot.updatedAt > 30_000 -> "telemetría de ${(now - robot.updatedAt) / 1000}s (máximo 30s)"
            else -> null
        }

        fun factory(context: Context): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                RobotViewModel(AppContainer.repository(context.applicationContext), createSavedStateHandle())
            }
        }
    }
}
