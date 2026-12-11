package com.example.sqldemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import com.example.sqldemo.ui.theme.SQLDemoTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        var ready by mutableStateOf(false)
        // Открываем базу для работы через Database Inspector.
        lifecycleScope.launch {
            AppDatabase.getDatabase(applicationContext).emailDao().getAll()
            ready = true
        }
        setContent {
            SQLDemoTheme { DatabaseScreen(ready) }
        }
    }
}

@Composable
fun DatabaseScreen(ready: Boolean) {
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colors.background) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(stringResource(if (ready) R.string.database_ready else R.string.database_loading))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DatabaseScreenPreview() {
    SQLDemoTheme { DatabaseScreen(true) }
}
