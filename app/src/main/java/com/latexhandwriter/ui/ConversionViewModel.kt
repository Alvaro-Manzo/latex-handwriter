package com.latexhandwriter.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.latexhandwriter.core.domain.model.HandwrittenImage
import com.latexhandwriter.core.domain.usecase.ConvertHandwrittenNoteUseCase
import com.latexhandwriter.core.domain.model.LatexNote
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ConversionViewModel @Inject constructor(
    private val convertHandwrittenNoteUseCase: ConvertHandwrittenNoteUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow<ConversionUiState>(ConversionUiState.Idle)
    val state: StateFlow<ConversionUiState> = _state.asStateFlow()

    fun convert(image: HandwrittenImage) {
        viewModelScope.launch {
            _state.value = ConversionUiState.Loading
            convertHandwrittenNoteUseCase.convert(image).fold(
                onSuccess = { note: LatexNote ->
                    _state.value = ConversionUiState.Success(note)
                },
                onFailure = { throwable ->
                    _state.value = ConversionUiState.Error(
                        throwable.message ?: "No se pudo convertir el apunte a LaTeX.",
                    )
                },
            )
        }
    }
}
