# Registro de uso de IA — Final práctico DAI

Herramientas: Claude (planificación y revisión de cada etapa) y Claude Code (implementación). Trabajo por etapas: prompt acotado → compilación (`assembleDebug`) → revisión del código → prueba en emulador → commit.

| Etapa | Problema | Prompt (resumen) | Decisión propia / verificación |
|---|---|---|---|
| 1. Room | Reemplazo atómico y distinguir "nunca sincronizó" de "flota vacía" | DAO como abstract class, `@Transaction reemplazarFlota`, tabla `sync_info` con `lastSuccessAt` | Se eligió una fila de metadatos en Room (sobrevive a la muerte del proceso) en vez de un flag en memoria. Compiló con kapt. |
| 2. Repository | La UI accedía directo a Retrofit; un error borraba la lista | `RobotRepository` con `fleet: Flow` desde Room, `actualizarFlota(): Result`, `OperationOutcome` | En error no se toca Room. `CancellationException` se relanza. Timeout de operación = `Unknown`, no "rechazada". |
| 3. ViewModel | Estado en `remember`, carga repetida al rotar, sin validación | `StateFlow` con `stateIn`, `SavedStateHandle` para filtro/búsqueda, `motivoBloqueo` con las 4 reglas | Carga inicial en `init` (no en `LaunchedEffect`). Validación repetida al procesar la acción. Sin reintentos automáticos. |
| 4. UI | Composable con lógica y datos | Route (`collectAsStateWithLifecycle`) + Content sin estado, Switch "Solo críticos", tarjetas de estado | Se evitó `FilterChip` (experimental en esta versión de M3). |

## Verificación en emulador
- NORMAL: R01 habilitado; R02 bloqueado por batería 15%; R03 por estado ERROR; R02 y R03 marcados críticos.
- Solicitud: "en curso" con botón deshabilitado → "Aceptada… no confirma la ejecución física".
- Telemetría > 30 s: el botón se bloquea solo y muestra el motivo.
- Filtro críticos: "2 de 3"; se conserva al rotar sin nueva consulta (misma "Última consulta exitosa").
- HTTP_ERROR con datos: tarjeta "Error con datos almacenados" y lista conservada.
- Escenarios cargados con `cambiar-mock.ps1` (sin alterar el mock).

## Limitaciones declaradas
- Las solicitudes operativas no se persisten ante muerte del proceso (no lo exige la consigna).
- La antigüedad se recalcula con un ticker de 1 s mientras la UI está visible.
- Se compiló con JDK 21 (el JBR de Android Studio es 25, no soportado por Gradle 8.7).
