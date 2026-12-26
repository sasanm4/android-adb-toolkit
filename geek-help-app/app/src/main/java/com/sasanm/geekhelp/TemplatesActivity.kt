package com.sasanm.geekhelp

import android.app.Activity
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

/** Ticket templates / macros with tap-to-copy. */
class TemplatesActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        layout.addView(TextView(this).apply {
            text = "💬 Support templates"
            textSize = 24f
            setPadding(48, 48, 48, 8)
        })
        layout.addView(TextView(this).apply {
            text = "Tap a template to copy it. Replace placeholders before sending."
            setPadding(48, 0, 48, 16)
        })
        SupportContent.templates.values.forEach { (title, body) ->
            layout.addView(Button(this).apply {
                text = "$title\n$body"
                isAllCaps = false
                textAlignment = Button.TEXT_ALIGNMENT_TEXT_START
                setPadding(48, 24, 48, 24)
                setOnClickListener {
                    val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                    clipboard.setPrimaryClip(ClipData.newPlainText(title, body))
                    Toast.makeText(this@TemplatesActivity, "Copied: $title", Toast.LENGTH_SHORT).show()
                }
            })
        }
        setContentView(ScrollView(this).apply { addView(layout) })
    }
}
