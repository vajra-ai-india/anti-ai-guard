package com.antiaiguard

import android.net.VpnService
import android.content.Intent

class GuardVpnService : VpnService() {

    override fun onStartCommand(
        intent: Intent?,
        flags: Int,
        startId: Int
    ): Int {
        stopSelf()
        return START_NOT_STICKY
    }
}
