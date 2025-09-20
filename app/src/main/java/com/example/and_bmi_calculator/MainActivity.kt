package com.example.and_bmi_calculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.math.pow

class MainActivity : AppCompatActivity() {

    lateinit var etWeight: EditText
    lateinit var etHeight: EditText
    lateinit var btnCalc: Button
    lateinit var tvResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        etWeight = findViewById(R.id.etWeight)
        etHeight = findViewById(R.id.etHeight)
        btnCalc = findViewById(R.id.btnCalc)
        tvResult = findViewById(R.id.tvResult)
        tvResult.text = ""

        btnCalc.setOnClickListener {
            calcBMI()
        }
    }

    fun calcBMI() {
        val weight = etWeight.text.toString().toFloat()
        val heightInMeters = etHeight.text.toString().toFloat() / 100f
        val result = weight / heightInMeters.pow(2)
        tvResult.text = "$result"
    }

}