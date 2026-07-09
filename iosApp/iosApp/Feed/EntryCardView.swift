import Foundation
import SwiftUI
import JrnlKit

struct EntryCardView: View {
    
    @EnvironmentObject private var themeManager: ThemeManager
    
    let entry: JournalEntry
    let onDelete: () -> Void
    let onEdit: () -> Void
    
    private var formattedDate: String {
        guard let dateString = entry.createdAt else { return "" }
        let parser = ISO8601DateFormatter()
        guard let date = parser.date(from: dateString) else { return dateString }
        let formatter = DateFormatter()
        formatter.dateStyle = .long
        return formatter.string(from: date)
    }
    
    var body: some View {
        VStack(alignment: .leading, spacing: 12) {
            Text(formattedDate)
                .font(.system(size: 14, weight: .medium))
                .foregroundStyle(themeManager.selectedTheme.onSurfaceColor)
            
            Text(entry.text)
                .font(.system(size: 16, weight: .regular))
                .foregroundStyle(themeManager.selectedTheme.onSurfaceColor)
                .multilineTextAlignment(.leading)
                .frame(maxWidth: .infinity, alignment: .leading)
            
            HStack {
                Spacer()
                
                Button(action: onDelete) {
                    Text(NSLocalizedString("action_delete", comment: "Delete"))
                        .font(.system(size: 14, weight: .medium))
                        .foregroundStyle(themeManager.selectedTheme.primaryThemeColor)
                        .padding(.horizontal, 20)
                        .padding(.vertical, 8)
                        .background(
                            RoundedRectangle(cornerRadius: 20)
                                .stroke(themeManager.selectedTheme.primaryThemeColor, lineWidth: 1)
                        )
                }
                
                Button(action: onEdit) {
                    Text(NSLocalizedString("action_edit", comment: "Edit"))
                        .font(.system(size: 14, weight: .medium))
                        .foregroundStyle(themeManager.selectedTheme.onPrimaryThemeColor)
                        .padding(.horizontal, 20)
                        .padding(.vertical, 8)
                        .background(
                            RoundedRectangle(cornerRadius: 20)
                                .fill(themeManager.selectedTheme.primaryThemeColor)
                        )
                }
            }
        }
        .padding(20)
        .background(
            RoundedRectangle(cornerRadius: 16)
                .fill(themeManager.selectedTheme.surfaceColor)
        )
    }
}

#Preview {
    EntryCardView(
        entry: JournalEntry(
            id: "1",
            text: "Today was a great day. I managed to get a lot of work done and went for a long walk in the park.",
            createdAt: "2025-05-20T10:30:00Z",
            userId: "user1",
            status: .published
        ),
        onDelete: {},
        onEdit: {}
    )
    .padding()
    .environmentObject(ThemeManager())
}
