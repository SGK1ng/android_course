package com.example.work8
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay
class RaceParticipant(
    val name: String,
    val maxProgress: Int = 100,
    private val progressDelayMillis: Long = 100,
    private val progressIncrement: Int = 1,
    private val initialProgress: Int = 0
) {
    init {
        require(maxProgress > 0 && progressIncrement > 0 && progressDelayMillis > 0)
        require(initialProgress in 0..maxProgress)
    }
    var currentProgress by mutableIntStateOf(initialProgress)
        private set
    val progressFactor: Float get() = currentProgress.toFloat() / maxProgress
    // delay приостанавливает корутину, но не блокирует главный поток.
    suspend fun run() {
        while (currentProgress < maxProgress) {
            delay(progressDelayMillis)
            currentProgress += minOf(progressIncrement, maxProgress - currentProgress)
        }
    }
    fun reset() { currentProgress = initialProgress }
}
