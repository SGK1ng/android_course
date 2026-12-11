package com.example.work8
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.work8.ui.RaceTrackerApp
import com.example.work8.ui.theme.RaceTrackerTheme
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { RaceTrackerTheme { RaceTrackerApp() } }
    }
}
