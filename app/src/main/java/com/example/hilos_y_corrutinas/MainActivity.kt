package com.example.hilos_y_corrutinas

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import java.util.concurrent.Executors

class MainActivity : ComponentActivity() {

    // ExecutorService: Un "pool" de hilos que gestiona tareas en segundo plano
    private val executor = Executors.newSingleThreadExecutor()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvCounter = findViewById<TextView>(R.id.textViewCounter)
        val btnIncrement = findViewById<Button>(R.id.btnIncrement)
        val btnHeavyTask = findViewById<Button>(R.id.btnHeavyTask)

        btnIncrement.setOnClickListener {
            val currentText = tvCounter.text.toString()
            val currentCount = currentText.toIntOrNull() ?: 0
            tvCounter.text = (currentCount + 1).toString()
        }

        btnHeavyTask.setOnClickListener {
            tvCounter.text = "Descargando..."
            
            // Llamamos a nuestra función de simulación usando un Callback
            simularDescarga { resultado ->
                // Este bloque es el CALLBACK que se ejecuta cuando termina la tarea
                runOnUiThread {
                    tvCounter.text = resultado
                }
            }
        }
    }

    // Función que usa ExecutorService y un Callback (una función como parámetro)
    private fun simularDescarga(onComplete: (String) -> Unit) {
        executor.execute {
            // --- HILO SECUNDARIO ---
            try {
                Thread.sleep(3000) // Simula descarga
            } catch (e: InterruptedException) {
                e.printStackTrace()
            }
            
            val datos = "Descarga completada"
            
            // Enviamos el resultado de vuelta a través del callback
            onComplete(datos)
        }
    }
    
    override fun onDestroy() {
        super.onDestroy()
        executor.shutdown() // Importante cerrar el executor al destruir la actividad
    }
}