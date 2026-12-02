package com.latexhandwriter.ui

import com.latexhandwriter.core.domain.model.LatexNote

sealed interface ConversionUiState {
    data object Idle : ConversionUiState
    data object Loading : ConversionUiState
    data class Success(val note: LatexNote) : ConversionUiState
    data class Error(val message: String) : ConversionUiState
}
