package com.example.a1fit208134260080loongkangyew.data.GenAI

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import com.example.a1fit208134260080loongkangyew.BuildConfig
import com.example.a1fit208134260080loongkangyew.data.network.APIService
import com.example.a1fit208134260080loongkangyew.data.patient.Patient
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import kotlinx.coroutines.flow.Flow

class GenAIViewModel(context: Context) : ViewModel() {
    private val _uiState: MutableStateFlow<UiState> =
        MutableStateFlow(UiState.Initial)

    val uiState: StateFlow<UiState> =
        _uiState.asStateFlow()

    private val generativeModel = GenerativeModel(
        modelName = "gemini-1.5-flash",
        apiKey = BuildConfig.apiKeySafe
    )

    val repository = NutriCoachTipsRepository(context= context)

    val allTips: Flow<List<NutriCoachTip>> = repository.getAllTips()

    val _fruitData = MutableStateFlow(FruitData())
    val fruitData: StateFlow<FruitData> = _fruitData.asStateFlow()
    val apiService = APIService.create()

    fun sendPrompt(prompt: String) {
        _uiState.value = UiState.Loading

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = generativeModel.generateContent(
                    content {
                        text(prompt)
                    }
                )
                response.text?.let { outputContent ->
                    _uiState.value = UiState.Success(outputContent)

                    repository.insertTip(
                        NutriCoachTip(
                            message = outputContent,
                        )
                    )
                    Log.d("GenAIViewModel", "Inserted Tip to DB")
                }
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Something unexpected happened.")
            }
        }
    }

    fun getFruitByName(name: String) {
        viewModelScope.launch {
            val response = apiService.getFruitByName(name.lowercase())
            _fruitData.value = FruitData(
                name = response.name,
                family = response.family,
                calories = response.nutritions.calories,
                fat = response.nutritions.fat,
                sugar = response.nutritions.sugar,
                carbohydrates = response.nutritions.carbohydrates,
                protein = response.nutritions.protein
            )
        }
    }

    fun analyzePatientData(patients: List<Patient>) {
        _uiState.value = UiState.Loading

        val patientsData = patients.joinToString("\n") { patient ->
            "Name: ${patient.name}, Sex: ${patient.sex}, HEIFA Score: ${patient.totalScore}, " +
                    "Vegetables: ${patient.vegetablesScore}, Fruits: ${patient.fruitsScore}," +
                    " Grains: ${patient.grainsCerealsScore}, WholeGrains: ${patient.wholeGrainsScore}," +
                    " Water: ${patient.waterScore}"
        }


        val prompt = "Analysis and find the data patterns from the dataset, summarise 3 interesting pattern for me. $patientsData"

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = generativeModel.generateContent(content { text(prompt) })
                val patterns = response.text ?: "No patterns from the dataset."
                _uiState.value = UiState.Success(patterns)
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Error analyzing data.")
            }
        }
    }

    class GenAIViewModelFactory(context: Context) : ViewModelProvider.Factory {
        private val context = context.applicationContext
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return GenAIViewModel(context) as T
        }
    }
}