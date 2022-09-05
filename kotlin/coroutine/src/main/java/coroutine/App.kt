package coroutine

import kotlinx.coroutines.*
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.ReceiveChannel
import kotlinx.coroutines.channels.produce

//@OptIn(DelicateCoroutinesApi::class)
fun main() = runBlocking {
    println("hello world")

//    GlobalScope.launch {
//        repeat(7) {
//            println("12313123123")
//        }
//    }

//    val channel = Channel<Int>()
//    launch {
//        for (x in 1..5) {
//            channel.send(x * x)
//            delay(1000L)
//        }
//    }


    var cur = numbersFrom(2)
//    repeat(10) {
//        val prime = cur.receive()
//        println(prime)
////        cur = filter(cur, prime)
//    }

    for (y in cur) println(y)
    println("Done!")
//    coroutineContext.cancelChildren() // cancel all children to let main finish
}

// produce or actor method chanel autoclose
fun CoroutineScope.numbersFrom(start: Int) = produce<Int>() {
    var x = start
//    while (true) // infinite stream of integers from start
    repeat(10){
        send(x++)
        delay(1000L)
    }
}

fun CoroutineScope.filter(numbers: ReceiveChannel<Int>, prime: Int) = produce<Int> {
    for (x in numbers) if (x % prime != 0) send(x)
}
