# Arquitectura de la aplicación móvil KMP

**Estado:** propuesta inicial para adopción por el equipo  
**Plataformas:** Android e iOS mediante Kotlin Multiplatform (KMP) y Compose Multiplatform  
**Objetivo:** permitir crecimiento funcional, mantenimiento y comprensión por nuevos desarrolladores sin sobrearquitectura.

## 1. Decisiones arquitectónicas

| Pilar | Decisión | Motivo | Alcance |
|---|---|---|---|
| Feature-Based Modularization | Cada capacidad de negocio tiene un módulo Gradle cuando justifique aislamiento | Límites claros, equipos y compilación incremental | `features:*` |
| Clean Architecture | Separación `presentation` / `domain` / `data` con dependencias hacia el dominio | Reglas testeables y desacoplamiento de proveedores | Interior de cada feature |
| MVVM + flujo unidireccional de datos (UDF) | UI observa `StateFlow<UiState>` y envía eventos al ViewModel | Estado predecible, pruebas y menor lógica en pantallas | Presentación |
| Design System | Biblioteca única de tokens, temas y componentes | Cambios visuales centralizados | `core:designsystem` |
| Dependency Injection | Inyección por constructor; Koin como opción de implementación | Dependencias explícitas y sustituibles en pruebas | Composición de la app |

**No son cinco alternativas:** son decisiones complementarias. `Design System` es una biblioteca compartida, no un patrón arquitectónico de negocio. **No** se crean UseCases ni ViewModels dentro de `core:designsystem`.

## 2. Estructura objetivo

```text
KMPApplication/
├── composeApp/                          # Entradas Android/iOS, navegación y composición raíz
│   └── src/commonMain/kotlin/.../App.kt
├── core/
│   ├── designsystem/                    # Colores, temas, tipografía, componentes
│   ├── network/                         # Cliente HTTP compartido (cuando haga falta)
│   └── common/                          # Solo contratos/utilidades genuinamente transversales
├── features/
│   ├── authentication/
│   │   └── src/
│   │       ├── commonMain/kotlin/.../authentication/
│   │       │   ├── presentation/        # Screen, ViewModel, UiState
│   │       │   ├── domain/              # Modelos, UseCases, contratos
│   │       │   └── data/                # DTO, datasource, repositorio concreto
│   │       ├── androidMain/             # Implementación específica si se necesita
│   │       └── iosMain/                 # Implementación específica si se necesita
│   └── account/
│       └── src/commonMain/kotlin/.../account/
│           ├── presentation/
│           ├── domain/
│           └── data/
├── gradle/libs.versions.toml
└── settings.gradle.kts
```

**Módulos iniciales:** `core:designsystem`, `features:authentication` (registro, actualización de credenciales, login, logout y roles), `features:account` (perfil/información del usuario). No confundir perfil con cuenta bancaria. La validación final de permisos y roles ocurre en el servidor.

Un módulo Gradle no es una app independiente: `composeApp` produce la app, los demás son bibliotecas. No crear módulos vacíos de `network`, `common` o `database` antes de necesitar responsabilidades compartidas.

## 3. Dependencias permitidas

| Desde | Puede depender de | No debe depender de |
|---|---|---|
| `composeApp` | Features, Design System, módulos de DI y navegación | Detalles privados de repositorios para lógica de UI |
| `feature.presentation` | Su `domain`, `core:designsystem`, bibliotecas UI | `feature.data` directamente, HTTP, SQL |
| `feature.domain` | Kotlin estándar y contratos propios | Compose, Ktor, base de datos, plataforma |
| `feature.data` | Su `domain`, cliente HTTP/almacenamiento necesarios | `presentation` |
| `core:designsystem` | Compose UI/Material 3/Resources | Features, ViewModels, repositorios de negocio |
| `core:network` | Ktor/serialización y contratos técnicos | Features y Design System |

Reglas adicionales:
- No acceder a implementaciones internas de otro feature. Exponer una API pública pequeña o contrato compartido si hay integración real.
- `Domain` define `AuthRepository`; `Data` implementa `AuthRepositoryImpl`.
- Evitar dependencias circulares y paquetes `utils` genéricos sin responsabilidad definida.
- El grafo Gradle puede ser más simple que las capas lógicas: **un módulo Gradle por feature al inicio**, con paquetes internos por capa.

## 4. Ubicación de clases

| Clase | Ruta conceptual | Razón |
|---|---|---|
| `LoginScreen.kt` | `authentication/presentation` | Composable sin llamadas de red |
| `LoginViewModel.kt` | `authentication/presentation` | Estado y acciones |
| `LoginUiState.kt` | `authentication/presentation` | Estado inmutable |
| `LoginUseCase.kt` | `authentication/domain` | Operación de negocio |
| `AuthRepository.kt` | `authentication/domain` | Contrato de acceso |
| `AuthRepositoryImpl.kt` | `authentication/data` | Implementación técnica |
| `LoginRequestDto.kt` | `authentication/data` | Modelo del transporte |
| `AppButton.kt` | `core/designsystem/component` | UI reutilizable |
| `BrandColors.kt` | `core/designsystem/color` | Tokens base |
| `AppTheme.kt` | `core/designsystem/theme` | Tema global |
| `AuthDi.kt` | `authentication/di` o módulo de composición | Declaración de dependencias |

## 5. Cómo crear un nuevo feature

**Ejemplo:** `features:payments`.

1. Identificar límites: operaciones, modelos, API pública y qué NO le corresponde.
2. Crear `features/payments/build.gradle.kts` tomando como base **el build de un feature que ya compila** en este repositorio. Conservar versiones de Kotlin/Compose/Gradle existentes.
3. Registrar en `settings.gradle.kts`:

```kotlin
include(":features:payments")
```

4. Crear `src/commonMain/kotlin/<paquete>/payments/{presentation,domain,data}`. Agregar `androidMain` o `iosMain` solo si hace falta.
5. Definir contrato de repositorio y caso de uso en `domain`.
6. Implementar acceso remoto/local en `data`; no exponer DTO directamente a UI.
7. Crear `UiState`, ViewModel y pantalla en `presentation`.
8. Consumir componentes de `core:designsystem`, no copiar colores ni botones.
9. Registrar dependencias en DI, conectar ruta de navegación en `composeApp`.
10. Añadir pruebas de caso de uso, ViewModel y repositorio; compilar Android/iOS en CI.

Dependencias del feature (fragmento conceptual dentro de `kotlin { sourceSets { ... } }`):

```kotlin
commonMain.dependencies {
    implementation(project(":core:designsystem"))
    // Añadir dependencias existentes de Compose, coroutines y Koin según catálogo.
}
```

**No** añadir un módulo nuevo al grafo de producción hasta verificar su configuración de targets y compilación.

## 6. Cómo usar el Design System

**Paleta de marca definida:** azul `#163DCC`, amarillo `#FFD600`, blanco `#FFFFFF`. Los neutrales, feedback y variantes dark son complementarios y deben validarse por accesibilidad.

La raíz de Compose aplica una sola vez el tema:

```kotlin
@Composable
fun App() {
    AppTheme {
        AppNavigation()
    }
}
```

Dentro de un feature:

```kotlin
@Composable
fun ProfileHeader(name: String) {
    Column(modifier = Modifier.padding(AppDesignSystem.spacing.md)) {
        Text(
            text = name,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground
        )
        AppButton(text = "Actualizar perfil", onClick = { /* evento hacia ViewModel */ })
    }
}
```

Imports relevantes: `androidx.compose.material3.MaterialTheme`, `com.example.designsystem.theme.AppTheme`, `com.example.designsystem.theme.AppDesignSystem`, `com.example.designsystem.component.AppButton` y los imports estándar de Compose.

**Correcto:** `MaterialTheme.colorScheme.primary`, `AppDesignSystem.spacing.md`, `AppButton(...)`.  
**Incorrecto:** `Color(0xFF163DCC)` en cada pantalla, `16.dp` repetido como convención corporativa, copiar `AppButton` a un feature.

**Alcance de propagación:** modificar un token cambia las pantallas Compose que lo consumen tras recompilar/distribuir. No cambia HTML/CSS de una WebView ni código con valores hardcodeados; una UI web necesita variables CSS y un contrato de sincronización de tema por separado. No se deben enviar tokens de diseño como sustituto de controles de seguridad.

**Accesibilidad:** validar WCAG 2.2 AA: contraste de texto normal >= 4.5:1, texto grande >= 3:1 y elementos no textuales relevantes >= 3:1. El color no debe ser el único indicador de error/éxito. Probar modo claro/oscuro, fuentes ampliadas y lector de pantalla. Las variantes propuestas no equivalen a una auditoría aprobada.

## 7. Dependency Injection: contrato y registro

Se propone **Koin** como opción para KMP, sujeto a compatibilidad con las versiones actuales del proyecto. No introducir versiones en este documento. La inyección se realiza por constructor, sin buscar dependencias dentro de casos de uso.

### Dominio: contrato y caso de uso

```kotlin
// authentication/domain/AuthRepository.kt
interface AuthRepository {
    suspend fun login(username: String, password: String): Boolean
}

// authentication/domain/LoginUseCase.kt
class LoginUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(username: String, password: String): Boolean {
        require(username.isNotBlank()) { "Usuario obligatorio" }
        require(password.isNotBlank()) { "Contraseña obligatoria" }
        return repository.login(username, password)
    }
}
```

Este ejemplo es **didáctico**, no un protocolo real de autenticación. En producción no se devuelve simplemente un Boolean: se gestionan respuestas tipadas, errores, tokens, almacenamiento seguro, expiración y revocación de sesión; las credenciales nunca se registran en logs.

### Datos: implementación

```kotlin
// authentication/data/AuthRepositoryImpl.kt
class AuthRepositoryImpl(private val api: AuthApi) : AuthRepository {
    override suspend fun login(username: String, password: String): Boolean {
        return api.login(username, password)
    }
}

interface AuthApi {
    suspend fun login(username: String, password: String): Boolean
}
```

### Registro Koin (ilustrativo)

```kotlin
// authentication/di/AuthDi.kt
import org.koin.dsl.module

val authModule = module {
    single<AuthRepository> { AuthRepositoryImpl(get()) }
    factory { LoginUseCase(get()) }
    // single<AuthApi> { KtorAuthApi(get()) } // Cuando exista implementación real.
}
```

El módulo no está completo hasta registrar también una implementación de `AuthApi`. El ejemplo evita inventar una URL o servicio backend.

La composición de Koin debe iniciarse **una sola vez** en el punto de entrada adecuado a Android/iOS y registrar `authModule` junto con los demás módulos. No llamar `startKoin` desde cada pantalla. La integración exacta del ViewModel depende de la versión de Koin y de las librerías Lifecycle KMP ya configuradas.

## 8. MVVM + UDF: ejemplo correcto

```kotlin
// presentation/LoginUiState.kt
data class LoginUiState(
    val username: String = "",
    val password: String = "",
    val loading: Boolean = false,
    val error: String? = null
)
```

```kotlin
// presentation/LoginViewModel.kt (esqueleto)
class LoginViewModel(private val login: LoginUseCase) : ViewModel() {
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onUsernameChanged(value: String) {
        _uiState.update { it.copy(username = value) }
    }

    fun onPasswordChanged(value: String) {
        _uiState.update { it.copy(password = value) }
    }

    fun submit() {
        if (_uiState.value.loading) return
        viewModelScope.launch {
            _uiState.update { it.copy(loading = true, error = null) }
            try {
                val state = _uiState.value
                val ok = login(state.username, state.password)
                _uiState.update { it.copy(loading = false, error = if (ok) null else "Credenciales inválidas") }
                // Enviar evento de navegación de un solo uso si ok; no navegar desde Domain.
            } catch (exception: Exception) {
                _uiState.update { it.copy(loading = false, error = "No fue posible iniciar sesión") }
            }
        }
    }
}
```

Imports requeridos: `androidx.lifecycle.ViewModel`, `androidx.lifecycle.viewModelScope`, `kotlinx.coroutines.flow.MutableStateFlow`, `StateFlow`, `asStateFlow`, `update`, `kotlinx.coroutines.launch`. Confirmar las dependencias Lifecycle KMP en el repositorio. No guardar contraseñas en estado persistido, logs ni analytics; minimizar su permanencia en memoria.

## 9. Ejemplos correctos e incorrectos

| Situación | Incorrecto | Correcto |
|---|---|---|
| UI y HTTP | `Button(onClick = { api.login(...) })` | `Button(onClick = viewModel::submit)` |
| Reglas de negocio | Validaciones dispersas en cada pantalla | Caso de uso o validador de dominio |
| Acoplamiento | `LoginViewModel(AuthRepositoryImpl(...))` | `LoginViewModel(LoginUseCase(AuthRepository))` vía DI |
| Diseño | `background(Color(0xFF163DCC))` en cada feature | `MaterialTheme.colorScheme.primary` |
| Navegación | `AuthRepository` conoce rutas Compose | UI consume un evento de éxito y navega |
| Reutilización | `account` importa `authentication.data.*` | Contrato de sesión compartido con límites claros |
| Seguridad | Ocultar botón según rol como única defensa | UI orientativa + autorización obligatoria en backend |

### Antipatrón: ViewModel con red directa

```kotlin
// NO
class LoginViewModel(private val httpClient: HttpClient) : ViewModel() {
    // El ViewModel queda acoplado a transporte y detalles de endpoint.
}
```

### Alternativa

```kotlin
// SÍ
class LoginViewModel(private val loginUseCase: LoginUseCase) : ViewModel() {
    // Solo gestiona estado y eventos de UI.
}
```

## 10. Pruebas, gobernanza y definición de terminado

**Pruebas mínimas por feature:**
- Dominio: casos exitosos, errores y bordes sin red real.
- ViewModel: transición `idle → loading → success/error`, doble clic, cancelación.
- Data: mapeo de DTO, fallos HTTP y almacenamiento con dobles de prueba.
- UI: semántica de accesibilidad, tamaños de fuente y estados visuales.
- CI: compilación de targets habilitados, tests y análisis estático.

**Checklist de pull request:**
- [ ] El cambio está en el módulo correcto.
- [ ] No introduce dependencia circular ni acceso a `data` de otro feature.
- [ ] No agrega HEX, fuentes o espaciados corporativos hardcodeados en features.
- [ ] Las dependencias nuevas están justificadas y alineadas al catálogo de versiones.
- [ ] Tiene pruebas para la lógica modificada.
- [ ] Los mensajes no filtran credenciales ni datos sensibles.
- [ ] Se revisó accesibilidad en Light/Dark.
- [ ] La documentación pública se actualizó si cambió un contrato.

**Reglas de evolución:** primero un módulo Gradle por feature; dividirlo en submódulos `api`, `domain`, `data` o `presentation` solo si el tamaño, los equipos o la necesidad de aislamiento lo justifican. Documentar excepciones mediante ADR (`docs/adr/0001-...md`). Evitar interfaces sin necesidad y UseCases que únicamente delegan una llamada sin regla ni reutilización.

## 11. Primeros hitos

1. Integrar y compilar `core:designsystem` en Android/iOS con los colores `#163DCC`, `#FFD600`, `#FFFFFF`.
2. Validar colores, contraste, iconos, tipografía y showcase de componentes.
3. Configurar DI en la raíz de la app.
4. Implementar `authentication` como feature de referencia (registro, credenciales, login/logout y permisos).
5. Implementar `account` reutilizando el mismo patrón.
6. Incorporar una plantilla de feature y pruebas al repositorio.

## 12. Referencias oficiales

- [Kotlin Multiplatform: recursos Compose](https://kotlinlang.org/docs/multiplatform/compose-multiplatform-resources-setup.html)
- [Kotlin Multiplatform: uso de recursos](https://kotlinlang.org/docs/multiplatform/compose-multiplatform-resources-usage.html)
- [Android Developers: Material 3 en Compose](https://developer.android.com/develop/ui/compose/designsystems/material3)
- [Koin](https://insert-koin.io/)

**Nota de integración:** los ejemplos son guías de arquitectura, no sustituyen la configuración de Gradle ni los contratos reales del backend. Confirmar las versiones del proyecto antes de copiar las dependencias.
