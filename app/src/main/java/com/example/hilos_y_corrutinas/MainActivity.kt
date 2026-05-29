package com.example.hilos_y_corrutinas

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvCounter = findViewById<TextView>(R.id.textViewCounter)
        val btnIncrement = findViewById<Button>(R.id.btnIncrement)
        val btnHeavyTask = findViewById<Button>(R.id.btnHeavyTask)

        // Botón 1: Contador normal
        btnIncrement.setOnClickListener {
            val currentCount = tvCounter.text.toString().toIntOrNull() ?: 0
            tvCounter.text = (currentCount + 1).toString()
        }

        // Botón 2: Tarea pesada con CORRUTINAS
        btnHeavyTask.setOnClickListener {
            // lifecycleScope.launch: Abre una puerta al mundo de las corrutinas
            lifecycleScope.launch {
                tvCounter.text = "Descargando..."
                
                // Llamamos a la función asíncrona pero se lee como síncrona
                val resultado = realizarDescarga()
                
                // Cuando termina la descarga, volvemos aquí automáticamente
                tvCounter.text = resultado
            }
        }
    }

    // 'suspend' significa que esta función puede "pausarse"
    private suspend fun realizarDescarga(): String {
        // 'withContext' cambia temporalmente a un hilo de trabajo (IO)
        return withContext(Dispatchers.IO) {
            delay(3000) // delay es la versión amable de Thread.sleep
            "¡Descarga con Corrutinas lista!"
        }
    }
}