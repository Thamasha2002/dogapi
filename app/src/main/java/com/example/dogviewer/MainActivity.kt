package com.example.dogviewer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button // Changed import
import androidx.compose.material3.CircularProgressIndicator // Changed import
import androidx.compose.material3.MaterialTheme // Changed import
import androidx.compose.material3.Text // Changed import
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.dogviewer.viewmodel.DogViewModel




class MainActivity : ComponentActivity() {
    private val viewModel: DogViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val state by viewModel.uiState.collectAsState()

            // Use the MaterialTheme from material3
            MaterialTheme {
                Box(modifier = Modifier.fillMaxSize()) {
                    when {
                        state.isLoading -> {
                            // Centered loading spinner
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator() // This will now resolve to material3
                            }
                        }

                        state.errorMessage != null -> {
                            // Show error and retry button
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(text = "Error: ${state.errorMessage}")
                                Spacer(modifier = Modifier.height(8.dp))
                                Button(onClick = { viewModel.retry() }) {
                                    Text("Retry")
                                }
                            }
                        }

                        else -> {
                            // Show images in a LazyColumn
                            LazyColumn(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                items(state.images) { url ->
                                    AsyncImage(
                                        model = url,
                                        contentDescription = "Dog image",
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(300.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

    