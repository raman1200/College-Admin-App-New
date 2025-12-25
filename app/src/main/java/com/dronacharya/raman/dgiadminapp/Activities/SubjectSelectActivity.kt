package com.dronacharya.raman.dgiadminapp.Activities

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.dronacharya.raman.dgiadminapp.R
import com.dronacharya.raman.dgiadminapp.databinding.ActivitySubjectSelectBinding
import java.util.Objects

class SubjectSelectActivity : AppCompatActivity() {
    lateinit var binding:ActivitySubjectSelectBinding
    var section = ""
    var year = ""
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySubjectSelectBinding.inflate(layoutInflater)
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
        section = intent.getStringExtra("Section")!!
        year = intent.getStringExtra("Year")!!
        when(year){
            "1st Year"->setFirstSub()
            "2nd Year"->setSecondSub()
            "3rd Year"->setThirdSub()
            "4th Year"->setForthSub()
        }
    }
    private fun clickListeners() {
        binding.first.setOnClickListener {
            val intent = Intent(this, AttendenceActivity::class.java)
            intent.putExtra("Section", section)
            intent.putExtra("Year", year)
            intent.putExtra("Subject", binding.first.text.toString())
            startActivity(intent)
        }
        binding.second.setOnClickListener {
            val intent = Intent(this, AttendenceActivity::class.java)
            intent.putExtra("Subject", binding.second.text.toString())
            intent.putExtra("Section", section)
            intent.putExtra("Year", year)
            startActivity(intent)
        }
        binding.third.setOnClickListener {
            val intent = Intent(this, AttendenceActivity::class.java)
            intent.putExtra("Subject", binding.third.text.toString())
            intent.putExtra("Section", section)
            intent.putExtra("Year", year)
            startActivity(intent)
        }
        binding.forth.setOnClickListener {
            val intent = Intent(this, AttendenceActivity::class.java)
            intent.putExtra("Subject", binding.forth.text.toString())
            intent.putExtra("Section", section)
            intent.putExtra("Year", year)
            startActivity(intent)
        }
    }


    private fun setFirstSub() {
        binding.first.text = "Maths-1"
        binding.second.text = "Physics"
        binding.third.text = "Chemistry"
        binding.forth.text = "PPS"
    }
    private fun setSecondSub() {
        binding.first.text = "DE"
        binding.second.text = "TAFL"
        binding.third.text = "Maths-4"
        binding.forth.text = "DSTL"
    }
    private fun setThirdSub() {
        binding.first.text = "DBMS"
        binding.second.text = "Compiler Design"
        binding.third.text = "DAA"
        binding.forth.text = "Web Designing"
    }
    private fun setForthSub() {
        binding.first.text = "Artificial Intelligence"
        binding.second.text = "Cloud Computing"
        binding.third.text = "Quantum Computing"
        binding.forth.text = "Internet Of Things"
    }


}