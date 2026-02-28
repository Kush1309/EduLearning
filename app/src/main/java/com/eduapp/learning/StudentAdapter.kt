package com.eduapp.learning

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class StudentAdapter(private val students: List<Student>) : 
    RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {
    
    class StudentViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTitle: TextView = view.findViewById(R.id.tvEntryTitle)
        val tvSubtitle: TextView = view.findViewById(R.id.tvEntrySubtitle)
        val tvStatus: TextView = view.findViewById(R.id.tvEntryStatus)
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_admin_entry, parent, false)
        return StudentViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        val student = students[position]
        holder.tvTitle.text = student.name
        holder.tvSubtitle.text = student.className
        holder.tvStatus.text = student.status
    }
    
    override fun getItemCount() = students.size
}
