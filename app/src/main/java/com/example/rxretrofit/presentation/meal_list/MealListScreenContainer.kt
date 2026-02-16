package com.example.rxretrofit.presentation.meal_list

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.rxretrofit.presentation.meal_list.components.MealListScreen

@Composable
fun MealListScreenContainer(viewModel: MealListViewModel){
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        val uiState by viewModel.uiState.collectAsStateWithLifecycle()
        var query by rememberSaveable { mutableStateOf("") }
        MealListScreen(
            modifier = Modifier.padding(innerPadding),
            uiState = uiState,
            value = query,
            onValueChange = {
                query = it
                viewModel.updateQuery(query)
            }
        )
    }
}