package com.eduapp.learning

import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView

class MessageAdapter(private val messages: List<Message>) : 
    RecyclerView.Adapter<MessageAdapter.MessageViewHolder>() {
    
    class MessageViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvSender: TextView = view.findViewById(R.id.tvSender)
        val tvMessage: TextView = view.findViewById(R.id.tvMessage)
        val cardMessage: CardView = view.findViewById(R.id.cardMessage)
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MessageViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_message, parent, false)
        return MessageViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: MessageViewHolder, position: Int) {
        val message = messages[position]
        holder.tvSender.text = message.sender
        holder.tvMessage.text = message.text
        
        val params = holder.cardMessage.layoutParams as LinearLayout.LayoutParams
        if (message.isFromUser) {
            params.gravity = Gravity.END
            holder.cardMessage.setCardBackgroundColor(0xFF2196F3.toInt())
            holder.tvSender.setTextColor(0xFFFFFFFF.toInt())
            holder.tvMessage.setTextColor(0xFFFFFFFF.toInt())
        } else {
            params.gravity = Gravity.START
            holder.cardMessage.setCardBackgroundColor(0xFFFFFFFF.toInt())
            holder.tvSender.setTextColor(0xFF000000.toInt())
            holder.tvMessage.setTextColor(0xFF000000.toInt())
        }
        holder.cardMessage.layoutParams = params
    }
    
    override fun getItemCount() = messages.size
}
