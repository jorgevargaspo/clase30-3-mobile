package com.example.kmp_room.dollar.presentation.state

import com.example.kmp_room.dollar.domain.model.DollarModel

data class DollarUIState(
    val list: List<DollarModel> = emptyList(),
    val isLoading: Boolean = true
)
