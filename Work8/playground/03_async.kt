import kotlinx.coroutines.*

fun main() = runBlocking {
    val forecast = async { delay(1000); "Sunny" }
    val temperature = async { delay(1000); "30°C" }
    println("${forecast.await()}, ${temperature.await()}")
}
