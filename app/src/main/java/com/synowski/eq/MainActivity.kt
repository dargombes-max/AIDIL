package com.synowski.eq

import android.media.audiofx.Equalizer
import android.os.Bundle
import android.widget.Button
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private var equalizer: Equalizer? = null
    private val seekBars = mutableListOf<SeekBar>()
    private val labels = mutableListOf<TextView>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvStatus: TextView = findViewById(R.id.tvStatus)
        val btnBass: Button = findViewById(R.id.btnBass)
        val btnFlat: Button = findViewById(R.id.btnFlat)
        val btnTreble: Button = findViewById(R.id.btnTreble)
        val btnReset: Button = findViewById(R.id.btnReset)

        seekBars.add(findViewById(R.id.seek60))
        seekBars.add(findViewById(R.id.seek230))
        seekBars.add(findViewById(R.id.seek910))
        seekBars.add(findViewById(R.id.seek3600))
        seekBars.add(findViewById(R.id.seek14000))

        labels.add(findViewById(R.id.lbl60))
        labels.add(findViewById(R.id.lbl230))
        labels.add(findViewById(R.id.lbl910))
        labels.add(findViewById(R.id.lbl3600))
        labels.add(findViewById(R.id.lbl14000))

        try {
            equalizer = Equalizer(0, 0)
            equalizer?.enabled = true
            tvStatus.text = "EQ Aktif - 5 Band"
        } catch (e: Exception) {
            tvStatus.text = "EQ Preview Mode (Jalankan di HP)"
        }

        seekBars.forEachIndexed { index, seek ->
            seek.max = 30
            seek.progress = 15
            seek.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(s: SeekBar?, p: Int, fromUser: Boolean) {
                    val db = p - 15
                    labels[index].text = if (db >= 0) "+${db}dB" else "${db}dB"
                    try {
                        val range = equalizer?.getBandLevelRange()
                        if (range != null) {
                            val level = ((db * 100).coerceIn(range[0].toInt(), range[1].toInt())).toShort()
                            equalizer?.setBandLevel(index.toShort(), level)
                        }
                    } catch (e: Exception) {}
                }
                override fun onStartTrackingTouch(s: SeekBar?) {}
                override fun onStopTrackingTouch(s: SeekBar?) {}
            })
        }

        btnBass.setOnClickListener { setPreset(intArrayOf(25, 22, 18, 15, 15), "Bass Boost") }
        btnTreble.setOnClickListener { setPreset(intArrayOf(12, 14, 16, 22, 25), "Treble Boost") }
        btnFlat.setOnClickListener { setPreset(intArrayOf(15, 15, 15, 15, 15), "Flat") }
        btnReset.setOnClickListener {
            setPreset(intArrayOf(15, 15, 15, 15, 15), "Reset")
            Toast.makeText(this, "EQ Direset", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setPreset(values: IntArray, name: String) {
        values.forEachIndexed { i, v -> seekBars[i].progress = v }
        findViewById<TextView>(R.id.tvStatus).text = "Preset: $name"
    }

    override fun onDestroy() {
        super.onDestroy()
        try { equalizer?.release() } catch (e: Exception) {}
    }
}
