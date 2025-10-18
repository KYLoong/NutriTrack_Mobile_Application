package com.example.a1fit208134260080loongkangyew.data.GenAI

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "nutriCoachTips")
data class NutriCoachTip(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val message: String,
)
