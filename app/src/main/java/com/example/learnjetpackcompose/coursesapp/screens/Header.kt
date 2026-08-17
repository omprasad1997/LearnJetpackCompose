package com.example.learnjetpackcompose.coursesapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.learnjetpackcompose.R

@Composable
fun ProfileImage(modifier: Modifier){
    Image(
        painter = painterResource(R.drawable.profile)
        , contentDescription = "Profile Image",
        modifier = modifier
            .padding(start = 16.dp)
            .clip(CircleShape)
            .size(42.dp)
    )
}

@Composable
fun NotificationImage(modifier: Modifier){
    Image(
        painter = painterResource(R.drawable.notification)
        , contentDescription = "Notification Image",
        modifier = modifier.padding(end = 16.dp)
            .clip(CircleShape)
            .size(42.dp)
    )
}

