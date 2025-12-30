package com.example.socialease

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.socialease.databinding.ActivityGeneratePostBinding

class GeneratePost : AppCompatActivity() {

    private lateinit var binding: ActivityGeneratePostBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGeneratePostBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.backSection1.setOnClickListener {
            finish()
        }

        val type = intent.getStringExtra("POST_TYPE")

        when (type) {
            "instagram" -> setupInstagram()
            "facebook" -> setupFacebook()
            "linkedin" -> setupLinkedIn()
            "twitter" -> setupTwitter()


        }
    }


    private fun setupInstagram() {
        binding.imageLogo.setImageResource(R.drawable.imstagram_logo)
        binding.postTitle.text = "Instagram Post"
        binding.postQuestion.text = "What is your Instagram post about?"
        binding.etSection.hint = "Write your Instagram caption..."
    }

    private fun setupFacebook() {
        binding.imageLogo.setImageResource(R.drawable.facebook_logo)
        binding.postTitle.text = "Facebook Post"
        binding.postQuestion.text = "What is your Facebook post about?"
        binding.etSection.hint = "Write your Facebook caption..."
    }

    private fun setupLinkedIn() {
        binding.imageLogo.setImageResource(R.drawable.linkedin_logo)
        binding.postTitle.text = "Linkedin Post"
        binding.postQuestion.text = "What is your Linkedin post about?"
        binding.etSection.hint = "Write your Linkedin caption..."
    }

    private fun setupTwitter() {
        binding.imageLogo.setImageResource(R.drawable.twitter_logo)
        binding.postTitle.text = "Twitter Post"
        binding.postQuestion.text = "What is your Twitter post about?"
        binding.etSection.hint = "Write your Twitter caption..."
    }

}



