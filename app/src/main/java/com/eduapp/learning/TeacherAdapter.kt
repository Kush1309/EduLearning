package com.eduapp.learning

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TeacherAdapter(private val teachers: List<Teacher>) : 
    RecyclerView.Adapter<TeacherAdapter.TeacherViewHolder>() {
    
    class TeacherViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTitle: TextView = view.findViewById(R.id.tvEntryTitle)
        val tvSubtitle: TextView = view.findViewById(R.id.tvEntrySubtitle)
        val tvStatus: TextView = view.findViewById(R.id.tvEntryStatus)
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TeacherViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_admin_entry, parent, false)
        return TeacherViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: TeacherViewHolder, position: Int) {
        val teacher = teachers[position]
        holder.tvTitle.text = teacher.name
        holder.tvSubtitle.text = teacher.subject
        holder.tvStatus.text = teacher.status
    }
    
    override fun getItemCount() = teachers.size
}
