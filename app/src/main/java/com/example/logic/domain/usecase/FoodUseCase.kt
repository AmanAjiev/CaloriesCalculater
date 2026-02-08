package com.example.logic.domain.usecase

import com.example.logic.data.model.FoodDto
import com.example.logic.domain.model.Food
import com.example.logic.domain.repository.FoodRepository

class FoodUseCase(private val foodRepository: FoodRepository) {

    suspend fun getFood(): List<Food>{
        return foodRepository.getFood()
    }

}