package com.example.marsphotos.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import com.example.marsphotos.R
import com.example.marsphotos.model.MarsPhoto
import com.example.marsphotos.ui.theme.MarsPhotosTheme
@Composable
fun HomeScreen(state: MarsUiState, onRetry: () -> Unit, modifier: Modifier = Modifier) {
    // Для загрузки, ошибки и успешного ответа используются разные компоненты.
    when (state) {
        MarsUiState.Loading -> LoadingScreen(modifier)
        MarsUiState.Error -> ErrorScreen(onRetry, modifier)
        is MarsUiState.Success -> if (state.items.isEmpty()) {
            Box(modifier, contentAlignment = Alignment.Center) { Text(stringResource(R.string.empty)) }
        } else PhotosGridScreen(state.items, modifier)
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
fun PhotosGridScreen(items: List<MarsPhoto>, modifier: Modifier = Modifier) {
    LazyVerticalGrid(columns = GridCells.Adaptive(dimensionResource(R.dimen.grid_cell)),
        modifier = modifier, contentPadding = PaddingValues(dimensionResource(R.dimen.padding_small)),
        horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small)),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small))) {
        items(items, key = { it.id }) { item -> MarsPhotoCard(item) }
    }
}
@Composable
fun MarsPhotoCard(item: MarsPhoto, modifier: Modifier = Modifier) {
    Card(modifier = modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(defaultElevation = dimensionResource(R.dimen.padding_small))) {
        Column {
            NetworkImage(item.imgSrc, stringResource(R.string.mars_photo), Modifier.fillMaxWidth().aspectRatio(1.5f))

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
    MarsPhotosTheme { HomeScreen(MarsUiState.Success(List(10) { MarsPhoto(it.toString(), "") }), {}, Modifier.fillMaxSize()) }
}
@Preview(showBackground = true)
@Composable
private fun ErrorPreview() {
    MarsPhotosTheme { ErrorScreen({}) }
}
