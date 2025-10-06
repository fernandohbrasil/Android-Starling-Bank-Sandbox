package com.fernandohbrasil.starlingbanksandbox.presentation.savinggoals.model

import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.SavingOperationResult
import com.fernandohbrasil.starlingbanksandbox.domain.savinggoals.model.SavingsGoal

data class SavingsUiState(
    val goals: List<SavingsGoal> = emptyList(),
    val isLoadingGoals: Boolean = false,
    val isSaving: Boolean = false,
    val lastResult: SavingOperationResult? = null,
)
