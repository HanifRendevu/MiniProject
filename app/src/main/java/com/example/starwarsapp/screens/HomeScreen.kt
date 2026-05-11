package com.example.starwarsapp.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.starwarsapp.components.HomeCategoryCard

@Composable
fun HomeScreen(navController: NavController) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Star Wars Databank",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        HomeCategoryCard(
            title = "Characters",
            subtitle = "Browse Star Wars characters",
            onClick = { navController.navigate("characters") }
        )

        HomeCategoryCard(
            title = "Droids",
            subtitle = "Browse Star Wars droids",
            onClick = { navController.navigate("droids") }
        )

        HomeCategoryCard(
            title = "Watch Star Wars Trailer",
            subtitle = "Open YouTube to watch a trailer",
            onClick = {
                val youtubeUrl = "https://www.youtube.com/watch?v=8Qn_spdM5Zg"
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(youtubeUrl))
                context.startActivity(intent)
            }
        )
    }
}