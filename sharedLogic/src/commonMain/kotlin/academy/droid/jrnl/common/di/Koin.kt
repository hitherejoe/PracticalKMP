import academy.droid.jrnl.common.di.commonModule
import academy.droid.jrnl.common.di.platformModule
import org.koin.core.context.startKoin
import org.koin.core.parameter.parametersOf
import org.koin.core.scope.Scope
import org.koin.dsl.KoinAppDeclaration

fun initKoin(appDeclaration: KoinAppDeclaration = {}) = startKoin {
  modules(platformModule(), commonModule)
  appDeclaration()
}

fun initKoin() = initKoin {

}

internal inline fun <reified T> Scope.getWith(vararg params: Any?): T {
  return get(parameters = { parametersOf(*params) })
}
