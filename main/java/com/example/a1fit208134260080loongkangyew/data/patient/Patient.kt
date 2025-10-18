package com.example.a1fit208134260080loongkangyew.data.patient

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity (tableName = "patients")
data class Patient(
    @PrimaryKey
    val patientId : Int,

    val phoneNumber : Long,
    val name : String,
    val sex : String,
    val password : String?,
    val isRegister : Boolean,
    val totalScore: Float,
    val vegetablesScore: Float,
    val fruitsScore : Float,
    val grainsCerealsScore : Float,
    val wholeGrainsScore : Float,
    val meatAlternativesScore : Float,
    val dairyScore : Float,
    val waterScore : Float,
    val saturatedFatsScore : Float,
    val unsaturatedFatsScore : Float,
    val sodiumScore : Float,
    val sugarScore : Float,
    val alcoholScore : Float,
    val discretionaryFoodsScore : Float,
)