package com.alya.pmob_post3

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val fullName = intent.getStringExtra("fullName")
        val username = intent.getStringExtra("username")
        val email = intent.getStringExtra("email")
        val age = intent.getStringExtra("age")
        val gender = intent.getStringExtra("gender")

        findViewById<TextView>(R.id.tvFullName).text = fullName
        findViewById<TextView>(R.id.tvUsername).text = username
        findViewById<TextView>(R.id.tvEmail).text = email
        findViewById<TextView>(R.id.tvAge).text = age
        findViewById<TextView>(R.id.tvGender).text = gender
    }
}
