package com.example.logic.presentation

import android.widget.Toast
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.logic.domain.model.Food
import com.example.logic.domain.usecase.FoodUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class FoodViewModel(private val foodUseCase: FoodUseCase): ViewModel() {
    private val _food = MutableStateFlow<List<Food>>(emptyList())
    val food = _food.asStateFlow()

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            try {
                val food = foodUseCase.getFood()
                _food.value = food
            } catch(e: Exception){
            }
        }

    }
}