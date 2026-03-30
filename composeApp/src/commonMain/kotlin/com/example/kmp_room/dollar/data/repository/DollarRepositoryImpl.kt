package com.example.kmp_room.dollar.data.repository

import com.example.kmp_room.dollar.data.datasource.DollarLocalDataSource
import com.example.kmp_room.dollar.data.mapper.toEntity
import com.example.kmp_room.dollar.data.mapper.toModel
import com.example.kmp_room.dollar.domain.model.DollarModel
import com.example.kmp_room.dollar.domain.repository.DollarRepository

class DollarRepositoryImpl(
    val localDataSource: DollarLocalDataSource
): DollarRepository {
    override suspend fun save(model: DollarModel) {
        localDataSource.save(model.toEntity())
    }

    override suspend fun getList(): List<DollarModel> {
        return localDataSource.list().map {
            it.toModel()
        }
    }
}