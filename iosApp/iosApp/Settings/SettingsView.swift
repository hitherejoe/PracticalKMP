import Foundation
import SwiftUI
import JrnlKit

struct SettingsView: View {
    
    @EnvironmentObject private var themeManager: ThemeManager
    @State private var emailAddress = ""
    @State private var password = ""
    
    @State private var viewModel = koin.settingsViewModel()
    
    var body: some View {
        Observing(viewModel.uiState) { state in
            NavigationView {
                List {
                    Section {
                        SettingsRow(
                            title: NSLocalizedString("item_update_email", comment: "Update Email"),
                            icon: "envelope"
                        ) {
                            viewModel.handleEvent(event: SettingsEvent.RequestUpdateEmail())
                        }
                        
                        SettingsRow(
                            title: NSLocalizedString("item_update_password", comment: "Update Password"),
                            icon: "key"
                        ) {
                            viewModel.handleEvent(event: SettingsEvent.RequestUpdatePassword())
                        }
                        
                        SettingsRow(
                            title: NSLocalizedString("item_delete_account", comment: "Delete Account"),
                            icon: "person.fill.xmark"
                        ) {
                            
                        }
                        
                        SettingsRow(
                            title: NSLocalizedString("item_sign_out", comment: "Sign Out"),
                            icon: "rectangle.portrait.and.arrow.right"
                        ) {
                            handleSignOut()
                        }
                    } header: {
                        Text(NSLocalizedString("section_account", comment: "Account"))
                    }.listRowInsets(EdgeInsets(top: 8, leading: 0, bottom: 8, trailing: 0))
                        .listRowSeparator(.hidden)
                    
                    Section {
                        SettingsRow(
                            title: NSLocalizedString("item_privacy", comment: "Privacy Policy"),
                            icon: "hand.raised"
                        ) {
                            
                        }
                        
                        SettingsRow(
                            title: NSLocalizedString("item_terms", comment: "Terms & Conditions"),
                            icon: "doc.text"
                        ) {
                            
                        }
                    } header: {
                        Text(NSLocalizedString("section_legal", comment: "Legal"))
                    }.listRowInsets(EdgeInsets(top: 8, leading: 0, bottom: 8, trailing: 0))
                        .listRowSeparator(.hidden)
                }
                .listStyle(.insetGrouped)
                .navigationTitle(NSLocalizedString("title_settings", comment: "Settings"))
                .navigationBarTitleDisplayMode(.large)
            }
            .navigationViewStyle(StackNavigationViewStyle())
            
            .alert(
                alertTitle(for: state.alert),
                isPresented: Binding(
                    get: { state.alert != nil },
                    set: { _ in viewModel.handleEvent(event: SettingsEvent.DismissAlert()) }
                )
            ) {
                alertContent(for: state.alert)
            } message: {
                if let alert = state.alert {
                    Text(alertMessage(for: alert))
                }
            }
        }
    }
    
    private func handleSignOut() {
        viewModel.handleEvent(event: SettingsEvent.SignOut())
    }
    
    private func alertTitle(for alert: SettingsAlert?) -> String {
        guard let alert = alert else {
            return NSLocalizedString("error_unknown", comment: "Unknown Error")
        }
        return alertTitle(for: alert)
    }
    
    private func alertMessage(for alert: SettingsAlert) -> String {
        switch alert {
        case is SettingsAlert.UpdateEmail:
            return NSLocalizedString("message_update_email", comment: "Enter your new email address")
        case is SettingsAlert.UpdatePassword:
            return NSLocalizedString("message_update_password", comment: "Enter your new password")
        case is SettingsAlert.ErrorUpdatingEmail:
            return NSLocalizedString("message_error_update_email", comment: "Failed to update email. Please try again.")
        case is SettingsAlert.ErrorUpdatingPassword:
            return NSLocalizedString("message_error_update_password", comment: "Failed to update password. Please try again.")
        default:
            return NSLocalizedString("message_error_unknown", comment: "An unexpected error occurred")
        }
    }
    
    @ViewBuilder
    private func alertContent(for alert: SettingsAlert?) -> some View {
        switch alert {
        case is SettingsAlert.UpdateEmail:
            TextField(NSLocalizedString("hint_email", comment: "Email"), text: $emailAddress)
                .keyboardType(.emailAddress)
                .textInputAutocapitalization(.never)
            
            Button(NSLocalizedString("action_update", comment: "Update")) {
                viewModel.handleEvent(event: SettingsEvent.UpdateEmail(email: emailAddress))
                emailAddress = ""
            }
            .disabled(emailAddress.isEmpty)
            
            Button(NSLocalizedString("action_cancel", comment: "Cancel"), role: .cancel) {
                emailAddress = ""
            }
            
        case is SettingsAlert.UpdatePassword:
            SecureField(NSLocalizedString("hint_password", comment: "Password"), text: $password)
            
            Button(NSLocalizedString("action_update", comment: "Update")) {
                viewModel.handleEvent(event: SettingsEvent.UpdatePassword(password: password))
                password = ""
            }
            .disabled(password.isEmpty)
            
            Button(NSLocalizedString("action_cancel", comment: "Cancel"), role: .cancel) {
                password = ""
            }
            
        default:
            Button(NSLocalizedString("action_ok", comment: "OK"), role: .cancel) {}
        }
    }
}

#Preview {
    SettingsView()
        .environmentObject(ThemeManager())
}
