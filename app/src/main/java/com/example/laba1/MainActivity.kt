package com.example.laba1

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val logic = VectorLogic()

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etSize = findViewById<EditText>(R.id.etSize)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val tvInputData = findViewById<TextView>(R.id.tvInputData)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnCalculate.setOnClickListener {
            val sizeStr = etSize.text.toString()
            val size = if (sizeStr.isNotEmpty()) sizeStr.toInt() else 3
            val vectorA = logic.generateVector(size)
            val vectorB = logic.generateVector(size)
            val dotProduct = logic.calculateDotProduct(vectorA, vectorB)

            tvInputData.text = "Вектор А: $vectorA\nВектор Б: $vectorB"
            tvResult.text = "Скалярное произведение: $dotProduct"
        }
    }
}