package com.example.myapplication.pagination

interface Pagination<Key,Item> {
    suspend fun loadNextPage()
    fun reset()
}