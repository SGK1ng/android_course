package com.example.work8.ui
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.work8.R
import com.example.work8.RaceParticipant
import com.example.work8.ui.theme.RaceTrackerTheme
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RaceTrackerApp() {
    val playerOneName = stringResource(R.string.player_one)
    val playerTwoName = stringResource(R.string.player_two)
    val playerOne = remember(playerOneName) { RaceParticipant(playerOneName) }
    val playerTwo = remember(playerTwoName) { RaceParticipant(playerTwoName, progressDelayMillis = 50) }
    var raceInProgress by remember { mutableStateOf(false) }
    // Две дочерние корутины работают одновременно. Pause отменяет эффект.
    LaunchedEffect(raceInProgress, playerOne, playerTwo) {
        if (raceInProgress) {
            coroutineScope {
                launch { playerOne.run() }
                launch { playerTwo.run() }
            }
            raceInProgress = false
        }
    }
    Scaffold(topBar = { CenterAlignedTopAppBar(title = { Text(stringResource(R.string.app_name)) }) }) { padding ->
        RaceTrackerScreen(playerOne, playerTwo, raceInProgress,
            onRun = { raceInProgress = !raceInProgress },
            onReset = { raceInProgress = false; playerOne.reset(); playerTwo.reset() },
            modifier = Modifier.padding(padding))
    }
}
@Composable
fun RaceTrackerScreen(playerOne: RaceParticipant, playerTwo: RaceParticipant, raceInProgress: Boolean,
                      onRun: () -> Unit, onReset: () -> Unit, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(dimensionResource(R.dimen.padding_large)),
        verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        StatusIndicator(playerOne)
        Spacer(Modifier.height(dimensionResource(R.dimen.padding_large)))
        StatusIndicator(playerTwo)
        Spacer(Modifier.height(dimensionResource(R.dimen.padding_large)))
        Button(onClick = onRun, enabled = raceInProgress || playerOne.currentProgress < playerOne.maxProgress || playerTwo.currentProgress < playerTwo.maxProgress,
            modifier = Modifier.fillMaxWidth()) { Text(stringResource(if (raceInProgress) R.string.pause else R.string.start)) }
        OutlinedButton(onClick = onReset, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.reset)) }
    }
}
@Composable
fun StatusIndicator(player: RaceParticipant) {
    Column(Modifier.fillMaxWidth()) {
        Text(player.name, style = MaterialTheme.typography.titleLarge)
        LinearProgressIndicator(progress = { player.progressFactor }, modifier = Modifier.fillMaxWidth())
        Text(stringResource(R.string.progress, (player.progressFactor * 100).toInt()), modifier = Modifier.align(Alignment.End))
    }
}
@Preview(showBackground = true)
@Composable
private fun RaceTrackerPreview() {
    RaceTrackerTheme { RaceTrackerScreen(RaceParticipant("Player 1", initialProgress = 25), RaceParticipant("Player 2", initialProgress = 50), false, {}, {}) }
}
