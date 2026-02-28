package com.eduapp.learning

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class StudentsFragment : Fragment() {
    
    private val students = listOf(
        Student("Rahul Kumar", "Class 5A", "Active"),
        Student("Priya Sharma", "Class 5B", "Active"),
        Student("Amit Patel", "Class 5A", "Active")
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
        recyclerView.adapter = StudentAdapter(students)
    }
}

data class Student(
    val name: String,
    val className: String,
    val status: String
)
