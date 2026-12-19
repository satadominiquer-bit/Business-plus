package com.businessplus

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(30, 40, 30, 40)
        layout.setBackgroundColor(Color.WHITE)

        val title = TextView(this)
        title.text = "BUSINESS PLUS"
        title.textSize = 28f
        title.setTextColor(Color.rgb(20, 80, 160))
        title.gravity = Gravity.CENTER

        val welcome = TextView(this)
        welcome.text = "Bienvenue sur BUSINESS PLUS"
        welcome.textSize = 18f
        welcome.gravity = Gravity.CENTER
        welcome.setPadding(0, 30, 0, 30)

        val info = TextView(this)
        info.text = "Regardez vos publicités et gérez votre compte."
        info.textSize = 15f
        info.gravity = Gravity.CENTER

        layout.addView(title)
        layout.addView(welcome)
        layout.addView(info)

        setContentView(layout)
    }
}
