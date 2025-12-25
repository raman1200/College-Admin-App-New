package com.dronacharya.raman.dgiadminapp.Activities

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import com.dronacharya.raman.dgiadminapp.R
import com.dronacharya.raman.dgiadminapp.databinding.ActivitySelectClassBinding
import java.util.Objects

class SelectClassActivity : AppCompatActivity() {
    lateinit var binding:ActivitySelectClassBinding
    var year = "Select Year"
    var section =  "Select Section"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySelectClassBinding.inflate(layoutInflater)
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
        setDropDownList()
    }
    private fun setDropDownList() {
        val yearList = arrayOf(
            "Select Year",
            "1st Year",
            "2nd Year",
            "3rd Year",
            "4th Year"
        )
        val sectionList = arrayOf(
            "Select Section",
            "Section A",
            "Section B",
            "Section C"
        )
        binding.year.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, yearList)
        binding.section.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, sectionList)

    }

    private fun clickListeners() {
        binding.year.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(adapterView: AdapterView<*>?, view: View, i: Int, l: Long) {
                year = binding.year.getSelectedItem().toString()
            }

            override fun onNothingSelected(adapterView: AdapterView<*>?) {}
        }
        binding.section.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(adapterView: AdapterView<*>?, view: View, i: Int, l: Long) {
                section = binding.section.getSelectedItem().toString()
            }

            override fun onNothingSelected(adapterView: AdapterView<*>?) {}
        }

        binding.Continue.setOnClickListener {
            if(year.equals("Select Year")){
                Toast.makeText(this, "Select the Year", Toast.LENGTH_SHORT).show()
            }
            else if(section.equals("Select Section")){
                Toast.makeText(this, "Select the Section", Toast.LENGTH_SHORT).show()
            }
            else{
                val intent = Intent(this@SelectClassActivity, SubjectSelectActivity::class.java)
                intent.putExtra("Year", year)
                intent.putExtra("Section", section)
                startActivity(intent)
            }

        }

    }

}