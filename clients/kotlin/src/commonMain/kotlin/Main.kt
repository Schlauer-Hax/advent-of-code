import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.websocket.DefaultClientWebSocketSession
import io.ktor.client.plugins.websocket.WebSockets
import io.ktor.client.plugins.websocket.webSocket
import io.ktor.websocket.Frame
import io.ktor.websocket.readText
import io.ktor.websocket.send
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.seconds
import kotlin.time.measureTimedValue

const val NAME = "kt"

expect fun env(name: String): String?

fun main() = runBlocking {
    val url = env("WEBSOCKETURL") ?: "ws://localhost:1337/"
    val client = HttpClient(CIO) { install(WebSockets) }
    println("Loaded ${solutions.keys}")
    while (true) {
        try {
            client.webSocket(url) {
                println("connected to $url")
                send("aocclient:$NAME:connected")
                for (frame in incoming) if (frame is Frame.Text) handle(frame.readText())
            }
        } catch (e: Exception) {
            if (e is CancellationException) {
                ensureActive()
            }
            println("connection failed: ${e.message}")
        }
        println("trying to reconnect")
        delay(1.seconds)
    }
}

suspend fun DefaultClientWebSocketSession.handle(message: String) {
    val split = message.split(':')
    if (split[0] != "aocserver") return
    when (split[1]) {
        "solutions" -> send("aocclient:$NAME:solutions:${solutions.keys.joinToString(", ")}")
        "run" -> launch(Dispatchers.Default) {
            val (runId, name) = split[2] to split[3]
            val input = split.drop(4).joinToString(":")
            println("running $name with runid $runId")
            val (result, time) = measureTimedValue {
                runCatching { solutions[name]?.run(input) ?: listOf(0, 0) }
                    .getOrElse { it.printStackTrace(); listOf("error", it.toString()) }
            }
            val ms = time.inWholeMicroseconds / 1000.0
            println("result for $name with runid $runId in ${ms}ms: $result")
            send("aocclient:$NAME:result:$runId:$ms:[${result[0]}, ${result[1]}]")
        }
    }
}
