# Informe: Solucionando el Bloqueo con Hilos (Threads)

En esta fase del proyecto, hemos solucionado el problema de la interfaz congelada moviendo la tarea pesada a un **hilo secundario**.

## 🛠️ La Solución: Hilos Secundarios

Para evitar que el "Camarero" (Main Thread) se detenga, hemos contratado a un "Ayudante" usando la clase `Thread`.

```kotlin
Thread {
    // La tarea pesada ocurre aquí, fuera del hilo principal
    Thread.sleep(5000)
}.start()
```

### ¿Qué sucede ahora?
1. Al presionar "Tarea Pesada", se crea un hilo nuevo que se encarga de esperar los 5 segundos.
2. Mientras tanto, el **Main Thread queda libre**.
3. El usuario puede seguir pulsando el botón de "Sumar 1" y la aplicación responderá inmediatamente. La fluidez es total.

## ⚠️ El Problema de la UI y `runOnUiThread`

Android tiene una regla de oro: **Solo el hilo que creó la interfaz (el Main Thread) puede modificarla.**

Si intentamos hacer esto directamente desde el hilo secundario:
```kotlin
Thread {
    Thread.sleep(5000)
    btnHeavyTask.text = "Hecho" // ❌ ¡ERROR! La app se cerraría (Crash)
}.start()
```

### ¿Por qué necesitamos `runOnUiThread`?
Como el hilo secundario no tiene permiso para tocar los botones o el texto, debe enviarle un "mensaje" al Main Thread. La función `runOnUiThread { ... }` es la forma de decirle al sistema: *"Oye, cuando tengas un hueco, ejecuta este pequeño trozo de código en el hilo principal"*.

Es como si el ayudante de cocina terminara de preparar el plato, pero no pudiera servirlo a la mesa. Debe avisar al camarero principal para que sea él quien entregue el pedido al cliente.

---
**Conclusión:** Los hilos secundarios nos permiten mantener la app fluida, y `runOnUiThread` nos permite comunicar los resultados de vuelta al usuario de forma segura.
