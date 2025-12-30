package com.example.socialease

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.socialease.databinding.ActivityHomeScreenBinding

class HomeScreen : AppCompatActivity() {
    private lateinit var binding: ActivityHomeScreenBinding
    private fun openGenerateScreen(type: String) {
        val intent = Intent(this, GeneratePost::class.java)
        intent.putExtra("POST_TYPE", type)
        startActivity(intent)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeScreenBinding.inflate(layoutInflater)
       setContentView(binding.root)

        binding.generateImageSection.setOnClickListener{
            val int= Intent(this,GenerateImage1:: class.java)
            startActivity(int)
            overridePendingTransition(R.anim.fade_in,R.anim.fade_out)
        }

        binding.instaSection.setOnClickListener {
            openGenerateScreen("instagram")
        }

        binding.facebookSection.setOnClickListener{
            openGenerateScreen("facebook")
        }

        binding.linkedinSection.setOnClickListener{
            openGenerateScreen("linkedin")
        }

        binding.twitterSection.setOnClickListener{
            openGenerateScreen("twitter")
        }



    }
}



