package com.example.appmovilprueba

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) { //se ejecuta cuando la actividad se crea por primera vez.
        super.onCreate(savedInstanceState) //llama al método de la clase padre para inicializar cosas básicas
        enableEdgeToEdge() //la app usará toda la pantalla
        setContentView(R.layout.activity_main) //carga el layout que se vera en pantalla
        /*
        ajusta automáticamente los márgenes para que el contenido no se esconda debajo de las barras del sistema
        */
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //AQUI EMPIEZA MI CODIGO

        configurarBotonBienvenida()
    }
    private fun configurarBotonBienvenida() {
        val boton = findViewById<Button>(R.id.botonBienvenida)
        boton.setOnClickListener {
            Toast.makeText(this, "Bienvenido 👋", Toast.LENGTH_SHORT).show()
        }
    }
    //SE PUEDEN HACER FUNCIONES AQUI Y LLAMARLAS EN ONCREATE (organizado)
}