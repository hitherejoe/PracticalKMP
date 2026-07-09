import SwiftUI
import JrnlKit

public class AppRouter: ObservableObject {

    @Published var path: [Destination] = []

    func navigate(to destination: Destination) {
            path.append(destination)
        }

    func pop() {
        if !path.isEmpty {
            path.removeLast()
        }
    }

    func popTo(_ destination: Destination) {
        if let index = path.firstIndex(where: { $0 == destination }) {
            path.removeSubrange((index + 1)..<path.endIndex)
        }
    }

    func popToRoot() {
        path.removeAll()
    }
}
