package com.example.socialease

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.socialease.databinding.ActivityGenerateImage1Binding

class GenerateImage1 : AppCompatActivity() {
    private lateinit var binding : ActivityGenerateImage1Binding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGenerateImage1Binding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.backSection.setOnClickListener {
            finish()
        }

    }
}