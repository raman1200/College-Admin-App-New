package com.dronacharya.raman.dgiadminapp.Activities

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.dronacharya.raman.dgiadminapp.R
import com.dronacharya.raman.dgiadminapp.databinding.ActivityChooseStudentBinding
import java.util.Objects

class ChooseStudentActivity : AppCompatActivity() {
    lateinit var binding:ActivityChooseStudentBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChooseStudentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setActionBar()
        clickListeners()
    }

    private fun setActionBar(){
        setSupportActionBar(binding.toolbar)
        Objects.requireNonNull(supportActionBar)!!.setDisplayHomeAsUpEnabled(true)
        supportActionBar!!.setDisplayShowTitleEnabled(false)
        binding.toolbar.setNavigationIcon(R.drawable.baseline_arrow_back_24)
        binding.toolbar.setNavigationOnClickListener {
            onBackPressed() }
    }


    private fun clickListeners() {
        binding.multiple.setOnClickListener {
            val intent = Intent(this, AddMultipleStudentActivity::class.java)
            startActivity(intent)
        }
    }


}