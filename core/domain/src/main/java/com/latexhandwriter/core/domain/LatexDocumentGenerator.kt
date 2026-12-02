package com.latexhandwriter.core.domain

import com.latexhandwriter.core.domain.model.RecognizedText

interface LatexDocumentGenerator {
    fun generate(recognized: RecognizedText): String
}
