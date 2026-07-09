import SwiftUI
import JrnlKit
import Foundation

struct PasswordRequirementText: View {
    
    var label: String
    var satisfied: Bool
    
    var foregroundColor: Color {
        if (satisfied) {
            return .green
        } else {
            return .gray
        }
    }
    
    var body: some View {
        HStack {
            Text(label)
                .foregroundStyle(foregroundColor)
        }
    }
}

#Preview {
    VStack(spacing: 12) {
        PasswordRequirementText(label: "At least 8 characters", satisfied: true)
        PasswordRequirementText(label: "One uppercase letter", satisfied: false)
        PasswordRequirementText(label: "One number", satisfied: true)
    }
    .padding()
}
