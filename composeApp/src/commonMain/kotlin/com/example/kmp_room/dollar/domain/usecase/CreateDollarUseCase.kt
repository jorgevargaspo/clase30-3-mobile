package com.example.kmp_room.dollar.domain.usecase

import com.example.kmp_room.dollar.domain.model.DollarModel
import com.example.kmp_room.dollar.domain.repository.DollarRepository

class CreateDollarUseCase(
    private val repository: DollarRepository
) {

    suspend fun invoke(model: DollarModel) {
        repository.save(model)
    }
}