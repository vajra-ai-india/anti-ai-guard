
package com.antiaiguard

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.provider.Settings
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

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
        status.text = "APP STATUS: READY"
        status.textSize = 18f
        status.setTextColor(Color.GREEN)
        status.setPadding(0, 50, 0, 30)
        layout.addView(status)

        val button = Button(this)
        button.text = "AI Permission Settings"

        button.setOnClickListener {
            val intent = Intent(
                Settings.ACTION_APPLICATION_DETAILS_SETTINGS
            )
            intent.data = Uri.parse("package:$packageName")
            startActivity(intent)
        }

        layout.addView(button)

        val info = TextView(this)
        info.text = "Manage your app permissions safely."
        info.textSize = 14f
        info.setTextColor(Color.LTGRAY)
        info.gravity = Gravity.CENTER
        layout.addView(info)

        setContentView(layout)
    }
}
