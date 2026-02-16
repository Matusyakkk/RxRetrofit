package com.example.rxretrofit.presentation.meal_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.rxretrofit.domain.usecase.search_meal.SearchMealUseCase
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.subjects.PublishSubject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.concurrent.TimeUnit

class MealListViewModel(
    private val searchMealUseCase: SearchMealUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(MealListUiState())
    val uiState = _uiState.asStateFlow()

    private val _query = PublishSubject.create<String>()

    private val compositeDisposable = CompositeDisposable()

    init {
        val dispose = _query
            .filter { it.isNotEmpty() }
            .debounce(500, TimeUnit.MILLISECONDS)//if user doesn't type anything for N time, then only proceed
            .distinctUntilChanged()//if anything changes, then only hit Api
            .switchMap { query ->
                _uiState.update { MealListUiState(isLoading = true) }
                searchMealUseCase(query)
            }
            .map { meals -> meals.map { it.toUi() } }
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                { uiMeals -> _uiState.update { MealListUiState(results = uiMeals) } },
                { error -> _uiState.update { MealListUiState(error = error.localizedMessage.toString()) } }
            )

        compositeDisposable.add(dispose)
    }

    fun updateQuery(query: String) {
        _query.onNext(query)
    }

    override fun onCleared() {
        compositeDisposable.dispose()
        super.onCleared()
    }
}

class MealListViewModelFactory(
    private val searchMealUseCase: SearchMealUseCase
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return MealListViewModel(searchMealUseCase) as T
    }
}
