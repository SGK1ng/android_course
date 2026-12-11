package com.example.bookshelf.ui
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bookshelf.R
import com.example.bookshelf.ui.screens.HomeScreen
import com.example.bookshelf.ui.screens.BookshelfViewModel
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookshelfApp() {
    val model: BookshelfViewModel = viewModel(factory = BookshelfViewModel.Factory)
    Scaffold(topBar = { CenterAlignedTopAppBar(title = { Text(stringResource(R.string.app_name)) }) }) { padding ->
        HomeScreen(model.uiState, model::getBooks, Modifier.fillMaxSize().padding(padding))
    }
}
