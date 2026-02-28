package com.eduapp.learning

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ReportAdapter(private val reports: List<StudentReport>) : 
    RecyclerView.Adapter<ReportAdapter.ReportViewHolder>() {
    
    class ReportViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvStudentName)
        val tvMath: TextView = view.findViewById(R.id.tvMathScore)
        val tvScience: TextView = view.findViewById(R.id.tvScienceScore)
        val tvEnglish: TextView = view.findViewById(R.id.tvEnglishScore)
        val tvOverall: TextView = view.findViewById(R.id.tvOverallScore)
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReportViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_report, parent, false)
        return ReportViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: ReportViewHolder, position: Int) {
        val report = reports[position]
        holder.tvName.text = report.name
        holder.tvMath.text = "${report.mathScore}%"
        holder.tvScience.text = "${report.scienceScore}%"
        holder.tvEnglish.text = "${report.englishScore}%"
        holder.tvOverall.text = "${report.overallScore}%"
    }
    
    override fun getItemCount() = reports.size
}
