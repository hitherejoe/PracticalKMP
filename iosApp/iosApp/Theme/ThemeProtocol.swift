import SwiftUI

protocol ThemeProtocol {
    var primarySurface: Color { get }
    var onPrimarySurface: Color { get }
    var onPrimaryThemeColor: Color { get }
    var primaryThemeColor: Color { get }
    var secondaryThemeColor: Color { get }
    var onSecondaryThemeColor: Color { get }
    var bodyTextColor: Color { get }
    var textBoxColor: Color { get }
    var backgroundColor: Color { get }
    var surfaceColor: Color { get }
    var onSurfaceColor: Color { get }
    var disabledTextColor: Color { get }
    var disabledButtonColor: Color { get }
    var errorColor: Color { get }
}
