package com.example.clicker

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.clicker.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var pref: Pref

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        pref = Pref(this)
        var bool = true
        var number = pref.getPref()
        binding.tvTextView.text = number.toString()
        binding.btnButton.setOnClickListener {
            if (bool == true){
                number++
                binding.tvTextView.text = number.toString()
                pref.savePref(number)
                if (number >= 10){
                    bool = false
                }
            }
            else if (bool == false){
            number--
                binding.tvTextView.text = number.toString()
                if (number <= 0){
                    bool = true
                }
            }
        }

    }

}