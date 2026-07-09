import SwiftUI
import JrnlKit
import Foundation

struct PasswordInputField: View {
    
    @EnvironmentObject private var themeManager: ThemeManager
    @FocusState private var isFocused: Bool
    @State private var isPasswordVisible = false
    
    let password: String
    let onPasswordChanged: (String) -> Void

    init(
        password: String = "",
        onPasswordChanged: @escaping (String) -> Void
    ) {
        self.password = password
        self.onPasswordChanged = onPasswordChanged
    }

    private var borderColor: Color {
        if isFocused {
            return themeManager.selectedTheme.primaryThemeColor
        } else {
            return Color.gray.opacity(0.3)
        }
    }

    private var borderWidth: CGFloat {
        isFocused ? 2 : 1
    }
    
    var body: some View {
        HStack {
            Group {
                if isPasswordVisible {
                    TextField(
                        NSLocalizedString("hint_password", comment: ""),
                        text: Binding(
                            get: { password },
                            set: onPasswordChanged
                        )
                    )
                } else {
                    SecureField(
                        NSLocalizedString("hint_password", comment: ""),
                        text: Binding(
                            get: { password },
                            set: onPasswordChanged
                        )
                    )
                }
            }
            .textFieldStyle(.plain)
            .focused($isFocused)

            Button(action: {
                    isPasswordVisible.toggle()
                }) {
                    Image(systemName: isPasswordVisible ? "eye.slash" : "eye")
                        .foregroundStyle(Color.gray)
                        .font(.system(size: 16))
                }
                .accessibilityLabel(isPasswordVisible ?
                                  NSLocalizedString("hide_password", comment: "Hide password") :
                                  NSLocalizedString("show_password", comment: "Show password"))
        }
        .padding(.horizontal, 16)
        .padding(.vertical, 14)
        .background(
            RoundedRectangle(cornerRadius: 8)
                .fill(Color(.systemBackground))
                .stroke(borderColor, lineWidth: borderWidth)
        )
        .autocorrectionDisabled()
        .textInputAutocapitalization(.never)
    }
}

#Preview {
    VStack(spacing: 20) {
        PasswordInputField(
            password: "",
            onPasswordChanged: { _ in }
        )
        
        PasswordInputField(
            password: "weak",
            onPasswordChanged: { _ in }
        )
        
        PasswordInputField(
            password: "StrongPassword123!",
            onPasswordChanged: { _ in }
        )
    }
    .padding()
    .environmentObject(ThemeManager())
}
