package com.sena.myapplication2

import android.media.Image
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource


@Composable
fun main(){
    Box(){
        Column (){
            Text(
                text = "My name is Jose"
            )
            Image(
                painter = painterResource(id = R.drawable.ic_launcher_foreground),
                contentDescription = "Image"
            )
            Text(
                text = "I am a student"
            )
        }
        Box() {
            footerBar()
        }
    }
}

@Composable
fun footerBar(){
    Box(){
        items()
        items()
        items()
    }
}

@Composable
fun items(){
    Box(){

    }
}