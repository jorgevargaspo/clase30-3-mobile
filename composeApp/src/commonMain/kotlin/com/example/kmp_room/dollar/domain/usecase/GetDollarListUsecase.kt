package com.example.kmp_room.dollar.domain.usecase

import com.example.kmp_room.dollar.domain.model.DollarModel
import com.example.kmp_room.dollar.domain.repository.DollarRepository
import kotlinx.coroutines.delay

class GetDollarListUsecase(
    val repository: DollarRepository
) {

    suspend fun invoke(): List<DollarModel> {
        return repository.getList()
    }
}