package com.example.bookshelf.ui.screens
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
import com.example.bookshelf.R
import com.example.bookshelf.model.Book
import com.example.bookshelf.ui.theme.BookshelfTheme
@Composable
fun HomeScreen(state: BookshelfUiState, onRetry: () -> Unit, modifier: Modifier = Modifier) {
    // Для загрузки, ошибки и успешного ответа используются разные компоненты.
    when (state) {
        BookshelfUiState.Loading -> LoadingScreen(modifier)
        BookshelfUiState.Error -> ErrorScreen(onRetry, modifier)
        is BookshelfUiState.Success -> if (state.items.isEmpty()) {
            Box(modifier, contentAlignment = Alignment.Center) { Text(stringResource(R.string.empty)) }
        } else BooksGridScreen(state.items, modifier)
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
fun BooksGridScreen(items: List<Book>, modifier: Modifier = Modifier) {
    LazyVerticalGrid(columns = GridCells.Adaptive(dimensionResource(R.dimen.grid_cell)),
        modifier = modifier, contentPadding = PaddingValues(dimensionResource(R.dimen.padding_small)),
        horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small)),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small))) {
        items(items, key = { it.id }) { item -> BookCard(item) }
    }
}
@Composable
fun BookCard(item: Book, modifier: Modifier = Modifier) {
    Card(modifier = modifier.fillMaxWidth()) {
        Column {
            NetworkImage(item.imgSrc, item.title, Modifier.fillMaxWidth().aspectRatio(0.7f))
            Text(item.title.ifBlank { stringResource(R.string.unknown_title) }, modifier = Modifier.padding(dimensionResource(R.dimen.padding_small)))
        }
    }
}
@Composable
private fun NetworkImage(url: String?, description: String, modifier: Modifier = Modifier) {
    // Coil загружает изображение асинхронно и кэширует его.
    AsyncImage(model = ImageRequest.Builder(LocalContext.current).data(url).crossfade(true).build(),
        contentDescription = description, modifier = modifier,
        contentScale = ContentScale.Fit,
        placeholder = painterResource(R.drawable.loading_img),
        error = painterResource(R.drawable.ic_broken_image),
        fallback = painterResource(R.drawable.ic_broken_image))
}
@Preview(showBackground = true)
@Composable
private fun SuccessPreview() {
    BookshelfTheme { HomeScreen(BookshelfUiState.Success(listOf(Book("1", "Jazz History", null))), {}, Modifier.fillMaxSize()) }
}
@Preview(showBackground = true)
@Composable
private fun ErrorPreview() {
    BookshelfTheme { ErrorScreen({}) }
}
