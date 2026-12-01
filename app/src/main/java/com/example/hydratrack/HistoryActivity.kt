package com.example.hydratrack

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HistoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_history)

        // Find the History TextView
        val tvHistoryRecords =
            findViewById<TextView>(R.id.tvHistoryRecords)

        // Access saved data
        val prefs = getSharedPreferences(
            "HydraTrackPrefs",
            MODE_PRIVATE
        )

        // Retrieve the latest saved record
        val savedRecord = prefs.getString("latestRecord", null)

        // Display saved record
        if (savedRecord != null) {
            tvHistoryRecords.text = savedRecord
        } else {
            tvHistoryRecords.text =
                "No saved records yet.\n\nYour water intake history will appear here."
        }

        // Back button
        val btnBack = findViewById<Button>(R.id.btnBack)

        btnBack.setOnClickListener {
            finish()
        }
    }
}