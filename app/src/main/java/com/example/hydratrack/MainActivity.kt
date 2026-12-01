package com.example.hydratrack

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Toast
import com.example.hydratrack.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Open History page
        binding.btnHistory.setOnClickListener {
            val intent = android.content.Intent(
                this,
                HistoryActivity::class.java
            )
            startActivity(intent)
        }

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
            if (target == null || target <= 0 ||
            numberOfCups == null || numberOfCups <= 0) {

            Toast.makeText(
                this,
                "Please enter valid positive numbers.",
                Toast.LENGTH_SHORT
            ).show()
            return@setOnClickListener
        }

            // Get selected cup size
            val cupSize = binding.spCupSize.selectedItem
                .toString()
                .replace(" ml", "")
                .toInt()

            // Access SharedPreferences
            val prefs = getSharedPreferences(
                "HydraTrackPrefs",
                MODE_PRIVATE
            )
            // Get previous daily intake
            val previousIntake = prefs.getInt("totalIntake", 0)

            // Calculate new intake and cumulative total
            val newIntake = cupSize * numberOfCups
            val totalIntake = previousIntake + newIntake

            // Calculate remaining and progress
            val remaining = (target - totalIntake).coerceAtLeast(0)
            val progress = (totalIntake * 100.0) / target

            // Determine hydration status
            val status = when {
                progress < 50 -> "Low Progress"
                progress < 100 -> "In Progress"
                else -> "Target Achieved"
            }

            // Display results
            // Save the latest intake information
            prefs.edit().apply {
                putInt("dailyTarget", target)
                putInt("totalIntake", totalIntake)
                putString(
                    "latestRecord",
                    "Daily Target: $target ml\n" +
                            "New Intake: $newIntake ml\n" +
                            "Total Intake: $totalIntake ml\n" +
                            "Remaining: $remaining ml\n" +
                            "Progress: ${"%.1f".format(progress)}%\n" +
                            "Status: $status"
                )
                apply()
            }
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