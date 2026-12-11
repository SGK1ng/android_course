package com.example.work8
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.launch
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.ExperimentalCoroutinesApi
import org.junit.Assert.*
import org.junit.Test
@OptIn(ExperimentalCoroutinesApi::class)
class RaceParticipantTest {
    @Test fun run_reachesFinish() = runTest {
        val player = RaceParticipant("Test", maxProgress = 10, progressIncrement = 3)
        player.run()
        assertEquals(10, player.currentProgress)
        assertEquals(1f, player.progressFactor, 0.001f)
    }
    @Test fun reset_restoresInitialProgress() = runTest {
        val player = RaceParticipant("Test", maxProgress = 10, initialProgress = 2)
        player.run(); player.reset()
        assertEquals(2, player.currentProgress)
    }
    @Test fun start_updatesProgressAndPauseStopsIt() = runTest {
        val player = RaceParticipant("Test", progressDelayMillis = 100)
        val job = launch { player.run() }
        advanceTimeBy(100)
        runCurrent()
        assertEquals(1, player.currentProgress)
        job.cancelAndJoin()
        advanceTimeBy(1000)
        assertEquals(1, player.currentProgress)
    }
}
