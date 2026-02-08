package com.example.logic.data.repository

import com.example.logic.domain.model.Food
import com.example.logic.domain.repository.FoodRepository

class FoodRepositoryImpl: FoodRepository {
    override suspend fun getFood(): List<Food> {  return listOf(
        Food("Яблоко", 52.0, 0.2, 14.0, 0.3),
        Food("Творог", 150.0, 5.0, 3.0, 18.0)
    )
    }
}