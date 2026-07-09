package academy.droid.jrnl.common.preferences

import android.content.Context
import com.russhwolf.settings.Settings
import com.russhwolf.settings.SharedPreferencesSettings
import org.koin.java.KoinJavaComponent.getKoin

actual fun provideSettings(): Settings {
    val context: Context = getKoin().get()
    val delegate = context.getSharedPreferences(
        "jrnl_app_preferences",
        Context.MODE_PRIVATE
    )
    return SharedPreferencesSettings(delegate)
}