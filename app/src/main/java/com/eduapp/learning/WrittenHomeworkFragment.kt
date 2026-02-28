package com.eduapp.learning

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment

class WrittenHomeworkFragment : Fragment() {
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_written_homework, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val etHomework = view.findViewById<EditText>(R.id.etHomeworkText)
        val btnTakePhoto = view.findViewById<Button>(R.id.btnTakePhoto)
        val ivPhoto = view.findViewById<ImageView>(R.id.ivHomeworkPhoto)
        val btnSubmit = view.findViewById<Button>(R.id.btnSubmitWritten)
        val tvStatus = view.findViewById<TextView>(R.id.tvSubmissionStatus)
        
        btnTakePhoto.setOnClickListener {
            // Camera functionality would go here
            ivPhoto.visibility = View.VISIBLE
            Toast.makeText(context, "Camera feature - Add camera intent", Toast.LENGTH_SHORT).show()
        }
        
        btnSubmit.setOnClickListener {
            val text = etHomework.text.toString()
            if (text.isNotEmpty()) {
                tvStatus.text = "✓ Submitted for teacher review"
                tvStatus.visibility = View.VISIBLE
                Toast.makeText(context, "Homework submitted successfully!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(context, "Please write your answer", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
