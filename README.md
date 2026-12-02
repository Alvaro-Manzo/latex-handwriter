# Latex Handwriter

**Convierte tus apuntes manuscritos a LaTeX.**

Latex Handwriter es una herramienta open source que toma una foto o captura de un
apunte escrito a mano y la transforma en código LaTeX listo para compilar.

## Características

- 📝 Captura o selecciona apuntes manuscritos (API de Photo Picker de Android).
- 🧠 Reconocimiento del texto manuscrito mediante **ML Kit** (on-device).
- 🧮 Generación de LaTeX con manejo de matemáticas (`\[ ... \]`, fracciones, símbolos).
- 📄 Copia al portapapeles o guarda el archivo `.tex`.

## Stack

- Kotlin + Jetpack Compose (Material 3)
- MVVM + Hilt
- ML Kit Text Recognition (modo handwriting)
- Gradle (Kotlin DSL) + version catalog
- Módulos: `:app`, `:core:domain`, `:core:data`

## Requisitos

- JDK 17+
- Android SDK (compileSdk 36, build-tools 36)
- Gradle 9.x

## Compilación

```bash
./gradlew :app:assembleDebug
```

## Licencia

Distribuido bajo la licencia [MIT](LICENSE).
