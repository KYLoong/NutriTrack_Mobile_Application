package com.example.a1fit208134260080loongkangyew.data.foodintake

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.example.a1fit208134260080loongkangyew.data.patient.Patient

@Entity (
    tableName = "food_intake",
    foreignKeys = [
        ForeignKey(
            entity = Patient::class,
            parentColumns = ["patientId"],
            childColumns = ["patientId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("patientId")]
)

data class FoodIntake(
    @PrimaryKey
    val foodIntakeId : Int,

    val patientId: Int,

    val fruits : Boolean,
    val vegetables : Boolean,
    val grains : Boolean,
    val redMeat : Boolean,
    val seafood : Boolean,
    val poultry : Boolean,
    val fish : Boolean,
    val eggs : Boolean,
    val nutsSeeds : Boolean,
    val selectedOption : String,
    val mealTime : String,
    val sleepTime : String,
    val wakeTime : String,
)