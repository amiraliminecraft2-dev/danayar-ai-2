
package com.danayar.ai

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
        layout.setPadding(24, 24, 24, 24)
       layout.layoutDirection = android.view.View.LAYOUT_DIRECTION_RTL
        layout.setBackgroundColor(Color.rgb(245, 248, 255))

        val title = TextView(this)
        title.text = "🤖 دانایار AI"
        title.textSize = 28f
        title.gravity = Gravity.CENTER
        title.setTextColor(Color.rgb(30, 70, 150))

        val messages = TextView(this)
        messages.text = "سلام! من دانایار هستم.\nسؤال درسی‌ات را بپرس."
        messages.textSize = 18f
        messages.setTextColor(Color.BLACK)
        messages.setPadding(12, 30, 12, 30)

        val scroll = ScrollView(this)
        scroll.addView(messages)

        val input = EditText(this)
        input.hint = "سؤالت را بنویس..."

        val send = Button(this)
        send.text = "ارسال سؤال"

        send.setOnClickListener {
            val q = input.text.toString().trim()

            if (q.isNotEmpty()) {
                messages.append("\n\nتو: $q\nدانایار: ${answer(q)}")
                input.text.clear()
                scroll.post {
                    scroll.fullScroll(ScrollView.FOCUS_DOWN)
                }
            }
        }

        layout.addView(title)
        layout.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        layout.addView(input)
        layout.addView(send)

        setContentView(layout)
    }

    private fun answer(q: String): String {
        return when {
            q.contains("فتوسنتز") ->
                "فتوسنتز فرایندی است که گیاه با نور خورشید غذا می‌سازد."

            q.contains("اتم") ->
                "اتم کوچک‌ترین واحد سازنده یک عنصر است."

            q.contains("نیرو") ->
                "نیرو می‌تواند حرکت یا شکل اجسام را تغییر دهد."

            else ->
                "این نسخه آزمایشی است. هنوز مدل هوش مصنوعی آفلاین متصل نشده است."
        }
    }
}
