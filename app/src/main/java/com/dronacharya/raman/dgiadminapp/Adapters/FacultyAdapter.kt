package com.dronacharya.raman.dgiadminapp.Adapters

import android.content.Context
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.bumptech.glide.Glide
import com.bumptech.glide.request.target.Target
import com.dronacharya.raman.dgiadminapp.DataClasses.FacultyData
import com.dronacharya.raman.dgiadminapp.R
import com.dronacharya.raman.dgiadminapp.databinding.FacultyRecyclerViewBinding
import com.google.firebase.database.FirebaseDatabase

class FacultyAdapter(val context: Context, val list:ArrayList<FacultyData>) :
    Adapter<FacultyAdapter.FacultyViewHolder>() {
    class FacultyViewHolder(itemView: View):ViewHolder(itemView) {
        val binding = FacultyRecyclerViewBinding.bind(itemView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FacultyViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.faculty_recycler_view, parent, false)
        return FacultyViewHolder(view)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: FacultyViewHolder, position: Int) {
        val data = list[position]
        if(data.image.isNotEmpty()){
            Glide.with(context).load(data.image).placeholder(R.drawable.user)
                .into(holder.binding.facultyImage)
        }
        holder.binding.facultyName.setText(data.name)
        holder.binding.post.setText(data.post)
        holder.binding.emailId.setText(data.email)
        holder.binding.degree.setText(data.degree)
        holder.binding.specialization.setText(data.specialization)
        holder.binding.delete.setOnClickListener {
            FirebaseDatabase.getInstance().reference.child("Faculty")
                .child(data.department).child(data.uniqueId).removeValue().addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Toast.makeText(context, "Successfully Deleted", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, "Something went wrong", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}