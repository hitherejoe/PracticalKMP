import SwiftUI

struct ErrorStateView: View {

    @EnvironmentObject private var themeManager: ThemeManager

    let onRetry: () -> Void

    var body: some View {
        VStack(spacing: 24) {
            Spacer()

            ZStack {
                Circle()
                    .fill(themeManager.selectedTheme.errorColor.opacity(0.1))
                    .frame(width: 120, height: 120)
            }

            VStack(spacing: 8) {
                Text(NSLocalizedString("error_title", comment: "Something went wrong"))
                    .font(.system(size: 24, weight: .semibold))
                    .foregroundColor(themeManager.selectedTheme.onPrimarySurface)

                Text(NSLocalizedString("error_message", comment: "We couldn't load your entries"))
                    .font(.system(size: 16, weight: .regular))
                    .foregroundColor(themeManager.selectedTheme.onPrimarySurface)
                    .multilineTextAlignment(.center)
                    .padding(.horizontal, 40)
            }

            Button(action: onRetry) {
                Text(NSLocalizedString("action_retry", comment: "Try Again"))
                    .font(.system(size: 16, weight: .medium))
                    .padding(.horizontal, 32)
                    .padding(.vertical, 12)
            }
            .foregroundStyle(themeManager.selectedTheme.onPrimaryThemeColor)
            .background(themeManager.selectedTheme.primaryThemeColor)
            .clipShape(RoundedRectangle(cornerRadius: 24))

            Spacer()
        }
    }
}

#Preview {
    ErrorStateView(onRetry: {})
        .environmentObject(ThemeManager())
}
