package com.example.rxretrofit.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.rxretrofit.di.AppModule
import com.example.rxretrofit.presentation.meal_list.MealListScreenContainer
import com.example.rxretrofit.presentation.meal_list.MealListViewModel
import com.example.rxretrofit.presentation.meal_list.MealListViewModelFactory
import com.example.rxretrofit.presentation.ui.theme.RxRetrofitTheme

class MainActivity : ComponentActivity() {
    val viewModel: MealListViewModel by viewModels {
        MealListViewModelFactory(AppModule.searchMealUseCase)
    }//better Hilt

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RxRetrofitTheme {
                MealListScreenContainer(viewModel = viewModel)
            }
        }
    }
}