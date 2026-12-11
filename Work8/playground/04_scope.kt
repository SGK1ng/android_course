import kotlinx.coroutines.*

suspend fun weather(): String = coroutineScope {
    val forecast = async { delay(1000); "Sunny" }
    val temperature = async { delay(1000); "30°C" }
    "${forecast.await()}, ${temperature.await()}"
}
fun main() = runBlocking { println(weather()) }
