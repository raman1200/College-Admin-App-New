package com.dronacharya.raman.dgiadminapp.Adapters

import android.content.Context
import android.text.Layout
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.dronacharya.raman.dgiadminapp.Activities.AttendenceActivity
import com.dronacharya.raman.dgiadminapp.DataClasses.AttendanceData
import com.dronacharya.raman.dgiadminapp.DataClasses.StudentData
import com.dronacharya.raman.dgiadminapp.R
import com.dronacharya.raman.dgiadminapp.databinding.StudentItemViewBinding

class StudentAdapter(val context: Context, val list:ArrayList<StudentData>):Adapter<StudentAdapter.StudentViewHolder>() {

    val newList:ArrayList<AttendanceData> = ArrayList()

    fun getData():ArrayList<AttendanceData> {
        return newList
    }
    class StudentViewHolder(item: View):ViewHolder(item) {
        val binding = StudentItemViewBinding.bind(item)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.student_item_view, parent, false)
        return StudentViewHolder(view)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        val data = list[position]
        holder.binding.name.text = data.name
        holder.binding.rollNo.text = data.collegeRollNo
        holder.binding.sNo.text = (position+1).toString()
        val isPresent = holder.binding.present.isChecked.toString()
        val d = AttendanceData(name = data.name, rollNo =  data.collegeRollNo, present =  isPresent)
        newList.add(position,d)
        holder.binding.present.setOnCheckedChangeListener { buttonView, isChecked ->
            newList.removeAt(position)
            val s = AttendanceData(name = data.name, rollNo = data.collegeRollNo, present = isChecked.toString())
            newList.add(position,s)
        }
    }

}