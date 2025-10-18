package com.example.a1fit208134260080loongkangyew.data.patient

import android.content.Context
import com.example.a1fit208134260080loongkangyew.data.NutriTrackDatabase
import kotlinx.coroutines.flow.Flow
import java.io.BufferedReader
import java.io.InputStreamReader

class PatientsRepository(context: Context) {
    private val patientsDao = NutriTrackDatabase.getDatabase(context).patientDao()

    suspend fun insertPatient(patient: Patient){
        val existing = patientsDao.getPatientsById(patient.patientId)
        if (existing == null) {
            patientsDao.insertPatient(patient)
        }
    }

    suspend fun getPatientById(patientId: Int): Patient?{
        return patientsDao.getPatientsById(patientId)
    }

    suspend fun registerPatient(patientId: Int, password: String) {
        patientsDao.registerPatient(patientId, password)
    }

    fun getAllPatients(): Flow<List<Patient>> = patientsDao.getAll()

    fun getRegisteredPatients(): Flow<List<Patient>> = patientsDao.getRegisteredPatients()

    fun getUnregisteredPatients(): Flow<List<Patient>> = patientsDao.getUnregisteredPatients()

    fun loadCSV(context: Context): MutableList<Patient> {
        val fileName = "NutriTrackData.csv"
        val patients = mutableListOf<Patient>()

        try {
            val inputStream = context.assets.open(fileName)
            val reader = BufferedReader(InputStreamReader(inputStream))

            reader.useLines { lines ->
                lines.drop(1).forEach { line ->
                    val values = line.split(",")
                    val phoneNumber = values[0].toLong()
                    val patientId = values[1].toInt()
                    val sex = values[2].trim()

                    val patient = Patient(
                        patientId = patientId,
                        phoneNumber = phoneNumber,
                        name = "Patient $patientId",
                        sex = sex,
                        password = null,
                        isRegister = false,
                        totalScore = parseFoodScore(values, sex, 3).toFloat(),
                        vegetablesScore = parseFoodScore(values, sex, 8).toFloat(),
                        fruitsScore = parseFoodScore(values, sex, 19).toFloat(),
                        grainsCerealsScore = parseFoodScore(values, sex, 29).toFloat(),
                        wholeGrainsScore = parseFoodScore(values, sex, 33).toFloat(),
                        meatAlternativesScore = parseFoodScore(values, sex, 36).toFloat(),
                        dairyScore = parseFoodScore(values, sex, 40).toFloat(),
                        waterScore = parseFoodScore(values, sex, 49).toFloat(),
                        saturatedFatsScore = parseFoodScore(values, sex, 60).toFloat(),
                        unsaturatedFatsScore = parseFoodScore(values, sex, 57).toFloat(),
                        sodiumScore = parseFoodScore(values, sex, 43).toFloat(),
                        sugarScore = parseFoodScore(values, sex, 54).toFloat(),
                        alcoholScore = parseFoodScore(values, sex, 56).toFloat(),
                        discretionaryFoodsScore = parseFoodScore(values, sex, 5).toFloat()
                    )
                    patients.add(patient)
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return patients
    }

    fun parseFoodScore(values: List<String>,sex: String, index: Int): String{
        var foodData = ""

        if(sex == "Male"){
          foodData = values[index].trim()
        } else {
            foodData = values[index + 1].trim()
        }

        return foodData
    }
}