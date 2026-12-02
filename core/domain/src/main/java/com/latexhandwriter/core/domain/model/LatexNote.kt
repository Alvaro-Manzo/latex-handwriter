package com.latexhandwriter.core.domain.model

class LatexNote(
    val id: String,
    val sourceImage: HandwrittenImage,
    val rawText: String,
    val latex: String,
)
