import SwiftUI
import JrnlKit
import Foundation

struct AuthenticateButton: View {
    
    @EnvironmentObject private var themeManager: ThemeManager
    
    let authenticationMode: AuthenticationMode
    let isEnabled: Bool
    let onAuthenticate: () -> Void
    
    private var buttonText: String {
        switch authenticationMode {
        case .signIn:
            return NSLocalizedString("action_sign_in", comment: "")
        case .signUp:
            return NSLocalizedString("action_sign_up", comment: "")
        }
    }
    
    private var foregroundColor: Color {
        isEnabled ? themeManager.selectedTheme.onPrimaryThemeColor : themeManager.selectedTheme.disabledTextColor
    }
    
    private var backgroundColor: Color {
        isEnabled ? themeManager.selectedTheme.primaryThemeColor : themeManager.selectedTheme.disabledButtonColor
    }
    
    var body: some View {
        Button(action: onAuthenticate) {
            Text(buttonText)
                .font(.system(size: 18, weight: .medium))
                .frame(maxWidth: .infinity)
                .padding(.vertical, 18)
        }
        .foregroundStyle(foregroundColor)
        .background(
            RoundedRectangle(cornerRadius: 30)
                .fill(backgroundColor)
        )
        .padding(.horizontal, 24)
        .disabled(!isEnabled)
        .accessibilityHint(authenticationMode == .signIn ?
                          NSLocalizedString("sign_in_hint", comment: "Double tap to sign in") :
                          NSLocalizedString("sign_up_hint", comment: "Double tap to sign up"))
    }
}

#Preview {
    VStack(spacing: 20) {
        AuthenticateButton(
            authenticationMode: .signIn,
            isEnabled: true,
            onAuthenticate: {}
        )
        
        AuthenticateButton(
            authenticationMode: .signUp,
            isEnabled: false,
            onAuthenticate: {}
        )
    }
    .environmentObject(ThemeManager())
}
