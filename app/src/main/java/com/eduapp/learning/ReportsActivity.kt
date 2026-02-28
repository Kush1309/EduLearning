package com.eduapp.learning

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ReportsActivity : AppCompatActivity() {
    
    private val students = listOf(
        StudentReport("Rahul Kumar", 85, 90, 78, 88),
        StudentReport("Priya Sharma", 92, 88, 95, 91),
        StudentReport("Amit Patel", 78, 82, 80, 79)
    )
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reports)
        
        supportActionBar?.title = "Student Reports"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewReports)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = ReportAdapter(students)
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}

data class StudentReport(
    val name: String,
    val mathScore: Int,
    val scienceScore: Int,
    val englishScore: Int,
    val overallScore: Int
)
