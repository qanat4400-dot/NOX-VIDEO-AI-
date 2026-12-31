package com.nox.videoai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(8, 11, 20)
    private val cyan = Color.rgb(0, 229, 255)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
            setPadding(24, 35, 24, 24)
        }

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        val logo = TextView(this).apply {
            text = "NØX VIDEO AI"
            textSize = 27f
            setTextColor(cyan)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }
        content.addView(logo)

        val subtitle = TextView(this).apply {
            text = "TURN YOUR WORDS INTO VIDEO"
            textSize = 11f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 8, 0, 35)
        }
        content.addView(subtitle)

        val heading = TextView(this).apply {
            text = "AI ВИДЕО ГЕНЕРАТОРЫ"
            textSize = 21f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
        }
        content.addView(heading)

        val description = TextView(this).apply {
            text = "Өз идеяңды жаз. Біз оны видеоға айналдыруға көмектесеміз."
            textSize = 14f
            setTextColor(Color.LTGRAY)
            setPadding(0, 10, 0, 22)
        }
        content.addView(description)

        val prompt = EditText(this).apply {
            hint = "Мысалы: Таудағы әдемі күн батуы..."
            setHintTextColor(Color.GRAY)
            setTextColor(Color.WHITE)
            textSize = 16f
            gravity = Gravity.TOP
            minLines = 4
            setPadding(16, 16, 16, 16)
            setBackgroundColor(Color.rgb(25, 31, 45))
        }
        content.addView(prompt)

        val generate = Button(this).apply {
            text = "✦  ВИДЕО ЖАСАУ"
            setTextColor(Color.BLACK)
            setBackgroundColor(cyan)
            setOnClickListener {
                if (prompt.text.toString().isBlank()) {
                    Toast.makeText(
                        this@MainActivity,
                        "Алдымен видео идеясын жаз.",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "AI генерация сервері келесі кезеңде қосылады.",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
        content.addView(generate)

        val note = TextView(this).apply {
            text = "NØX VIDEO AI • 1.0\nAI генерация қызметі қосылғаннан кейін жұмыс істейді."
            textSize = 12f
            setTextColor(Color.GRAY)
            gravity = Gravity.CENTER
            setPadding(0, 35, 0, 20)
        }
        content.addView(note)

        scroll.addView(content)
        root.addView(
            scroll,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        setContentView(root)
    }
}
