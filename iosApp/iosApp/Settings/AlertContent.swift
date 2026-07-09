import Foundation
import SwiftUI
import JrnlKit

func alertTitle(for alert: SettingsAlert?) -> String {
    switch alert {
    case is SettingsAlert.UpdateEmail:
        return NSLocalizedString("title_update_email", comment: "Update email")
    case is SettingsAlert.UpdatePassword:
        return NSLocalizedString("title_update_password", comment: "Update password")
    case is SettingsAlert.ErrorUpdatingEmail:
        return NSLocalizedString("error_update_email", comment: "Update email error")
    case is SettingsAlert.ErrorUpdatingPassword:
        return NSLocalizedString("error_update_password", comment: "")
    default:
        return NSLocalizedString("error_unknown", comment: "Unknown error")
    }
}
