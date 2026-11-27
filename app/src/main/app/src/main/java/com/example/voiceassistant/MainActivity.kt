package com.example.voiceassistant

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tv = TextView(this)
        tv.text = "नमस्कार! माझा व्हॉइस असिस्टंट सुरू झाला."
        tv.textSize = 22f
        tv.setPadding(48, 96, 48, 48)
        setContentView(tv)
    }
}
