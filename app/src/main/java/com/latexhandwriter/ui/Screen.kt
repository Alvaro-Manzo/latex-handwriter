package com.latexhandwriter.ui

import com.latexhandwriter.core.domain.model.LatexNote

sealed interface Screen {
    data object Home : Screen
    data class Result(val note: LatexNote) : Screen
}
