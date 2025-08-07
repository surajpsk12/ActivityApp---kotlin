package com.surajvanshsv.activityapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.net.URI

class MainActivity : AppCompatActivity() {

    lateinit var gotoscndactbtn : Button
    lateinit var btntogoogle : Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        gotoscndactbtn = findViewById(R.id.buttontoscndact)
        gotoscndactbtn.setOnClickListener {
          // explicit intent
           val  intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("username","Vansh")
            startActivity(intent)
        }

        btntogoogle = findViewById(R.id.button2google)
        btntogoogle.setOnClickListener {
            // implicit intent
            val i = Intent(Intent.ACTION_VIEW,
                Uri.parse("https://www.google.com"))
            startActivity(i)

        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}