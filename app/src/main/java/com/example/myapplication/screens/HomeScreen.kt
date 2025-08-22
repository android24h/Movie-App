package com.example.myapplication.screens

import android.annotation.SuppressLint
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.myapplication.data.Data
import com.example.myapplication.viewModel.MovieViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
fun HomeScreen(navController: NavHostController) {
    val movieViewModel= viewModel<MovieViewModel>()
    val state=movieViewModel.state

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Movie List")
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        },
        containerColor = Color.Transparent
    ) {contentPadding->
        LazyVerticalGrid(columns = GridCells.Fixed(2), modifier = Modifier.padding(contentPadding)){
            items(state.movie.size){position->
                if (position>=state.movie.size -1 && !state.endReached && !state.isLoading){
                    movieViewModel.loadNextItem()
                }
                CreateItemUi(position=position,data=state.movie,navController=navController)

            }
            item(state.isLoading){
                Row (
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp), horizontalArrangement = Arrangement.Center
                ){
                   CircularProgressIndicator(color = ProgressIndicatorDefaults.circularColor)
                }
                if (!state.error.isNullOrEmpty()){
                    Toast.makeText(LocalContext.current,state.error,Toast.LENGTH_LONG).show()

                }
            }
        }

    }
    
}

@Composable
fun CreateItemUi(position: Int, data: List<Data>, navController: NavHostController) {
    Card(
        modifier = Modifier
            .clickable {
                navController.navigate(route = "Detail/${data[position].id}")

            }
            .fillMaxWidth()
            .padding(10.dp)
        ,
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(10.dp)

    ) {
        Box(modifier = Modifier.fillMaxWidth()){
            AsyncImage(model = data[position].poster,data[position].title )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = Color.White.copy(0.6f))
                    .align(Alignment.BottomCenter)
            ) {
                Icon(imageVector = Icons.Rounded.Star, contentDescription = data[position].title)
                Text(text = data[position].imdb_rating)

            }


        }

    }
}
