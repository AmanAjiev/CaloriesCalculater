package com.example.logic.di

import com.example.logic.data.repository.FoodRepositoryImpl
import com.example.logic.domain.repository.FoodRepository
import com.example.logic.domain.usecase.FoodUseCase
import com.example.logic.presentation.FoodViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    single<FoodRepository> { FoodRepositoryImpl() }

    // UseCases (создаются каждый раз новые)
    factory { FoodUseCase(get()) }

    // ViewModels
    viewModel { FoodViewModel(get()) }
}