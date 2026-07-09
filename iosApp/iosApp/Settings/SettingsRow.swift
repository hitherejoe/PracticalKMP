import Foundation
import SwiftUI
import JrnlKit

struct SettingsRow: View {
    
    @EnvironmentObject private var themeManager: ThemeManager
    
    let title: String
    let icon: String?
    let destructive: Bool
    let action: () -> Void

    init(
        title: String,
        icon: String? = nil,
        destructive: Bool = false,
        action: @escaping () -> Void
    ) {
        self.title = title
        self.icon = icon
        self.destructive = destructive
        self.action = action
    }

    var body: some View {
        Button(action: action) {
            HStack(spacing: 12) {
                if let icon = icon {
                    Image(systemName: icon)
                        .font(.system(size: 16, weight: .medium))
                        .foregroundStyle(destructive ? themeManager.selectedTheme.errorColor : themeManager.selectedTheme.primaryThemeColor)
                        .frame(width: 24, height: 24)
                }
                
                Text(title)
                    .font(.system(size: 16, weight: .medium))
                    .foregroundStyle(destructive ? themeManager.selectedTheme.errorColor : themeManager.selectedTheme.onPrimarySurface)
                    .multilineTextAlignment(.leading)
                
                Spacer()
            }
            .padding(.horizontal, 16)
            .padding(.vertical, 12)
            .contentShape(Rectangle())
        }
        .buttonStyle(SettingsRowButtonStyle())
    }
}

#Preview {
    VStack(spacing: 8) {
        SettingsRow(
            title: "Update Email",
            icon: "envelope",
            action: {}
        )

        SettingsRow(
            title: "Delete Account",
            icon: "person.fill.xmark",
            destructive: true,
            action: {}
        )
    }
    .padding()
    .environmentObject(ThemeManager())
}

struct SettingsRowButtonStyle: ButtonStyle {
    func makeBody(configuration: Configuration) -> some View {
        configuration.label
            .background(
                RoundedRectangle(cornerRadius: 8)
                    .fill(configuration.isPressed ? Color.gray.opacity(0.1) : Color.clear)
            )
    }
}
