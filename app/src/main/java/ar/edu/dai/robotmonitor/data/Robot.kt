package ar.edu.dai.robotmonitor.data

data class Robot(
    val id: String,
    val name: String,
    val sector: String,
    val battery: Int,
    val status: String,
    val updatedAt: Long
) {
    val isCritical: Boolean get() = status == "ERROR" || battery < 20
}

/** lastSuccessAt == null: nunca hubo una consulta exitosa. */
data class FleetSnapshot(val robots: List<Robot>, val lastSuccessAt: Long?)

sealed interface OperationOutcome {
    data class Accepted(val detail: String) : OperationOutcome
    data class Rejected(val detail: String) : OperationOutcome
    data class Unknown(val reason: String) : OperationOutcome
}
