package com.latexhandwriter.ui

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import io.coil-kt.coil3.compose.AsyncImage
import com.latexhandwriter.core.domain.model.LatexNote
import com.latexhandwriter.ui.theme.LatexHandwriterTheme

@Composable
fun ResultScreen(
    note: LatexNote,
    imageUri: Uri?,
    onBack: () -> Unit,
) {
    val context: Context = LocalContext.current

    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        if (imageUri != null) {
            AsyncImage(
                model = imageUri,
                contentDescription = "Apunte manuscrito",
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .height(220.dp),
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "LaTeX generado",
            style = MaterialTheme.typography.titleLarge,
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = note.latex,
            style =
                MaterialTheme.typography.bodyMedium.copy(
                    fontFamily = FontFamily.Monospace,
                ),
            modifier = Modifier.widthIn(max = 340.dp),
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.widthIn(max = 340.dp),
        ) {
            Button(
                onClick = {
                    val clipboard: ClipboardManager = ClipboardManager.getInstance(context)
                    clipboard.setPrimaryClip(ClipData.newPlainText("latex", note.latex))
                },
            ) {
                Text(text = "Copiar LaTeX")
            }
            Button(
                onClick = {
                    val directory = context.filesDir.resolve("latex")
                    directory.mkdirs()
                    val file = java.io.File(directory, "${note.id}.tex")
                    file.writeText(note.latex)
                },
            ) {
                Text(text = "Guardar .tex")
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onBack) {
            Text(text = "Volver")
        }
    }
}
