package com.eduapp.learning

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MCQHomeworkFragment : Fragment() {
    
    private val questions = listOf(
        MCQQuestion("What is 2 + 2?", listOf("3", "4", "5", "6"), 1),
        MCQQuestion("Capital of India?", listOf("Mumbai", "Delhi", "Kolkata", "Chennai"), 1),
        MCQQuestion("How many days in a week?", listOf("5", "6", "7", "8"), 2)
    )
    
    private val userAnswers = MutableList(questions.size) { -1 }
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_mcq_homework, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerViewMCQ)
        val btnSubmit = view.findViewById<Button>(R.id.btnSubmitMCQ)
        val tvScore = view.findViewById<TextView>(R.id.tvScore)
        
        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = MCQAdapter(questions, userAnswers)
        
        btnSubmit.setOnClickListener {
            var score = 0
            for (i in questions.indices) {
                if (userAnswers[i] == questions[i].correctAnswer) {
                    score++
                }
            }
            val percentage = (score * 100) / questions.size
            tvScore.text = "Score: $score/${questions.size} ($percentage%)"
            tvScore.visibility = View.VISIBLE
            Toast.makeText(context, "Homework submitted!", Toast.LENGTH_SHORT).show()
        }
    }
}

data class MCQQuestion(
    val question: String,
    val options: List<String>,
    val correctAnswer: Int
)
