package academy.droid.jrnl.common.interactor

interface UseCase<out T, in Params> {

    suspend fun run(params: Params? = null): T
}