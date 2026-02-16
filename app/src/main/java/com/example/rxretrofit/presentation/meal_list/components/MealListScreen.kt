package com.example.rxretrofit.presentation.meal_list.components

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.rxretrofit.presentation.meal_list.MealListUiState

@Composable
fun MealListScreen(
    modifier: Modifier = Modifier,
    uiState: MealListUiState,
    value: String,
    onValueChange: (String) -> Unit
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                ),
                placeholder = { Text("Search here...") }
            )
        }
    ) { innerPadding ->

        val contentModifier = Modifier.padding(innerPadding)

        when {
            uiState.isLoading -> CenteredLoading(modifier = contentModifier)
            uiState.error.isNotEmpty() -> CenteredMessage(uiState.error, modifier = contentModifier)
            uiState.results.isNotEmpty() -> LazyColumn(
                modifier = contentModifier.fillMaxSize()
            ) {
                items(uiState.results) { meal ->
                    MealCardItem(meal = meal)
                }
            }
            else -> CenteredMessage("No meals found", modifier = contentModifier)
        }
    }
}
