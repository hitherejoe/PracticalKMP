package academy.droid.jrnl.android

import academy.droid.jrnl.composer.di.composeModule
import android.app.Application
import initKoin
import org.koin.android.ext.koin.androidContext

class App : Application() {

  override fun onCreate() {
    super.onCreate()
    initKoin {
      androidContext(this@App)
    }
  }
}
