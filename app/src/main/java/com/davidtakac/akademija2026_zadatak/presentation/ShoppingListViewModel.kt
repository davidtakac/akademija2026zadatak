package com.davidtakac.akademija2026_zadatak.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import com.davidtakac.akademija2026_zadatak.model.ShoppingListItem
import com.davidtakac.akademija2026_zadatak.model.ShoppingListRepository
import com.davidtakac.akademija2026_zadatak.model.shoppingListRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class ShoppingListViewModel(private val repository: ShoppingListRepository) : ViewModel() {
    private val _uiState = MutableStateFlow<ShoppingListUiState>(ShoppingListUiState.Loading)
    val uiState = _uiState.asStateFlow()

    fun getList() {
        TODO(
            reason = """
            #1: 
                Set UI state to Loading.
                Get the shopping list from the repository and update the UI state according to the result.
                Hint: To use coroutines, launch them in a viewModelScope.
            """.trimIndent()
        )
    }

    fun toggle(item: ShoppingListItem) {
        TODO(
            reason = """
                #2: 
                    Require that the current state is Loaded.
                    Emit that the current operation is 'toggling'
                    Toggle 'item' using the repository. 
                        If it succeeds, update the list with the toggled item. You can use the 'map' operator on the 'currentState' list for this.
                        If it fails, emit that you are no longer 'toggling'.
            """.trimIndent()
        )
    }

    companion object {
        val Factory: ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T =
                ShoppingListViewModel(shoppingListRepository) as T
        }
    }
}

sealed interface ShoppingListUiState {
    data class Loaded(
        val list: List<ShoppingListItem>,
        val toggling: Boolean = false,
    ) : ShoppingListUiState
    data object Loading : ShoppingListUiState
    data class Failure(val message: String) : ShoppingListUiState
}
