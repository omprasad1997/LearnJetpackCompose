package com.example.learnjetpackcompose.coursesapp.screens

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.learnjetpackcompose.R

@Composable
fun BackgroundGradient(modifier: Modifier){
    Image( painter = painterResource(R.drawable.gradient_background),
        contentDescription = "Main Background",
        contentScale = ContentScale.FillBounds,
        modifier = modifier
    )
}