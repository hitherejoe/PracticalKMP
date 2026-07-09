import Foundation
import SwiftUI
import JrnlKit

struct DashboardView: View {

    @ObservedObject var router: AppRouter

    init(path: AppRouter) {
        self.router = path
    }

    var body: some View {
        NavigationStack(path: $router.path) {
            FeedView(openComposer: { id in
                router.navigate(to: Destination.Composer(id: id))
            }, openSettings: {
                router.navigate(to: Destination.Settings())
            })
            .navigationDestination(for: Destination.self) { destination in
                switch destination {
                case is Destination.Composer:
                    ComposerView(id: (destination as! Destination.Composer).id, close: { router.pop() })
                case is Destination.Settings:
                    SettingsView()
                default:
                    SettingsView()
                }
            }
        }
       
    }

}

#Preview {
    DashboardView(path: AppRouter())
        .environmentObject(ThemeManager())
}
