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
import com.dronacharya.raman.dgiadminapp.DataClasses.AnnouncementData
import com.dronacharya.raman.dgiadminapp.R
import com.dronacharya.raman.dgiadminapp.databinding.UpcomingEventsRvBinding
import com.google.firebase.database.FirebaseDatabase

class UpcomingEventAdapter(val context: Context, val list:ArrayList<AnnouncementData>): Adapter<UpcomingEventAdapter.EventViewHolder>(){
    class EventViewHolder(itemView: View):ViewHolder(itemView){
        val binding:UpcomingEventsRvBinding = UpcomingEventsRvBinding.bind(itemView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EventViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.upcoming_events_rv, parent, false)
        return EventViewHolder(view)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: EventViewHolder, position: Int) {
        val data = list[position]
        holder.binding.title.setText(data.title)
        holder.binding.description.setText(data.description)
        holder.binding.uploadedBy.setText(data.uploadedBy)
        holder.binding.time.setText(data.time)
        holder.binding.date.setText(data.date)
        holder.binding.lastDate.setText(data.lastDate)

        holder.binding.delete.setOnClickListener {
            val reference = FirebaseDatabase.getInstance().reference.child("Upcoming Events")
            reference.child(data.uniqueId).removeValue().addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Toast.makeText(context, "Successfully Deleted", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, "Something went wrong", Toast.LENGTH_SHORT).show()
                }
            }
        }

        if (data.imageUrl.isNotEmpty()) {
            holder.binding.image.visibility = View.VISIBLE
            Glide.with(context).load(data.imageUrl)
                .into(holder.binding.image)
//            holder.binding.image.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View view) {
//                    Intent intent = new Intent(context, ZoomImageActivity.class);
//                    intent.putExtra("image", data.getImageUrl());
//                    context.startActivity(intent);
//                }
//            });
        } else {
            holder.binding.image.visibility = View.GONE
        }
    }
}