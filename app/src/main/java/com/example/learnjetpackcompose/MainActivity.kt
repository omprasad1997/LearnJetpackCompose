package com.example.learnjetpackcompose

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.learnjetpackcompose.newsapp.viewmodel.PostViewModel
import com.mastercoding.newsapp.screens.PostScreen

class MainActivity : ComponentActivity() {

    private val myViewModel : PostViewModel by viewModels()

    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            Column {
                HeaderComposable()
                PostScreen(viewModel = myViewModel )
            }
        }
    }
}

@Composable
fun HeaderComposable(){

    Column(horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
            .padding(12.dp)
    ) {
        Text(text = "The News App",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold)

        Text(text = "Get the latest Posts & News",
            fontSize = 16.sp,
            fontWeight = FontWeight.Normal
        )
    }


}