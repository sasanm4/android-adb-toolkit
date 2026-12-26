package com.sasanm.geekhelp

import android.app.Activity
import android.content.Context
import android.os.Bundle
import android.widget.CheckBox
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

/** Pre-send safety checklist with persisted progress (SharedPreferences). */
class ChecklistActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("geek-help", Context.MODE_PRIVATE)
        val progress = TextView(this).apply { textSize = 18f; setPadding(48, 24, 48, 8) }
        val layout = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        layout.addView(TextView(this).apply {
            text = "✅ Pre-send safety checklist"
            textSize = 24f
            setPadding(48, 48, 48, 8)
        })
        layout.addView(progress)
        fun refresh() {
            val done = SupportContent.checklist.indices.count { prefs.getBoolean("check-$it", false) }
            progress.text = "$done / ${SupportContent.checklist.size} complete" +
                if (done == SupportContent.checklist.size) " — ready, with a test send first." else ""
        }
        SupportContent.checklist.forEachIndexed { index, item ->
            layout.addView(CheckBox(this).apply {
                text = item
                textSize = 17f
                setPadding(48, 16, 48, 16)
                isChecked = prefs.getBoolean("check-$index", false)
                setOnCheckedChangeListener { _, checked ->
                    prefs.edit().putBoolean("check-$index", checked).apply()
                    refresh()
                }
            })
        }
        refresh()
        setContentView(ScrollView(this).apply { addView(layout) })
    }
}
