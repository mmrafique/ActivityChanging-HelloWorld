package com.example.activitychanginghelloworld

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val goThirdButton = findViewById<Button>(R.id.buttonGoThird)
        goThirdButton.setOnClickListener {
            startActivity(Intent(this, ThirdActivity::class.java))
        }
    }
}
