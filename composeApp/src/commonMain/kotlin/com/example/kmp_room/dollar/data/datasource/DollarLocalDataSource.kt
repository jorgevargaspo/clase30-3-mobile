package com.example.kmp_room.dollar.data.datasource

import com.example.kmp_room.dollar.data.entity.DollarEntity

interface DollarLocalDataSource {
    suspend fun save(entity: DollarEntity)
    suspend fun list() : List<DollarEntity>
}