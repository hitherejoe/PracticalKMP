import SwiftUI

struct Main: ThemeProtocol {
    var primaryThemeColor: Color { return Color("Primary") }
    var onPrimaryThemeColor: Color { return Color("OnPrimary") }
    var secondaryThemeColor: Color { return Color("Secondary") }
    var onSecondaryThemeColor: Color { return Color("OnSecondary") }
    var bodyTextColor: Color { return Color("mnBodyTextColor") }
    var textBoxColor: Color { return Color("mnTextBoxColor") }
    var backgroundColor: Color {return Color("Background") }
    var surfaceColor: Color {return Color("Surface") }
    var onSurfaceColor: Color {return Color("OnSurface") }
    var disabledTextColor: Color {return Color("DisabledText") }
    var disabledButtonColor: Color {return Color("DisabledButton") }
    var primarySurface: Color {return Color("PrimarySurface") }
    var onPrimarySurface: Color {return Color("OnPrimarySurface") }
    var errorColor: Color { return Color("Error") }
}
