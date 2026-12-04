package com.example.mycity.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.mycity.R
import com.example.mycity.data.LocalPlacesDataProvider
import com.example.mycity.model.Category
import com.example.mycity.model.Place
import com.example.mycity.ui.theme.CityTheme

private enum class CityScreen { Categories, Places, Details }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CityApp(windowSize: WindowWidthSizeClass, cityViewModel: CityViewModel = viewModel()) {
    // Наблюдаем за состоянием с учётом жизненного цикла Activity.
    val uiState by cityViewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val screen = backStackEntry?.destination?.route ?: CityScreen.Categories.name
    val expanded = windowSize == WindowWidthSizeClass.Expanded
    val category = LocalPlacesDataProvider.categories.find { it.id == uiState.categoryId }
    // Отбираем места только из выбранной категории.
    val places = LocalPlacesDataProvider.places.filter { it.categoryId == uiState.categoryId }
    val selected = places.find { it.id == uiState.placeId }
    val title = when (screen) {
        CityScreen.Places.name -> category?.title ?: R.string.places
        CityScreen.Details.name -> if (expanded) category?.title ?: R.string.places else R.string.details
        else -> R.string.app_name
    }
    Scaffold(topBar = {
        TopAppBar(
            title = { Text(stringResource(title)) },
            navigationIcon = {
                if (screen != CityScreen.Categories.name) {
                    TextButton(onClick = { navController.navigateUp() }) { Text(stringResource(R.string.back)) }
                }
            }
        )
    }) { padding ->
        // Описываем переходы между категориями, списком и подробностями.
        NavHost(navController = navController, startDestination = CityScreen.Categories.name,
            modifier = Modifier.fillMaxSize().padding(padding)) {
            composable(CityScreen.Categories.name) {
                CategoryList(LocalPlacesDataProvider.categories, onClick = {
                    cityViewModel.selectCategory(it.id)
                    navController.navigate(CityScreen.Places.name)
                })
            }
            composable(CityScreen.Places.name) {
                // На широком экране список и подробности видны одновременно.
                if (expanded) {
                    CityListAndDetails(places, selected, cityViewModel::selectPlace)
                } else {
                    PlaceList(places, null, onClick = {
                        cityViewModel.selectPlace(it)
                        navController.navigate(CityScreen.Details.name)
                    })
                }
            }
            composable(CityScreen.Details.name) {
                if (expanded) CityListAndDetails(places, selected, cityViewModel::selectPlace)
                else PlaceDetails(selected)
            }
        }
    }
}

@Composable
fun CategoryList(categories: List<Category>, onClick: (Category) -> Unit, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { Text(stringResource(R.string.categories), style = MaterialTheme.typography.titleLarge) }
        items(categories, key = { it.id }) { category ->
            Card(onClick = { onClick(category) }, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(category.title), modifier = Modifier.padding(24.dp), style = MaterialTheme.typography.titleLarge)
            }
        }
    }
}

@Composable
fun PlaceList(places: List<Place>, selectedId: String?, onClick: (String) -> Unit, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier.fillMaxHeight(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        items(places, key = { it.id }) { place ->
            Card(onClick = { onClick(place.id) }, modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = if (place.id == selectedId) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant)) {
                Text(stringResource(place.title), modifier = Modifier.padding(20.dp), style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

@Composable
fun PlaceDetails(place: Place?, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        if (place == null) Text(stringResource(R.string.choose_place))
        else {
            Text(stringResource(place.title), style = MaterialTheme.typography.headlineMedium)
            HorizontalDivider()
            Text(stringResource(place.description), style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
fun CityListAndDetails(places: List<Place>, selected: Place?, onClick: (String) -> Unit) {
    Row(Modifier.fillMaxSize()) {
        PlaceList(places, selected?.id, onClick, Modifier.weight(1f))
        VerticalDivider()
        PlaceDetails(selected, Modifier.weight(1.5f))
    }
}

@Preview(showBackground = true)
@Composable
private fun CompactPreview() {
    CityTheme { CategoryList(LocalPlacesDataProvider.categories, {}) }
}

@Preview(showBackground = true, widthDp = 1000, heightDp = 600)
@Composable
private fun ExpandedPreview() {
    val places = LocalPlacesDataProvider.places.filter { it.categoryId == "parks" }
    CityTheme { CityListAndDetails(places, places.first(), {}) }
}
