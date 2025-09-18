package com.claseappsmoviles.camara

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class RegistroActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.registro)

        val listaRegistros = findViewById<ListView>(R.id.listaRegistros)
        val registros = intent.getStringArrayListExtra("registros") ?: arrayListOf()

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, registros)
        listaRegistros.adapter = adapter
    }
}
