package com.ortin.countries.presentation.viewModel

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ortin.countries.domain.model.CountryBaseModel
import com.ortin.countries.domain.repository.CountriesRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainScreenViewModel(
    private val repository: CountriesRepository
) : ViewModel() {
    private val _countries = MutableStateFlow<List<CountryBaseModel>>(emptyList())
    val countries = _countries.asStateFlow()

    private val _screenState = MutableStateFlow<ScreenUiState>(ScreenUiState.Init)
    val screenState = _screenState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    var isSearchActive = mutableStateOf(false)

    val countriesSuggestions: StateFlow<List<CountryBaseModel>> =
        searchQuery
            .map { it.trim() }
            .debounce(500)
            .distinctUntilChanged()
            .filter { it.isNotEmpty() }
            .flatMapLatest { query ->
                flow { emit(getCountriesByName(query)) }
            }
            .map { list ->
                list.distinctBy { it.name.common.lowercase() }
            }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5_000),
                emptyList()
            )

    init {
        getAllCountries()
    }

    fun getAllCountries() {
        _screenState.value = ScreenUiState.Loading

        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repository.getAllCountries()
            }.onSuccess {
                _countries.value = it
                _screenState.value = ScreenUiState.Success
            }.onFailure { error ->
                Log.e(
                    TAG,
                    "getAllCountries: ОШИБКА",
                    error
                )
                _screenState.value = ScreenUiState.Error
            }
        }
    }

    private suspend fun getCountriesByName(name: String): List<CountryBaseModel> =
        repository.getCountriesByName(name).getOrElse { emptyList() }


    fun onSearchQueryChange(searchText: String) {
        _searchQuery.value = searchText
    }

    companion object {
        const val TAG = "MainScreenViewModel"
    }
}

sealed interface ScreenUiState {
    data object Init : ScreenUiState
    data object Loading : ScreenUiState
    data object Success : ScreenUiState
    data object Error : ScreenUiState
}
