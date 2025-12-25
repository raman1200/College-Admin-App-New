package com.dronacharya.raman.dgiadminapp.Activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.dronacharya.raman.dgiadminapp.Adapters.DepartmentAdapter
import com.dronacharya.raman.dgiadminapp.DataClasses.DepartmentData
import com.dronacharya.raman.dgiadminapp.R
import com.dronacharya.raman.dgiadminapp.databinding.ActivityFacultyViewBinding
import java.util.ArrayList

import java.util.Objects

class FacultyViewActivity : AppCompatActivity() {
    lateinit var binding: ActivityFacultyViewBinding
    lateinit var adapter:DepartmentAdapter
    lateinit var list:ArrayList<DepartmentData>


    var department = arrayOf(
        "APPLIED SCIENCE & HUMANITIES (1ST YEAR)",
        "COMPUTER SCIENCE & ENGINEERING",
        "COMPUTER SCIENCE & INFORMATION TECHNOLOGY",
        "INFORMATION TECHNOLOGY",
        "ELECTRONICS & COMMUNICATION ENGINEERING",
        "ELECTRONICS & COMPUTER ENGINEERING",
        "MECHANICAL ENGINEERING",
        "CSE (ARTIFICIAL INTELLIGENCE & MACHINE LEARNING)",
        "MASTER OF BUSINESS ADMINISTRATION (MBA)"
    )


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFacultyViewBinding.inflate(layoutInflater)
        setContentView(binding.root)


        setActionBar()
        init()
        clickListeners()
    }
    private fun init() {
        list = ArrayList()
        for (s in department) {
            list.add(DepartmentData(s))
        }
        adapter = DepartmentAdapter(this@FacultyViewActivity, list)
        binding.departmentRecyclerView.layoutManager = LinearLayoutManager(this@FacultyViewActivity)
        adapter.notifyDataSetChanged()
        binding.departmentRecyclerView.adapter = adapter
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
        binding.facultyAdd.setOnClickListener {
            startActivity(
                Intent(this@FacultyViewActivity, FacultyAddActivity::class.java))
        }
    }
}