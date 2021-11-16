package flow

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.runBlocking

//上流函数
fun simpleFlow() = flow {
    for (i in 1..3) {
        delay(10000)
        emit(i)
    }
}

fun main() {
    runBlocking {
        //下流接收数据
        simpleFlow().collect {
            println(it)
        }

        println("finished")
    }
}