package com.example.tiffin

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CheckoutActivity : AppCompatActivity() {
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_checkout)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }

        val backBtn = findViewById<ImageView>(R.id.back)
        backBtn.setOnClickListener {
            finish()
        }

        val minus = findViewById<ImageButton>(R.id.minus)
        val add = findViewById<ImageButton>(R.id.addstepper)
        val quantity = findViewById<TextView>(R.id.qtyText)

        minus.setOnClickListener {
            val currentQuantity = quantity.text.toString().toInt()

            if (currentQuantity > 1) {
                quantity.text = (currentQuantity - 1).toString()
            }
        }
        add.setOnClickListener {
            val currentQuantity = quantity.text.toString().toInt()
            quantity.text = (currentQuantity + 1).toString()
        }

    }
}