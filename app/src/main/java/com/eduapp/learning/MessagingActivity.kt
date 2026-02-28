package com.eduapp.learning

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MessagingActivity : AppCompatActivity() {
    
    private val messages = mutableListOf(
        Message("Teacher", "Welcome! How can I help you?", false),
        Message("You", "I have a question about homework", true)
    )
    
    private lateinit var adapter: MessageAdapter
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_messaging)
        
        supportActionBar?.title = "Messages"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewMessages)
        val etMessage = findViewById<EditText>(R.id.etMessage)
        val btnSend = findViewById<Button>(R.id.btnSend)
        
        adapter = MessageAdapter(messages)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
        
        btnSend.setOnClickListener {
            val text = etMessage.text.toString()
            if (text.isNotEmpty()) {
                messages.add(Message("You", text, true))
                adapter.notifyItemInserted(messages.size - 1)
                recyclerView.scrollToPosition(messages.size - 1)
                etMessage.text.clear()
            }
        }
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}

data class Message(
    val sender: String,
    val text: String,
    val isFromUser: Boolean
)
