import kotlinx.coroutines.*

suspend fun forecast(): String { delay(1000); return "Sunny" }
suspend fun temperature(): String { delay(1000); return "30°C" }
fun main() = runBlocking {
    println("Weather forecast")
    println(forecast())
    println(temperature())
}
