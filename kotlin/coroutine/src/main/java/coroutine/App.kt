package coroutine

import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

@OptIn(DelicateCoroutinesApi::class)
fun main() {
    println("hello world")

    GlobalScope.launch {
        repeat(7) {
            println("12313123123")
        }
    }
}