package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.lemonade.ui.theme.LemonadeTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    LemonadeApp()
                }
            }
        }
    }
}

@Composable
fun LemonadeApp() {
    var currentStep by remember { mutableStateOf(1) }
    var squeezeCount by remember { mutableStateOf(0) }
    var requiredSqueezes by remember { mutableStateOf(0) }

    val imageRes: Int
    val  contentDescription: String
    val labelText: String

    when (currentStep) {
        1 -> {
            imageRes = R.drawable.lemon_tree
            contentDescription = "Lemon tree"
            labelText = "Tap the lemon tree to select a lemon"
        }
        2 -> {
            imageRes = R.drawable.lemon_squeeze
            contentDescription = "Lemon"
            labelText = "Keep tapping the lemon to squeeze it"
        }
        3 -> {
            imageRes = R.drawable.lemon_drink
            contentDescription = "Glass of lemonade"
            labelText = "Tap the lemonade to drink it"
        }
        else -> {
            imageRes = R.drawable.lemon_restart
            contentDescription = "Empty Glass"
            labelText = "Tap the empty glass to start again"
        }
    }

    LemonadeScreen(
        imageRes = imageRes,
        contentDescription = contentDescription,
        labelText = labelText,
        onImageClick = {
            when (currentStep) {
                1 -> {
                    currentStep = 2
                    requiredSqueezes = (2..4).random()
                    squeezeCount = 0
                }
                2 -> {
                    squeezeCount++
                    if (squeezeCount >= requiredSqueezes) {
                        currentStep = 3
                    }
                }
                3 -> currentStep = 4
                4 -> currentStep = 1
            }
        }
    )
}

@Composable
fun LemonadeScreen(
    imageRes: Int,
    contentDescription: String,
    labelText: String,
    onImageClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = contentDescription,
            modifier = Modifier
                .wrapContentSize()
                .clickable(onClick = onImageClick)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = labelText,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

