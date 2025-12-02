package com.example.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ui.ui.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ContrastDemoApp()
        }
    }
}

@Composable
fun ContrastDemoApp() {
    var screenType by remember { mutableStateOf("low") }

    Surface {
        Box(modifier = Modifier.fillMaxSize()) {
            when (screenType) {
                "low" -> LowContrastScreen()
                "overlay" -> OverlayContrastScreen()
                "blur" -> BlurContrastScreen()
            }

            // Nút chọn chế độ demo
            Row(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 40.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(onClick = { screenType = "low" }) { Text("Low") }
                Button(onClick = { screenType = "overlay" }) { Text("Overlay") }
                Button(onClick = { screenType = "blur" }) { Text("Blur") }
            }
        }
    }
}
