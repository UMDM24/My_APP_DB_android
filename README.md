# MyApp BD (Versión en Desarrollo)

Una aplicación móvil nativa para Android diseñada para la gestión de registros locales. Este proyecto implementa una base de datos relacional básica y una interfaz de usuario moderna construida de forma declarativa. Actualmente se encuentra en fase de desarrollo (Work In Progress).

## Tecnologías Utilizadas
* **Lenguaje:** Kotlin
* **Interfaz de Usuario:** Jetpack Compose (Material Design 3)
* **Almacenamiento:** SQLite (implementado a través de `SQLiteOpenHelper`)

## Requisitos Previos y Configuración
Para que el proyecto compile y se ejecute correctamente en Android Studio, es necesario agregar la librería de iconos extendidos de Compose, ya que la interfaz depende de ciertos recursos gráficos (como iconos desplegables) que no vienen en el paquete básico.

Abre tu archivo `build.gradle.kts` (a nivel de **Module: app**) y añade la siguiente línea en el bloque de `dependencies`:

```kotlin
implementation("androidx.compose.material:material-icons-extended")
```
Tras añadir la línea, asegúrate de sincronizar el proyecto haciendo clic en "Sync Now".

## Funcionalidades Actuales
Por el momento, la aplicación soporta las operaciones iniciales del CRUD:

Creación (Create): Formulario de ingreso de datos de usuario (Nombre, Apellido, Edad, Género, Teléfono, Correo) con almacenamiento persistente en la base de datos local SQLite.

Lectura (Read): Consulta a la base de datos y renderizado dinámico de los registros guardados utilizando una lista optimizada (LazyColumn).

## Autores
* Uberto De aguas Manga

* Francisco Salas Camargo
