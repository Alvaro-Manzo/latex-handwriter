package com.latexhandwriter.core.domain.model

data class RecognizedText(
    val rawText: String,
    val confidence: Float? = null,
)
