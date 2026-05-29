# Informe: El Peligro de Bloquear el Hilo Principal (Main Thread)

Este proyecto es una demostración educativa sobre cómo funciona el flujo de ejecución en Android y por qué **nunca** debemos realizar tareas pesadas en el hilo de la interfaz de usuario.

## 📝 Descripción del Experimento

La aplicación consta de tres elementos principales:
1.  **Contador (TextView):** Muestra un número que se incrementa.
2.  **Botón "Sumar 1":** Realiza una tarea ligera (incrementar una variable y actualizar el texto).
3.  **Botón "Tarea Pesada":** Simula una operación costosa (descarga de archivos, procesamiento de datos, etc.) usando `Thread.sleep(5000)`.

## 🧪 Comportamiento Observado

1.  **Fase de Fluidez:** Al presionar el botón de "Sumar 1", la UI responde instantáneamente. El hilo principal está libre y puede procesar el evento de clic y redibujar el número de inmediato.
2.  **Fase de Bloqueo:** Al presionar "Tarea Pesada", la aplicación deja de responder por completo durante 5 segundos:
    *   Si intentas pulsar el botón de suma, no ocurre nada.
    *   Las animaciones de los botones (el efecto visual al tocar) desaparecen.
    *   La aplicación parece "congelada".
3.  **Recuperación:** Una vez terminados los 5 segundos, todos los clics que hiciste durante el bloqueo se procesan de golpe, o simplemente la app vuelve a la normalidad.

## 💡 Explicación Técnica (Concepto de Main Thread)

En Android, el sistema utiliza un modelo de **hilo único** para la interfaz de usuario, conocido como **Main Thread** o **UI Thread**. 

Su responsabilidad es:
*   **Dibujar la pantalla** (a una velocidad de 60 o 120 veces por segundo).
*   **Escuchar eventos** (toques, gestos, teclado).

### ¿Por qué ocurrió el error?
Al ejecutar `Thread.sleep(5000)` dentro del `onClickListener`, obligamos al Main Thread a detenerse. Mientras el hilo está durmiendo:
1.  No puede calcular cómo debe verse el botón presionado.
2.  No puede actualizar el texto del contador.
3.  No puede avisar al sistema de que el usuario está interactuando.

Si el bloqueo durara más de unos segundos, Android lanzaría un error **ANR (Application Not Responding)**, invitando al usuario a cerrar la aplicación porque el sistema asume que la app se ha roto.

---
**Conclusión para el estudiante:** Las tareas que toman tiempo (red, bases de datos, cálculos complejos) deben enviarse a **hilos secundarios** o usar **Corrutinas**, permitiendo que el Main Thread quede siempre libre para atender al usuario.
