package com.example.learnjetpackcompose.coursesapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.example.learnjetpackcompose.R

@Composable
fun LatestLessons(modifier: Modifier) {
    Text(
        text = "Latest Lessons",
        fontSize = 20.sp,
        color = Color.Black,
        fontWeight = FontWeight.Bold,
        modifier = modifier
    )
}

@Composable
fun SeeAllText(modifier: Modifier) {
    Text(
        text = "See All",
        fontSize = 20.sp,
        color = Color.Blue,
        modifier = modifier
    )
}

@Composable
fun LessonCard(modifier: Modifier) {
    Card(
        elevation = CardDefaults.cardElevation(8.dp),
        shape = RoundedCornerShape(16.dp),
        modifier = modifier
    ) {
        Box(
            modifier = Modifier
                .wrapContentSize(Alignment.TopStart)
                .fillMaxHeight()
                .background(Color.White)
        ) {
            Spacer(modifier = Modifier.width(8.dp))

            ConstraintLayout(modifier = Modifier.fillMaxSize()) {
                val (lessonDate, timerImg,
                    lessonSchedule, lessonImg,lessonTitle, lessonDescription) = createRefs()

                Text(
                    text = "Lesson Date",
                    color = Color.Gray,
                    modifier = Modifier.constrainAs(lessonDate) {
                        top.linkTo(parent.top, 16.dp)
                        start.linkTo(parent.start, 24.dp)
                    }
                )

                Image(
                    painter = painterResource(R.drawable.timer), contentDescription = "Timer",
                    modifier = Modifier
                        .constrainAs(timerImg) {
                            top.linkTo(lessonDate.bottom, margin = 8.dp)
                            start.linkTo(lessonDate.start)
                        }
                        .size(30.dp)
                )

                Text(
                    text = "Thu June 6 | 8:00 - 8:30 PM",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    modifier = Modifier.constrainAs(lessonSchedule) {
                        top.linkTo(timerImg.top)
                        start.linkTo(timerImg.end, 4.dp)
                    }
                )

                Image(
                    painter = painterResource(R.drawable.data_structures),
                    contentDescription = "Data Structure",
                    modifier = Modifier.constrainAs(lessonImg){
                        top.linkTo(lessonSchedule.bottom, margin = 16.dp)
                        start.linkTo(timerImg.start)
                    }.size(100.dp)
                )

                Text(text = "Data Structure & Algorithm",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    modifier = Modifier.constrainAs(lessonTitle){
                        top.linkTo(lessonImg.top, margin=16.dp)
                        start.linkTo(lessonImg.end, margin = 12.dp)
                    })

                Text(text = "To be pro developer, you need to master data structure and algorithm",
                    fontSize = 14.sp,
                    color = Color.Gray,
                    modifier = Modifier.constrainAs(lessonDescription){
                        top.linkTo(lessonTitle.bottom, margin = 2.dp)
                        start.linkTo(lessonTitle.start)
                        end.linkTo(lessonTitle.end)

                        width = Dimension.fillToConstraints
                    }
                )

            }
        }

    }
}