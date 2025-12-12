package com.example.job3.view

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.job3.databinding.ActivityAuthBinding
import com.example.job3.viewmodel.AuthViewModel

class AuthActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAuthBinding
    private val viewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAuthBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener { loginUser() }
        binding.btnRegister.setOnClickListener { registerUser() }

        viewModel.loginResult.observe(this) { (success, msg) ->
            if (success) goToFriendList() else showToast(msg)
        }

        viewModel.registerResult.observe(this) { (success, msg) ->
            if (success) goToFriendList() else showToast(msg)
        }
    }

    private fun loginUser() {
        val email = binding.etEmail.text.toString()
        val password = binding.etPassword.text.toString()
        viewModel.login(email, password)
    }

    private fun registerUser() {
        val email = binding.etEmail.text.toString()
        val password = binding.etPassword.text.toString()
        viewModel.register(email, password)
    }

    private fun goToFriendList() {
        startActivity(Intent(this, FriendListActivity::class.java))
        finish()
    }

    private fun showToast(msg: String?) = Toast.makeText(this, msg ?: "Error", Toast.LENGTH_SHORT).show()
}