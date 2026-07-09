
import Foundation
import SwiftUI
import JrnlKit

struct FeedView: View {

    @EnvironmentObject private var themeManager: ThemeManager

    @State private var viewModel = koin.feedViewModel()

    var openComposer: (String?) -> Void
    var openSettings: () -> Void

    var body: some View {
        Observing(viewModel.uiState) { content in
            ZStack {
                VStack(spacing: 0) {
                    headerView
                    contentView(for: content.state, items: content.items)
                    Spacer()
                }

                floatingActionButton
            }
            .alert(
                alertTitle(for: content.alert),
                isPresented: Binding(
                    get: { content.alert != nil },
                    set: { _ in viewModel.handleEvent(feedEvent: FeedEvent.DismissAlert()) }
                )
            ) {
                alertContent(for: content.alert)
            }
        }
        .navigationBarHidden(true)
        .onAppear {
            viewModel.loadEntries()
        }
    }
    
    private var headerView: some View {
        HStack {
            Text(NSLocalizedString("title_entries", comment: "Entries"))
                .font(.system(size: 32, weight: .bold))
                .foregroundStyle(themeManager.selectedTheme.onPrimarySurface)
            
            Spacer()
            
            Button(action: navigateToSettings) {
                Image(systemName: "gearshape")
                    .font(.system(size: 20))
                    .foregroundStyle(themeManager.selectedTheme.onPrimarySurface)
            }
        }
        .padding(.horizontal, 20)
        .padding(.top, 10)
        .padding(.bottom, 20)
    }
    
    private var floatingActionButton: some View {
        Button(action: navigateToComposer) {
            Image(systemName: "plus")
                .font(.system(size: 20, weight: .medium))
                .foregroundStyle(themeManager.selectedTheme.onPrimaryThemeColor)
                .frame(width: 56, height: 56)
                .background(themeManager.selectedTheme.primaryThemeColor)
                .clipShape(Circle())
                .shadow(color: .black.opacity(0.3), radius: 8, x: 0, y: 4)
        }
        .padding(.trailing, 20)
        .padding(.bottom, 20)
        .frame(maxWidth: .infinity, maxHeight: .infinity, alignment: .bottomTrailing)
    }
    
    @ViewBuilder
    private func contentView(for state: ResourceState, items: [JournalEntry]?) -> some View {
        switch state {
        case .success:
            if let items = items, !items.isEmpty {
                EntriesListView(
                    entries: items,
                    onDelete: deleteEntry,
                    onEdit: editEntry
                )
            } else {
                EmptyStateView()
            }
        case .error:
            ErrorStateView {
                viewModel.loadEntries()
            }
        case .loading:
            LoadingView()
        default:
            EmptyStateView()
        }
    }
    
    @ViewBuilder
    private func alertContent(for alert: FeedAlert?) -> some View {
        if let deleteAlert = alert as? FeedAlert.DeleteItem {
            Button(NSLocalizedString("action_feed_cancel", comment: "Cancel"), role: .cancel) {
                viewModel.handleEvent(feedEvent: FeedEvent.DismissAlert())
            }
            Button(NSLocalizedString("action_feed_delete", comment: "Delete"), role: .destructive) {
                viewModel.handleEvent(feedEvent: FeedEvent.DeleteItem(id: deleteAlert.id))
            }
        } else {
            Button(NSLocalizedString("action_feed_ok", comment: "OK")) {
                viewModel.handleEvent(feedEvent: FeedEvent.DismissAlert())
            }
        }
    }
    
    private func navigateToSettings() {
        openSettings()
    }

    private func navigateToComposer() {
        openComposer(nil)
    }
    
    private func deleteEntry(_ entry: JournalEntry) {
        viewModel.handleEvent(feedEvent: FeedEvent.RequestDeleteItem(id: entry.id!))
    }
    
    private func editEntry(_ entry: JournalEntry) {
        openComposer(entry.id)
    }
}

#Preview {
    FeedView(
        openComposer: { _ in },
        openSettings: {}
    )
    .environmentObject(ThemeManager())
}

private func alertTitle(for alert: FeedAlert?) -> String {
    switch alert {
    case is FeedAlert.DeleteItem:
        return NSLocalizedString("message_delete_feed_item", comment: "Delete item")
    default:
        return NSLocalizedString("message_error_feed_item", comment: "Error")
    }
}
