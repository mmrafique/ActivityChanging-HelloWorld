package com.example.activitychanginghelloworld

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ThirdActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_third)

        val logcatButton = findViewById<Button>(R.id.buttonLogcat)
        val toastButton = findViewById<Button>(R.id.buttonToast)

        logcatButton.setOnClickListener {
            Log.d("ThirdActivity", getString(R.string.logcat_message))
        }

        toastButton.setOnClickListener {
            Toast.makeText(this, getString(R.string.toast_message), Toast.LENGTH_SHORT).show()
        }
    }
}
