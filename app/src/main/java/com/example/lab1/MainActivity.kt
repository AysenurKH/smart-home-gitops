package com.example.lab1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.lab1.ui.theme.Lab1Theme
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.collectAsState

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
fun MainScreen(modifier : Modifier, viewModel: MainViewModel = viewModel()) {
    val stateOfTheSystem by viewModel.stateOfTheSystem.collectAsState();

    /*
    column()'s job here is to put the security screen above the button.
     */
    Column(modifier = modifier.fillMaxSize()) {
        /*
        SystemsNormalScreen(modifier.weight(1f)) -> Uses the existing modifier variable from the MainScreen.
            We are building on an existing modifier.
        SuspiciousActivityScreen(modifier = Modifier.weight(1f)) -> Creates a brand new Modifier.
            This new Modifier does not contain anything that was in the modifier variable above.

         */
        if (stateOfTheSystem.isSafe) {
            SystemsNormalScreen(modifier.weight(1f))
        } else {
            SuspiciousActivityScreen(modifier = Modifier.weight(1f), suspiciousnessScore = stateOfTheSystem.suspiciousnessScore,
                textFromComment = stateOfTheSystem.textFromComment,
                onForceMerge = {viewModel.onForceMerge()}, onForceReject = {viewModel.onForceReject()})
        }

        /*
            variable?.let {code} means: if variable is not null, run this code.
         */
        stateOfTheSystem.errorMessage?.let { errorMessage ->
            Text(errorMessage)
        }
    }

}

@Composable
fun SystemsNormalScreen(modifier: Modifier) {

    /*
    Column(modifier = modifier.background(Color(0xFF6dbd5c)))
        "For the modifier parameter of Column, give it this value."
    Column(           modifier.background(Color(0xFF6dbd5c)))
        ""Here is the value for the first parameter." -> which is modifier

    these are exactly the same because they both give the same modifier to the Column().

    If I say Column(modifier = "M"odifier.background(Color(0xFF6dbd5c)).fillMaxWidth()) with big M;
    I am creating a new modifier, not using the old one from the parent. Therefore, the customizations that
    were done on the parent modifier are lost and not inherited by the child.
     */
    Column(modifier = modifier.background(Color(0xFF6dbd5c)).fillMaxWidth()) {

        Text("Systems Normal.")
        Text("Temperature 21 C")

    }
}

@Composable
fun SuspiciousActivityScreen(modifier: Modifier, suspiciousnessScore : Int, textFromComment : String, onForceMerge : () -> Unit, onForceReject : () -> Unit) {

    Column(modifier = modifier.background(Color(0xFF913947)).fillMaxWidth()) {

        Text("Suspicious Activity Detected.");
        Text("Suspiciousness level: $suspiciousnessScore %" )
        Text("The AI comment is: $textFromComment")

        Row() {

            Button(onClick = onForceMerge) {
                Text("Force Merge")

            }

            Button(onClick = onForceReject) {
                Text("Force Reject")
            }

        }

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