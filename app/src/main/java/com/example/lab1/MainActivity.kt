package com.example.lab1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lab1.ui.theme.Lab1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab1Theme {
                MainScreen(modifier = Modifier)


            }
        }
    }
}
@Composable
fun MainScreen(modifier : Modifier) {
    var isSafe by remember { mutableStateOf(true) }

    Column(modifier = modifier.fillMaxSize()) {
        if (isSafe) {
            SystemsNormalScreen(modifier = Modifier.weight(1f), bgColor = Color(0xFF6dbd5c))
        } else {
            SuspiciousActivityScreen(modifier = Modifier.weight(1f), bgColor = Color(0xFF913947))
        }

        Button(onClick = {isSafe =!isSafe}) {
            Text("Alter state")
        }
    }

}

@Composable
fun SystemsNormalScreen(modifier: Modifier, bgColor : Color, ) {
    Column(modifier=Modifier.background(bgColor)) {

        Text("Systems Normal.")
        Text("Temperature 21 C")
    }
}

@Composable
fun SuspiciousActivityScreen(modifier: Modifier, bgColor : Color) {
    Column(modifier = Modifier.background(bgColor)) {
        Text("Suspicious Activity Detected.")
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Lab1Theme {
        //Trial(variable1 = "MyString", variable2 = 4, modifier = Modifier)
        MainScreen(modifier = Modifier)

    }
}