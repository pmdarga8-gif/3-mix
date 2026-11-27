package com.threemix.digitalmixer

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.*
import android.text.InputType

class MainActivity : Activity() {
    private val bg = Color.rgb(13, 21, 33)
    private val panel = Color.rgb(32, 48, 64)
    private val teal = Color.rgb(87, 214, 189)
    private val white = Color.WHITE
    private val faderValues = mutableListOf(75, 72, 80, 85)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(8, 15, 26)
        window.navigationBarColor = Color.rgb(8, 15, 26)
        buildScreen()
    }

    private fun rounded(color: Int, radius: Float = 22f): GradientDrawable =
        GradientDrawable().apply { setColor(color); cornerRadius = radius }

    private fun label(text: String, size: Float, color: Int = white, bold: Boolean = false): TextView =
        TextView(this).apply {
            this.text = text
            textSize = size
            setTextColor(color)
            if (bold) typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER_VERTICAL
        }

    private fun button(text: String, onClick: () -> Unit): Button =
        Button(this).apply {
            this.text = text
            isAllCaps = false
            setTextColor(white)
            setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(47, 68, 88)))
            setOnClickListener { onClick() }
        }

    private fun section(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(14, 14, 14, 14)
        background = rounded(panel, 26f)
    }

    private fun buildScreen() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(12, 12, 12, 16)
            setBackgroundColor(bg)
        }
        val scroll = ScrollView(this).apply { addView(root) }

        val header = LinearLayout(this).apply {
            gravity = Gravity.CENTER_VERTICAL
            orientation = LinearLayout.HORIZONTAL
        }
        header.addView(label("3 MIX", 30f, teal, true), LinearLayout.LayoutParams(0, -2, 1f))
        var isOn = true
        val power = button("⏻ POWER ON") {
            isOn = !isOn
            (it as Button).text = if (isOn) "⏻ POWER ON" else "⏻ POWER OFF"
            it.setBackgroundTintList(android.content.res.ColorStateList.valueOf(if (isOn) Color.rgb(0,145,75) else Color.DKGRAY))
        }
        power.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(0,145,75)))
        header.addView(power)
        root.addView(header)

        val youtube = section()
        val searchRow = LinearLayout(this).apply { gravity = Gravity.CENTER_VERTICAL }
        val query = EditText(this).apply {
            hint = "Cari video YouTube..."
            singleLine = true
            inputType = InputType.TYPE_CLASS_TEXT
            setTextColor(white); setHintTextColor(Color.LTGRAY)
            setPadding(16, 4, 16, 4)
            background = rounded(Color.rgb(17, 30, 43), 50f)
        }
        searchRow.addView(query, LinearLayout.LayoutParams(0, 54, 1f))
        searchRow.addView(button("CARI") {
            val q = query.text.toString().trim()
            if (q.isNotEmpty()) {
                val url = "https://www.youtube.com/results?search_query=" + Uri.encode(q)
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
            }
        })
        youtube.addView(searchRow)
        val video = TextView(this).apply {
            text = "▶\n\nAREA PEMUTAR YOUTUBE\n\nPencarian membuka YouTube resmi"
            gravity = Gravity.CENTER
            textSize = 16f
            setTextColor(Color.LTGRAY)
            background = rounded(Color.BLACK, 16f)
        }
        youtube.addView(video, LinearLayout.LayoutParams(-1, 170).apply { topMargin = 12 })
        root.addView(youtube, marginParams(top = 12))

        val quick = section()
        quick.addView(label("QUICK VOCAL EFFECT", 20f, white, true))
        val effects = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        listOf("REVERB", "DELAY", "HARMONY").forEach { name ->
            val col = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                setPadding(4, 10, 4, 10)
                background = rounded(Color.rgb(49, 69, 88), 18f)
            }
            col.addView(label(name, 13f, white, true))
            var on = false
            val toggle = button("OFF") {
                on = !on
                (it as Button).text = if (on) "ON" else "OFF"
                it.setBackgroundTintList(android.content.res.ColorStateList.valueOf(if (on) Color.rgb(0,145,75) else Color.DKGRAY))
            }
            col.addView(toggle)
            effects.addView(col, LinearLayout.LayoutParams(0, 104, 1f).apply { setMargins(3, 8, 3, 8) })
        }
        quick.addView(effects)
        val actions = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        actions.addView(button("BUKA EQ") { showEq() }, LinearLayout.LayoutParams(0, 54, 1f).apply { setMargins(2,2,4,2) })
        actions.addView(button("BUKA FX") { showFx() }, LinearLayout.LayoutParams(0, 54, 1f).apply { setMargins(4,2,2,2) })
        quick.addView(actions)
        root.addView(quick, marginParams(top = 12))

        root.addView(label("DIGITAL MIXER", 21f, white, true).apply { setPadding(4, 18, 4, 8) })
        val faders = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        val names = listOf("MIC 1", "MIC 2", "MUSIC", "MASTER")
        val colors = listOf(Color.rgb(18,200,245), Color.rgb(24,223,131), Color.rgb(255,165,27), Color.rgb(179,75,255))
        names.forEachIndexed { index, name ->
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                setPadding(4, 10, 4, 10)
                background = rounded(Color.rgb(16,35,59), 16f)
            }
            card.addView(label(name, 12f, white, true).apply { gravity = Gravity.CENTER })
            val value = label("${faderValues[index]}%", 14f, colors[index], true).apply { gravity = Gravity.CENTER }
            card.addView(value)
            val seek = SeekBar(this).apply {
                max = 100
                progress = faderValues[index]
                rotation = -90f
                progressTintList = android.content.res.ColorStateList.valueOf(colors[index])
                thumbTintList = android.content.res.ColorStateList.valueOf(colors[index])
                progressBackgroundTintList = android.content.res.ColorStateList.valueOf(Color.DKGRAY)
                setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                    override fun onProgressChanged(sb: SeekBar?, p: Int, fromUser: Boolean) {
                        faderValues[index] = p
                        value.text = "$p%"
                    }
                    override fun onStartTrackingTouch(sb: SeekBar?) {}
                    override fun onStopTrackingTouch(sb: SeekBar?) {}
                })
            }
            card.addView(seek, LinearLayout.LayoutParams(190, 58).apply { topMargin = 82; bottomMargin = 82 })
            faders.addView(card, LinearLayout.LayoutParams(0, 330, 1f).apply { setMargins(2,0,2,0) })
        }
        root.addView(faders)
        root.addView(label("3 MIX • DEMO ANDROID", 12f, teal, true).apply {
            gravity = Gravity.CENTER
            setPadding(0, 18, 0, 8)
        })
        setContentView(scroll)
    }

    private fun marginParams(top: Int = 0) = LinearLayout.LayoutParams(-1, -2).apply { topMargin = top }

    private fun showEq() {
        val box = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(24, 8, 24, 8) }
        val tabs = Spinner(this)
        tabs.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, listOf("MIC 1", "MIC 2", "MUSIC"))
        box.addView(tabs)
        listOf("LOW", "MID", "HIGH").forEach { band ->
            box.addView(label(band, 14f, white, true))
            box.addView(SeekBar(this).apply { max = 24; progress = 12 })
        }
        AlertDialog.Builder(this).setTitle("EQUALIZER").setView(box).setPositiveButton("TUTUP", null).show()
    }

    private fun showFx() {
        val tabs = listOf("REVERB", "DELAY", "HARMONY")
        val settings = mapOf(
            "REVERB" to listOf("Room / Hall / Plate / Church", "Decay", "Pre-Delay", "Size", "Damping", "Diffusion", "Width", "Low Cut", "High Cut", "Wet / Dry", "Output Level"),
            "DELAY" to listOf("Stereo / Ping Pong / Slapback / Tape / Digital", "Time Left", "Time Right", "Feedback", "Filter", "Stereo Width", "Modulation", "Wet / Dry", "Output Level"),
            "HARMONY" to listOf("Natural / Pop / Duo / Trio / Octave / Choir", "Key", "Scale", "Pitch", "Harmony Voice", "Octave", "Detune", "Pan", "Mix", "Output Level")
        )
        val tab = Spinner(this)
        tab.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, tabs)
        val container = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(20, 8, 20, 8) }
        container.addView(tab)
        val controls = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        container.addView(controls)
        fun update(name: String) {
            controls.removeAllViews()
            settings[name]?.forEachIndexed { i, s ->
                controls.addView(label(s, 13f, white, true))
                if (i == 0) {
                    val preset = Spinner(this)
                    preset.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, s.split(" / "))
                    controls.addView(preset)
                } else controls.addView(SeekBar(this).apply { max = 100; progress = 50 })
            }
        }
        update("REVERB")
        tab.onItemSelectedListener = object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {}
            override fun onItemSelected(parent: android.widget.AdapterView<*>?, view: View?, position: Int, id: Long) { update(tabs[position]) }
        }
        AlertDialog.Builder(this).setTitle("FX PROCESSOR").setView(container).setPositiveButton("TUTUP", null).show()
    }
}
