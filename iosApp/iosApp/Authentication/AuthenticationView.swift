import SwiftUI
import JrnlKit

struct AuthenticationView: View {
    
    @EnvironmentObject private var themeManager: ThemeManager
    
    @State private var viewModel = koin.authenticationViewModel()
    
    var body: some View {
        Observing(viewModel.uiState) { state in
            VStack(spacing: 0) {
                Spacer()
                Hero(mode: state.authenticationMode)
                Spacer()
                
                VStack(spacing: 28) {
                    VStack(spacing: 20) {
                        EmailInputField(
                            email: state.email ?? "",
                            onEmailChanged: { email in
                                viewModel.handleEvent(
                                    authenticationEvent: AuthenticationEvent.EmailChanged(emailAddress: email)
                                )
                            }
                        )
                        
                        PasswordInputField(
                            password: state.password ?? "",
                            onPasswordChanged: { password in
                                viewModel.handleEvent(
                                    authenticationEvent: AuthenticationEvent.PasswordChanged(password: password)
                                )
                            }
                        )
                    }
                    .padding(.horizontal, 24)
                    
                    if state.authenticationMode == .signUp {
                        PasswordRequirements(
                            satisfiedPasswordRequirements: state.satisfiedPasswordRequirements
                        )
                    }
                    
                    VStack(spacing: 16) {
                        AuthenticateButton(
                            authenticationMode: state.authenticationMode,
                            isEnabled: state.isFormValid()
                        ) {
                            viewModel.handleEvent(
                                authenticationEvent: AuthenticationEvent.Authenticate()
                            )
                        }
                        
                        ToggleAuthenticationModeButton(
                            authenticationMode: state.authenticationMode
                        ) {
                            viewModel.handleEvent(
                                authenticationEvent: AuthenticationEvent.ToggleAuthenticationMode()
                            )
                        }
                    }
                }
                .padding(.top, 28)
                .padding(.bottom, 32)
                .background(
                    RoundedRectangle(cornerRadius: 24)
                        .fill(themeManager.selectedTheme.surfaceColor)
                        .ignoresSafeArea(.container, edges: .bottom)
                )
            }
            .background(themeManager.selectedTheme.primarySurface)
            .alert(
                state.error ?? NSLocalizedString("default_error_title", comment: ""),
                isPresented: Binding(
                    get: { state.error != nil },
                    set: { _ in
                        viewModel.handleEvent(
                            authenticationEvent: AuthenticationEvent.ErrorDismissed()
                        )
                    }
                )
            ) {
                Button(NSLocalizedString("action_ok", comment: ""), role: .cancel) {}
            }
        }
    }
}

#Preview {
    AuthenticationView()
        .environmentObject(ThemeManager())
}
