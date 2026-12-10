package com.aurashield.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private val bg = Color.rgb(8, 13, 12)
    private val green = Color.rgb(0, 229, 160)
    private val white = Color.WHITE
    private val muted = Color.rgb(150, 165, 159)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 35, 22, 20)
            setBackgroundColor(bg)
        }

        root.addView(text("AURA SHIELD", 27f, green, true))
        root.addView(text("MOBILE SECURITY CENTER", 11f, muted, true))
        root.addView(space(30))

        val shield = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(20, 30, 20, 30)
            background = panel()
        }

        shield.addView(text("🛡️", 55f, white, true))
        shield.addView(space(12))
        shield.addView(text("AURA SHIELD", 23f, white, true))
        shield.addView(text("HIMOYA MARKAZI", 12f, green, true))
        shield.addView(space(14))
        shield.addView(text(
            "Xavfsizlik tekshiruvini boshlashga tayyor",
            13f, muted, false
        ))

        root.addView(shield)
        root.addView(space(25))
        root.addView(text("XAVFSIZLIK MODULLARI", 13f, green, true))
        root.addView(space(12))

        addModule(root, "🔍", "APK Scanner", "Ilovalar xavfsizligini tekshirish", "TAYYORLANMOQDA")
        addModule(root, "🌐", "Anti-Phishing", "Zararli havolalarni aniqlash", "TAYYORLANMOQDA")
        addModule(root, "📡", "Network Guard", "Tarmoq xavfsizligini nazorat qilish", "TAYYORLANMOQDA")
        addModule(root, "🏦", "Bank Protection", "Moliyaviy xavflardan ogohlantirish", "TAYYORLANMOQDA")

        root.addView(space(20))
        root.addView(text(
            "AURA SHIELD  •  VERSION 1.0.0",
            10f, muted, false
        ))

        setContentView(root)
    }

    private fun addModule(
        root: LinearLayout,
        icon: String,
        name: String,
        description: String,
        status: String
    ) {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 14, 16, 14)
            background = panel()
        }

        card.addView(text("$icon  $name", 17f, white, true))
        card.addView(space(5))
        card.addView(text(description, 12f, muted, false))
        card.addView(space(8))
        card.addView(text(status, 10f, green, true))

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        params.bottomMargin = 11
        root.addView(card, params)
    }

    private fun text(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean
    ) = TextView(this).apply {
        text = value
        textSize = size
        setTextColor(color)
        gravity = Gravity.CENTER
        if (bold) setTypeface(null, Typeface.BOLD)
    }

    private fun space(height: Int) = android.view.View(this).apply {
        layoutParams = LinearLayout.LayoutParams(1, height)
    }

    private fun panel() = GradientDrawable().apply {
        setColor(Color.rgb(17, 27, 24))
        cornerRadius = 22f
        setStroke(1, Color.rgb(35, 65, 53))
    }
}
