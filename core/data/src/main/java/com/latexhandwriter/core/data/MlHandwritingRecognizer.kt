package com.latexhandwriter.core.data

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import com.google.android.gms.tasks.Task
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.Text
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.TextRecognizer
import com.google.mlkit.vision.text.TextRecognizerOptions
import com.latexhandwriter.core.domain.HandwritingRecognizer
import com.latexhandwriter.core.domain.model.HandwrittenImage
import com.latexhandwriter.core.domain.model.RecognizedText
import kotlinx.coroutines.play.services.await
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.Result

@Singleton
class MlHandwritingRecognizer @Inject constructor() : HandwritingRecognizer {

    private val recognizer: TextRecognizer = TextRecognition.getClient(
        TextRecognizerOptions.Builder().setHandwritingMode(true).build(),
    )

    override suspend fun recognize(image: HandwrittenImage): Result<RecognizedText> {
        return try {
            val bitmap: Bitmap? = BitmapFactory.decodeByteArray(
                image.imageBytes,
                0,
                image.imageBytes.size,
                Bitmap.Config.ARGB_8888,
            )
            if (bitmap == null) {
                throw IllegalArgumentException("No se pudo decodificar el apunte seleccionado.")
            }
            val inputImage: InputImage = InputImage.fromBitmap(bitmap, 0)
            val result: Text = recognizer.process(inputImage).await()
            Result.success(RecognizedText(rawText = result.text ?: "", confidence = null))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
