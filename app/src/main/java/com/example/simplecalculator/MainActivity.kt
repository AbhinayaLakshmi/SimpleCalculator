package com.example.simplecalculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var num1: EditText
    private lateinit var num2: EditText
    private lateinit var result: TextView

    private lateinit var add: Button
    private lateinit var sub: Button
    private lateinit var mul: Button
    private lateinit var div: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        num1 = findViewById(R.id.num1)
        num2 = findViewById(R.id.num2)
        result = findViewById(R.id.result)

        add = findViewById(R.id.add)
        sub = findViewById(R.id.sub)
        mul = findViewById(R.id.mul)
        div = findViewById(R.id.div)

        add.setOnClickListener { calculate('+') }
        sub.setOnClickListener { calculate('-') }
        mul.setOnClickListener { calculate('*') }
        div.setOnClickListener { calculate('/') }
    }

    private fun calculate(operator: Char) {

        val n1Text = num1.text.toString()
        val n2Text = num2.text.toString()

        if (n1Text.isEmpty() || n2Text.isEmpty()) {
            result.text = "Please enter both numbers"
            return
        }

        val n1 = n1Text.toDouble()
        val n2 = n2Text.toDouble()

        val res = when (operator) {

            '+' -> n1 + n2
            '-' -> n1 - n2
            '*' -> n1 * n2
            '/' -> n1 / n2

            else -> 0.0
        }

        result.text = "Result: $n1 $operator $n2 = $res"
    }
}