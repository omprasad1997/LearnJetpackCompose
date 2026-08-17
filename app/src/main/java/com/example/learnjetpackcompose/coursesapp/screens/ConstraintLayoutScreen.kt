package com.example.learnjetpackcompose.coursesapp.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ChainStyle
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension


@Composable
fun ConstraintLayoutScreen() {

    ConstraintLayout(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.surface)
            .fillMaxSize()
            //Enable vertical scrolling
            .verticalScroll(rememberScrollState())
    ) {

        //1-Creating references for composables
        //that will be constraint within the layout
        val (gradientBackground, profileImg,
            notificationImg, welcomeText,
            questionText, joinNowBtn,
            coursesImage,card,newCourses, androidImg, pythonImg, javaImg,
            androidText, javaText, pythonText) = createRefs()

        //createRefs can hold up to 16 elements
        val (latestLessonsText, seeAllText, lessonCard) = createRefs()

        val horizontalGuideline1 = createGuidelineFromTop(0.45f)

        BackgroundGradient(
            modifier = Modifier.constrainAs(gradientBackground) {
                top.linkTo(parent.top)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                bottom.linkTo(horizontalGuideline1)

                width = Dimension.fillToConstraints
                height = Dimension.fillToConstraints
            }
        )

        //Header: (Chain example)
        val topGuideline = createGuidelineFromTop(16.dp)
        val startGuideline = createGuidelineFromStart(16.dp)
        val endGuideline = createGuidelineFromEnd(16.dp)

        createHorizontalChain(
            profileImg, notificationImg, chainStyle = ChainStyle.SpreadInside
        )

        ProfileImage(modifier = Modifier.constrainAs(profileImg) {
            top.linkTo(topGuideline)
        })

        NotificationImage(modifier = Modifier.constrainAs(notificationImg) {
            top.linkTo(profileImg.top)
            bottom.linkTo(profileImg.bottom)

        })

        WelcomeText(modifier = Modifier.constrainAs(welcomeText) {
            top.linkTo(profileImg.bottom, margin = 36.dp)
            start.linkTo(startGuideline)
        })

        QuestionText(modifier = Modifier.constrainAs(questionText) {
            top.linkTo(welcomeText.bottom, margin = 16.dp)
            start.linkTo(startGuideline)
        })

        JoinNowButton(
            modifier = Modifier.constrainAs(joinNowBtn) {
                top.linkTo(questionText.bottom, margin = 32.dp)
                start.linkTo(questionText.start)
                end.linkTo(questionText.end)
            }){

        }

        CoursesImage(modifier = Modifier.constrainAs(coursesImage){
            bottom.linkTo(horizontalGuideline1, margin = 32.dp)
            end.linkTo(endGuideline)

            top.linkTo(joinNowBtn.bottom, margin = 0.dp)

            width = Dimension.value(240.dp)
            height = Dimension.fillToConstraints
        })


        MyCard(modifier = Modifier.constrainAs(card){
            top.linkTo(horizontalGuideline1, margin = (-32).dp)
            start.linkTo(parent.start)
            end.linkTo(parent.end)
            bottom.linkTo(parent.bottom)
            width = Dimension.fillToConstraints
            height = Dimension.fillToConstraints
        })

        //Our courses selection
        TextOurCourses(modifier = Modifier.constrainAs(newCourses){
            top.linkTo(card.top, margin = 24.dp)
            start.linkTo(card.start, margin = 16.dp)
        })

        AndroidCourseImg(modifier = Modifier.constrainAs(androidImg){
            top.linkTo(newCourses.bottom, margin = 16.dp)
            start.linkTo(newCourses.start)
        })

        JavaCourseImg(modifier = Modifier.constrainAs(javaImg){
            top.linkTo(androidImg.top)
            bottom.linkTo(androidImg.bottom)
        })

        PythonCourseImg(modifier = Modifier.constrainAs(pythonImg){
            top.linkTo(androidImg.top)
            bottom.linkTo(androidImg.bottom)
        })

        //chain of 3 images
        createHorizontalChain(
            androidImg, pythonImg, javaImg,
            chainStyle = ChainStyle.Spread
        )

        AndroidText(modifier = Modifier.constrainAs(androidText){
            top.linkTo(androidImg.bottom, margin = 16.dp)
            start.linkTo(androidImg.start)
            end.linkTo(androidImg.end)
        })


        PythonText(modifier = Modifier.constrainAs(pythonText){
            top.linkTo(pythonImg.bottom, margin = 16.dp)
            start.linkTo(pythonImg.start)
            end.linkTo(pythonImg.end)
        })

        JavaText(modifier = Modifier.constrainAs(javaText){
            top.linkTo(javaImg.bottom, margin = 16.dp)
            start.linkTo(javaImg.start)
            end.linkTo(javaImg.end)
        })

        //Latest lessons part
        LatestLessons(modifier = Modifier.constrainAs(latestLessonsText){
            top.linkTo(androidText.bottom, margin = 30.dp)
            start.linkTo(startGuideline)
        })

        SeeAllText(modifier = Modifier.constrainAs(seeAllText){
            top.linkTo(latestLessonsText.top)
            end.linkTo(endGuideline)
        })

        LessonCard(modifier = Modifier.constrainAs(lessonCard){
            top.linkTo(latestLessonsText.bottom, margin = 16.dp)
            start.linkTo(latestLessonsText.start)
            end.linkTo(endGuideline)
            width = Dimension.fillToConstraints
            height = Dimension.wrapContent
        })
    }
}
