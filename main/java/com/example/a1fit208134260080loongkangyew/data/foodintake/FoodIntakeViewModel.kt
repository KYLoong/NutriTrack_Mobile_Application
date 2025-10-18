package com.example.a1fit208134260080loongkangyew.data.foodintake

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FoodIntakeViewModel(context: Context) : ViewModel() {
    val repository = FoodIntakeRepository(context = context)
    val _foodIntake = MutableStateFlow<FoodIntake?>(null)
    val foodIntake: StateFlow<FoodIntake?> = _foodIntake

    fun insertFoodIntake(foodIntake: FoodIntake) {
        viewModelScope.launch {
            repository.insertFoodIntake(foodIntake)
        }
    }

    fun getFoodIntakeById(patientId: Int) {
        viewModelScope.launch {
            repository.getFoodIntakeById(patientId).collect {
                _foodIntake.value = it
            }
        }
    }

    class FoodIntakeViewModelFactory(context: Context) : ViewModelProvider.Factory{
        private val context = context.applicationContext
        override fun <T : ViewModel> create (modelClass: Class<T>): T =
            FoodIntakeViewModel(context) as T
    }
}