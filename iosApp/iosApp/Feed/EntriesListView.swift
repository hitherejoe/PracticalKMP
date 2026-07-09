import Foundation
import SwiftUI
import JrnlKit

struct EntriesListView: View {
    
    let entries: [JournalEntry]
    let onDelete: (JournalEntry) -> Void
    let onEdit: (JournalEntry) -> Void
    
    var body: some View {
        ScrollView {
            LazyVStack(spacing: 16) {
                ForEach(entries) { entry in
                    EntryCardView(
                        entry: entry,
                        onDelete: { onDelete(entry) },
                        onEdit: { onEdit(entry) }
                    )
                }
            }
            .padding(.horizontal, 20)
            .padding(.bottom, 100)
        }
    }
}

#Preview {
    EntriesListView(
        entries: [
            JournalEntry(
                id: "1",
                text: "Today was a great day. I managed to get a lot of work done and went for a long walk in the park.",
                createdAt: "2025-05-20T10:30:00Z",
                userId: "user1",
                status: .published
            ),
            JournalEntry(
                id: "2",
                text: "Spent the morning reading and the afternoon coding a new feature.",
                createdAt: "2025-05-19T14:00:00Z",
                userId: "user1",
                status: .published
            )
        ],
        onDelete: { _ in },
        onEdit: { _ in }
    )
    .environmentObject(ThemeManager())
}
