package com.example.hydratrack

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.hydratrack.databinding.ActivityMainBinding
import org.json.JSONArray
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val prefs = getSharedPreferences(
            "HydraTrackPrefs",
            MODE_PRIVATE
        )

        // Open History page
        binding.btnHistory.setOnClickListener {
            val intent = android.content.Intent(
                this,
                HistoryActivity::class.java
            )
            startActivity(intent)
        }

        // Open About page
        binding.btnAbout.setOnClickListener {
            val intent = android.content.Intent(
                this,
                AboutActivity::class.java
            )
            startActivity(intent)
        }

        // Reset daily water intake
        binding.btnReset.setOnClickListener {

            prefs.edit().apply {
                putInt("totalIntake", 0)
                remove("latestRecord")
                apply()
            }

            binding.tvTotalIntake.text = "Total Intake: 0 ml"
            binding.tvRemaining.text = "Remaining: 0 ml"
            binding.tvProgress.text = "Progress: 0.0%"
            binding.tvStatus.text = "Status: Not Started"

            Toast.makeText(
                this,
                "Daily intake has been reset!",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Share daily water intake progress
        binding.btnShare.setOnClickListener {

            val savedRecord = prefs.getString("latestRecord", null)

            if (savedRecord == null) {

                Toast.makeText(
                    this,
                    "Please calculate your water intake first!",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val shareIntent = android.content.Intent(
                    android.content.Intent.ACTION_SEND
                )

                shareIntent.type = "text/plain"

                shareIntent.putExtra(
                    android.content.Intent.EXTRA_TEXT,
                    "My HydraTrack Daily Water Intake Progress\n\n" +
                            "$savedRecord\n\nTracked with HydraTrack!"
                )

                startActivity(
                    android.content.Intent.createChooser(
                        shareIntent,
                        "Share My Progress"
                    )
                )
            }
        }

        // Calculate water intake
        binding.btnCalculate.setOnClickListener {

            val targetText = binding.etDailyTarget.text.toString()
            val cupsText = binding.etNumberOfCups.text.toString()

            // Check for empty inputs
            if (targetText.isEmpty() || cupsText.isEmpty()) {

                Toast.makeText(
                    this,
                    "Please fill in all fields.",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            // Convert inputs into numbers
            val target = targetText.toIntOrNull()
            val numberOfCups = cupsText.toIntOrNull()

            // Validate inputs
            if (target == null || target !in 1..10000) {

                Toast.makeText(
                    this,
                    "Daily target must be between 1 and 10000 ml.",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            if (numberOfCups == null || numberOfCups !in 1..50) {

                Toast.makeText(
                    this,
                    "Number of cups must be between 1 and 50.",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            // Get selected cup size
val cupSize = binding.spCupSize.selectedItem
    .toString()
    .replace(" ml", "")
    .toInt()

// Get previous daily intake
val previousIntake = prefs.getInt("totalIntake", 0)

// Calculate new intake and cumulative total
            val newIntake = cupSize.toLong() * numberOfCups.toLong()
            val totalIntake = previousIntake.toLong() + newIntake

            if (totalIntake > 100000L) {

                Toast.makeText(
                    this,
                    "Total intake cannot exceed 100000 ml.",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }
            val newIntakeValue = newIntake.toInt()
            val totalIntakeValue = totalIntake.toInt()

// Calculate remaining and progress
val remaining = (target - totalIntake).coerceAtLeast(0)
val progress = (totalIntake * 100.0) / target

// Determine hydration status
val status = when {
    progress < 50 -> "Low Progress"
    progress < 100 -> "In Progress"
    else -> "Target Achieved"
}

// Get current date and time
            val currentDateTime = Date()

            val dateFormat = SimpleDateFormat(
                "dd MMMM yyyy",
                Locale.getDefault()
            )

            val timeFormat = SimpleDateFormat(
                "hh:mm a",
                Locale.getDefault()
            )

            val currentDate = dateFormat.format(currentDateTime)
            val currentTime = timeFormat.format(currentDateTime)

// Create a record
            val record =
                "Date: $currentDate\n" +
                        "Time: $currentTime\n" +
                        "Daily Target: $target ml\n" +
                        "New Intake: $newIntake ml\n" +
                        "Total Intake: $totalIntake ml\n" +
                        "Remaining: $remaining ml\n" +
                        "Progress: ${"%.1f".format(progress)}%\n" +
                        "Status: $status"

// Save the record in history
val history = JSONArray(
    prefs.getString("historyRecords", "[]")
)

history.put(record)

// Save current progress and history
prefs.edit().apply {
    putInt("dailyTarget", target)
    putInt("totalIntake", totalIntakeValue)
    putString("latestRecord", record)
    putString("historyRecords", history.toString())
    apply()
}

// Display results
binding.tvTotalIntake.text =
"Total Intake: $totalIntake ml"

binding.tvRemaining.text =
"Remaining: $remaining ml"

binding.tvProgress.text =
"Progress: ${"%.1f".format(progress)}%"

binding.tvStatus.text =
"Status: $status"
}
}
}