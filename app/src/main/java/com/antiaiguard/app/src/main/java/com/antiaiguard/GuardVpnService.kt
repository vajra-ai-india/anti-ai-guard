package com.antiaiguard

import android.net.VpnService
import android.content.Intent

class GuardVpnService : VpnService() {

    override fun onStartCommand(
        intent: Intent?,
        flags: Int,
        startId: Int
    ): Int {

        // Network protection engine will be added next.

        stopSelf()
        return START_NOT_STICKY
    }
}
