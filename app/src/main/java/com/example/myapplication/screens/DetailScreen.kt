package com.example.myapplication.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.myapplication.R
import com.example.myapplication.data.Details
import com.example.myapplication.viewModel.MovieViewModel

@Composable
fun DetailScreen(id: Int?) {
    val detailViewModel = viewModel<MovieViewModel>()
    if (id != null) {
        detailViewModel.idDetail = id
    }
    detailViewModel.getDetailData()
    val state = detailViewModel.state

    val detail = state.detailData

    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        BackgroundAcd(detail = detail)
        ForGround(detail = detail)

        Column(
            modifier = Modifier
                .padding(start = 20.dp, end = 20.dp, bottom = 10.dp)
                .align(Alignment.BottomCenter),
            verticalArrangement = Arrangement.spacedBy(15.dp),
        ) {
            Text(
                text = detail.title,
                modifier = Modifier.fillMaxWidth(),
                fontSize = 38.sp,
                color = Color.White,
                lineHeight = 40.sp,
                textAlign = TextAlign.Center
            )
            RatingBarMethod(detail = detail)
            TextSampleData(icon = Icons.Filled.Info, text = "Summery", bodyText = detail.plot)
            TextSampleData(icon = Icons.Filled.Person, text = "Actor", bodyText = detail.actors)
            ImageBuilder(detail = detail)

        }


    }
}

@Composable
fun ImageBuilder(detail: Details) {
    if (detail.images.isNotEmpty()){
        LazyRow() {
            items(detail.images.size) { itemPosition ->

                AsyncImage(
                    model = detail.images[itemPosition],
                    contentDescription = "",
                    modifier = Modifier
                        .padding(6.dp)
                        .height(70.dp)
                        .clip(
                            RoundedCornerShape(16.dp)
                        ),
                    contentScale = ContentScale.Crop
                )


            }

        }

    }
}

@Composable
fun TextSampleData(icon: ImageVector, text: String, bodyText: String) {
    Row(

    ) {
        Icon(imageVector = icon, contentDescription = "", tint = Color.White)
        Text(text = text, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)

    }
    Text(text = bodyText, color = Color.White)
}


@Composable
fun RatingBarMethod(detail: Details) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Rounded.Star,
            contentDescription = "",
            tint = Color.White,
            modifier = Modifier.padding(end = 6.dp)
        )
        Text(text = detail.rated, color = Color.White)
        Spacer(modifier = Modifier.width(25.dp))

        Icon(
            painter = painterResource(id = R.drawable.access_time_24),
            contentDescription = "",
            tint = Color.White,
            modifier = Modifier.padding(end = 6.dp)
        )
        Text(text = detail.runtime, color = Color.White)
        Spacer(modifier = Modifier.width(25.dp))

        Icon(
            painter = painterResource(id = R.drawable.date),
            contentDescription = "",
            tint = Color.White,
            modifier = Modifier.padding(end = 6.dp)
        )
        Text(text = detail.released, color = Color.White)
        Spacer(modifier = Modifier.width(25.dp))


    }

}

@Composable
fun ForGround(detail: Details) {
    Box(
        modifier = Modifier
            .wrapContentHeight()
            .width(250.dp)
            .padding(top = 80.dp)
            .clip(RoundedCornerShape(15.dp)),
        contentAlignment = Alignment.TopCenter
    ) {
        AsyncImage(

            model = detail.poster,
            contentDescription = detail.title,
            modifier = Modifier
                .width(250.dp)
                .clip(RoundedCornerShape(15.dp))
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                //    .width(250.dp)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color.Transparent,
                            Color(0xB91A1B1B)
                        )
                    ),
                    shape = RoundedCornerShape(15.dp)
                )
        )

    }
}

@Composable
fun BackgroundAcd(detail: Details) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.DarkGray)
    ) {
        AsyncImage(
            model = detail.poster,
            contentDescription = "",
            modifier = Modifier
                .fillMaxWidth()
                .alpha(0.6f)
        )

        Box(
            modifier = Modifier
                .matchParentSize()
                .align(Alignment.BottomCenter)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color.DarkGray
                        )
                    )
                )
        )


    }
}
