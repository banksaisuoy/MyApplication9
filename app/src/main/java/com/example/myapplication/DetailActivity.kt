package com.example.myapplication

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val item = intent.getSerializableExtra("ITEM_EXTRA") as? Item

        val titleView: TextView = findViewById(R.id.detail_title)
        val descriptionView: TextView = findViewById(R.id.detail_description)
        val imageView: ImageView = findViewById(R.id.detail_image)

        item?.let {
            titleView.text = it.title
            descriptionView.text = it.description

            Glide.with(this)
                .load(it.imageUrl)
                .into(imageView)
        }
    }
}