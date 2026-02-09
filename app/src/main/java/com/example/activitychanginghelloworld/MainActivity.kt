package com.example.activitychanginghelloworld

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val goSecondButton = findViewById<Button>(R.id.buttonGoSecond)
        goSecondButton.setOnClickListener {
            startActivity(Intent(this, SecondActivity::class.java))
        }
    }
}