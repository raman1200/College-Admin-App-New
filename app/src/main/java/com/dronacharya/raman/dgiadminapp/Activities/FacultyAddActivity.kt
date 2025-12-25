package com.dronacharya.raman.dgiadminapp.Activities

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.dronacharya.raman.dgiadminapp.DataClasses.FacultyData
import com.dronacharya.raman.dgiadminapp.R
import com.dronacharya.raman.dgiadminapp.databinding.ActivityFacultyAddBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import java.io.BufferedReader
import java.io.InputStreamReader
import java.util.Objects

class FacultyAddActivity : AppCompatActivity() {
    lateinit var binding:ActivityFacultyAddBinding
    lateinit var database: FirebaseDatabase
    lateinit var auth: FirebaseAuth
    val REQUEST_CODE = 1001


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFacultyAddBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setActionBar()
        init()
        clickListeners()
    }

    private fun clickListeners() {
        binding.uploadExcelSheet.setOnClickListener {
            openFile()

        }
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
        database = FirebaseDatabase.getInstance()
        auth = FirebaseAuth.getInstance()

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

                val data1 = FacultyData()
                data1.name = row[0]
                data1.post = row[1]
                data1.degree = row[2]
                data1.department = row[3]
                data1.specialization = row[4]
                data1.email = row[5]
                data1.password = row[6]

                CoroutineScope(Dispatchers.Main).launch {
                    auth.createUserWithEmailAndPassword(data1.email, data1.password)
                        .addOnCompleteListener {
                            if (it.isSuccessful) {
                                data1.uniqueId = auth.uid.toString()
                                database.reference.child("Faculty").child(data1.department)
                                    .child(data1.uniqueId).setValue(data1)

                            } else {
                                runOnUiThread {
                                    Toast.makeText(
                                        this@FacultyAddActivity,
                                        it.exception!!.localizedMessage,
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            }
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