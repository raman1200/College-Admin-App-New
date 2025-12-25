package com.dronacharya.raman.dgiadminapp.Activities

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Toast
import com.dronacharya.raman.dgiadminapp.R
import com.dronacharya.raman.dgiadminapp.databinding.ActivityFacultyLoginBinding
import com.google.firebase.auth.FirebaseAuth

class FacultyLogin : AppCompatActivity() {
    lateinit var binding:ActivityFacultyLoginBinding
    lateinit var auth:FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFacultyLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)


        init()
        if(auth.currentUser!=null){
            startActivity(Intent(this, MainActivity::class.java))
            finishAffinity()
        }
        clickListeners()

    }
    private fun init() {
        auth = FirebaseAuth.getInstance();
    }
    private fun clickListeners() {
        binding.Continue.setOnClickListener {
            login()
        }
    }
    private fun login() {
        binding.progressBar.visibility = View.VISIBLE

        val email = binding.email.text.toString()
        val password = binding.password.text.toString()
        if(email.isEmpty() || !email.contains("dronacharya")){
            binding.textEmailInputLayout.helperText = "Please Enter Correct Email"
        }
        else if(password.isEmpty()){
            binding.textPasswordInputLayout.helperText = "Please Enter Password"
        }
        else{
            auth.signInWithEmailAndPassword(email, password).addOnCompleteListener {
                binding.progressBar.visibility = View.GONE
                if(it.isSuccessful){
                    val intent = Intent(this@FacultyLogin, MainActivity::class.java)
                    startActivity(intent)
                }
                else{
                    Toast.makeText(this@FacultyLogin, it.exception?.localizedMessage, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }


}