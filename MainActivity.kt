package com.example.fragmentdemo

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnBasic = findViewById<Button>(R.id.btnBasic)
        val btnMarks = findViewById<Button>(R.id.btnMarks)

        // Load default fragment
        loadFragment(BasicDetailsFragment())

        btnBasic.setOnClickListener {
            loadFragment(BasicDetailsFragment())
        }

        btnMarks.setOnClickListener {
            loadFragment(MarksFragment())
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}
