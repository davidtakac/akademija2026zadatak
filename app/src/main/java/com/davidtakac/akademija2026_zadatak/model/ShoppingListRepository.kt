package com.davidtakac.akademija2026_zadatak.model

import com.davidtakac.akademija2026_zadatak.data.ShoppingListLocalStorage
import com.davidtakac.akademija2026_zadatak.data.ShoppingListRemoteStorage

val shoppingListRepository by lazy {
    ShoppingListRepository(
        localStorage = ShoppingListLocalStorage(),
        remoteStorage = ShoppingListRemoteStorage(),
    )
}

class ShoppingListRepository(
    private val localStorage: ShoppingListLocalStorage,
    private val remoteStorage: ShoppingListRemoteStorage,
) {
    suspend fun toggle(item: ShoppingListItem): ToggleResult {
        TODO(
            reason = """
            Task #2:
                Copy 'item' so that its 'completed' is toggled.
                Save it to remote storage. If that succeeds, save it to local storage as well.
                Return an appropriate 'ToggleResult'.
            """.trimIndent()
        )
    }

    suspend fun getList(): GetListResult {
        TODO(
            reason = """
            Task #1:
                Return the list from local storage if it's there.
                Otherwise, get it from remote storage (handle Exceptions), cache it and then return it.
                Return an appropriate 'GetListResult'.
            """.trimIndent()
        )
    }
}

sealed interface ToggleResult {
    data class Success(val toggledItem: ShoppingListItem) : ToggleResult
    data object Failure : ToggleResult
}

sealed interface GetListResult {
    data class Success(val list: List<ShoppingListItem>) : GetListResult
    data object Failure : GetListResult
}
