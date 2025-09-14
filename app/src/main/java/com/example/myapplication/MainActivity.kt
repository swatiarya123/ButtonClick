package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val buuttonClick = findViewById<Button>(R.id.button)
        buuttonClick.setOnClickListener {
            val intent = Intent(this,MainactivityClassmodified::class.java)
            startActivity(intent)
        }

    }
}


