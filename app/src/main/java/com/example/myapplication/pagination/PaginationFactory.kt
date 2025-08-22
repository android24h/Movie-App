package com.example.myapplication.pagination

import retrofit2.Response

class PaginationFactory<Key, Item>(
    private val initialPage: Key,
    private inline val onLoadUpdate: (Boolean) -> Unit,
    private inline val onRequest: suspend (nextPage: Key) -> Response<Item>,
    private inline val getNextKey: suspend (Item) -> Key,
    private inline val onError: suspend (Throwable) -> Unit,
    private inline val onSuccess: suspend (nextKey: Key, item: Item) -> Unit
) : Pagination<Key, Item> {
    private var currentKey = initialPage
    private var isMakingRequest = false
    override suspend fun loadNextPage() {
        if (isMakingRequest) {
            return
        }
        isMakingRequest = true
        onLoadUpdate(true)
        try {
            val responce = onRequest(currentKey)
            if (responce.isSuccessful) {
                isMakingRequest = false
                val items = responce.body()!!
                currentKey = getNextKey(items)!!
                onSuccess(currentKey, items)
                onLoadUpdate(false)

            }

        } catch (e: Exception) {
            onError(e)
            onLoadUpdate(false)

        }
    }

    override fun reset() {
        currentKey = initialPage
    }
}