package com.tiston.automaticnumbersaver.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

// Single-row table. The row always has id = 1.
@Entity(tableName = "settings")
data class SettingsEntity(
    @PrimaryKey
    val id: Int = 1,

    @ColumnInfo(name = "next_serial")
    val nextSerial: Int = 1,

    @ColumnInfo(name = "last_call_log_checkpoint")
    val lastCallLogCheckpoint: Long = 0
)
