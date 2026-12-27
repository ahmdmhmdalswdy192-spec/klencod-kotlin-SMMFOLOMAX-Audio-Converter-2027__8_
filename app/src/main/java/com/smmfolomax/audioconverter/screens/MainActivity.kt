package com.smmfolomax.audioconverter.screens

import android.Manifest
import android.app.Activity
import android.app.ActivityOptions
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.view.WindowCompat
import com.smmfolomax.audioconverter.R
import com.smmfolomax.audioconverter.databinding.ActivityMainBinding
import com.smmfolomax.audioconverter.services.ConversionService
import com.smmfolomax.audioconverter.utils.FilePickerHelper
import com.smmfolomax.audioconverter.utils.PermissionHelper
import java.io.File

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val selectedFiles = mutableListOf<Uri>()
    private val filePickerHelper = FilePickerHelper()
    private val permissionHelper = PermissionHelper(this)

    private var totalProgress: Float = 0f
    private var completedTasks = 0
    private var totalTasks = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Edge-to-edge
        WindowCompat.setDecorFitsSystemWindows(window, false)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup UI
        setupToolbar()
        setupButtons()
        setupFileList()
        setupProgressUI()

        // Check permissions
        permissionHelper.requestStoragePermissions()

        // Load settings
        loadSettings()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = getString(R.string.app_name)
    }

    private fun setupButtons() {
        binding.btnSelectVideo.setOnClickListener {
            filePickerHelper.pickVideo(this)
        }

        binding.btnSelectMultiple.setOnClickListener {
            filePickerHelper.pickMultipleVideos(this)
        }

        binding.btnStartConversion.setOnClickListener {
            if (selectedFiles.isEmpty()) {
                Toast.makeText(this, getString(R.string.please_select_video), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            startConversion()
        }

        binding.btnClear.setOnClickListener {
            clearSelection()
        }
    }

    private fun setupFileList() {
        // Initialize empty
        updateFileListUI()
    }

    private fun setupProgressUI() {
        binding.progressBar.max = 100
        binding.progressBar.progress = 0
        binding.tvProgress.text = "0%"
        binding.tvStatus.text = getString(R.string.ready)
    }

    private fun loadSettings() {
        // Load user preferences (theme, quality, format, etc.)
        // Will be implemented with DataStore/SharedPreferences
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_library -> {
                startActivity(Intent(this, LibraryActivity::class.java))
                true
            }
            R.id.menu_settings -> {
                startActivity(Intent(this, SettingsActivity::class.java))
                true
            }
            R.id.menu_about -> {
                startActivity(Intent(this, AboutActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        permissionHelper.onRequestPermissionsResult(requestCode, permissions, grantResults)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        when (requestCode) {
            FilePickerHelper.REQUEST_PICK_VIDEO -> {
                if (resultCode == Activity.RESULT_OK && data != null) {
                    data.data?.let { uri ->
                        addSelectedFile(uri)
                    }
                }
            }
            FilePickerHelper.REQUEST_PICK_MULTIPLE_VIDEOS -> {
                if (resultCode == Activity.RESULT_OK && data != null) {
                    data.clipData?.let { clipData ->
                        for (i in 0 until clipData.itemCount) {
                            clipData.getItemAt(i)?.uri?.let { uri ->
                                addSelectedFile(uri)
                            }
                        }
                    } ?: run {
                        data.data?.let { uri ->
                            addSelectedFile(uri)
                        }
                    }
                }
            }
        }
    }

    private fun addSelectedFile(uri: Uri) {
        if (!selectedFiles.contains(uri)) {
            selectedFiles.add(uri)
            updateFileListUI()
        }
    }

    private fun clearSelection() {
        selectedFiles.clear()
        updateFileListUI()
    }

    private fun updateFileListUI() {
        binding.fileListContainer.removeAllViews()

        if (selectedFiles.isEmpty()) {
            binding.tvNoFiles.visibility = android.view.View.VISIBLE
            binding.btnStartConversion.isEnabled = false
            return
        }

        binding.tvNoFiles.visibility = android.view.View.GONE
        binding.btnStartConversion.isEnabled = true

        for (uri in selectedFiles) {
            val fileName = FilePickerHelper.getFileName(this, uri) ?: "Unknown"
            val fileSize = FilePickerHelper.getFileSize(this, uri)

            val itemView = TextView(this)
            itemView.text = "$fileName\n${formatFileSize(fileSize)}"
            itemView.setPadding(16, 12, 16, 12)
            itemView.setTextSize(14f)
            itemView.setTextColor(ContextCompat.getColor(this, android.R.color.black))
            itemView.setBackgroundResource(R.drawable.item_background)

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            params.setMargins(0, 0, 0, 8)
            itemView.layoutParams = params

            binding.fileListContainer.addView(itemView)
        }
    }

    private fun startConversion() {
        totalTasks = selectedFiles.size
        completedTasks = 0
        totalProgress = 0f

        binding.progressBar.progress = 0
        binding.tvProgress.text = "0%"
        binding.tvStatus.text = getString(R.string.converting)

        // Start foreground service for conversion
        val intent = Intent(this, ConversionService::class.java).apply {
            action = ConversionService.ACTION_START_CONVERSION
            putParcelableArrayListExtra("video_uris", selectedFiles as ArrayList<Uri>)
        }
        ContextCompat.startForegroundService(this, intent)

        Toast.makeText(this, getString(R.string.conversion_started), Toast.LENGTH_SHORT).show()
    }

    private fun formatFileSize(bytes: Long): String {
        return when {
            bytes < 1024 -> "$bytes B"
            bytes < 1024 * 1024 -> "%.2f KB".format(bytes / 1024f)
            bytes < 1024L * 1024 * 1024 -> "%.2f MB".format(bytes / (1024f * 1024f))
            else -> "%.2f GB".format(bytes / (1024f * 1024f * 1024f))
        }
    }

    // Callback from ConversionService
    fun onConversionProgress(fileIndex: Int, progress: Int, status: String) {
        completedTasks = fileIndex
        val individualProgress = progress / 100f
        totalProgress = ((completedTasks + individualProgress) / totalTasks) * 100f

        binding.progressBar.progress = totalProgress.toInt()
        binding.tvProgress.text = "%.0f%%".format(totalProgress)
        binding.tvStatus.text = status
    }

    fun onConversionComplete(success: Boolean, message: String) {
        binding.progressBar.progress = 100
        binding.tvProgress.text = "100%"
        binding.tvStatus.text = if (success) getString(R.string.conversion_complete) else message

        Toast.makeText(this, message, Toast.LENGTH_LONG).show()

        // Refresh library if open
        // Could send broadcast to LibraryActivity
    }
}