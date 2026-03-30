package com.example.kmp_room.dollar.data.service

import com.example.kmp_room.dollar.data.dao.DollarDao
import com.example.kmp_room.dollar.data.datasource.DollarLocalDataSource
import com.example.kmp_room.dollar.data.entity.DollarEntity

class DbService(val dollarDao: DollarDao): DollarLocalDataSource {
    override suspend fun save(entity: DollarEntity) {
        dollarDao.insert(entity)
    }

    override suspend fun list(): List<DollarEntity> {
        return dollarDao.getList()
    }
}