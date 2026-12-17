package ar.edu.dai.robotmonitor.data

import ar.edu.dai.robotmonitor.local.RobotDao
import ar.edu.dai.robotmonitor.local.RobotEntity
import ar.edu.dai.robotmonitor.mock.OperatorSource
import ar.edu.dai.robotmonitor.remote.ApiClient
import ar.edu.dai.robotmonitor.remote.RobotDto
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException

class RobotRepository(
    private val client: ApiClient,
    private val dao: RobotDao,
    private val now: () -> Long = { System.currentTimeMillis() }
) {
    val fleet: Flow<FleetSnapshot> = combine(
        dao.observarTodos(),
        dao.observarUltimaSincronizacion()
    ) { rows, last -> FleetSnapshot(rows.map { it.toDomain() }, last) }

    /** En caso de error no se modifica Room. */
    suspend fun actualizarFlota(): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            val dtos = client.api.obtenerRobots()
            dao.reemplazarFlota(dtos.map { it.toEntity() }, now())
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun solicitarOperacion(id: String): OperationOutcome = withContext(Dispatchers.IO) {
        try {
            val reply = client.api.solicitarOperacion(id)
            if (reply.accepted) OperationOutcome.Accepted(reply.detail)
            else OperationOutcome.Rejected(reply.detail)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            OperationOutcome.Unknown(describirError(e))
        }
    }

    /** Las excepciones se propagan; las maneja el ViewModel. */
    suspend fun consultarOperador(): String = withContext(Dispatchers.IO) {
        val publico = client.operatorSource() == OperatorSource.PUBLIC
        val origen = if (publico) "HTTPS público" else "Mock local"
        val api = if (publico) client.publicOperator else client.mockOperator
        val ficha = api.consultarOperador()
        "$origen: ${ficha.name} (${ficha.username})"
    }
}

fun describirError(e: Throwable): String = when (e) {
    is HttpException -> "Error HTTP ${e.code()}"
    is SocketTimeoutException -> "Tiempo de espera agotado"
    is IOException -> "Falla de comunicación (${e.message})"
    else -> "Error inesperado (${e.message})"
}

private fun RobotDto.toEntity() = RobotEntity(id, name, sector, battery, status, updatedAt)

private fun RobotEntity.toDomain() = Robot(id, name, sector, battery, status, updatedAt)
