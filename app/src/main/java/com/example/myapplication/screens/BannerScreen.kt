package com.example.myapplication.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.myapplication.R

@Composable
fun BannerScreen(navController: NavHostController) {

    val linearGradient=Brush.linearGradient(
        colors = listOf(
            Color(0xFFE91E63),
            Color(0xFFFFEB3B),
            Color(0xFF020202),
        ),
        start = Offset(Float.POSITIVE_INFINITY,0F),
        end = Offset(0f, Float.POSITIVE_INFINITY)
    )

    Box (
        modifier = Modifier.fillMaxSize()
    ){
        Image(painter = painterResource(id = R.drawable.acd_banner_movie),"" , modifier = Modifier.fillMaxWidth(), contentScale = ContentScale.Crop)

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(2f)
                    .background(Color.White.copy(0.5f), shape = RoundedCornerShape(15.dp))
                    .border(0.5.dp, color = Color.White, shape = RoundedCornerShape(15.dp))
                    .align(Alignment.BottomCenter)
            ) {
                Text(
                    text =
                    "This Movie Is Best Gallery", modifier = Modifier.fillMaxWidth(),
                    color = Color.Black,
                    fontFamily = FontFamily(Font(R.font.cinzel_decorative)),
                    fontWeight = FontWeight.Bold,
                    style = TextStyle(
                        fontSize = 35.sp,
                        shadow = Shadow(
                            color = Color(0xFFFFC107),
                            offset = Offset(5f,5f),
                            blurRadius = 3f
                        ),
                        textAlign = TextAlign.Center
                    )

                )
                Button(onClick = {
                                 navController.navigate(route = "Home")
                },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 20.dp, end = 20.dp)
                        .border(3.dp,linearGradient, shape = RoundedCornerShape(14.dp)),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White.copy(0.6f))

                ) {
                    Text(text = "Get In",
                        fontSize = 20.sp,
                        fontFamily = FontFamily(Font(R.font.cinzel_decorative)),
                        fontWeight = FontWeight.Bold,
                        style = TextStyle(
                            color = Color.Black,
                            shadow = Shadow(
                                offset = Offset(1f,1f),
                                color = Color(0xFFFFC107)
                            )

                        )

                    )

                }

            }




    }

}