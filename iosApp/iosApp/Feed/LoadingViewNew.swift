import Foundation
import SwiftUI
import JrnlKit

struct LoadingView: View {
    var body: some View {
        ZStack {
            ProgressView()
        }
        .frame(maxWidth: .infinity, maxHeight: .infinity)
    }
}

#Preview {
    LoadingView()
}
