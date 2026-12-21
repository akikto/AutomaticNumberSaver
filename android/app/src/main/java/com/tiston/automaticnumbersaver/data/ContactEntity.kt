package com.tiston.automaticnumbersaver.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "contacts",
    indices = [Index(value = ["phone_number"], unique = true)]
)
data class ContactEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    @ColumnInfo(name = "phone_number")
    val phoneNumber: String,

    @ColumnInfo(name = "display_name")
    val displayName: String,

    @ColumnInfo(name = "is_custom_name")
    val isCustomName: Boolean = false,

    @ColumnInfo(name = "serial_no")
    val serialNo: Int? = null,

    @ColumnInfo(name = "created_at")
    val createdAt: Long
)
