package com.eduapp.learning

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AssignmentAdapter(private val assignments: List<Assignment>) : 
    RecyclerView.Adapter<AssignmentAdapter.AssignmentViewHolder>() {
    
    class AssignmentViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTitle: TextView = view.findViewById(R.id.tvEntryTitle)
        val tvSubtitle: TextView = view.findViewById(R.id.tvEntrySubtitle)
        val tvStatus: TextView = view.findViewById(R.id.tvEntryStatus)
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AssignmentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_admin_entry, parent, false)
        return AssignmentViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: AssignmentViewHolder, position: Int) {
        val assignment = assignments[position]
        holder.tvTitle.text = assignment.title
        holder.tvSubtitle.text = assignment.className
        holder.tvStatus.text = assignment.status
    }
    
    override fun getItemCount() = assignments.size
}
