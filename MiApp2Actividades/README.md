# 2 Actividades — Android Jetpack Compose

Proyecto Android que demuestra la comunicación entre dos Activities usando **Intent con extras**.

## ✦ Descripción

Esta app implementa el flujo clásico de dos Activities con un diseño propio: tema oscuro elegante con paleta **Teal + Violet**, animaciones de entrada y paso de datos entre pantallas.

### Pantallas

| Actividad 1 | Actividad 2 |
|---|---|
| Bienvenida con campo para ingresar nombre | Saludo personalizado con el nombre recibido |
| Botón que navega a Actividad 2 | Tarjeta informativa + botón de regreso |

## 📱 Flujo de comunicación

```
MainActivity  ──( Intent + putExtra("nombre") )──▶  SecondActivity
                                                      │
                                              finish() ◀─ Botón Regresar
```

## 🎨 Diseño

- **Tema**: Oscuro con gradientes
- **Color primario**: `#00E5C7` (Teal)
- **Color acento**: `#6C63FF` (Violet)
- **Animaciones**: Fade-in al entrar a cada Activity
- **Avatar dinámico**: Inicial del nombre en círculo con gradiente

## 🛠 Tecnologías

- Kotlin
- Jetpack Compose
- Material 3
- Android SDK 36 / minSdk 26

## 🚀 Cómo ejecutar

1. Clona el repositorio
2. Abre en **Android Studio Ladybug** o superior
3. Sincroniza Gradle
4. Ejecuta en un emulador o dispositivo físico (Android 8+)

## 📌 Buenas prácticas aplicadas

- Strings externalizados en `strings.xml`
- Colores centralizados en `Color.kt` y `colors.xml`
- Tema declarado en `Theme.kt` con `MaterialTheme`
- `companion object` para la clave del extra
- Valor por defecto si el campo queda vacío (`"Visitante"`)
- `finish()` para regresar sin duplicar la pila de Activities
