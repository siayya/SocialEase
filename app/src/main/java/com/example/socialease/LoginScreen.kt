package com.example.socialease


import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.socialease.databinding.ActivityLoginScreenBinding

class LoginScreen : AppCompatActivity() {

    private lateinit var binding: ActivityLoginScreenBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.googleButton.setOnClickListener{
            val int= Intent(this,HomeScreen::class.java)
            startActivity(int)
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
        }
    }
    }

