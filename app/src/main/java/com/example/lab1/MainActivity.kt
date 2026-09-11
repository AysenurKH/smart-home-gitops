package com.example.lab1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.lab1.ui.theme.Lab1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab1Theme {

                    SystemsNormalScreen(bgColor = Color(0xFF6dbd5c), modifier = Modifier)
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
fun SystemsNormalScreen(modifier: Modifier, bgColor : Color, ) {
    Column(modifier=Modifier.fillMaxSize().background(bgColor)) {

        Text("Systems Normal.")
        Text("Temperature 21 C")
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Lab1Theme {
        //Trial(variable1 = "MyString", variable2 = 4, modifier = Modifier)
        SystemsNormalScreen(bgColor = Color(0xFF6dbd5c), modifier = Modifier)

    }
}