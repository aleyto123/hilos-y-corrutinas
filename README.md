# Informe: Asincronía con ExecutorService y Callbacks

En esta rama (`sin-corrutinas`), exploramos cómo gestionábamos las tareas en segundo plano antes de que las Corrutinas de Kotlin se volvieran el estándar.

## 🏗️ La Estructura: ExecutorService

En lugar de crear un hilo manualmente con `Thread { ... }`, usamos un **ExecutorService**. Es una herramienta más profesional que gestiona un "pool" (grupo) de hilos por nosotros, optimizando los recursos del sistema.

## 📞 El Concepto de Callback

Como el código en segundo plano no puede "devolver" un valor directamente al hilo principal de forma síncrona, usamos un **Callback**. Es básicamente pasar una función como parámetro que será ejecutada cuando el trabajo termine.

```kotlin
private fun simularDescarga(onComplete: (String) -> Unit) {
    executor.execute {
        // Trabajo pesado aquí...
        onComplete("Resultado")
    }
}
```

## 🛤️ Viaje de la Información (Paso a Paso)

1.  **Salida (Main Thread):** El usuario pulsa el botón. Llamamos a `simularDescarga`.
2.  **Salto al Vacío:** El `ExecutorService` toma la tarea y la mueve a un **Hilo Secundario**. El Main Thread queda libre inmediatamente (por eso el contador sigue funcionando).
3.  **Procesamiento:** El hilo secundario espera 3 segundos simulando la descarga.
4.  **El Retorno (Callback):** Una vez terminada la espera, el hilo secundario llama a la función `onComplete`.
5.  **Entrada a la UI:** Dentro de ese callback, usamos `runOnUiThread`. Esto es necesario porque, aunque el trabajo terminó, **seguimos estando en el hilo secundario**. Necesitamos "saltar" de vuelta al Main Thread para poder escribir el texto en el `TextView`.

---
**Conclusión:** Este método funciona perfectamente, pero a medida que las apps se vuelven complejas, terminamos con muchos callbacks anidados (lo que se conoce como "Callback Hell"). Por eso nacieron las Corrutinas: para que este código asíncrono se pueda leer como si fuera síncrono.
