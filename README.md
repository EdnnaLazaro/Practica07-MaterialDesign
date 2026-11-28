# Práctica 07 – Material Design con Jetpack Compose

Aplicación Android desarrollada en Kotlin para practicar el uso de componentes de Material Design 3 mediante Jetpack Compose.

## Funcionalidades

- Barra superior (`TopAppBar`) con título e icono de navegación.
- Botón de favoritos y menú desplegable con las opciones Configuración y Acerca de.
- Botón flotante (`FloatingActionButton`) para simular la acción de agregar un elemento.
- Mensajes `Toast` como respuesta a las acciones del usuario.
- Pantalla de bienvenida con contenido centrado.

Las acciones son demostrativas: no guardan favoritos ni elementos y no abren otras pantallas.

## Archivos del proyecto

| Archivo | Descripción |
| --- | --- |
| `MainActivity.kt` | Inicia la aplicación, aplica el tema claro de Material 3 y carga la pantalla principal. |
| `MainScreen.kt` | Construye la interfaz, administra el estado del menú y muestra los mensajes Toast. |
| `AndroidManifest.xml` | Declara la configuración de la aplicación y su actividad de inicio. |
| `build.gradle.kts` (raíz) | Define las versiones de los plugins de Android, Kotlin y Compose. |
| `app/build.gradle.kts` | Configura el módulo Android, las versiones del SDK y las dependencias. |
| `settings.gradle.kts` | Define los repositorios, el nombre del proyecto y el módulo app. |
| `gradle.properties` | Configura la memoria de Gradle, AndroidX y el estilo de Kotlin. |

Los archivos Kotlin se encuentran en `app/src/main/java/com/example/practica07/`.

## Requisitos

- Android Studio con soporte para Android Gradle Plugin 8.7.3.
- JDK 17 y Android SDK 35.
- Emulador o dispositivo Android con API 23 o superior.

## Ejecución

1. Abrir la carpeta `Practica07` en Android Studio.
2. Sincronizar el proyecto con Gradle. El proyecto no incluye Gradle Wrapper; si es necesario, configurar una instalación compatible de Gradle (8.9).
3. Seleccionar un emulador o dispositivo físico.
4. Ejecutar el módulo `app` con **Run**.

## Tecnologías

Kotlin 2.0.21 · Jetpack Compose · Material 3 · Android SDK 35 · Gradle
