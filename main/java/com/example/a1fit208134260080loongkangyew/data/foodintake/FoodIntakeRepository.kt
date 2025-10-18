package com.example.a1fit208134260080loongkangyew.data.foodintake

import android.content.Context
import com.example.a1fit208134260080loongkangyew.data.NutriTrackDatabase
import kotlinx.coroutines.flow.Flow

class FoodIntakeRepository(context: Context) {
    private val foodIntakeDao = NutriTrackDatabase.getDatabase(context).foodIntakeDao()

    fun getFoodIntakeById(patientId: Int): Flow<FoodIntake> {
        return foodIntakeDao.getFoodIntakeByPatientId(patientId)
    }

    suspend fun insertFoodIntake(foodIntake: FoodIntake) {
        foodIntakeDao.insertFoodIntake(foodIntake)
    }
}