package com.example.a1fit208134260080loongkangyew.data.GenAI

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface NutriCoachTipsDao {
    @Insert
    suspend fun insertTip(tip: NutriCoachTip)

    @Query("SELECT * FROM nutriCoachTips ORDER BY id DESC")
    fun getAllTips(): Flow<List<NutriCoachTip>>
}