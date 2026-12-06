
package com.example.batterychargingmonitor

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val text = TextView(this)
        text.text = "Battery Charging Monitor\n\nAplikasi siap dikembangkan."
        text.textSize = 22f
        text.setPadding(32, 32, 32, 32)

        setContentView(text)
    }
}
