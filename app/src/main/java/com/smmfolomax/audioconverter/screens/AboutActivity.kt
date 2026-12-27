package com.smmfolomax.audioconverter.screens

import android.os.Bundle
import android.view.MenuItem
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.smmfolomax.audioconverter.R
import com.smmfolomax.audioconverter.databinding.ActivityAboutBinding

class AboutActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAboutBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAboutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = getString(R.string.about)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Set developer info
        binding.tvAppName.text = getString(R.string.app_name)
        binding.tvVersion.text = "2027 Edition"
        binding.tvDeveloper.text = "King Ahmed (الكنج أحمد)"
        binding.tvOwner.text = "SMMFOLOMAX"
        binding.tvCopyright.text = getString(R.string.copyright_text)
        binding.tvTagline.text = getString(R.string.developed_by)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return if (item.itemId == android.R.id.home) {
            onBackPressed()
            true
        } else {
            super.onOptionsItemSelected(item)
        }
    }
}
