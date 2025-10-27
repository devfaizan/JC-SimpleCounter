package com.example.simplecounter.ui.theme

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.simplecounter.data.CounterUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CounterViewModel: ViewModel() {
    private val _counterUiState = MutableStateFlow(CounterUiState())
    val counterUiState: StateFlow<CounterUiState> = _counterUiState.asStateFlow()

    fun up(){
        _counterUiState.value = _counterUiState.value.copy(
            count = _counterUiState.value.count + 1
        )
    }

    fun down(){
        val currentCount = _counterUiState.value.count
        if (currentCount <= 0){
            viewModelScope.launch {
                _counterUiState.value = _counterUiState.value.copy(
                    snackBarMessage = "You can't go below zero!"
                )
            }
        } else{
            _counterUiState.value = _counterUiState.value.copy(
                count = currentCount - 1
            )
        }
    }
    fun reset(){
        _counterUiState.value = _counterUiState.value.copy(
            count = 0
        )
    }
    fun clearSnackBar(){
        _counterUiState.value = _counterUiState.value.copy(
            snackBarMessage = null
        )
    }
}