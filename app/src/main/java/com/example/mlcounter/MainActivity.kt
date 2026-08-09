package com.example.mlcounter

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.*
import android.text.Editable
import android.text.TextWatcher

data class Hero(
    val name: String,
    val role: String,
    val counters: String,
    val items: String,
    val build: String
)

class MainActivity : Activity() {
    private val heroes = listOf(
        Hero("Hirara","Fighter",
            "Minsitthar, Khufra, Phoveus",
            "Dominance Ice, Antique Cuirass, Sea Halberd",
            "War Axe • Hunter Strike • Queen's Wings • Immortality"),
        Hero("Fanny","Assassin",
            "Khufra, Franco, Saber",
            "Antique Cuirass, Dominance Ice",
            "Tough Boots • Hunter Strike • Malefic Roar • Immortality"),
        Hero("Miya","Marksman",
            "Saber, Natalia, Lolita",
            "Blade Armor, Dominance Ice",
            "Swift Boots • Berserker's Fury • Windtalker • Malefic Roar"),
        Hero("Esmeralda","Mage/Tank",
            "Dyrroth, Baxia, Lunox",
            "Sea Halberd, Divine Glaive",
            "Tough Boots • Enchanted Talisman • Holy Crystal • Divine Glaive"),
        Hero("Lancelot","Assassin",
            "Khufra, Minsitthar, Saber",
            "Dominance Ice, Antique Cuirass",
            "Ice Retribution • Hunter Strike • Malefic Roar • Immortality"),
        Hero("Alpha","Fighter",
            "Baxia, Karrie, Valir",
            "Sea Halberd, Necklace of Durance",
            "Tough Boots • War Axe • Queen's Wings • Immortality")
    )

    private lateinit var list: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        buildUi()
        showHeroes(heroes)
    }

    private fun buildUi() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(16,17,20))
            setPadding(28, 32, 28, 20)
        }

        val title = TextView(this).apply {
            text = "ML COUNTER GUIDE"
            textSize = 24f
            setTextColor(Color.WHITE)
            setTypeface(null, Typeface.BOLD)
        }
        root.addView(title)

        val sub = TextView(this).apply {
            text = "Hero counter • Item counter • Build"
            textSize = 14f
            setTextColor(Color.LTGRAY)
            setPadding(0, 4, 0, 18)
        }
        root.addView(sub)

        val search = EditText(this).apply {
            hint = "Cari hero..."
            setHintTextColor(Color.GRAY)
            setTextColor(Color.WHITE)
            setSingleLine(true)
            setPadding(22, 0, 22, 0)
            setBackgroundColor(Color.rgb(32,34,39))
        }
        root.addView(search, LinearLayout.LayoutParams(-1, 56))

        val tabs = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(0, 14, 0, 10)
        }
        list = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        val scroll = ScrollView(this)
        scroll.addView(list)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        search.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, st: Int, c: Int, a: Int) {}
            override fun onTextChanged(s: CharSequence?, st: Int, b: Int, c: Int) {
                val q = s.toString().trim().lowercase()
                showHeroes(heroes.filter { it.name.lowercase().contains(q) || it.role.lowercase().contains(q) })
            }
            override fun afterTextChanged(e: Editable?) {}
        })

        setContentView(root)
    }

    private fun showHeroes(data: List<Hero>) {
        list.removeAllViews()
        if (data.isEmpty()) {
            val empty = TextView(this).apply {
                text = "Hero tidak ditemukan."
                textSize = 16f
                setTextColor(Color.LTGRAY)
                setPadding(8, 30, 8, 30)
            }
            list.addView(empty)
            return
        }

        data.forEach { h ->
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(22, 18, 22, 18)
                setBackgroundColor(Color.rgb(27,29,34))
            }

            val name = TextView(this).apply {
                text = "${h.name}  •  ${h.role}"
                textSize = 19f
                setTextColor(Color.rgb(255,193,7))
                setTypeface(null, Typeface.BOLD)
            }
            card.addView(name)

            addInfo(card, "COUNTER HERO", h.counters)
            addInfo(card, "COUNTER ITEM", h.items)
            addInfo(card, "BUILD", h.build)

            val lp = LinearLayout.LayoutParams(-1, -2)
            lp.setMargins(0, 0, 0, 14)
            list.addView(card, lp)
        }
    }

    private fun addInfo(parent: LinearLayout, label: String, value: String) {
        val tv = TextView(this).apply {
            text = "$label\n$value"
            textSize = 14f
            setTextColor(Color.WHITE)
            setPadding(0, 12, 0, 0)
        }
        parent.addView(tv)
    }
}
