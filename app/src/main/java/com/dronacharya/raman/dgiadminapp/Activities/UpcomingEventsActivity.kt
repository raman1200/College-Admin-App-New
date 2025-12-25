package com.dronacharya.raman.dgiadminapp.Activities

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.dronacharya.raman.dgiadminapp.Adapters.AnnouncementAdapter
import com.dronacharya.raman.dgiadminapp.Adapters.UpcomingEventAdapter
import com.dronacharya.raman.dgiadminapp.DataClasses.AnnouncementData
import com.dronacharya.raman.dgiadminapp.R
import com.dronacharya.raman.dgiadminapp.databinding.ActivityUpcomingEventsBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Objects

class UpcomingEventsActivity : AppCompatActivity() {
    lateinit var binding:ActivityUpcomingEventsBinding
    lateinit var database:FirebaseDatabase
    lateinit var auth:FirebaseAuth
    lateinit var list:ArrayList<AnnouncementData>
    lateinit var adapter: UpcomingEventAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUpcomingEventsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setActionBar()
        init()
        clickListeners()
        getEvents()


    }

    private fun clickListeners() {
        binding.facultyAdd.setOnClickListener {
            startActivity(Intent(this@UpcomingEventsActivity, UpcomingEventsAddActivity::class.java))
        }
    }

    private fun init(){
        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()
    }
    private fun setActionBar(){
        setSupportActionBar(binding.toolbar)
        Objects.requireNonNull(supportActionBar)?.setDisplayHomeAsUpEnabled(true)
        supportActionBar!!.setDisplayShowTitleEnabled(false)
        binding.toolbar.setNavigationIcon(R.drawable.baseline_arrow_back_24)
        binding.toolbar.setNavigationOnClickListener {
            onBackPressed() }
    }
    private fun getEvents() {
        binding.progressBar.visibility = View.VISIBLE

        CoroutineScope(Dispatchers.IO).launch {
            database.getReference().child("Upcoming Events").addValueEventListener(object :
                ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    list = ArrayList<AnnouncementData>()
                    for (snapshot1 in snapshot.children) {
                        val data = snapshot1.getValue(AnnouncementData::class.java)!!
                        list.add(data)
                    }
                    if (list.isEmpty()) {
                        binding.progressBar.setVisibility(View.GONE)
                        binding.noticeRecyclerView.setVisibility(View.GONE)
                        binding.noDataFound.setVisibility(View.VISIBLE)
                    } else {
                        adapter = UpcomingEventAdapter(this@UpcomingEventsActivity, list)
                        adapter.notifyDataSetChanged()
                        binding.noDataFound.visibility = View.GONE
                        binding.progressBar.visibility = View.GONE
                        binding.noticeRecyclerView.visibility = View.VISIBLE
                        val llm = LinearLayoutManager(this@UpcomingEventsActivity)
                        llm.reverseLayout = true
                        llm.stackFromEnd = true
                        binding.noticeRecyclerView.layoutManager = llm
                        binding.noticeRecyclerView.adapter = adapter
                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    Toast.makeText(this@UpcomingEventsActivity, error.message, Toast.LENGTH_SHORT).show()

                }
            })
        }
    }
}