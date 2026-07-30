package com.agit.atm.ui.login

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.agit.atm.MainActivity
import com.agit.atm.R
import com.agit.atm.databinding.ActivityLoginBinding
import com.agit.atm.AgitApp
import com.agit.atm.utils.snackbar

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    private lateinit var viewModel: LoginViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[LoginViewModel::class.java]

        viewModel.loading.observe(this) { loading ->
            binding.btnLogin.isEnabled = !loading
            binding.btnLogin.text = if (loading) "Logging in..." else "Login"
            binding.progressBar.visibility = if (loading) android.view.View.VISIBLE else android.view.View.GONE
        }

        viewModel.error.observe(this) { error ->
            error?.let {
                binding.root.snackbar(it)
                viewModel.clearError()
            }
        }

        viewModel.success.observe(this) { success ->
            if (success) {
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }

        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString()

            val app = application as AgitApp
            viewModel.login(email, password,
                onToken = { token -> app.tokenManager.saveToken(token) },
                onUser = { name, email, role, id ->
                    app.tokenManager.saveUser(
                        com.agit.atm.api.models.UserData(id, name, email, role)
                    )
                }
            )
        }
    }
}
