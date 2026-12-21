package com.tiston.automaticnumbersaver.data

import androidx.room.Dao
import androidx.room.Query

@Dao
interface SettingsDao {

    @Query("SELECT * FROM settings WHERE id = 1")
    fun get(): SettingsEntity?

    @Query("UPDATE settings SET next_serial = :value WHERE id = 1")
    fun setNextSerial(value: Int)

    @Query("UPDATE settings SET last_call_log_checkpoint = :value WHERE id = 1")
    fun setCheckpoint(value: Long)
}
