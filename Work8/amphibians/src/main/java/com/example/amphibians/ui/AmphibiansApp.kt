package com.example.amphibians.ui
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.amphibians.R
import com.example.amphibians.ui.screens.HomeScreen
import com.example.amphibians.ui.screens.AmphibiansViewModel
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AmphibiansApp() {
    val model: AmphibiansViewModel = viewModel(factory = AmphibiansViewModel.Factory)
    Scaffold(topBar = { CenterAlignedTopAppBar(title = { Text(stringResource(R.string.app_name)) }) }) { padding ->
        HomeScreen(model.uiState, model::getAmphibians, Modifier.fillMaxSize().padding(padding))
    }
}
