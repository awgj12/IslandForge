package com.example.islandforge

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme()) {
                var width by remember { mutableStateOf(160f) }
                val canOverlay = Settings.canDrawOverlays(this)

                Column(
                    modifier = Modifier.fillMaxSize().padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text("IslandForge", style = MaterialTheme.typography.headlineMedium)
                    Text("Moderne customizable Dynamic Island (v0.1)")

                    if (!canOverlay) {
                        Button(onClick = {
                            startActivity(
                                Intent(
                                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                                    Uri.parse("package:$packageName")
                                )
                            )
                        }) {
                            Text("Giv overlay-tilladelse")
                        }
                    } else {
                        Text("Overlay-tilladelse er slået til ✓")
                    }

                    Text("Ø-bredde: ${width.toInt()} dp")
                    Slider(value = width, onValueChange = { width = it }, valueRange = 110f..260f)
                }
            }
        }
    }
}
