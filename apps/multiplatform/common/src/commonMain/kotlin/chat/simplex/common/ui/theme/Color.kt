package chat.simplex.common.ui.theme

import androidx.compose.material.LocalContentColor
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.colorspace.ColorSpaces
import kotlin.math.cos
import kotlin.math.sin

fun oklch(L: Float, C: Float, H: Float, alpha: Float = 1f): Color {
  val hRad = H * (Math.PI.toFloat() / 180f)
  return Color(L, C * cos(hRad), C * sin(hRad), alpha, ColorSpaces.Oklab)
}

// downstream (shiroikuma): a settable role; upstream's value Color(0xFF9966FF) is its default (ShiroikumaRoles.kt)
val Indigo: Color get() = SkRoles.color(SkRole.UP_INDIGO)
// downstream (shiroikuma): a settable role; upstream's value Color(0, 136, 255, 255) is its default (ShiroikumaRoles.kt)
val SimplexBlue: Color get() = SkRoles.color(SkRole.UP_BLUE)  // If this value changes also need to update #0088ff in string resource files
// downstream (shiroikuma): a settable role; upstream's value Color(77, 218, 103, 255) is its default (ShiroikumaRoles.kt)
val SimplexGreen: Color get() = SkRoles.color(SkRole.UP_GREEN)
// downstream (shiroikuma): what upstream's screens wrote as Compose's own Color.Red / Color.Green /
// Color.White / Color.Black — each a settable role with upstream's value as its default (green
// excepted, see the role). scripts/shiroikuma/apply_imports.py rewrites the call sites.
val SkRed: Color get() = SkRoles.color(SkRole.UP_RED)
val SkStatusOk: Color get() = SkRoles.color(SkRole.UP_STATUS_OK)
val SkOnMedia: Color get() = SkRoles.color(SkRole.UP_ON_MEDIA)
val SkScrim: Color get() = SkRoles.color(SkRole.UP_SCRIM)
val SecretColor = Color(0x40808080)
val LightGray = Color(241, 242, 246, 255)
val DarkGray = Color(43, 44, 46, 255)
val HighOrLowlight = Color(139, 135, 134, 255)
val MessagePreviewDark = Color(179, 175, 174, 255)
val MessagePreviewLight = Color(49, 45, 44, 255)
val ToolbarLight = Color(220, 220, 220, 12)
val ToolbarDark = Color(80, 80, 80, 12)
val SettingsSecondaryLight = Color(200, 196, 195, 90)
val GroupDark = Color(80, 80, 80, 60)
val IncomingCallLight = Color(239, 237, 236, 255)
// downstream (shiroikuma): a settable role; upstream's value Color(255, 127, 0, 255) is its default (ShiroikumaRoles.kt)
val WarningOrange: Color get() = SkRoles.color(SkRole.UP_ORANGE)
// downstream (shiroikuma): a settable role; upstream's value Color(255, 192, 0, 255) is its default (ShiroikumaRoles.kt)
val WarningYellow: Color get() = SkRoles.color(SkRole.UP_YELLOW)
val FileLight = Color(191, 194, 199, 255)
val FileDark = Color(94, 94, 98, 255)

val MenuTextColor: Color @Composable get () = if (isInDarkTheme()) LocalContentColor.current.copy(alpha = 0.8f) else Color.Black
val NoteFolderIconColor: Color @Composable get() = MaterialTheme.appColors.primaryVariant2
