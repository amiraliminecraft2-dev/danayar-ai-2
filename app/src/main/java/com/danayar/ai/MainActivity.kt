
package com.danayar.ai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(20, 35, 45)
    private val green = Color.rgb(55, 190, 125)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showMenu()
    }

    private fun showMenu() {
        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(28, 30, 28, 30)
        layout.setBackgroundColor(bg)

        val title = TextView(this)
        title.text = "HIDE & SEEK 3D"
        title.textSize = 32f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "فرار کن، مخفی شو، زنده بمان!"
        subtitle.textSize = 17f
        subtitle.setTextColor(green)
        subtitle.gravity = Gravity.CENTER

        val play = makeButton("شروع بازی")
        val settings = makeButton("تنظیمات")
        val about = makeButton("درباره بازی")

        play.setOnClickListener {
            showComingSoon()
        }

        settings.setOnClickListener {
            showSettings()
        }

        about.setOnClickListener {
            android.app.AlertDialog.Builder(this)
                .setTitle("درباره بازی")
                .setMessage("Hide & Seek 3D\nتو مخفی می‌شوی و هوش مصنوعی دنبالت می‌گردد!")
                .setPositiveButton("باشه", null)
                .show()
        }

        layout.addView(title)
        layout.addView(subtitle)
        addSpace(layout, 55)
        layout.addView(play)
        addSpace(layout, 12)
        layout.addView(settings)
        addSpace(layout, 12)
        layout.addView(about)

        setContentView(layout)
    }

    private fun makeButton(text: String): Button {
        val button = Button(this)
        button.text = text
        button.textSize = 18f
        button.setTextColor(Color.WHITE)
        button.setBackgroundColor(green)
        return button
    }

    private fun addSpace(layout: LinearLayout, height: Int) {
        val space = android.view.View(this)
        layout.addView(space,
            LinearLayout.LayoutParams(1, height))
    }

    private fun showSettings() {
        val options = arrayOf(
            "صدا روشن",
            "کیفیت گرافیک: متوسط",
            "حساسیت دوربین: متوسط"
        )

        android.app.AlertDialog.Builder(this)
            .setTitle("تنظیمات بازی")
            .setItems(options) { _, which ->
                val messages = arrayOf(
                    "تنظیم صدا در مرحله بعد فعال می‌شود.",
                    "تنظیم کیفیت در مرحله گرافیک اضافه می‌شود.",
                    "تنظیم حساسیت در مرحله کنترل اضافه می‌شود."
                )

                android.widget.Toast.makeText(
                    this, messages[which],
                    android.widget.Toast.LENGTH_SHORT
                ).show()
            }
            .setNegativeButton("بازگشت", null)
            .show()
    }

    private fun showComingSoon() {
        android.app.AlertDialog.Builder(this)
            .setTitle("آماده‌ای؟")
            .setMessage("محیط سه‌بعدی بازی در مرحله بعد ساخته می‌شود!")
            .setPositiveButton("باشه", null)
            .show()
    }
}
