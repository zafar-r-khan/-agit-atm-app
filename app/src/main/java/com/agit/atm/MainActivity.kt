package com.agit.atm

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.agit.atm.databinding.ActivityMainBinding
import com.agit.atm.ui.login.LoginActivity
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val app = application as AgitApp
        if (!app.tokenManager.isLoggedIn()) {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setHomeAsUpIndicator(com.google.android.material.R.drawable.ic_menu_white_24dp)

        val navHostFragment = supportFragmentManager.findFragmentById(R.id.container) as NavHostFragment
        navController = navHostFragment.navController

        binding.bottomNav.setupWithNavController(navController)

        val user = app.tokenManager.getUser()
        if (user != null) {
            val headerView = binding.navView.getHeaderView(0)
            headerView.findViewById<android.widget.TextView>(R.id.navUserName).text = user.name
            headerView.findViewById<android.widget.TextView>(R.id.navUserEmail).text = user.email
            headerView.findViewById<android.widget.TextView>(R.id.navUserRole).text = user.role
        }

        binding.navView.setNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navLogout -> {
                    app.tokenManager.clear()
                    startActivity(Intent(this, LoginActivity::class.java))
                    finish()
                    true
                }
                else -> {
                    binding.drawerLayout.closeDrawers()
                    navController.navigate(item.itemId)
                    true
                }
            }
        }

        navController.addOnDestinationChangedListener { _, dest, _ ->
            binding.toolbar.title = dest.label
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            binding.drawerLayout.open()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
