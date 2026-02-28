package com.eduapp.learning

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MCQAdapter(
    private val questions: List<MCQQuestion>,
    private val userAnswers: MutableList<Int>
) : RecyclerView.Adapter<MCQAdapter.MCQViewHolder>() {
    
    class MCQViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvQuestion: TextView = view.findViewById(R.id.tvQuestion)
        val radioGroup: RadioGroup = view.findViewById(R.id.radioGroupOptions)
        val radioOption1: RadioButton = view.findViewById(R.id.radioOption1)
        val radioOption2: RadioButton = view.findViewById(R.id.radioOption2)
        val radioOption3: RadioButton = view.findViewById(R.id.radioOption3)
        val radioOption4: RadioButton = view.findViewById(R.id.radioOption4)
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MCQViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_mcq_question, parent, false)
        return MCQViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: MCQViewHolder, position: Int) {
        val question = questions[position]
        holder.tvQuestion.text = "${position + 1}. ${question.question}"
        holder.radioOption1.text = question.options[0]
        holder.radioOption2.text = question.options[1]
        holder.radioOption3.text = question.options[2]
        holder.radioOption4.text = question.options[3]
        
        holder.radioGroup.setOnCheckedChangeListener { _, checkedId ->
            userAnswers[position] = when(checkedId) {
                R.id.radioOption1 -> 0
                R.id.radioOption2 -> 1
                R.id.radioOption3 -> 2
                R.id.radioOption4 -> 3
                else -> -1
            }
        }
    }
    
    override fun getItemCount() = questions.size
}
