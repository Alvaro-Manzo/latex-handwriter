package com.latexhandwriter.core.domain.usecase

import com.latexhandwriter.core.domain.LatexDocumentGenerator
import com.latexhandwriter.core.domain.HandwritingRecognizer
import com.latexhandwriter.core.domain.model.HandwrittenImage
import com.latexhandwriter.core.domain.model.LatexNote
import com.latexhandwriter.core.domain.model.RecognizedText
import javax.inject.Inject

class ConvertHandwrittenNoteUseCase @Inject constructor(
    private val recognizer: HandwritingRecognizer,
    private val generator: LatexDocumentGenerator,
) {
    suspend fun convert(image: HandwrittenImage): Result<LatexNote> {
        return try {
            val recognized = recognizer.recognize(image).getOrThrow()
            val latex = generator.generate(recognized)
            Result.success(
                LatexNote(
                    id = image.id,
                    sourceImage = image,
                    rawText = recognized.rawText,
                    latex = latex,
                ),
            )
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
