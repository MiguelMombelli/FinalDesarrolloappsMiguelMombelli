package ar.edu.dai.robotmonitor.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val Red = Color(0xFFB3261E)
private val Green = Color(0xFF2E7D32)
private val Orange = Color(0xFFE65100)

@Composable
fun RobotRoute(viewModel: RobotViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    RobotScreen(
        state = state,
        onRefresh = viewModel::actualizar,
        onCriticalOnlyChange = viewModel::cambiarFiltroCritico,
        onSearchChange = viewModel::cambiarBusqueda,
        onRequest = viewModel::solicitarOperacion,
        onQueryOperator = viewModel::consultarOperador
    )
}

@Composable
fun RobotScreen(
    state: RobotUiState,
    onRefresh: () -> Unit,
    onCriticalOnlyChange: (Boolean) -> Unit,
    onSearchChange: (String) -> Unit,
    onRequest: (String) -> Unit,
    onQueryOperator: () -> Unit
) {
    Scaffold { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Column {
                    Text("Robot Operations Monitor", style = MaterialTheme.typography.headlineSmall)
                    Text("Supervisión de la flota de robots de servicio")
                }
            }
            item {
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        OutlinedButton(onClick = onQueryOperator, enabled = !state.operator.loading) {
                            Text("Consultar operador")
                        }
                        if (state.operator.loading) LinearProgressIndicator(Modifier.fillMaxWidth())
                        Text(state.operator.message)
                    }
                }
            }
            item {
                OutlinedTextField(
                    value = state.search,
                    onValueChange = onSearchChange,
                    label = { Text("Buscar por nombre o ID") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            item {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("Solo críticos", fontWeight = FontWeight.Bold)
                        Text("Estado ERROR o batería < 20%")
                    }
                    Switch(checked = state.criticalOnly, onCheckedChange = onCriticalOnlyChange)
                }
            }
            item {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Button(onClick = onRefresh, enabled = !state.refreshing) {
                        Text(if (state.refreshing) "Actualizando..." else "Actualizar")
                    }
                    if (state.refreshing) LinearProgressIndicator(Modifier.fillMaxWidth())
                }
            }
            item { StatusBlock(state) }
            state.notice?.let { notice ->
                item { Text(notice, color = Red) }
            }
            if (state.status == FleetStatus.WithData) {
                item { Text("Robots: ${state.visibleRobots.size} de ${state.totalRobots}") }
                if (state.visibleRobots.isEmpty()) {
                    item { Text("Ningún robot coincide con el filtro o la búsqueda.") }
                }
            }
            items(state.visibleRobots, key = { it.robot.id }) { item ->
                RobotCard(item, onRequest)
            }
        }
    }
}

@Composable
private fun StatusBlock(state: RobotUiState) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        when (val status = state.status) {
            FleetStatus.InitialLoading -> Text("Cargando la flota por primera vez...")
            is FleetStatus.ErrorNoData -> ColoredCard(Red, "Error sin datos") {
                Text(status.message)
                Text("No hay información almacenada. Tocá Actualizar para reintentar.")
            }
            FleetStatus.ConfirmedEmpty -> ColoredCard(Green, "Flota vacía confirmada") {
                Text("Última consulta exitosa: ${hora(state.lastSuccessAt)}")
            }
            FleetStatus.WithData -> Text("Última consulta exitosa: ${hora(state.lastSuccessAt)}")
        }
        state.errorWithStoredData?.let { error ->
            ColoredCard(Orange, "Error con datos almacenados") {
                Text("$error. Se muestra la última información válida (${hora(state.lastSuccessAt)}).")
            }
        }
    }
}

@Composable
private fun ColoredCard(color: Color, title: String, content: @Composable () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.12f))
    ) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(title, color = color, fontWeight = FontWeight.Bold)
            content()
        }
    }
}

@Composable
fun RobotCard(item: RobotItemUi, onRequest: (String) -> Unit) {
    val robot = item.robot
    val inProgress = item.operation is OperationState.InProgress
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("${robot.id} · ${robot.name}", fontWeight = FontWeight.Bold)
                if (robot.isCritical) Text("CRÍTICO", color = Red, fontWeight = FontWeight.Bold)
            }
            Text("Sector: ${robot.sector}")
            Text("Estado: ${robot.status}", color = if (robot.status == "ERROR") Red else Color.Unspecified)
            Text("Batería: ${robot.battery}%", color = if (robot.battery < 20) Red else Color.Unspecified)
            LinearProgressIndicator(
                progress = { (robot.battery / 100f).coerceIn(0f, 1f) },
                modifier = Modifier.fillMaxWidth()
            )
            Text("Antigüedad de telemetría: ${item.ageSeconds}s")
            when (val op = item.operation) {
                OperationState.InProgress -> Text("Solicitud en curso, esperando respuesta del gateway...")
                is OperationState.Accepted ->
                    Text("Aceptada: ${op.detail}. La aceptación no confirma la ejecución física.", color = Green)
                is OperationState.Rejected -> Text("Rechazada explícitamente: ${op.detail}", color = Red)
                is OperationState.Unknown -> Text(
                    "Resultado desconocido (${op.reason}). No se reenvía automáticamente; " +
                        "verificá el estado del robot antes de reintentar.",
                    color = Orange
                )
                null -> {}
            }
            Button(onClick = { onRequest(robot.id) }, enabled = item.canRequest) {
                Text(if (inProgress) "Solicitud en curso..." else "Solicitar operación")
            }
            if (item.blockReason != null && !inProgress) {
                Text("No disponible: ${item.blockReason}", color = Orange)
            }
        }
    }
}

private fun hora(millis: Long?): String =
    if (millis == null) "nunca"
    else SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date(millis))
