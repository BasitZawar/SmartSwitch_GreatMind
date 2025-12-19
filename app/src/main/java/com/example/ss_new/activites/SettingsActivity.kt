package com.example.ss_new.activites

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import com.example.ss_new.databinding.ActivitySettingsBinding
import com.example.ss_new.utility.AppInfoUtil

class SettingsActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySettingsBinding

    lateinit var share: ConstraintLayout
    lateinit var rate: ConstraintLayout
    lateinit var privacy: ConstraintLayout
    lateinit var update: ConstraintLayout


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        rate = binding.rateCons
        share = binding.shareCons
        privacy = binding.privacyCons

        rate.setOnClickListener { AppInfoUtil(this).rateUs() }
        share.setOnClickListener { AppInfoUtil(this).inviteFriends() }
        privacy.setOnClickListener { AppInfoUtil(this).privacy() }


        binding.backImg.setOnClickListener {
            onBackPressed()
        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
    }


}