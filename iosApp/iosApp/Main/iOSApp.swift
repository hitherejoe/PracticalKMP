import SwiftUI
import JrnlKit

@main
struct iOSApp: App {
    
    init() {
        KoinKt.doInitKoin()
    }
    
	var body: some Scene {
		WindowGroup {
            NavigationRootView()
		}
	}
}
