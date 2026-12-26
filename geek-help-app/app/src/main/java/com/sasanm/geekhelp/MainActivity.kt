package com.sasanm.geekhelp

import android.app.Activity
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.BatteryManager
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.os.StatFs
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

/**
 * Geek Help — dashboard + read-only device diagnostics for written support.
 * Collects nothing, sends nothing; owner copies/shares the report.
 */
class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val report = buildReport()
        val layout = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        layout.addView(TextView(this).apply {
            text = "🛟 Geek Help\nWritten Geek Help Delivered"
            textSize = 26f
            setPadding(48, 48, 48, 8)
        })
        layout.addView(Button(this).apply {
            text = "✅ Pre-send safety checklist"
            setOnClickListener { startActivity(Intent(this@MainActivity, ChecklistActivity::class.java)) }
        })
        layout.addView(Button(this).apply {
            text = "💬 Support templates / macros"
            setOnClickListener { startActivity(Intent(this@MainActivity, TemplatesActivity::class.java)) }
        })
        val addressInput = EditText(this).apply { hint = "Paste address/hash to check format locally" }
        val addressResult = TextView(this).apply { setPadding(48, 8, 48, 16) }
        layout.addView(addressInput)
        layout.addView(Button(this).apply {
            text = "Check address format"
            setOnClickListener { addressResult.text = SupportContent.checkAddressFormat(addressInput.text.toString()) }
        })
        layout.addView(addressResult)
        layout.addView(TextView(this).apply {
            text = report
            textSize = 16f
            setPadding(48, 24, 48, 24)
            setTextIsSelectable(true)
        })
        layout.addView(Button(this).apply {
            text = "Copy report"
            setOnClickListener {
                val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                clipboard.setPrimaryClip(ClipData.newPlainText("Geek Help report", report))
                Toast.makeText(this@MainActivity, "Report copied", Toast.LENGTH_SHORT).show()
            }
        })
        layout.addView(Button(this).apply {
            text = "Share report"
            setOnClickListener {
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_SUBJECT, "Geek Help device report")
                    putExtra(Intent.EXTRA_TEXT, report)
                }
                startActivity(Intent.createChooser(intent, "Share report"))
            }
        })
        setContentView(ScrollView(this).apply { addView(layout) })
    }

    private fun buildReport(): String {
        val battery = getSystemService(Context.BATTERY_SERVICE) as BatteryManager
        val level = battery.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY)
        val stat = StatFs(Environment.getDataDirectory().path)
        val freeGb = stat.availableBytes / 1_000_000_000.0
        val totalGb = stat.totalBytes / 1_000_000_000.0
        return """
            Geek Help — device report
            Manufacturer: ${Build.MANUFACTURER}
            Model: ${Build.MODEL}
            Android: ${Build.VERSION.RELEASE} (SDK ${Build.VERSION.SDK_INT})
            Build: ${Build.DISPLAY}
            Battery: $level%
            Storage: %.1f GB free of %.1f GB

            Review before sharing. Never share PINs, OTPs, passwords, or seed phrases.
        """.trimIndent().format(freeGb, totalGb)
    }
}
