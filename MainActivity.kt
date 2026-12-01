package com.verifiedprosper.oneui9lab

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private val bg = Color.rgb(9, 13, 25)
    private val panel = Color.rgb(23, 31, 50)
    private val muted = Color.rgb(164, 178, 204)
    private val accents = listOf(Color.rgb(119, 151, 255), Color.rgb(186, 133, 255), Color.rgb(77, 210, 190), Color.rgb(255, 166, 112))
    private var accent = accents[0]
    private lateinit var content: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        window.decorView.systemUiVisibility = 0
        showHome()
    }

    private fun rounded(color: Int, radius: Float = 28f): GradientDrawable =
        GradientDrawable().apply { setColor(color); cornerRadius = radius }

    private fun label(text: String, size: Float, color: Int = Color.WHITE, bold: Boolean = false): TextView =
        TextView(this).apply {
            this.text = text; textSize = size; setTextColor(color)
            if (bold) setTypeface(typeface, Typeface.BOLD)
        }

    private fun base(title: String, subtitle: String) {
        val scroll = ScrollView(this).apply { setBackgroundColor(bg); isFillViewport = true }
        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 24, 22, 30)
        }
        scroll.addView(content)
        setContentView(scroll)
        content.addView(label("ONE UI 9  •  EXPERIENCE LAB", 11f, accent, true))
        content.addView(label(title, 30f, Color.WHITE, true).apply { setPadding(0, 14, 0, 4) })
        content.addView(label(subtitle, 14f, muted).apply { setPadding(0, 0, 0, 22) })
    }

    private fun card(title: String, subtitle: String? = null): LinearLayout {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 17, 18, 17)
            background = rounded(panel)
        }
        box.addView(label(title, 17f, Color.WHITE, true))
        if (subtitle != null) box.addView(label(subtitle, 13f, muted).apply { setPadding(0, 6, 0, 0) })
        val lp = LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = 14 }
        content.addView(box, lp)
        return box
    }

    private fun button(text: String, action: () -> Unit): Button =
        Button(this).apply {
            this.text = text
            setTextColor(Color.WHITE)
            background = rounded(accent, 22f)
            isAllCaps = false
            setOnClickListener { action() }
        }

    private fun showHome() {
        base("A calmer kind of control.", "A One UI-inspired companion for your Android phone.")
        val hero = card("Galaxy A51 profile", "Android 10+ • Designed for a smooth, lightweight experience")
        hero.addView(label("SM-A515F     •     Android 13", 13f, accent, true).apply { setPadding(0, 15, 0, 0) })
        val preview = card("Your experience preview", "A glass-inspired dashboard with soft colour, depth and rounded surfaces.")
        preview.addView(label("◉     9:41                         ●  ●  ●", 15f, Color.WHITE, true).apply {
            gravity = Gravity.CENTER
            setPadding(0, 18, 0, 18)
            background = rounded(Color.rgb(39, 53, 82), 18f)
        })
        preview.addView(button("Personalize the look") { showPersonalize() })
        val quick = card("Quick panel preview", "Visual controls only. Android system settings remain in charge.")
        quick.addView(button("Open quick panel") { showQuickPanel() })
        val note = card("A quick note", "This is an independent app, not Samsung firmware. It cannot replace One UI or change protected system controls.")
        note.addView(label("Built for Verified Prosper ✨", 13f, accent, true).apply { setPadding(0, 10, 0, 0) })
        content.addView(button("Explore personalisation") { showPersonalize() })
    }

    private fun showPersonalize() {
        base("Make it yours.", "Choose an accent and preview the visual style.")
        val c = card("Accent colour", "Tap a colour to update the app.")
        accents.forEachIndexed { i, color ->
            val b = Button(this).apply {
                text = listOf("Glacier blue", "Soft violet", "Mint teal", "Warm amber")[i]
                setTextColor(Color.WHITE); background = rounded(color, 20f); isAllCaps = false
                setOnClickListener { accent = color; showPersonalize() }
            }
            c.addView(b, LinearLayout.LayoutParams(-1, -2).apply { topMargin = 8 })
        }
        val styles = card("Clock styles", "Preview styles for your dashboard.")
        styles.addView(label("09:41     •     9:41     •     Ⅸ:ⅣⅠ", 22f, accent, true).apply { setPadding(0, 18, 0, 8) })
        styles.addView(label("Wallpaper and lock-screen controls can be added in a later build.", 13f, muted))
        content.addView(button("Back to overview") { showHome() })
    }

    private fun showQuickPanel() {
        base("Quick panel.", "A visual preview of familiar controls.")
        val toggles = card("Connectivity preview", "These switches change only their on-screen state.")
        listOf("Wi-Fi", "Bluetooth", "Airplane mode", "Dark appearance", "Power saving").forEach { name ->
            val row = LinearLayout(this).apply { gravity = Gravity.CENTER_VERTICAL; orientation = LinearLayout.HORIZONTAL }
            row.addView(label(name, 15f, Color.WHITE), LinearLayout.LayoutParams(0, -2, 1f))
            val sw = Switch(this).apply { isChecked = name == "Wi-Fi" || name == "Dark appearance"; buttonTintList = null }
            row.addView(sw)
            toggles.addView(row, LinearLayout.LayoutParams(-1, -2).apply { topMargin = 12 })
        }
        val brightness = card("Brightness preview", "Move the slider to test the interaction.")
        brightness.addView(SeekBar(this).apply { max = 100; progress = 72; progressTintList = android.content.res.ColorStateList.valueOf(accent) })
        val media = card("Media volume")
        media.addView(SeekBar(this).apply { max = 100; progress = 48; progressTintList = android.content.res.ColorStateList.valueOf(accent) })
        content.addView(button("Back to overview") { showHome() })
    }
}
