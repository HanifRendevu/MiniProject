package com.example.starwarsapp.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.starwarsapp.components.DetailContent
import com.example.starwarsapp.model.StarWarsItem
import com.example.starwarsapp.repository.StarWarsRepository
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    navController: NavController,
    category: String,
    itemId: String
) {
    val repository = remember { StarWarsRepository() }
    val scope = rememberCoroutineScope()

    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var selectedItem by remember { mutableStateOf<StarWarsItem?>(null) }

    fun loadItem() {
        scope.launch {
            isLoading = true
            errorMessage = null

            val result = if (category == "character") {
                repository.getCharacters(limit = 10)
            } else {
                repository.getDroids(limit = 10)
            }

            result.onSuccess { items ->
                selectedItem = items.find { it._id == itemId }
                if (selectedItem == null) {
                    errorMessage = "Item not found."
                }
            }.onFailure {
                errorMessage = "Failed to load details."
            }

            isLoading = false
        }
    }

    LaunchedEffect(Unit) {
        loadItem()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(selectedItem?.name ?: "Details") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        when {
            isLoading -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("Loading details...")
                }
            }

            errorMessage != null -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(errorMessage!!)
                }
            }

            selectedItem != null -> {
                Box(
                    modifier = Modifier.padding(innerPadding)
                ) {
                    DetailContent(item = selectedItem!!)
                }
            }
        }
    }
}