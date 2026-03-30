package com.example.kmp_room.di

import com.example.kmp_room.dollar.domain.usecase.CreateDollarUseCase
import com.example.kmp_room.dollar.domain.usecase.GetDollarListUsecase
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val domainModule = module {
    singleOf(::GetDollarListUsecase)
    singleOf(::CreateDollarUseCase)
}