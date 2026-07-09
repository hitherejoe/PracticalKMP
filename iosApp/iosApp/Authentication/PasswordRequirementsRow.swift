import SwiftUI
import JrnlKit

struct PasswordRequirementRow: View {
    
    @EnvironmentObject private var themeManager: ThemeManager
    
    let requirement: PasswordRequirement
    let satisfied: Bool
    
    private var iconName: String {
        satisfied ? "checkmark.circle.fill" : "circle"
    }
    
    private var iconColor: Color {
        satisfied ? themeManager.selectedTheme.primaryThemeColor : Color.gray.opacity(0.4)
    }
    
    private var textColor: Color {
        satisfied ? themeManager.selectedTheme.primaryThemeColor : themeManager.selectedTheme.disabledTextColor
    }
    
    private var requirementText: String {
        switch requirement {
        case .capitalLetter:
            return NSLocalizedString("password_requirement_uppercase_letter", comment: "One uppercase letter")
        case .eightCharacters:
            return NSLocalizedString("password_requirement_characters", comment: "At least 8 characters")
        case .number:
            return NSLocalizedString("password_requirement_digit", comment: "One number")
        }
    }
    
    private var accessibilityLabel: String {
        let status = satisfied ?
            NSLocalizedString("requirement_satisfied", comment: "satisfied") :
            NSLocalizedString("requirement_not_satisfied", comment: "not satisfied")
        return "\(requirementText), \(status)"
    }
    
    var body: some View {
        HStack(spacing: 12) {
            Image(systemName: iconName)
                .font(.system(size: 14, weight: .medium))
                .foregroundStyle(iconColor)
                .frame(width: 20, height: 20)
                .animation(.spring(response: 0.3, dampingFraction: 0.6), value: satisfied)
            
            Text(requirementText)
                .font(.system(size: 14, weight: satisfied ? .medium : .regular))
                .foregroundStyle(textColor)
                .strikethrough(satisfied, color: textColor.opacity(0.6))
                .animation(.easeInOut(duration: 0.2), value: satisfied)
            
            Spacer()
        }
        .padding(.vertical, 2)
        .accessibilityElement(children: .ignore)
        .accessibilityLabel(accessibilityLabel)
    }
}

struct PasswordRequirementsList: View {
    
    @EnvironmentObject private var themeManager: ThemeManager
    
    let password: String
    let requirements: [PasswordRequirement]
    
    init(
        password: String,
        requirements: [PasswordRequirement] = PasswordRequirement.allCases
    ) {
        self.password = password
        self.requirements = requirements
    }
    
    var body: some View {
        VStack(alignment: .leading, spacing: 12) {
            VStack(alignment: .leading, spacing: 8) {
                ForEach(requirements, id: \.self) { requirement in
                    PasswordRequirementRow(
                        requirement: requirement,
                        satisfied: requirements.contains(requirement)
                    )
                }
            }
        }
        .padding(.vertical, 8)
    }
}

#Preview {
    VStack(spacing: 30) {
        VStack(alignment: .leading, spacing: 8) {
            PasswordRequirementRow(
                requirement: .eightCharacters,
                satisfied: true
            )
            
            PasswordRequirementRow(
                requirement: .capitalLetter,
                satisfied: false
            )
            
            PasswordRequirementRow(
                requirement: .number,
                satisfied: true
            )
        }
        .padding()
        
        Divider()
        
        PasswordRequirementsList(
            password: "MyPass123!"
        )
        .padding()
        
        Divider()
        
        PasswordRequirementsList(
            password: "weak"
        )
        .padding()
    }
    .environmentObject(ThemeManager())
}
