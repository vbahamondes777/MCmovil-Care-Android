# MCmovil Care — Proyecto académico DSY1105 / EV4-EV5

Aplicación Android orientada al seguimiento de equipos tecnológicos, solicitudes y soporte técnico. Proyecto académico Duoc UC.

## Proyecto y entregables

- **Repositorio GitHub:** https://github.com/vbahamondes777/MCmovil-Care-Android
- **Tablero Trello:** https://trello.com/b/uPbojaIA/mcmovilcare-evaluaci%C3%B3n-parcial-4
- **APK release:** generado y firmado desde Android Studio (archivo `app-release.apk`; la instalación y apertura en teléfono fue confirmada por el usuario).

## Componentes

- Aplicación Android Kotlin.
- Pantallas originales, almacenamiento SQLite local, perfiles de demostración y módulo remoto.
- Módulo remoto basado en MVVM y Jetpack Compose.
- Dos servicios backend Spring Boot: servicio de equipos y servicio de solicitudes.
- Persistencia H2 en archivos locales para los microservicios.
- Retrofit para integración con APIs.

## Requisitos para desarrollo

- JDK 17
- Maven 3.9+
- Android Studio y Android SDK 35
- Gradle (wrapper del proyecto)

## Ejecutar microservicios en desarrollo

Desde la carpeta raíz del proyecto, abrir dos terminales:

```powershell
cd microservicios/servicio-equipos
mvn spring-boot:run
```

```powershell
cd microservicios/servicio-solicitudes
mvn spring-boot:run
```

Abrir la carpeta raíz del proyecto Android en Android Studio, configurar Gradle JDK 17, sincronizar y ejecutar el módulo app. La configuración de desarrollo para emulador utiliza la dirección host del emulador. Los servicios de demostración no deben exponerse a Internet sin configurar autenticación, seguridad y HTTPS.

## API de los servicios

| Operación | Equipos | Solicitudes |
|---|---|---|
| GET | /api/equipos | /api/solicitudes |
| GET por ID | /api/equipos/{id} | /api/solicitudes/{id} |
| POST | /api/equipos | /api/solicitudes |
| PUT | /api/equipos/{id} | /api/solicitudes/{id} |
| DELETE | /api/equipos/{id} | /api/solicitudes/{id} |

## Pruebas

Los tests unitarios se encuentran bajo `app/src/test`. Para ejecutarlos desde PowerShell:

```powershell
./gradlew.bat testDebugUnitTest
```

La cobertura y las pruebas deben ejecutarse y verificarse en el entorno local antes de afirmar resultados.

## APK firmado

En Android Studio: **Build → Generate Signed Bundle / APK → APK → release**. Mantener el archivo de firma `.jks` y las contraseñas en un lugar seguro; no subirlos al repositorio.

## Seguridad y archivos excluidos

No versionar llaves privadas de firma, contraseñas, archivos de configuración locales, bases de datos de usuario ni carpetas de build/target. Revisar el contenido antes de publicar.

## Estado de entrega

- [x] APK release firmado generado.
- [x] APK instalado y aplicación abierta en teléfono (confirmado por el usuario).
- [x] Tablero Trello creado.
- [ ] Código fuente del proyecto subido y revisado en GitHub.
- [ ] Evidencias de entrega (capturas, pruebas y enlaces) recopiladas.
- [ ] Revisar commits reales de los integrantes.
- [ ] Registrar enlaces y activar entrega individual en AVA.

