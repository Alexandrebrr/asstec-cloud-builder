package com.asstec.teste

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val texto = TextView(this)
        texto.text = "Funcionou! Compilado na nuvem pela ASSTEC"
        texto.textSize = 22f
        texto.setPadding(50, 200, 50, 50)
        setContentView(texto)
    }
}
