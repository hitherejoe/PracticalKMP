import Foundation
import SwiftUI
import JrnlKit

struct ComposerView: View {
    
    @EnvironmentObject private var themeManager: ThemeManager
    
    @State private var viewModel = koin.composerViewModel()
    private let id: String?
    var close: () -> Void

    init(id: String? = nil, close: @escaping () -> Void = {}) {
        self.id = id
        self.close = close
    }
    
    private var navigationTitle: String {
        id == nil ?
            NSLocalizedString("title_new_entry", comment: "New Entry") :
            NSLocalizedString("title_existing_entry", comment: "Edit Entry")
    }
    
    private var dateFormatter: DateFormatter {
        let formatter = DateFormatter()
        formatter.dateFormat = "yyyy-MM-dd'T'HH:mm:ss'Z'"
        return formatter
    }
    
    var body: some View {
        Observing(viewModel.uiState) { state in
            textEditor(for: state)
            .toolbar {
                ToolbarItem {
                    saveButton(canSave: state.canSaveEntry)
                }
            }
            .navigationTitle(navigationTitle)
            .alert(
                state.error ?? NSLocalizedString("default_error_title", comment: "Error"),
                isPresented: Binding(
                    get: { state.error != nil },
                    set: { _ in viewModel.handleEvent(feedEvent: ComposeEvent.DismissError()) }
                )
            ) {
                Button(NSLocalizedString("action_ok", comment: "OK"), role: .cancel) {}
            }
            .onAppear {
                loadEntryIfNeeded()
            }
            .collect(flow: viewModel.composerSideEffects) { sideEffect in
                if sideEffect is ComposerSideEffect.CloseComposer {
                    close()
                }
            }
        }
    }
    
    private func textEditor(for state: ComposerState) -> some View {
        TextEditor(
            text: Binding(
                get: { state.entry.text },
                set: { value in
                    viewModel.handleEvent(feedEvent: ComposeEvent.TextChanged(text: value))
                }
            )
        )
        .font(.system(size: 16, weight: .regular))
        .foregroundStyle(themeManager.selectedTheme.onSurfaceColor)
        .background(Color.clear)
        .scrollContentBackground(.hidden)
        .padding(.horizontal, 16)
        .padding(.top, 8)
        .overlay(
            placeholderText(isVisible: state.entry.text.isEmpty)
        )
    }
    
    private func placeholderText(isVisible: Bool) -> some View {
        Text(NSLocalizedString("hint_composer", comment: ""))
            .font(.system(size: 16, weight: .regular))
            .foregroundStyle(themeManager.selectedTheme.onPrimarySurface)
            .opacity(isVisible ? 1 : 0)
            .frame(maxWidth: .infinity, maxHeight: .infinity, alignment: .topLeading)
            .padding(.horizontal, 18)
            .padding(.top, 16)
            .allowsHitTesting(false)
    }
    
    private func saveButton(canSave: Bool) -> some View {
        Button(action: saveEntry) {
            Text(NSLocalizedString("action_save", comment: "Save"))
                .foregroundStyle(canSave ? themeManager.selectedTheme.primaryThemeColor : themeManager.selectedTheme.disabledTextColor)
        }
        .disabled(!canSave)
    }
    
    private func saveEntry() {
        let currentDate = Date()
        let formattedDate = dateFormatter.string(from: currentDate)
        viewModel.handleEvent(feedEvent: ComposeEvent.SaveEntry(time: formattedDate))
    }
    
    private func loadEntryIfNeeded() {
        if let entryId = id {
            viewModel.loadEntry(id: entryId)
        }
    }
}

#Preview {
    NavigationStack {
        ComposerView()
    }
    .environmentObject(ThemeManager())
}
