package com.example.mad

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Profile : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_profile)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val button = findViewById<ImageView>(R.id.book)
        button.setOnClickListener {
            val intent = Intent(this, Book::class.java)
            startActivity(intent)
        }

        val button1 = findViewById<ImageView>(R.id.author)
        button1.setOnClickListener {
            val intent = Intent(this, Author::class.java)
            startActivity(intent)
        }

        val button2 = findViewById<ImageView>(R.id.home)
        button2.setOnClickListener {
            val intent = Intent(this, Home::class.java)
            startActivity(intent)
        }

        val button3 = findViewById<TextView>(R.id.textView41)
        button3.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
}