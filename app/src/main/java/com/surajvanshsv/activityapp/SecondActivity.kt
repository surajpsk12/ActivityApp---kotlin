package com.surajvanshsv.activityapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SecondActivity : AppCompatActivity() {
    lateinit var backtofirst : Button
    lateinit var texthead : TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_second)

        texthead = findViewById(R.id.textView1)
        val datafetched = intent.getStringExtra("username")
        texthead.text = "Welcome $datafetched to the second activity"

        backtofirst = findViewById<Button>(R.id.buttonbacktofirst)
        backtofirst.setOnClickListener {
            var backtof = Intent(this, MainActivity::class.java)
            startActivity(backtof)

        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}