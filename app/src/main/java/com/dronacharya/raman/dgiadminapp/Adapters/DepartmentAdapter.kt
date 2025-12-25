package com.dronacharya.raman.dgiadminapp.Adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.dronacharya.raman.dgiadminapp.DataClasses.DepartmentData
import com.dronacharya.raman.dgiadminapp.DataClasses.FacultyData
import com.dronacharya.raman.dgiadminapp.R
import com.dronacharya.raman.dgiadminapp.databinding.DepartmentBinding
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class DepartmentAdapter(val context:Context, val list:ArrayList<DepartmentData>): Adapter<DepartmentAdapter.DepartmentViewHolder>() {

    lateinit var adapter: FacultyAdapter
    lateinit var department: String
    lateinit var facultyData: ArrayList<FacultyData>
    lateinit var linearLayoutManager:LinearLayoutManager



    class DepartmentViewHolder(itemView: View): ViewHolder(itemView) {
        val binding:DepartmentBinding = DepartmentBinding.bind(itemView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DepartmentViewHolder {
        val view: View = LayoutInflater.from(context).inflate(R.layout.department, parent, false)
        return DepartmentViewHolder(view)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: DepartmentViewHolder, position: Int) {
        val data: DepartmentData = list[position]
        department = data.getItemText()
        holder.binding.branchTv.setText(department)
        val isExpandable: Boolean = data.isExpandable()
        holder.binding.progressBar.visibility = View.VISIBLE
        getFacultyData(holder)
        holder.binding.expandableLayout.visibility = if (isExpandable) View.VISIBLE else View.GONE
        if (isExpandable) {
            holder.binding.arrow.setImageResource(R.drawable.arrow_up)
        } else {
            holder.binding.arrow.setImageResource(R.drawable.arrow_down)
        }
        holder.binding.branchLl.setOnClickListener {
            data.setExpandable(!data.isExpandable())
            notifyItemChanged(holder.adapterPosition)
        }
    }
    private fun getFacultyData(holder: DepartmentViewHolder) {
        val database = FirebaseDatabase.getInstance()
        linearLayoutManager = LinearLayoutManager(context)
        holder.binding.facultyRecyclerView.setLayoutManager(linearLayoutManager)
        database.reference.child("Faculty").child(department)
            .addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    facultyData = ArrayList()
                    for (snapshot1 in snapshot.children) {
                        val data = snapshot1.getValue(FacultyData::class.java)
                        facultyData.add(data!!)
                    }
                    adapter = FacultyAdapter(context, facultyData)
                    adapter.notifyDataSetChanged()
                    holder.binding.facultyRecyclerView.setAdapter(adapter)
                    if (facultyData.isEmpty()) {
                        holder.binding.noDataFound.setVisibility(View.VISIBLE)
                        holder.binding.progressBar.setVisibility(View.GONE)
                    } else {
                        holder.binding.progressBar.setVisibility(View.GONE)
                        holder.binding.noDataFound.setVisibility(View.GONE)
                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    holder.binding.progressBar.setVisibility(View.GONE)
                    Toast.makeText(context, error.message, Toast.LENGTH_SHORT).show()
                }
            })
    }
}