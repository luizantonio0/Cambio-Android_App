package com.example.cambioapp

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.text.DecimalFormat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    val convertTable = arrayOf(5.15)

    val convertHashMap: HashMap<String, Double> = hashMapOf("USD" to 5.17, "EUR" to 6.05)


    fun converter(view: View){
        val input: Double = findViewById<TextView>(R.id.inputValue).text.toString().toDouble()
        if (input < 0){
            return;
        }

        val output = findViewById<TextView>(R.id.resultadoView)
        val result = DecimalFormat("0.00").format( convertHashMap["USD"]?.times(input))
        output.text = "Dólar: $$result"

    }
}