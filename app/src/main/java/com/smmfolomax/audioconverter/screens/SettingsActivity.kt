package com.smmfolomax.audioconverter.screens

import android.content.SharedPreferences
import android.os.Bundle
import android.view.MenuItem
import android.widget.ArrayAdapter
import android.widget.CompoundButton
import android.widget.Spinner
import android.widget.Switch
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.smmfolomax.audioconverter.R
import com.smmfolomax.audioconverter.databinding.ActivitySettingsBinding

class SettingsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySettingsBinding
    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = getString(R.string.settings)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        sharedPreferences = getSharedPreferences("app_settings", MODE_PRIVATE)

        // Theme switch
        binding.switchDarkMode.isChecked = sharedPreferences.getBoolean("dark_mode", false)
        binding.switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            sharedPreferences.edit().putBoolean("dark_mode", isChecked).apply()
            AppCompatDelegate.setDefaultNightMode(
                if (isChecked) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO
            )
            Toast.makeText(this, getString(R.string.theme_updated), Toast.LENGTH_SHORT).show()
        }

        // Language spinner
        val languages = arrayOf(getString(R.string.arabic), getString(R.string.english))
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, languages)
        binding.spinnerLanguage.adapter = adapter
        binding.spinnerLanguage.setSelection(if (sharedPreferences.getBoolean("arabic", true)) 0 else 1)
        binding.spinnerLanguage.onItemSelectedListener = object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: android.widget.AdapterView<*>, view: android.view.View?, position: Int, id: Long) {
                sharedPreferences.edit().putBoolean("arabic", position == 0).apply()
                Toast.makeText(this@SettingsActivity, getString(R.string.language_updated), Toast.LENGTH_SHORT).show()
            }

            override fun onNothingSelected(parent: android.widget.AdapterView<*>) {}
        }

        // Quality spinner
        val qualities = arrayOf("64 kbps", "96 kbps", "128 kbps", "192 kbps", "256 kbps", "320 kbps")
        val qualityAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, qualities)
        binding.spinnerQuality.adapter = qualityAdapter
        binding.spinnerQuality.setSelection(sharedPreferences.getInt("quality_index", 2))
        binding.spinnerQuality.onItemSelectedListener = object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: android.widget.AdapterView<*>, view: android.view.View?, position: Int, id: Long) {
                sharedPreferences.edit().putInt("quality_index", position).apply()
            }

            override fun onNothingSelected(parent: android.widget.AdapterView<*>) {}
        }

        // Format spinner
        val formats = arrayOf("MP3", "AAC", "M4A", "WAV", "FLAC", "OPUS")
        val formatAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, formats)
        binding.spinnerFormat.adapter = formatAdapter
        binding.spinnerFormat.setSelection(sharedPreferences.getInt("format_index", 0))
        binding.spinnerFormat.onItemSelectedListener = object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: android.widget.AdapterView<*>, view: android.view.View?, position: Int, id: Long) {
                sharedPreferences.edit().putInt("format_index", position).apply()
            }

            override fun onNothingSelected(parent: android.widget.AdapterView<*>) {}
        }

        // Stereo switch
        binding.switchStereo.isChecked = sharedPreferences.getBoolean("stereo", true)
        binding.switchStereo.setOnCheckedChangeListener { _, isChecked ->
            sharedPreferences.edit().putBoolean("stereo", isChecked).apply()
        }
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
