package com.example.hydratrack

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONArray

class HistoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        val tvHistoryRecords =
            findViewById<TextView>(R.id.tvHistoryRecords)

        val prefs = getSharedPreferences(
            "HydraTrackPrefs",
            MODE_PRIVATE
        )

        // Retrieve all saved history records
        val history = JSONArray(
            prefs.getString("historyRecords", "[]")
        )

        if (history.length() > 0) {

            val historyText = StringBuilder()

            // Display records from newest to oldest
            for (i in history.length() - 1 downTo 0) {

                historyText.append("Record ${history.length() - i}\n")
                historyText.append(history.getString(i))
                historyText.append("\n\n--------------------\n\n")
            }

            tvHistoryRecords.text = historyText.toString()

        } else {

            tvHistoryRecords.text =
                "No saved records yet.\n\n" +
                        "Your water intake history will appear here."
        }

        // Back button
        val btnBack = findViewById<Button>(R.id.btnBack)

        btnBack.setOnClickListener {
            finish()
        }
    }
}