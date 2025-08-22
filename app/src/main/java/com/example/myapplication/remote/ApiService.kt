package com.example.myapplication.remote

import com.example.myapplication.data.Details
import com.example.myapplication.data.MoviesList
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @GET("movies")
    suspend fun getMoviesApi(
        @Query("page")page:Int
    ):Response<MoviesList>

    @GET("movies/{movie_id}")
    suspend fun getDetailMovies(
        @Path("movie_id") id:Int
    ):Response<Details>
}