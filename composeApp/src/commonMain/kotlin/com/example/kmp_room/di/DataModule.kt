package com.example.kmp_room.di

import com.example.kmp_room.dollar.data.datasource.DollarLocalDataSource
import com.example.kmp_room.dollar.data.repository.DollarRepositoryImpl
import com.example.kmp_room.dollar.data.service.DbService
import com.example.kmp_room.dollar.domain.repository.DollarRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind

import org.koin.dsl.module

val dataModule = module {
  singleOf(::DollarRepositoryImpl).bind<DollarRepository>()
  singleOf(::DbService).bind<DollarLocalDataSource>()
}