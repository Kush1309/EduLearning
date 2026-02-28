package com.eduapp.learning

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class AssignmentsFragment : Fragment() {
    
    private val assignments = listOf(
        Assignment("Math Homework", "Class 5A", "Pending"),
        Assignment("Science Project", "Class 5B", "Completed"),
        Assignment("English Essay", "Class 5A", "Pending")
    )
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_admin_list, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerViewAdmin)
        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = AssignmentAdapter(assignments)
    }
}

data class Assignment(
    val title: String,
    val className: String,
    val status: String
)
