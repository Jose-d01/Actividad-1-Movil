package com.sena.myapplication2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.sena.myapplication2.ui.theme.MyApplication2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplication2Theme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Home(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Composable
fun Home() {
    Box(
        modifier = Modifier
            .fillMaxSize()
    ){
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceEvenly


        ){
            Row (modifier = Modifier.fillMaxWidth().height(20.dp),)
            { }

            Row(modifier = Modifier.fillMaxWidth().height(50.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,

                )
            {
                Column(modifier = Modifier.border(1.dp, Color.Black)){

                    Text(
                        text = "1"
                    )
                    Text(
                        text = "2"
                    )
                }
                Column(modifier = Modifier.border(1.dp, Color.Black)){
                    Text(
                        text = "3"
                    )
                    Text(
                        text = "4"
                    )
                }
                Column(modifier = Modifier.border(1.dp, Color.Black)){
                    Text(
                        text = "5"
                    )
                    Text(
                        text = "6"
                    )
                }

            }
            Row(modifier = Modifier.fillMaxWidth().height(20.dp),)
            { }
        }

    }

}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplication2Theme {
        Greeting("Android")
    }
}