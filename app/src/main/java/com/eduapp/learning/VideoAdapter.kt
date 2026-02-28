package com.eduapp.learning

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class VideoAdapter(private val videos: List<Video>) : 
    RecyclerView.Adapter<VideoAdapter.VideoViewHolder>() {
    
    class VideoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTitle: TextView = view.findViewById(R.id.tvVideoTitle)
        val tvDescription: TextView = view.findViewById(R.id.tvVideoDescription)
        val tvDuration: TextView = view.findViewById(R.id.tvVideoDuration)
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VideoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_video, parent, false)
        return VideoViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: VideoViewHolder, position: Int) {
        val video = videos[position]
        holder.tvTitle.text = video.title
        holder.tvDescription.text = video.description
        holder.tvDuration.text = video.duration
        
        holder.itemView.setOnClickListener {
            Toast.makeText(
                holder.itemView.context,
                "Playing: ${video.title}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
    
    override fun getItemCount() = videos.size
}
