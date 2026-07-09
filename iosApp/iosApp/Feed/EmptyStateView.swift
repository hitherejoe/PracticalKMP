import Foundation
import SwiftUI
import JrnlKit

struct EmptyStateView: View {
    
    @EnvironmentObject private var themeManager: ThemeManager
    
    var body: some View {
        VStack(spacing: 24) {
            Spacer()
            
            ZStack {
                Circle()
                    .fill(themeManager.selectedTheme.onPrimarySurface.opacity(0.2))
                    .frame(width: 120, height: 120)

                Image(systemName: "note.text")
                    .resizable()
                    .aspectRatio(contentMode: .fit)
                    .frame(width: 48, height: 48)
                    .foregroundStyle(themeManager.selectedTheme.onPrimarySurface)
            }
            
            VStack(spacing: 8) {
                Text(NSLocalizedString("no_entries", comment: ""))
                    .font(.system(size: 24, weight: .semibold))
                    .foregroundColor(themeManager.selectedTheme.onPrimarySurface)
                
                Text(NSLocalizedString("message_no_entries", comment: ""))
                    .font(.system(size: 16, weight: .regular))
                    .foregroundColor(themeManager.selectedTheme.onPrimarySurface)
                    .multilineTextAlignment(.center)
                    .padding(.horizontal, 40)
            }
            
            Spacer()
        }
    }
}

#Preview {
    EmptyStateView()
        .environmentObject(ThemeManager())
}
