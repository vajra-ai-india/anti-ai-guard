package com.antiaiguard

import android.net.VpnService
import android.content.Intent
import android.util.Log

class GuardVpnService : VpnService() {

    override fun onStartCommand(
        intent: Intent?,
        flags: Int,
        startId: Int
    ): Int {

        Log.d("ANTI_AI_GUARD", "VPN Service Started")

        return START_NOT_STICKY
    }

    override fun onDestroy() {
        Log.d("ANTI_AI_GUARD", "VPN Service Stopped")
        super.onDestroy()
    }
}GuardVpnService.kt
