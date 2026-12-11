import kotlinx.coroutines.*

fun main() = runBlocking {
    val job = launch {
        repeat(5) { delay(1000); println(it) }
    }
    delay(1500)
    job.cancelAndJoin()
    println("Cancelled")
}
