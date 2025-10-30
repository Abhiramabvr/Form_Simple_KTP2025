package com.bvr.prak077

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface KtpDao {
    @Insert
    suspend fun insert(ktp: Ktp)

    @Query("SELECT * FROM ktp")
    suspend fun getAllKtp(): List<Ktp>
}
