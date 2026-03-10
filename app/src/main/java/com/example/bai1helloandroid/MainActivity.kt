package com.example.bai1helloandroid

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bai1)

        val btnNhanVaoDay113 = findViewById<Button>(R.id.btnNhanVaoDay113)
        btnNhanVaoDay113.setOnClickListener {
            Toast.makeText(this, "Bạn đã nhấn nút!", Toast.LENGTH_SHORT).show()
        }
    }
}