package com.example.habittracker

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.CheckBox
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.habittracker.databinding.ActivityTodoBinding

class TodoActivity : AppCompatActivity() {

    private val binding by lazy { ActivityTodoBinding.inflate(layoutInflater) }

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btAdd.setOnClickListener {
            binding.etName.visibility = View.VISIBLE
            binding.btPlus.visibility = View.VISIBLE
        }

        binding.btPlus.setOnClickListener {
            val task = binding.etName.text.toString().trim()

            if (task.isNotEmpty()) {
                binding.llChecklist.addView(CheckBox(this).apply {   // in a Fragment use requireContext()
                    text = task
                    textSize = 20f
                })

            }

            binding.etName.text.clear()

            binding.etName.visibility = View.INVISIBLE
            binding.btPlus.visibility = View.INVISIBLE
        }


        binding.btBack.setOnClickListener {
            val i = Intent(this, MainActivity::class.java)
            startActivity(i)
        }

    }
}