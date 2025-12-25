package com.dronacharya.raman.dgiadminapp.Activities

import android.app.Activity
import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.dronacharya.raman.dgiadminapp.Adapters.StudentAdapter
import com.dronacharya.raman.dgiadminapp.DataClasses.AttendanceData
import com.dronacharya.raman.dgiadminapp.DataClasses.StudentData
import com.dronacharya.raman.dgiadminapp.R
import com.dronacharya.raman.dgiadminapp.databinding.ActivityAttendenceBinding
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Objects


class AttendenceActivity : AppCompatActivity() {
    lateinit var binding: ActivityAttendenceBinding
    lateinit var database: FirebaseDatabase
    lateinit var adapter:StudentAdapter
    var sub =""
    var year = ""
    var section = ""
    val list:ArrayList<StudentData> = ArrayList()
    var newList:ArrayList<AttendanceData> = ArrayList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAttendenceBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setActionBar()
        init()

        clickListeners()
    }

    fun dialogYesOrNo(
        activity: Activity,
        title: String,
        message: String,
        listener: DialogInterface.OnClickListener
    ) {
        val builder = AlertDialog.Builder(activity)
        builder.setPositiveButton("Yes", DialogInterface.OnClickListener { dialog, id ->
            dialog.dismiss()
            listener.onClick(dialog, id)
        })
        builder.setNegativeButton("No", null)
        val alert = builder.create()
        alert.setTitle(title)
        alert.setMessage(message)
        alert.show()
    }
    private fun clickListeners() {
        binding.submit.setOnClickListener {
            newList.clear()
            newList.addAll(adapter.getData())
            Toast.makeText(this@AttendenceActivity, newList.size.toString(), Toast.LENGTH_SHORT).show()
            val d = Date()
            val sdf = SimpleDateFormat("dd-MM-YYYY")
            val date = sdf.format(d)

            dialogYesOrNo(this, "Confirmation", "Do you want to submit the attendance?", DialogInterface.OnClickListener { dialog, id ->
                for(dat in newList){
                    val map =
                    database.reference.child("Attendance").child(year).child(section).child(date).child(dat.rollNo)

                }
                Toast.makeText(this@AttendenceActivity, "Attendance Submit Successfully", Toast.LENGTH_SHORT).show()
                val intent = Intent(this@AttendenceActivity, MainActivity::class.java)
                startActivity(intent)
                this.finishAffinity()

            })


        }
    }

    private fun setActionBar(){
        setSupportActionBar(binding.toolbar2)
        Objects.requireNonNull(supportActionBar)!!.setDisplayHomeAsUpEnabled(true)
        supportActionBar!!.setDisplayShowTitleEnabled(false)
        binding.toolbar2.setNavigationIcon(R.drawable.baseline_arrow_back_24)
        binding.toolbar2.setNavigationOnClickListener {
            onBackPressed() }
    }
    private fun init() {
        database = FirebaseDatabase.getInstance()
        sub = intent.getStringExtra("Subject")!!
        year = intent.getStringExtra("Year")!!
        section = intent.getStringExtra("Section")!!
        binding.detail.text = "$year - $section \n$sub"


        try {
            binding.progressBar.visibility = View.VISIBLE
            runBlocking {
                withContext(Dispatchers.IO) {
                    getData()
                }
            }

        }catch (e:Exception){
            Toast.makeText(this, e.localizedMessage, Toast.LENGTH_SHORT).show()
            binding.progressBar.visibility = View.GONE
        }

    }
    private fun getData() {
        CoroutineScope(Dispatchers.IO).launch {
//            list = ArrayList()
            database.reference.child("Student").child(year).child(section)
                .addValueEventListener(object : ValueEventListener {
                    override fun onDataChange(snapshot: DataSnapshot) {
                        list.clear()
                        for (snap in snapshot.children) {
                            val data = snap.getValue(StudentData::class.java)!!
                            list.add(data)
                           }
                        if(list.isNotEmpty()){
                            adapter= StudentAdapter(this@AttendenceActivity, list)
                            binding.recyclerView.adapter = adapter
                            binding.recyclerView.layoutManager = LinearLayoutManager(this@AttendenceActivity)
                            runOnUiThread {
                                binding.progressBar.visibility = View.GONE
                            }
                        }
                    }

                    override fun onCancelled(error: DatabaseError) {

                    }

                })
        }

    }

}