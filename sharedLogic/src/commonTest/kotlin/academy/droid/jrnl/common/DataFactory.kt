package academy.droid.jrnl.common

import kotlin.random.Random

object DataFactory {
    fun randomString(): String {
        val characters = ('A'..'Z') + ('a'..'z') + ('0'..'9')
        return buildString { repeat(10) { append(characters.random()) } }
    }

    fun randomInt(): Int {
        return Random.nextInt(1000)
    }

    fun randomLong(): Long {
        return randomInt().toLong()
    }
}