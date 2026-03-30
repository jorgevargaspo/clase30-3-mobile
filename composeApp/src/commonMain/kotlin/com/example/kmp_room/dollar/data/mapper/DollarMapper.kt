package com.example.kmp_room.dollar.data.mapper

import com.example.kmp_room.dollar.data.entity.DollarEntity
import com.example.kmp_room.dollar.domain.model.DollarModel

fun DollarModel.toEntity() = DollarEntity(
    dollarOfficial,
    dollarParallel
)

fun DollarEntity.toModel() =  DollarModel(
    id,
    dollarOfficial,
    dollarParallel
)