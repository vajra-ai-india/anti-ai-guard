package com.antiaiguard

import android.app.Activity
import android.net.VpnService
import android.content.Intent
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val vpnRequestCode = 100

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(35, 50, 35, 35)
        layout.setBackgroundColor(Color.rgb(12, 18, 30))

        val title = TextView(this)
        title.text = "🛡️ ANTI-AI GUARD"
        title.textSize = 27f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER
        layout.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "Your AI. Your Permission."
        subtitle.textSize = 17f
        subtitle.setTextColor(Color.LTGRAY)
        subtitle.gravity = Gravity.CENTER
        layout.addView(subtitle)

        val status = TextView(this)
        status.text = "PROTECTION: NOT CONNECTED"
        status.textSize = 16f
        status.setTextColor(Color.YELLOW)
        status.setPadding(0, 45, 0, 30)
        layout.addView(status)

        val button = Button(this)
        button.text = "START VPN PROTECTION"

        button.setOnClickListener {
            val intent = VpnService.prepare(this)

            if (intent != null) {
                startActivityForResult(intent, vpnRequestCode)
            } else {
                startGuardVpn()
            }
        }

        layout.addView(button)

        val info = TextView(this)
        info.text = "VPN permission is required to start protection."
        info.textSize = 14f
        info.setTextColor(Color.LTGRAY)
        info.gravity = Gravity.CENTER
        layout.addView(info)

        setContentView(layout)
    }

    private fun startGuardVpn() {
        val intent = Intent(this, GuardVpnService::class.java)
        startService(intent)
    }

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == vpnRequestCode &&
            resultCode == RESULT_OK) {
            startGuardVpn()
        }
    }
}
