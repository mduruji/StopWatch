package com.chatterbox.stopwatch

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material3.AlertDialogDefaults.VerticalArrangement
import com.chatterbox.stopwatch.ui.theme.StopWatchTheme
import kotlinx.coroutines.delay
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StopWatchTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier.fillMaxSize()
                                    .padding(innerPadding),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        StopWatchDisplay()
                    }
                }
            }
        }
    }
}

@Composable
fun StopWatchDisplay() {
    var time by remember { mutableLongStateOf(0L) }
    var isRunning by remember { mutableStateOf(false) }
    var seconds by remember { mutableLongStateOf(0L) }
    var minutes by remember { mutableLongStateOf(0L) }
    var hours by remember { mutableLongStateOf(0L) }
    val displayTime = String.format(
                                    Locale.getDefault(),
                                "%02d:%02d:%02d",
                                hours, minutes, seconds
                                )


    LaunchedEffect(isRunning) {
        while (isRunning) {
            delay(100L)
            time += 100L

            if (time % 1000 == 0L) {
                seconds += 1L
            }

            if (seconds > 0 && seconds % 60 == 0L) {
                minutes += 1L
                seconds = 0L
            }

            if (minutes > 0 && minutes % 60 == 0L) {
                hours += 1L
                minutes = 0L
            }
        }
    }

    Card(
        modifier = Modifier.height(300.dp)
                            .width(300.dp),
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Stopwatch",
                style = MaterialTheme.typography.headlineLarge,
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = displayTime,
                style = MaterialTheme.typography.displayLarge
            )
        }
    }

    Spacer(modifier = Modifier.height(50.dp))

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(
            onClick = {
                isRunning = true
            },
            shape = CircleShape,
            modifier = Modifier.size(85.dp)){
            Text("Start")
        }

        Spacer(modifier = Modifier.width(8.dp))

        Button(
            onClick = {
                isRunning = false
            },
            shape = CircleShape,
            modifier = Modifier.size(85.dp)
        ){
            Text("Stop")
        }

        Spacer(modifier = Modifier.width(8.dp),)

        Button(
            onClick = {
                isRunning = false
                time = 0L
                seconds = 0L
                minutes = 0L
                hours = 0L
            },
            shape = CircleShape,
            modifier = Modifier.size(85.dp)
        ){
            Text("Reset")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    StopWatchTheme {
        StopWatchDisplay()
    }
}