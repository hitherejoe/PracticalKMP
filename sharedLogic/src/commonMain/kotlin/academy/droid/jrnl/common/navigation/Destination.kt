package academy.droid.jrnl.common.navigation

sealed class Destination {

    data object Splash: Destination()
    data object Authentication: Destination()
    data object Dashboard: Destination()
    data class Composer(val id: String? = null) : Destination()
    data object Settings: Destination()

}