package com.example.a1fit208134260080loongkangyew.data.foodintake

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FoodIntakeDao {
    @Query("SELECT * FROM food_intake WHERE patientId = :patientId")
    fun getFoodIntakeByPatientId(patientId: Int): Flow<FoodIntake>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFoodIntake(foodIntake: FoodIntake)
}