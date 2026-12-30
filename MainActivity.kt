package com.nova.assistant

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    private lateinit var chatArea: LinearLayout
    private lateinit var input: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 28, 22, 18)
            setBackgroundColor(Color.rgb(12, 16, 29))
        }

        val title = TextView(this).apply {
            text = "NOVA AI"
            textSize = 28f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }
        page.addView(title, LinearLayout.LayoutParams(-1, -2))

        val subtitle = TextView(this).apply {
            text = "Your assistant • Version 1.0"
            textSize = 13f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 4, 0, 18)
        }
        page.addView(subtitle)

        val scroll = ScrollView(this)
        chatArea = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(4, 8, 4, 8)
        }
        scroll.addView(chatArea)
        page.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        addMessage("NOVA", "नमस्ते! मैं NOVA हूँ। अभी यह शुरुआती ऐप है। अगला चरण AI चैट जोड़ना है।")

        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        input = EditText(this).apply {
            hint = "NOVA को संदेश लिखें..."
            textSize = 15f
            setSingleLine(false)
            setTextColor(Color.WHITE)
            setHintTextColor(Color.LTGRAY)
            setBackgroundColor(Color.rgb(35, 42, 60))
            setPadding(12, 10, 12, 10)
        }
        row.addView(input, LinearLayout.LayoutParams(0, -2, 1f))

        val send = Button(this).apply {
            text = "Send"
            setOnClickListener {
                val message = input.text.toString().trim()
                if (message.isNotEmpty()) {
                    addMessage("आप", message)
                    addMessage("NOVA", "आपका संदेश मिल गया। AI कनेक्शन अगले चरण में जोड़ा जाएगा।")
                    input.setText("")
                }
            }
        }
        row.addView(send)
        page.addView(row, LinearLayout.LayoutParams(-1, -2))

        setContentView(page)
    }

    private fun addMessage(who: String, message: String) {
        val bubble = TextView(this).apply {
            text = "$who\n$message"
            textSize = 16f
            setTextColor(Color.WHITE)
            setPadding(14, 12, 14, 12)
            setBackgroundColor(if (who == "आप") Color.rgb(38, 78, 120) else Color.rgb(42, 50, 70))
        }
        val params = LinearLayout.LayoutParams(-1, -2)
        params.setMargins(0, 7, 0, 7)
        chatArea.addView(bubble, params)
    }
}
