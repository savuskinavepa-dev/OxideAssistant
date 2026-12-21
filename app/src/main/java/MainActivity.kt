package com.example.oxideassistant

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val screen = TextView(this)
        screen.text = "OxideAssistant\n\nПриложение запущено!"
        screen.textSize = 24f
        screen.gravity = Gravity.CENTER
        screen.setTextColor(Color.WHITE)
        screen.setBackgroundColor(Color.rgb(25, 25, 30))

        setContentView(screen)
    }
}
