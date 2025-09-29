package com.geeks.testexercise

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.geeks.testexercise.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var i = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val pref = SharedPreferences(this)
        binding.tvResult.text = pref.saveCounter().toString()
        binding.btn.setOnClickListener {
            i++
            pref.editCounter(i)
            binding.tvResult.text = pref.saveCounter().toString()
        }

        binding.btnResult.setOnClickListener {
            val intent = Intent(this, ResultScreen::class.java)
            intent.putExtra(Keys.MOVE, binding.tvResult.text)
            startActivity(intent)
        }
    }
}