package com.example.myapplication.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.Data
import com.example.myapplication.data.Details
import com.example.myapplication.pagination.PaginationFactory
import kotlinx.coroutines.launch

class MovieViewModel:ViewModel() {
    val movieRepository=Repository()
    var state by mutableStateOf(ScreenState())
    var idDetail by mutableIntStateOf(1)

   private val paginationFactory= PaginationFactory(
        initialPage = state.page,
        onLoadUpdate = {
            state=state.copy(
                isLoading = it
            )
        },
        onRequest = {
            movieRepository.getMoviesList(it)
        },
        getNextKey = {
            state.page+1
        },
        onError = {
            state=state.copy(
                error = it?.localizedMessage
            )

        },
        onSuccess = {newPage,item->
            state=state.copy(
                movie = state.movie+item.data,
                page = newPage,
                endReached = state.page==25

            )

        }


    )

    init {
        loadNextItem()
    }

    

 /*   init {
        viewModelScope.launch {
            val responce=movieRepository.getMoviesList(state.page)
            if (responce.isSuccessful){
                state=state.copy(
                    movie = responce.body()!!.data
                )
            }
        }
    }
*/

    fun loadNextItem(){
        viewModelScope.launch {
            paginationFactory.loadNextPage()

        }
    }


    fun getDetailData(){
        viewModelScope.launch {
            try {
                val responce=movieRepository.getDetailMovie(idDetail)
                if (responce.isSuccessful){
                    state=state.copy(
                        detailData = responce.body()!!
                    )

                }
            }catch (e:Exception){
                state=state.copy(
                    error = e.message
                )

            }
        }
    }



}


data class ScreenState(
    val movie:List<Data> = emptyList(),
    val page:Int=1,
    val detailData: Details =Details(),

    val isLoading:Boolean=false,
    val error:String?=null,
    val endReached:Boolean=false
)