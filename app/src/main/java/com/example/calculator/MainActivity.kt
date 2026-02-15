package com.example.calculator

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etValue1 = findViewById<EditText>(R.id.etValue1)
        val etValue2 = findViewById<EditText>(R.id.etValue2)
        val etResult = findViewById<EditText>(R.id.etResult)

        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnSub = findViewById<Button>(R.id.btnSub)
        val btnMul = findViewById<Button>(R.id.btnMul)
        val btnDiv = findViewById<Button>(R.id.btnDiv)
        val btnMod = findViewById<Button>(R.id.btnMod)

        fun getValues(): Pair<Double, Double>? {
            val v1 = etValue1.text.toString()
            val v2 = etValue2.text.toString()
            if (v1.isEmpty() || v2.isEmpty()) return null
            return Pair(v1.toDouble(), v2.toDouble())
        }

        btnAdd.setOnClickListener {
            getValues()?.let {
                etResult.setText((it.first + it.second).toString())
            }
        }

        btnSub.setOnClickListener {
            getValues()?.let {
                etResult.setText((it.first - it.second).toString())
            }
        }

        btnMul.setOnClickListener {
            getValues()?.let {
                etResult.setText((it.first * it.second).toString())
            }
        }

        btnDiv.setOnClickListener {
            getValues()?.let {
                if (it.second != 0.0)
                    etResult.setText((it.first / it.second).toString())
                else
                    etResult.setText("Cannot divide by 0")
            }
        }

        btnMod.setOnClickListener {
            getValues()?.let {
                etResult.setText((it.first % it.second).toString())
            }
        }
    }
}