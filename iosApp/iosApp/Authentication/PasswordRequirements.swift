import SwiftUI
import JrnlKit
import Foundation

struct PasswordRequirements: View {
    
    let satisfiedPasswordRequirements: [PasswordRequirement]
    
    var body: some View {
        VStack(alignment: .leading, spacing: 10) {
            ForEach(PasswordRequirement.allCases, id: \.self) { requirement in
                PasswordRequirementRow(
                    requirement: requirement,
                    satisfied: satisfiedPasswordRequirements.contains(requirement)
                )
            }
        }
        .padding(.horizontal, 20)
    }
}

#Preview {
    VStack(spacing: 20) {
        PasswordRequirements(
            satisfiedPasswordRequirements: [.eightCharacters, .capitalLetter]
        )

        Divider()

        PasswordRequirements(
            satisfiedPasswordRequirements: PasswordRequirement.allCases
        )
    }
    .environmentObject(ThemeManager())
}
