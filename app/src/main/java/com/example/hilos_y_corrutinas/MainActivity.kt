package com.example.hilos_y_corrutinas

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    private var count = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Establecemos el diseño desde el archivo XML que creamos
        setContentView(R.layout.activity_main)

        val tvCounter = findViewById<TextView>(R.id.textViewCounter)
        val btnIncrement = findViewById<Button>(R.id.btnIncrement)
        val btnHeavyTask = findViewById<Button>(R.id.btnHeavyTask)

        // Botón 1: Suma 1 al contador
        btnIncrement.setOnClickListener {
            count++
            tvCounter.text = count.toString()
        }

        // Botón 2: Simula una tarea pesada que bloquea todo
        btnHeavyTask.setOnClickListener {
            // Simulamos un proceso que tarda 5 segundos
            // Esto detendrá al "Camarero" (Main Thread) y la app se congelará
            Thread.sleep(5000)
        }
    }
}