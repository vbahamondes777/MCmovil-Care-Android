# MCmovil Care — Evaluación Final Transversal DSY1105

Aplicación Android para seguimiento de equipos tecnológicos, solicitudes de atención y órdenes de trabajo.

- Repositorio: https://github.com/vbahamondes777/MCmovil-Care-Android
- Tablero de planificación: https://trello.com/b/uPbojaIA/mcmovilcare-evaluaci%C3%B3n-parcial-4

## Tecnologías
- Android nativo con Kotlin.
- Pantallas Android y módulo remoto Jetpack Compose/MVVM.
- SQLite para persistencia local.
- Retrofit para consumo REST.
- Dos microservicios Spring Boot: equipos (8081) y solicitudes (8082), con persistencia H2.
- Pruebas unitarias JUnit y MockK.

## Perfiles de demostración
| Rol | Usuario | Contraseña |
|---|---|---|
| Cliente | `cliente` | `Cliente123` |
| Técnico | `tecnico` | `Tecnico123` |
| Recepcionista | `recepcion` | `Recepcion123` |
| Administrador | `admin` | `Admin123` |

Las credenciales son ficticias y solo sirven para demostración académica. No constituyen autenticación segura para producción.

## Requisitos
- JDK 17.
- Maven 3.9+.
- Android Studio y Android SDK 35.

## Ejecutar los microservicios
Desde la raíz, en dos terminales PowerShell:

```powershell
cd microservicios/servicio-equipos
mvn spring-boot:run
```

```powershell
cd microservicios/servicio-solicitudes
mvn spring-boot:run
```

## Endpoints
| Método | Equipos | Solicitudes |
|---|---|---|
| GET | `/api/equipos` | `/api/solicitudes` |
| GET | `/api/equipos/{id}` | `/api/solicitudes/{id}` |
| POST | `/api/equipos` | `/api/solicitudes` |
| PUT | `/api/equipos/{id}` | `/api/solicitudes/{id}` |
| DELETE | `/api/equipos/{id}` | `/api/solicitudes/{id}` |

## Ejecutar Android
1. Abrir la carpeta raíz del proyecto en Android Studio.
2. Configurar Gradle JDK 17.
3. Sincronizar Gradle.
4. Iniciar los microservicios si se probará el módulo remoto.
5. Ejecutar el módulo `app`.

Para el emulador Android, la dirección del equipo anfitrión suele ser `10.0.2.2`. Para un teléfono físico se requiere la IP/dominio alcanzable del servidor.

## AWS y seguridad
Los microservicios se configuran para escuchar en todas las interfaces de red. Esto no proporciona seguridad por sí mismo. Antes de exponerlos en AWS:
- Restringir Security Groups a orígenes necesarios.
- Configurar HTTPS y autenticación/autorización.
- No exponer la consola H2.
- Cambiar las URLs Retrofit de desarrollo por la dirección desplegada.
- Configurar respaldos y persistencia.
- No usar credenciales de demostración con datos reales.

## Pruebas
Desde PowerShell:
```powershell
./gradlew.bat testDebugUnitTest
```
La existencia de pruebas no demuestra el 80% de cobertura. Ejecutar el reporte y guardar evidencia del porcentaje real antes de la defensa.

## APK firmado
En Android Studio: **Build → Generate Signed Bundle / APK → APK → release**. Mantener el archivo `.jks` y sus contraseñas fuera del repositorio público.

## Pendientes para cerrar la EFT
- [x] Incorporar cuarto perfil de demostración: Recepcionista, con acceso de consulta.
- [x] Mantener tres perfiles existentes.
- [ ] Implementar registro persistente de usuarios.
- [ ] Implementar recuperación de contraseña segura desde backend.
- [ ] Completar edición de datos personales del perfil.
- [ ] Verificar compilación y pruebas en Android Studio.
- [ ] Demostrar cobertura mínima de 80% con reporte.
- [ ] Probar CRUD y API externa en la configuración final.
- [ ] Adjuntar evidencias y confirmar commits reales de cada integrante.
- [ ] Completar formulario individual y entrega grupal en AVA.

## Entrega responsable
No subir llaves privadas, contraseñas, `local.properties`, bases de datos con información personal ni carpetas `build/` o `target/`. Cada integrante debe registrar sus propios commits; no fabricar evidencia de colaboración.
