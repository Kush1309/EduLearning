package com.eduapp.learning

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class AdminDashboardActivity : AppCompatActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_dashboard)
        
        supportActionBar?.title = "Admin Dashboard"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        
        val viewPager = findViewById<ViewPager2>(R.id.viewPagerAdmin)
        val tabLayout = findViewById<TabLayout>(R.id.tabLayoutAdmin)
        
        viewPager.adapter = AdminPagerAdapter(this)
        
        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = when(position) {
                0 -> "Students"
                1 -> "Teachers"
                2 -> "Assignments"
                else -> ""
            }
        }.attach()
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
    
    private inner class AdminPagerAdapter(activity: AppCompatActivity) : 
        FragmentStateAdapter(activity) {
        
        override fun getItemCount(): Int = 3
        
        override fun createFragment(position: Int): Fragment {
            return when(position) {
                0 -> StudentsFragment()
                1 -> TeachersFragment()
                2 -> AssignmentsFragment()
                else -> StudentsFragment()
            }
        }
    }
}
