package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.ui.SabdaApp
import com.example.ui.SabdaViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: SabdaViewModel by viewModels {
        val container = (application as SabdaApplication).container
        SabdaViewModel.provideFactory(
            repository = container.repository,
            audioPlayer = container.audioPlayer
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SabdaApp(viewModel = viewModel)
        }
    }
}
