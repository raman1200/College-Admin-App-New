package com.dronacharya.raman.dgiadminapp.Activities

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.dronacharya.raman.dgiadminapp.DataClasses.StudentData
import com.dronacharya.raman.dgiadminapp.R
import com.dronacharya.raman.dgiadminapp.databinding.ActivityAddMultipleStudentBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import java.io.BufferedReader
import java.io.InputStreamReader
import java.util.Objects

class AddMultipleStudentActivity : AppCompatActivity() {
    lateinit var binding:ActivityAddMultipleStudentBinding
    lateinit var database:FirebaseDatabase
    lateinit var auth:FirebaseAuth
    var year = "Select Year"
    var section =  "Select Section"
    val REQUEST_CODE = 1001

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddMultipleStudentBinding.inflate(layoutInflater)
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
        database = FirebaseDatabase.getInstance()
        auth = FirebaseAuth.getInstance()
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

        binding.uploadExcelSheet.setOnClickListener {
            if(year.equals("Select Year")){
                Toast.makeText(this, "Select the Year", Toast.LENGTH_SHORT).show()
            }
            else if(section.equals("Select Section")){
                Toast.makeText(this, "Select the Section", Toast.LENGTH_SHORT).show()
            }
            else{
                openFile()
            }

        }

    }
    private fun openFile() {
        val intent = Intent(Intent.ACTION_GET_CONTENT)
        intent.type = "*/*"
        startActivityForResult(intent, REQUEST_CODE)
    }
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQUEST_CODE && resultCode == Activity.RESULT_OK) {
            binding.progressBar.visibility = View.VISIBLE
            data?.data?.also {uri ->
                try {
                    runBlocking {
                        withContext(Dispatchers.IO) {
                            readCsvFile(uri)
                        }
                    }

                }catch (e:Exception){
                    Toast.makeText(this, e.localizedMessage, Toast.LENGTH_SHORT).show()
                    binding.progressBar.visibility = View.GONE
                }
            }

        }
    }

    private suspend fun readCsvFile(uri: Uri?){
        try {
            val inputStream = contentResolver.openInputStream(uri!!)
            // Use the inputStream to read the file
            val reader = BufferedReader(InputStreamReader(inputStream))

            var line: String?
            while (withContext(Dispatchers.IO) {
                    reader.readLine()
                }.also { line = it } != null) {
                val row = line!!.split(",")

                val data1 = StudentData()
                data1.collegeRollNo = row[0]
                data1.universityRollNo = row[1]
                data1.name = row[2]
                data1.fatherName = row[3]
                data1.email = row[4]
                data1.password = row[5]

                auth.createUserWithEmailAndPassword(data1.email, data1.password)
                    .addOnCompleteListener {
                        if (it.isSuccessful) {
                            data1.uid = auth.uid.toString()
                            database.reference.child("Student").child(year).child(section).child(data1.collegeRollNo)
                                .setValue(data1)
                        }
                        else{
                            runOnUiThread { Toast.makeText(this@AddMultipleStudentActivity, it.exception!!.localizedMessage, Toast.LENGTH_SHORT).show() }
                        }
                    }

            }

            withContext(Dispatchers.IO) {
                reader.close()
            }
        }catch (e:Exception){

        }
        finally {
            runOnUiThread {
                Toast.makeText(this, "Data Uploading..", Toast.LENGTH_SHORT).show()
                binding.progressBar.visibility = View.GONE
            }
        }
    }
}