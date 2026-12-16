
package com.axiom.live

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private val blue = Color.rgb(8, 123, 255)
    private val red = Color.rgb(255, 38, 56)
    private val dark = Color.rgb(5, 8, 16)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(30, 50, 30, 30)
            setBackgroundColor(dark)
        }

        fun addText(text: String, size: Float, color: Int) {
            val view = TextView(this).apply {
                this.text = text
                textSize = size
                setTextColor(color)
                gravity = Gravity.CENTER
                setPadding(10, 20, 10, 20)
            }
            root.addView(view)
        }

        addText("AXIOM LIVE", 32f, blue)
        addText("LIVE CHEST FINDER", 14f, red)
        addText("BUSCADOR DE TRANSMISIONES", 18f, Color.WHITE)
        addText("Cofres encontrados: 0", 17f, blue)
        addText("Transmisiones activas: 0", 17f, Color.WHITE)
        addText("Esperando conexión...", 15f, red)

        setContentView(root)
    }
}
