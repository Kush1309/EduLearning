package com.eduapp.learning

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class MainActivity : AppCompatActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        findViewById<CardView>(R.id.cardHomework).setOnClickListener {
            startActivity(Intent(this, HomeworkActivity::class.java))
        }
        
        findViewById<CardView>(R.id.cardMessages).setOnClickListener {
            startActivity(Intent(this, MessagingActivity::class.java))
        }
        
        findViewById<CardView>(R.id.cardVideos).setOnClickListener {
            startActivity(Intent(this, VideoLibraryActivity::class.java))
        }
        
        findViewById<CardView>(R.id.cardReports).setOnClickListener {
            startActivity(Intent(this, ReportsActivity::class.java))
        }
        
        findViewById<CardView>(R.id.cardAdmin).setOnClickListener {
            startActivity(Intent(this, AdminDashboardActivity::class.java))
        }
    }
}
