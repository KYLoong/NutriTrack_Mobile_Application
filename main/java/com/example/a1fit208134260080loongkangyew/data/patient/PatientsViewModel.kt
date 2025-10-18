package com.example.a1fit208134260080loongkangyew.data.patient

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import kotlinx.coroutines.flow.Flow
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.launch
import java.io.BufferedReader
import java.io.InputStreamReader

class PatientsViewModel(context: Context) : ViewModel() {
    val repository = PatientsRepository(context= context)
    val allPatient: Flow<List<Patient>> = repository.getAllPatients()
    val registeredPatients = repository.getRegisteredPatients()
    val UnregisteredPatients = repository.getUnregisteredPatients()
    val _patient = MutableStateFlow<Patient?>(null)
    val patient: StateFlow<Patient?> = _patient

    init {
        viewModelScope.launch {
            loadCSV(context)
        }
    }

    suspend fun insert(patient: Patient) = repository.insertPatient(patient)

    suspend fun getPatientById(patientId: Int): Patient? {
        return repository.getPatientById(patientId)
    }

    fun fetchPatientById(patientId: Int) {
        viewModelScope.launch {
            _patient.value = repository.getPatientById(patientId)
        }
    }

    fun registerPatient(patientId: Int, password: String) {
        viewModelScope.launch {
            repository.registerPatient(patientId, password)
        }
    }

    fun loadCSV(context: Context) {
        viewModelScope.launch {
            val patients = repository.loadCSV(context)
            for(patient in patients){
                insert(patient)
            }
        }
    }

    class PatientsViewModelFactory(context: Context) : ViewModelProvider.Factory{
        private val context = context.applicationContext
        override fun <T : ViewModel> create (modelClass: Class<T>): T =
            PatientsViewModel(context) as T
    }
}