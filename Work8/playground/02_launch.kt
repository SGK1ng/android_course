import kotlinx.coroutines.*

fun main() = runBlocking {
    launch { delay(1000); println("Sunny") }
    launch { delay(1000); println("30°C") }
    println("Weather forecast")
}
