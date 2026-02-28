package com.eduapp.learning

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class VideoLibraryActivity : AppCompatActivity() {
    
    private val videos = listOf(
        Video("Introduction to Mathematics", "Learn basic math concepts", "10:30"),
        Video("Science Experiments", "Fun science activities", "15:45"),
        Video("English Grammar Basics", "Understanding grammar rules", "12:20"),
        Video("History of India", "Ancient Indian civilization", "20:15")
    )
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_video_library)
        
        supportActionBar?.title = "Video Library"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewVideos)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = VideoAdapter(videos)
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}

data class Video(
    val title: String,
    val description: String,
    val duration: String
)
