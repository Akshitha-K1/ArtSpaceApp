package com.example.artspaceapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.artspaceapp.ui.theme.ArtSpaceAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ArtSpaceApp()
                }
            }
        }
    }
}

@Composable
fun ArtSpaceApp() {

    var currentArtwork by remember { mutableStateOf(1) }

    // Image Resource
    val imageRes = when (currentArtwork) {
        1 -> R.drawable.image1
        2 -> R.drawable.image2
        else -> R.drawable.image3
    }

    // Title
    val title = when (currentArtwork) {
        1 -> "Sunset Glow"
        2 -> "Ocean Breeze"
        else -> "Mountain Calm"
    }

    // Artist
    val artist = when (currentArtwork) {
        1 -> "Akshitha_k (2024)"
        2 -> "Amulya_A (2022)"
        else -> "Gagana_v (2023)"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Image(
            painter = painterResource(imageRes),
            contentDescription = title,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = title,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = artist,
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            Button(
                onClick = {
                    currentArtwork = when (currentArtwork) {
                        1 -> 3
                        2 -> 1
                        else -> 2
                    }
                }
            ) {
                Text("Previous")
            }

            Button(
                onClick = {
                    currentArtwork = when (currentArtwork) {
                        1 -> 2
                        2 -> 3
                        else -> 1
                    }
                }
            ) {
                Text("Next")
            }
        }
    }
}