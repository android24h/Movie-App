package com.example.myapplication.viewModel

import com.example.myapplication.data.Details
import com.example.myapplication.data.MoviesList
import com.example.myapplication.util.Retrofit_Instance
import retrofit2.Response

class Repository {
    //get All List
    suspend fun getMoviesList(page:Int):Response<MoviesList>{
        return Retrofit_Instance.api.getMoviesApi(page)
    }

    //getDetailMovie
    suspend fun getDetailMovie(id:Int):Response<Details>{
        return Retrofit_Instance.api.getDetailMovies(id)

    }
}