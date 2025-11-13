package com.example.mynote

import android.os.Bundle
import android.os.PersistableBundle
import androidx.appcompat.app.AppCompatActivity
import com.example.mynote.databinding.ActivityDetailNoteBinding

class DetailNoteActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailNoteBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailNoteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvDetailTitle.text = intent.getStringExtra("title")
        binding.tvDetailContent.text = intent.getStringExtra("content")
        binding.tvDetailPriority.text = intent.getStringExtra("priority")
    }
}