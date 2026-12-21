package com.tiston.automaticnumbersaver.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

// Shared WHERE clause for search(), countMatching() and searchIds().
const val CONTACT_FILTER =
    "(display_name LIKE :namePattern ESCAPE '\\' OR (:digits != '' AND phone_number LIKE '%' || :digits || '%'))"

@Dao
interface ContactDao {

    // Returns -1 when the phone number is already saved.
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insertIgnore(contact: ContactEntity): Long

    @Query("SELECT * FROM contacts WHERE id = :id LIMIT 1")
    fun findById(id: Long): ContactEntity?

    @Query("SELECT * FROM contacts WHERE phone_number = :phoneNumber LIMIT 1")
    fun findByPhone(phoneNumber: String): ContactEntity?

    @Update
    fun update(contact: ContactEntity): Int

    @Query("DELETE FROM contacts WHERE id = :id")
    fun deleteById(id: Long): Int

    @Query("SELECT COUNT(*) FROM contacts")
    fun count(): Int

    @Query("SELECT COUNT(*) FROM contacts WHERE serial_no = :serial")
    fun countBySerial(serial: Int): Int

    @Query("SELECT * FROM contacts WHERE $CONTACT_FILTER ORDER BY created_at DESC, id DESC LIMIT :limit OFFSET :offset")
    fun search(namePattern: String, digits: String, limit: Int, offset: Int): List<ContactEntity>

    @Query("SELECT COUNT(*) FROM contacts WHERE $CONTACT_FILTER")
    fun countMatching(namePattern: String, digits: String): Int

    @Query("SELECT id FROM contacts WHERE $CONTACT_FILTER ORDER BY created_at DESC, id DESC")
    fun searchIds(namePattern: String, digits: String): List<Long>

    @Query("SELECT * FROM contacts ORDER BY created_at ASC, id ASC")
    fun getAllOldestFirst(): List<ContactEntity>

    @Query("SELECT * FROM contacts WHERE id IN (:ids)")
    fun getByIds(ids: List<Long>): List<ContactEntity>
}
