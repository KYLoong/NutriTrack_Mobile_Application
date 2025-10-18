package com.example.a1fit208134260080loongkangyew.data.patient

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow


@Dao
interface PatientDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPatient(patient: Patient)

    @Query("SELECT * FROM patients WHERE patientId = :patientId")
    suspend fun getPatientsById(patientId: Int): Patient?

    @Query("SELECT * FROM patients")
    fun getAll(): Flow<List<Patient>>

    @Query("SELECT * FROM patients WHERE password IS NOT NULL")
    fun getRegisteredPatients(): Flow<List<Patient>>

    @Query("SELECT * FROM patients WHERE password IS NULL")
    fun getUnregisteredPatients(): Flow<List<Patient>>

    @Query("UPDATE patients SET password = :password WHERE patientId = :patientId")
    suspend fun registerPatient(patientId: Int, password: String)

}