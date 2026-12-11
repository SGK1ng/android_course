package com.example.amphibians.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.amphibians.R
import com.example.amphibians.model.Amphibian
import com.example.amphibians.ui.theme.AmphibiansTheme
@Composable
fun HomeScreen(state: AmphibiansUiState, onRetry: () -> Unit, modifier: Modifier = Modifier) {
    // Для загрузки, ошибки и успешного ответа используются разные компоненты.
    when (state) {
        AmphibiansUiState.Loading -> LoadingScreen(modifier)
        AmphibiansUiState.Error -> ErrorScreen(onRetry, modifier)
        is AmphibiansUiState.Success -> if (state.items.isEmpty()) {
            Box(modifier, contentAlignment = Alignment.Center) { Text(stringResource(R.string.empty)) }
        } else AmphibiansListScreen(state.items, modifier)
    }
}
@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
}
@Composable
fun ErrorScreen(onRetry: () -> Unit, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(dimensionResource(R.dimen.padding_medium)),
        verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(stringResource(R.string.loading_failed))
        Spacer(Modifier.height(dimensionResource(R.dimen.padding_small)))
        Button(onClick = onRetry) { Text(stringResource(R.string.retry)) }
    }
}
@Composable
fun AmphibiansListScreen(items: List<Amphibian>, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier, contentPadding = PaddingValues(dimensionResource(R.dimen.padding_medium)),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_medium))) {
        items(items) { item -> AmphibianCard(item) }
    }
}
@Composable
fun AmphibianCard(item: Amphibian, modifier: Modifier = Modifier) {
    Card(modifier = modifier.fillMaxWidth()) {
        Column {
            Text(stringResource(R.string.amphibian_title, item.name, item.type),
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(dimensionResource(R.dimen.padding_medium)))
            NetworkImage(item.imgSrc, item.name, Modifier.fillMaxWidth().aspectRatio(1.5f))
            Text(item.description, modifier = Modifier.padding(dimensionResource(R.dimen.padding_medium)))
        }
    }
}
@Composable
private fun NetworkImage(url: String?, description: String, modifier: Modifier = Modifier) {
    // Coil загружает изображение асинхронно и кэширует его.
    AsyncImage(model = ImageRequest.Builder(LocalContext.current).data(url).crossfade(true).build(),
        contentDescription = description, modifier = modifier,
        contentScale = ContentScale.Crop,
        placeholder = painterResource(R.drawable.loading_img),
        error = painterResource(R.drawable.ic_broken_image),
        fallback = painterResource(R.drawable.ic_broken_image))
}
@Preview(showBackground = true)
@Composable
private fun SuccessPreview() {
    AmphibiansTheme { HomeScreen(AmphibiansUiState.Success(listOf(Amphibian("Great Basin Spadefoot", "Toad", "An example description for preview.", ""))), {}, Modifier.fillMaxSize()) }
}
@Preview(showBackground = true)
@Composable
private fun ErrorPreview() {
    AmphibiansTheme { ErrorScreen({}) }
}
