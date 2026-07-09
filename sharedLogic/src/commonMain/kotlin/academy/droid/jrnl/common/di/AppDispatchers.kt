package academy.droid.jrnl.common.di

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO

open class AppDispatchers(
    open val io: CoroutineDispatcher = Dispatchers.IO,
    open val main: CoroutineDispatcher = Dispatchers.Main,
    open val default: CoroutineDispatcher = Dispatchers.Default
)