# JC_MyIntents

Aplicación Android de ejemplo construida con Kotlin y Jetpack Compose para demostrar el uso de **intents implícitos**. El proyecto sirve como material práctico para aprender cómo una app puede delegar acciones al sistema o a otras aplicaciones instaladas en el dispositivo.

## Propósito

Esta app concentra en una sola pantalla varios casos comunes de uso de intents, por ejemplo:

- compartir texto
- crear alarmas
- insertar eventos en calendario
- abrir cámara
- seleccionar archivos
- abrir configuración del sistema
- crear contactos
- marcar teléfonos
- enviar email
- abrir SMS
- abrir mapas
- reproducir música por búsqueda
- buscar en la web
- abrir una URL
- abrir WhatsApp mediante enlace

El objetivo principal es educativo: mostrar cómo construir, configurar y lanzar distintos `Intent` desde una app Android moderna basada en Compose.

## Arquitectura

La arquitectura es simple y está organizada en capas livianas:

- **Capa de entrada**: `MainActivity` inicializa Compose, registra el resultado para selección de archivos y actúa como punto de entrada de la app.
- **Capa de UI**: `MainView` renderiza la lista de botones y expone un callback con la acción seleccionada.
- **Capa de acciones**: `ActionsIntent` define el conjunto de acciones disponibles mediante un `enum`.
- **Capa de ejecución**: `LaunchIntent` encapsula la creación y el lanzamiento de cada `Intent`, junto con validaciones básicas y el uso de `Intent.createChooser(...)`.

## Flujo de funcionamiento

1. La app arranca en `MainActivity`.
2. `MainActivity` muestra `MainView`.
3. Cada botón emite una acción de `ActionsIntent`.
4. `MainActivity` recibe la acción y la resuelve en `setupButtons(...)`.
5. `LaunchIntent` construye el `Intent` correspondiente y lo lanza.
6. Si no existe una app capaz de manejar la acción, se muestra un `Toast`.

## Estructura del proyecto

```text
JC_MyIntents/
├── app/
│   ├── src/main/java/com/example/jc_myintents/
│   │   ├── actions/
│   │   │   └── ActionsIntent.kt
│   │   ├── ui/theme/
│   │   │   ├── Color.kt
│   │   │   ├── Theme.kt
│   │   │   └── Type.kt
│   │   ├── LaunchIntent.kt
│   │   ├── MainActivity.kt
│   │   └── MainScreen.kt
│   ├── src/main/res/
│   └── build.gradle.kts
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## Componentes principales

### `MainActivity.kt`

- Configura el tema Compose.
- Carga la pantalla principal.
- Registra `ActivityResultContracts.StartActivityForResult()` para apertura de archivos.
- Decide qué acción ejecutar según el botón presionado.

### `MainScreen.kt`

- Contiene la interfaz principal.
- Muestra una columna desplazable con botones e íconos Material.
- No conoce detalles de implementación de intents; solo emite eventos.

### `ActionsIntent.kt`

- Define de forma tipada las acciones soportadas por la pantalla.
- Evita usar strings mágicos para el enrutamiento interno.

### `LaunchIntent.kt`

- Centraliza toda la lógica de intents.
- Construye intents para distintos casos de uso del sistema.
- Usa un chooser para mejorar la experiencia cuando hay varias apps compatibles.
- Muestra feedback si ninguna app puede manejar el intent.

### `AndroidManifest.xml`

- Declara la actividad principal.
- Incluye el permiso para configurar alarmas.
- Define `queries` para que Android permita detectar algunas apps o acciones compatibles.

## Tecnologías y dependencias

- Kotlin
- Jetpack Compose
- Material 3
- Android Activity Compose
- AndroidX Core KTX
- Lifecycle Runtime KTX
- Material Icons Extended
- Gradle con Kotlin DSL

## Qué explica este proyecto

Este repositorio resulta útil para aprender:

- cómo modelar acciones de UI de forma simple
- cómo encapsular lógica de intents fuera de la capa visual
- cómo usar `Intent.ACTION_SEND`, `ACTION_VIEW`, `ACTION_DIAL`, `ACTION_SENDTO`, `ACTION_OPEN_DOCUMENT` y otras variantes
- cómo usar `ActivityResultContracts` para recuperar resultados
- cómo validar si existe una app capaz de resolver una acción antes de lanzarla
- cómo declarar `queries` en Android moderno para interacción entre apps

## Consideraciones y limitaciones

- Algunos intents dependen de apps instaladas en el dispositivo.
- Algunas acciones pueden comportarse distinto según fabricante, versión de Android o aplicaciones disponibles.
- El proyecto usa datos de ejemplo fijos, como teléfono, artista, URL y textos de prueba.
- El intent de email envía HTML como texto extra, pero la interpretación final depende del cliente de correo.
- El flujo de WhatsApp usa un enlace `wa.me`, por lo que requiere compatibilidad del sistema o de la app instalada.

## Requisitos para ejecución

- Android Studio reciente
- JDK 11
- Android SDK con `minSdk 24`
- Dispositivo o emulador Android

## Cómo ejecutar

1. Abrir el proyecto en Android Studio.
2. Sincronizar Gradle.
3. Ejecutar la app sobre un emulador o dispositivo físico.
4. Probar cada botón y validar qué aplicación resuelve el intent.

## Uso esperado

Este repositorio está pensado como referencia de estudio, práctica personal, demostraciones técnicas y material de apoyo para cursos o aprendizaje autodidacta sobre Android Intents.

## Licencia

Este proyecto incluye una licencia de uso educativo y **no comercial**. Revisar el archivo [LICENSE](LICENSE) antes de reutilizar el contenido.
