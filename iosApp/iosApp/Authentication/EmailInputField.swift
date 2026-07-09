import SwiftUI
import JrnlKit
import Foundation

struct EmailInputField: View {
    
    @EnvironmentObject private var themeManager: ThemeManager
    @FocusState private var isFocused: Bool
    
    let email: String
    let onEmailChanged: (String) -> Void
    
    init(
        email: String = "",
        onEmailChanged: @escaping (String) -> Void
    ) {
        self.email = email
        self.onEmailChanged = onEmailChanged
    }
    
    private var borderColor: Color {
        if isFocused {
            return themeManager.selectedTheme.primaryThemeColor
        } else {
            return Color.gray.opacity(0.3)
        }
    }
    
    private var borderWidth: CGFloat {
        (isFocused) ? 2 : 1
    }
    
    var body: some View {
        TextField(
            NSLocalizedString("hint_email", comment: ""),
            text: Binding(
                get: { email },
                set: onEmailChanged
            )
        )
        .textFieldStyle(.plain)
        .padding(.horizontal, 16)
        .padding(.vertical, 14)
        .background(
            RoundedRectangle(cornerRadius: 8)
                .fill(Color(.systemBackground))
                .stroke(borderColor, lineWidth: borderWidth)
        )
        .keyboardType(.emailAddress)
        .textInputAutocapitalization(.never)
        .autocorrectionDisabled()
        .focused($isFocused)
    }
}

#Preview {
    VStack(spacing: 20) {
        EmailInputField(
            email: "",
            onEmailChanged: { _ in }
        )
        
        EmailInputField(
            email: "invalid-email",
            onEmailChanged: { _ in }
        )
        
        EmailInputField(
            email: "user@example.com",
            onEmailChanged: { _ in }
        )
    }
    .padding()
    .environmentObject(ThemeManager())
}
