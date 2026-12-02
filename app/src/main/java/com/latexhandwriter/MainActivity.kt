package com.latexhandwriter

import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.latexhandwriter.core.domain.model.HandwrittenImage
import com.latexhandwriter.core.domain.model.LatexNote
import com.latexhandwriter.ui.ConversionUiState
import com.latexhandwriter.ui.ConversionViewModel
import com.latexhandwriter.ui.HomeScreen
import com.latexhandwriter.ui.ResultScreen
import com.latexhandwriter.ui.Screen
import com.latexhandwriter.ui.theme.LatexHandwriterTheme
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: ConversionViewModel =
        ViewModelProvider(this)[ConversionViewModel::class.java]

    private var currentScreen: Screen by mutableStateOf(Screen.Home)
    private var pickedImageUri: Uri? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LatexHandwriterTheme {
                val state = viewModel.state.collectAsState().value
                LaunchedEffect(state) {
                    if (state is ConversionUiState.Success) {
                        currentScreen = Screen.Result(state.note)
                    }
                }
                when (currentScreen) {
                    is Screen.Home -> {
                        HomeScreen(
                            state = state,
                            onImagePicked = { uri: Uri -> handleImagePicked(uri) },
                        )
                    }

                    is Screen.Result -> {
                        ResultScreen(
                            note = (currentScreen as Screen.Result).note,
                            imageUri = pickedImageUri,
                            onBack = { currentScreen = Screen.Home },
                        )
                    }
                }
            }
        }
    }

    private fun handleImagePicked(uri: Uri) {
        val context = this
        lifecycleScope.launch {
            val bytes =
                context.contentResolver.openInputStream(uri)?.use { stream ->
                    stream.readBytes()
                } ?: return@launch
            val bitmap =
                BitmapFactory.decodeByteArray(
                    bytes,
                    0,
                    bytes.size,
                    Bitmap.Config.ARGB_8888,
                )
            val image =
                HandwrittenImage(
                    id = "note_" + System.currentTimeMillis(),
                    imageBytes = bytes,
                    width = bitmap?.width ?: 0,
                    height = bitmap?.height ?: 0,
                )
            pickedImageUri = uri
            viewModel.convert(image)
        }
    }
}
