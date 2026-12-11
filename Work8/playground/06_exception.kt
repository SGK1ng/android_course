import kotlinx.coroutines.*

fun main() = runBlocking {
    try {
        coroutineScope {
            val data = async { delay(100); error("Network error") }
            data.await()
        }
    } catch (e: IllegalStateException) {
        println(e.message)
    }
}
