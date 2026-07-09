import Foundation
import SwiftUI
import JrnlKit

struct NavigationRootView: View {

    @StateObject var themeManager = ThemeManager()
    var viewModel = koin.navigationViewModel

    @ObservedObject var router: AppRouter
    @State var isLoggedIn: Bool

    init() {
        self.router = AppRouter()
        self.isLoggedIn = false
    }

    var body: some View {
        ZStack {
            if (!self.isLoggedIn) {
                AuthenticationView()
                    .environmentObject(themeManager)
            } else {
                DashboardView(path: self.router)
                    .environmentObject(themeManager)
            }
        }.collect(flow: viewModel.navigationCommands) { command in
            let destination: Destination? = {
                if command is NavigationCommand.To {
                    return (command as! NavigationCommand.To).directions
                } else {
                    return nil
                }
            }()
            if (destination is Destination.Authentication) {
                self.router.popToRoot()
                self.isLoggedIn = false
            } else {
                self.isLoggedIn = true
                if (command is NavigationCommand.Back) {
                    self.router.pop()
                } else if (!(destination is Destination.Dashboard)) {
                    self.router.path.append(destination!)
                }
            }
        }
    }
}

#Preview {
    NavigationRootView()
}
