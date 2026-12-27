package com.smmfolomax.audioconverter.screens

import android.os.Bundle
import android.view.MenuItem
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.smmfolomax.audioconverter.R
import com.smmfolomax.audioconverter.databinding.ActivityLibraryBinding

class LibraryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLibraryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLibraryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = getString(R.string.library)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Sample library items (will be replaced with Room database data)
        val items = listOf(
            getString(R.string.no_converted_files),
            getString(R.string.convert_videos_first)
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, items)
        binding.listLibrary.adapter = adapter

        binding.listLibrary.onItemClickListener = { _, _, position, _ ->
            if (position == 0) {
                Toast.makeText(this, getString(R.string.no_converted_files_yet), Toast.LENGTH_SHORT).show()
            }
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
