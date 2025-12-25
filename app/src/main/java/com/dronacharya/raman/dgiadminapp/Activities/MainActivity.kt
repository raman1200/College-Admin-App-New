package com.dronacharya.raman.dgiadminapp.Activities

import android.app.Activity
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.content.SharedPreferences
import android.content.SharedPreferences.Editor
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import com.dronacharya.raman.dgiadminapp.DataClasses.FacultyData
import com.dronacharya.raman.dgiadminapp.databinding.ActivityMainBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {
    lateinit var binding:ActivityMainBinding
    lateinit var auth:FirebaseAuth
    lateinit var database: FirebaseDatabase
    lateinit var data:FacultyData
    lateinit var uid:String
    lateinit var sharedPref:SharedPreferences
    lateinit var editor: Editor

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        init()
        runBlocking {
            withContext(Dispatchers.IO) {
                getData()
            }
        }
        clickListener()

    }
    private fun init() {
        sharedPref = getSharedPreferences("MyShref", Context.MODE_PRIVATE)
        val FN = sharedPref.getString("FACULTY_NAME","Pawan Sharma")
        binding.name.text = FN
        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()
        uid = auth.currentUser!!.uid

    }

    private suspend fun getData() {
        withContext(Dispatchers.IO){
            database.reference.child("Faculty").addValueEventListener(object: ValueEventListener{
                override fun onDataChange(snapshot: DataSnapshot) {
                    for(snap in snapshot.children){
                        for(sn in snap.children){
                            val key = sn.key!!

                            if(key.equals(uid)){
                                data = sn.getValue(FacultyData::class.java)!!
                                editor = sharedPref.edit()
                                editor.putString("FACULTY_NAME", data.name)
                                editor.apply()

                                runOnUiThread {
                                    binding.name.text = data.name }
                                break
                            }
                        }
                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    TODO("Not yet implemented")
                }

            })
        }

    }


    private fun clickListener() {
        binding.addStudent.setOnClickListener {
            val intent = Intent(this, ChooseStudentActivity::class.java)
            startActivity(intent)
        }
        binding.attendenceInfo.setOnClickListener {
            startActivity(Intent(this, SelectClassActivity::class.java))
        }
        binding.noticeInfo.setOnClickListener {
            startActivity(Intent(this, NoticeActivity::class.java))
        }
        binding.upcoming.setOnClickListener {
            startActivity(Intent(this, UpcomingEventsActivity::class.java))
        }
        binding.facultyInfo.setOnClickListener {
            startActivity(Intent(this, FacultyViewActivity::class.java))
        }

        binding.image.setOnClickListener {

            dialogYesOrNo(this@MainActivity, "Confirmation", "Do you want to sign out?", DialogInterface.OnClickListener { dialog, which ->
                auth.signOut()
                startActivity(Intent(this@MainActivity, FacultyLogin::class.java))
                finishAffinity()
            })

        }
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


}