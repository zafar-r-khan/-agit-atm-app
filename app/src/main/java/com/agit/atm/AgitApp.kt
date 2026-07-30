package com.agit.atm

import android.app.Application
import com.agit.atm.data.TokenManager

class AgitApp : Application() {
    lateinit var tokenManager: TokenManager
        private set

    override fun onCreate() {
        super.onCreate()
        tokenManager = TokenManager(this)
    }
}
