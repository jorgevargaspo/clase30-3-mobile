package com.example.kmp_room.di
import com.example.kmp_room.dollar.presentation.viewmodel.DollarViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val presentationModule = module {
    singleOf(::DollarViewModel)
}