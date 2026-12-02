package com.latexhandwriter.core.domain

import com.latexhandwriter.core.domain.model.HandwrittenImage
import com.latexhandwriter.core.domain.model.RecognizedText
import kotlin.Result

interface HandwritingRecognizer {
    suspend fun recognize(image: HandwrittenImage): Result<RecognizedText>
}
