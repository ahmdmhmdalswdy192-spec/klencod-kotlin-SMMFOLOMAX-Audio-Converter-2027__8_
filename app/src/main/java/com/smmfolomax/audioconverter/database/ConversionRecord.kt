package com.smmfolomax.audioconverter.database

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "conversion_records")
data class ConversionRecord(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val inputFileName: String,
    val inputFilePath: String,
    val outputFileName: String,
    val outputFilePath: String,
    val format: String,
    val bitrate: String,
    val duration: Long,
    val fileSize: Long,
    val createdAt: Date = Date()
)
