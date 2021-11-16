package flow

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.runBlocking

//上流函数
fun simpleFlow() = flow {
    for (i in 1..3) {
        println(Thread.currentThread().id)
        println("====")
        delay(1000)
        emit(i)
    }
}

suspend fun main() {
    println(Thread.currentThread().id)

    runBlocking {
        simpleFlow().collect {
            println("hello")
        }
    }

    println("ending")

}