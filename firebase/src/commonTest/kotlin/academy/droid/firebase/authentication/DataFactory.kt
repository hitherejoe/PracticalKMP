package academy.droid.firebase.authentication

object DataFactory {
    fun randomString(): String {
        val characters = ('A'..'Z') + ('a'..'z') + ('0'..'9')
        return buildString { repeat(10) { append(characters.random()) } }
    }
}