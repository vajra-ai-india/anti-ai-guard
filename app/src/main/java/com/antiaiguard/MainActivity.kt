package com.antiaiguard

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(35, 50, 35, 35)
        layout.setBackgroundColor(Color.rgb(9, 24, 43))

        val title = TextView(this)
        title.text = "🛡 ANTI-AI GUARD"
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
        status.text = "PROTECTION STATUS: READY"
        status.textSize = 18f
        status.setTextColor(Color.GREEN)
        status.setPadding(0, 50, 0, 30)
        layout.addView(status)

        val button = Button(this)
        button.text = "AI Permission Settings"

        button.setOnClickListener {
            status.text = "Permission settings coming soon"
        }

        layout.addView(button)

        setContentView(layout)
    }
}
