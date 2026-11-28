// Define los repositorios de plugins y dependencias.
pluginManagement { repositories { google(); mavenCentral(); gradlePluginPortal() } }
dependencyResolutionManagement { repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS); repositories { google(); mavenCentral() } }
// Establece el nombre del proyecto e incluye el módulo app.
rootProject.name = "Practica07"
include(":app")
