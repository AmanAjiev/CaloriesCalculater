package com.example.logic.domain.repository

import com.example.logic.domain.model.Food

interface FoodRepository {
    suspend fun getFood(): List<Food>
}