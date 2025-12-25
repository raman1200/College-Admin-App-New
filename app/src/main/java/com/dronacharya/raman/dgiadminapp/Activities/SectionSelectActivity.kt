package com.dronacharya.raman.dgiadminapp.Activities

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.dronacharya.raman.dgiadminapp.R
import com.dronacharya.raman.dgiadminapp.databinding.ActivitySectionSelectBinding
import java.util.Objects

class SectionSelectActivity : AppCompatActivity() {
    lateinit var binding:ActivitySectionSelectBinding
    var year =0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySectionSelectBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setActionBar()
        init()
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
    private fun init() {
        year = intent.getIntExtra("Year",0)
    }
    private fun clickListeners() {
        binding.first.setOnClickListener{

            val intent = Intent(this, SubjectSelectActivity::class.java)
            intent.putExtra("Year", year)
            intent.putExtra("Section","Section A")
            startActivity(intent)

        }
        binding.second.setOnClickListener {
            val intent = Intent(this, SubjectSelectActivity::class.java)
            intent.putExtra("Year", year)
            intent.putExtra("Section","Section B")
            startActivity(intent)
        }
        binding.third.setOnClickListener {
            val intent = Intent(this, SubjectSelectActivity::class.java)
            intent.putExtra("Year", year)
            intent.putExtra("Section","Section C")
            startActivity(intent)
        }

    }


}