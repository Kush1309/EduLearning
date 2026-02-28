package com.eduapp.learning

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class TeachersFragment : Fragment() {
    
    private val teachers = listOf(
        Teacher("Mrs. Gupta", "Mathematics", "Active"),
        Teacher("Mr. Singh", "Science", "Active"),
        Teacher("Ms. Verma", "English", "Active")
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
        recyclerView.adapter = TeacherAdapter(teachers)
    }
}

data class Teacher(
    val name: String,
    val subject: String,
    val status: String
)
