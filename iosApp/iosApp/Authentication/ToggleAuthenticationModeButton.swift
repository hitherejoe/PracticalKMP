import SwiftUI
import JrnlKit
import Foundation

import SwiftUI
import JrnlKit
import Foundation

struct ToggleAuthenticationModeButton: View {
    
    @EnvironmentObject private var themeManager: ThemeManager
    
    let authenticationMode: AuthenticationMode
    let onToggle: () -> Void
    
    private var accountLabel: String {
        switch authenticationMode {
        case .signIn:
            return NSLocalizedString("action_need_account", comment: "")
        case .signUp:
            return NSLocalizedString("action_has_account", comment: "")
        }
    }
    
    var body: some View {
        Button(action: onToggle) {
            Text(accountLabel)
                .font(.system(size: 16, weight: .medium))
                .foregroundStyle(themeManager.selectedTheme.onSecondaryThemeColor)
                .frame(maxWidth: .infinity)
                .padding(.vertical, 18)
        }
        .background(
            RoundedRectangle(cornerRadius: 30)
                .fill(themeManager.selectedTheme.secondaryThemeColor)
        )
        .padding(.horizontal, 24)
    }
}

#Preview {
    VStack(spacing: 20) {
        ToggleAuthenticationModeButton(
            authenticationMode: .signIn,
            onToggle: {}
        )
        
        ToggleAuthenticationModeButton(
            authenticationMode: .signUp,
            onToggle: {}
        )
    }
    .environmentObject(ThemeManager())
}
