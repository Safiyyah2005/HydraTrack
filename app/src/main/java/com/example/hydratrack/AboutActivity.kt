package com.example.hydratrack

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity

class AboutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_about)

        // Find the GitHub TextView
        val tvGithub = findViewById<TextView>(R.id.tvGithub)

        // Open GitHub repository when clicked
        tvGithub.setOnClickListener {
            val githubUrl =
                "https://github.com/Safiyyah2005/HydraTrack"

            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse(githubUrl)
            )

            startActivity(intent)
        }

        // Back button
        val btnBack =
            findViewById<Button>(R.id.btnAboutBack)

        btnBack.setOnClickListener {
            finish()
        }
    }
}