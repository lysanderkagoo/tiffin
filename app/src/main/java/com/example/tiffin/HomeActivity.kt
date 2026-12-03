package com.example.tiffin

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.card.MaterialCardView
import com.google.android.material.imageview.ShapeableImageView

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val menuBtn = findViewById<ShapeableImageView>(R.id.image)
        menuBtn.setOnClickListener {
            val intent = Intent(this, DishActivity::class.java)
            startActivity(intent)
        }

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
    }
}

