package com.alya.pmob_post3

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etFullName: EditText
    private lateinit var etUsername: EditText
    private lateinit var etEmail: EditText
    private lateinit var etAge: EditText
    private lateinit var etPassword: EditText
    private lateinit var etConfirmPassword: EditText
    private lateinit var genderGroup: RadioGroup
    private lateinit var btnSubmit: Button
    private lateinit var tvPasswordWarning: TextView

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi view
        etFullName = findViewById(R.id.etFullName)
        etUsername = findViewById(R.id.etUsername)
        etEmail = findViewById(R.id.etEmail)
        etAge = findViewById(R.id.etAge)
        etPassword = findViewById(R.id.etPassword)
        etConfirmPassword = findViewById(R.id.etConfirmPassword)
        genderGroup = findViewById(R.id.genderGroup)
        btnSubmit = findViewById(R.id.btnSubmit)
        tvPasswordWarning = findViewById(R.id.tvPasswordWarning)

        // TextWatcher untuk validasi password secara real-time
        val passwordWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val password = etPassword.text.toString()
                val confirm = etConfirmPassword.text.toString()

                if (confirm.isNotEmpty() && password != confirm) {
                    tvPasswordWarning.text = "Passwords do not match"
                    tvPasswordWarning.visibility = TextView.VISIBLE
                } else {
                    tvPasswordWarning.text = ""
                    tvPasswordWarning.visibility = TextView.GONE
                }
            }
        }

        etPassword.addTextChangedListener(passwordWatcher)
        etConfirmPassword.addTextChangedListener(passwordWatcher)

        // Tombol Submit
        btnSubmit.setOnClickListener {
            val fullName = etFullName.text.toString()
            val username = etUsername.text.toString()
            val email = etEmail.text.toString()
            val age = etAge.text.toString()
            val password = etPassword.text.toString()
            val confirmPassword = etConfirmPassword.text.toString()

            val selectedGenderId = genderGroup.checkedRadioButtonId
            val gender = if (selectedGenderId != -1) {
                findViewById<RadioButton>(selectedGenderId).text.toString()
            } else {
                ""
            }

            // Validasi sebelum lanjut
            when {
                fullName.isEmpty() || username.isEmpty() || email.isEmpty() ||
                        age.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() -> {
                    Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                }
                password != confirmPassword -> {
                    Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
                }
                else -> {
                    val intent = Intent(this, ResultActivity::class.java).apply {
                        putExtra("fullName", fullName)
                        putExtra("username", username)
                        putExtra("email", email)
                        putExtra("age", age)
                        putExtra("gender", gender)
                    }
                    startActivity(intent)
                }
            }
        }
    }
}
