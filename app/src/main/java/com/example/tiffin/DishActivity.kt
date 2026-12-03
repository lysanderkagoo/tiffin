package com.example.tiffin

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.slider.Slider

class DishActivity : AppCompatActivity() {
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_dish)


        val backBtn = findViewById<ImageView>(R.id.back)
        backBtn.setOnClickListener {
            finish()
        }

        val slider = findViewById<Slider>(R.id.slider)
        slider.setCustomThumbDrawable(R.drawable.thumb_icon)

        val minus = findViewById<ImageButton>(R.id.minus)
        val add = findViewById<ImageButton>(R.id.addstepper)
        val quantity = findViewById<TextView>(R.id.qtyText)

        val favoriteButton = findViewById<ImageButton>(R.id.fav)

        var isFavorite = false

        favoriteButton.setOnClickListener {

            if (isFavorite) {
                favoriteButton.setImageResource(R.drawable.filled_heart)
                isFavorite = false
            } else {
                favoriteButton.setImageResource(R.drawable.outline_favorite_24)
                isFavorite = true
            }
        }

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

        val checkOut = findViewById<MaterialButton>(R.id.itemBtn)
        checkOut.setOnClickListener {
            val intent = Intent(this, CheckoutActivity::class.java)
            startActivity(intent)
        }
   }

}
