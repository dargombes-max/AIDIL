
package com.synowski.eq

import android.os.Bundle
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val txtStatus = findViewById<TextView>(R.id.txtStatus)
        val seekBass = findViewById<SeekBar>(R.id.seekBass)
        val seekMid = findViewById<SeekBar>(R.id.seekMid)
        val seekTreble = findViewById<SeekBar>(R.id.seekTreble)

        val listener = object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(s: SeekBar?, p: Int, f: Boolean) {
                txtStatus.text = "BASS: ${seekBass.progress} MID: ${seekMid.progress} TREBLE: ${seekTreble.progress}"
            }
            override fun onStartTrackingTouch(s: SeekBar?) {}
            override fun onStopTrackingTouch(s: SeekBar?) {
                Toast.makeText(this@MainActivity, "EQ Diubah", Toast.LENGTH_SHORT).show()
            }
        }
        seekBass.setOnSeekBarChangeListener(listener)
        seekMid.setOnSeekBarChangeListener(listener)
        seekTreble.setOnSeekBarChangeListener(listener)
    }
}
