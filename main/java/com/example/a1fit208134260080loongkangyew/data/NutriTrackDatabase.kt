package com.example.a1fit208134260080loongkangyew.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.a1fit208134260080loongkangyew.data.GenAI.NutriCoachTip
import com.example.a1fit208134260080loongkangyew.data.GenAI.NutriCoachTipsDao
import com.example.a1fit208134260080loongkangyew.data.foodintake.FoodIntake
import com.example.a1fit208134260080loongkangyew.data.foodintake.FoodIntakeDao
import com.example.a1fit208134260080loongkangyew.data.patient.Patient
import com.example.a1fit208134260080loongkangyew.data.patient.PatientDao

@Database(entities = [Patient::class, FoodIntake::class, NutriCoachTip::class], version = 4, exportSchema = false)
abstract class NutriTrackDatabase : RoomDatabase (){
    abstract fun patientDao() : PatientDao
    abstract fun foodIntakeDao() : FoodIntakeDao
    abstract fun nutriCoachTipDao() : NutriCoachTipsDao

    companion object{
        @Volatile
        private var Instance: NutriTrackDatabase? = null

        fun getDatabase(context: Context): NutriTrackDatabase{
            return Instance ?: synchronized(this){
                Room.databaseBuilder(context, NutriTrackDatabase::class.java,"nutritrack_database")
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { Instance = it }
            }
        }
    }
}

