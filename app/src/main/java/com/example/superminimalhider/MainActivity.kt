package com.example.superminimalhider

import android.os.Bundle
import android.widget.CheckBox
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(16,16,16,16)

        // لیست اپ‌ها، برای مینیمال فقط نمونه گذاشتیم
        val apps = listOf(
            "com.whatsapp",
            "com.facebook.katana",
            "com.instagram.android",
            "com.termux"
        )

        apps.forEach { pkg ->
            val cb = CheckBox(this)
            cb.text = pkg
            cb.isChecked = true
            cb.setOnCheckedChangeListener { _, isChecked ->
                val cmd = if (isChecked) "pm enable $pkg" else "pm disable $pkg"
                Runtime.getRuntime().exec(arrayOf("su","-c",cmd))
            }
            layout.addView(cb)
        }

        setContentView(layout)
    }
}
