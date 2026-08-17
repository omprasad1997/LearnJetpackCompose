package com.example.learnjetpackcompose.coursesapp.screens


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.learnjetpackcompose.R


@Composable
fun TextOurCourses(modifier: Modifier){
    Text(text = "New Courses",
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        color = Color.Black,
        modifier = modifier
    )
}

@Composable
fun AndroidCourseImg(modifier: Modifier){
    Image(
        painter = painterResource(R.drawable.android),
        contentDescription = "Android Course",
        modifier = modifier.size(80.dp)
        )
}

@Composable
fun PythonCourseImg(modifier: Modifier){
    Image(
        painter = painterResource(R.drawable.pyhton),
        contentDescription = "Python Course",
        modifier = modifier.size(80.dp)
    )
}

@Composable
fun JavaCourseImg(modifier: Modifier){
    Image(
        painter = painterResource(R.drawable.java),
        contentDescription = "Java Course",
        modifier = modifier.size(80.dp)
    )
}

@Composable
fun AndroidText(modifier: Modifier){
    Text(text = "Android",
        fontSize = 18.sp,
        color = Color.Black,
        modifier = modifier
    )
}

@Composable
fun JavaText(modifier: Modifier){
    Text(text = "Java",
        fontSize = 18.sp,
        color = Color.Black,
        modifier = modifier
    )
}

@Composable
fun PythonText(modifier: Modifier){
    Text(text = "Python",
        fontSize = 18.sp,
        color = Color.Black,
        modifier = modifier
    )
}