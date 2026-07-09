import SwiftUI
import JrnlKit
import Foundation

struct Hero: View {
    
    @EnvironmentObject private var themeManager: ThemeManager
    
    let mode: AuthenticationMode
    
    var body: some View {
        VStack(spacing: 32) {
            ZStack {
                Circle()
                    .fill(themeManager.selectedTheme.onPrimarySurface.opacity(0.15))
                    .frame(width: 120, height: 120)
                Image(systemName: "book.closed.fill")
                    .resizable()
                    .aspectRatio(contentMode: .fit)
                    .frame(width: 48, height: 48)
                    .foregroundStyle(themeManager.selectedTheme.onPrimarySurface)
            }
            
            VStack(spacing: 12) {
                Text(NSLocalizedString("title_welcome", comment: ""))
                    .font(.system(size: 28, weight: .semibold, design: .rounded))
                    .foregroundStyle(themeManager.selectedTheme.onPrimarySurface)
                    .multilineTextAlignment(.center)
            }
        }
        .padding(.horizontal, 24)
        .padding(.vertical, 32)
    }
}

#Preview {
    VStack(spacing: 50) {
        Hero(mode: .signIn)
        
        Divider()
        
        Hero(mode: .signUp)
    }
    .environmentObject(ThemeManager())
    .preferredColorScheme(.light)
}
