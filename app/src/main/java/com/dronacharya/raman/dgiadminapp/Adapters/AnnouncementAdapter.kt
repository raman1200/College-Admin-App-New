package com.dronacharya.raman.dgiadminapp.Adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.dronacharya.raman.dgiadminapp.DataClasses.AnnouncementData
import com.dronacharya.raman.dgiadminapp.R
import com.dronacharya.raman.dgiadminapp.databinding.AnnouncementRecyclerViewBinding
import com.google.firebase.database.FirebaseDatabase

class AnnouncementAdapter(var context: Context, list: ArrayList<AnnouncementData>) :
    RecyclerView.Adapter<AnnouncementAdapter.AnnouncementViewHolder>() {
    var list: ArrayList<AnnouncementData>

    init {
        this.list = list
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AnnouncementViewHolder {
        val view: View =
            LayoutInflater.from(context).inflate(R.layout.announcement_recycler_view, parent, false)
        return AnnouncementViewHolder(view)
    }

    override fun onBindViewHolder(holder: AnnouncementViewHolder, position: Int) {
        val data: AnnouncementData = list[position]

        holder.binding.title.text = data.title
        holder.binding.description.text = data.description
        holder.binding.uploadedBy.text = data.uploadedBy
        holder.binding.time.text = data.time
        holder.binding.date.text = data.date
        holder.binding.image.visibility = View.GONE
        if(data.imageUrl.isNotEmpty()){
            holder.binding.image.visibility = View.VISIBLE
            Glide.with(context).load(data.imageUrl).into(holder.binding.image)
        }
        holder.binding.delete.setOnClickListener(View.OnClickListener {
            val reference = FirebaseDatabase.getInstance().reference.child("Notice")
            reference.child(data.uniqueId).removeValue().addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Toast.makeText(context, "Successfully Deleted", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, "Something went wrong", Toast.LENGTH_SHORT).show()
                }
            }
        })
    }

    override fun getItemCount(): Int {
        return list.size
    }

    class AnnouncementViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var binding: AnnouncementRecyclerViewBinding

        init {
            binding = AnnouncementRecyclerViewBinding.bind(itemView)
        }
    }
}
