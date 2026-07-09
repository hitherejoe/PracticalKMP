package academy.droid.jrnl.common.navigation

sealed class NavigationCommand {
    data class To(val directions: Destination) : NavigationCommand()

    data object Back : NavigationCommand()
}
