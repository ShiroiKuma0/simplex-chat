package chat.simplex.common.ui.theme

import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import chat.simplex.common.model.AppPreferences
import chat.simplex.common.model.ChatController.appPrefs
import chat.simplex.common.ui.theme.ThemeManager.colorFromReadableHex
import chat.simplex.common.ui.theme.ThemeManager.toReadableHex
import chat.simplex.res.*
import dev.icerock.moko.resources.StringResource

// downstream (shiroikuma): the role table of the black-yellow theme (白い熊, 2026-11-21: “nothing
// hard-coded, everything settable via UI settings … for all items separately, in appropriate
// sections”).
//
// Every item 白い熊 can see as a separate thing has a role here: a button's frame and its label, a
// dialog's ground and its title, a switch that is on and one that is off, each icon colour of a
// menu. A role's DEFAULT is derived from the four foundation colours of the UI page (background,
// text, accent, muted) or from another role, so a fresh install is black and yellow and a changed
// accent carries through everything that was not set apart; a role 白い熊 sets is stored as an
// override and stops following. The two primaries are written once, in AppPreferences
// (DEFAULT_SHIROIKUMA_YELLOW / DEFAULT_SHIROIKUMA_BLACK).
//
// The mixed way (白い熊, 2026-11-23): this fork is rebased onto every upstream release, so
// upstream's screens keep reading `MaterialTheme.colors` / `appColors` and upstream's named
// colours (Color.kt) — and each of those is a role of its own here ([SkRoleSection.SCREENS])
// instead of all of them sharing the accent. What is the fork's — pills, dialogs, switches, menus,
// rows, the UI page — reads the per-item roles.

/** Where a role's swatch row sits on the UI page: the section of the item it colours. */
enum class SkRoleSection {
  TEXT, BUTTONS, DIALOGS, SWITCHES, MARKS, MENUS, LISTS, PAGE, SCREENS
}

/** What a role's default is computed from: the foundation colours and the roles themselves. */
class SkRoleScope internal constructor() {
  val background: Color get() = foundation(if (SkRoles.prefsReady) appPrefs.uiBackgroundColor.state.value else null, AppPreferences.DEFAULT_SHIROIKUMA_BLACK)
  val text: Color get() = foundation(if (SkRoles.prefsReady) appPrefs.uiTextColor.state.value else null, AppPreferences.DEFAULT_SHIROIKUMA_YELLOW)
  val accent: Color get() = foundation(if (SkRoles.prefsReady) appPrefs.uiAccentColor.state.value else null, AppPreferences.DEFAULT_SHIROIKUMA_YELLOW)
  val muted: Color get() = foundation(if (SkRoles.prefsReady) appPrefs.uiSecondaryColor.state.value else null, AppPreferences.DEFAULT_UI_SECONDARY_COLOR)

  /** Another role, as it stands now (its override, or its own default). */
  operator fun get(role: SkRole): Color = SkRoles.color(role)

  /** [fraction] of the way from [from] to [to], opaque — a darker accent, never a faded one. */
  fun mix(from: Color, to: Color, fraction: Float): Color = Color(
    red = from.red + (to.red - from.red) * fraction,
    green = from.green + (to.green - from.green) * fraction,
    blue = from.blue + (to.blue - from.blue) * fraction,
    alpha = 1f
  )

  private fun foundation(stored: String?, default: String): Color = (stored ?: default).colorFromReadableHex()
}

// Colours that carry meaning: written once, here, as the defaults of their roles.
private val HEAVY_GREEN = Color(0xFF00A550)
private val HEAVY_BLUE = Color(0xFF0066FF)
private val LIGHT_BLUE = Color(0xFF00B0FF)
private val ORANGE = Color(0xFFFF8000)
private val ROSE = Color(0xFFFF3D7F)
private val RED = Color(0xFFFF0000)

/**
 * One settable colour. [key] is what is stored and exported, so it never changes. A default of
 * [Color.Unspecified] (only in [SkRoleSection.SCREENS]) means “what upstream's theme says”.
 */
enum class SkRole(
  val key: String,
  val section: SkRoleSection,
  val label: StringResource,
  internal val default: SkRoleScope.() -> Color,
) {
  // ---- text
  DIM_GOLD("dim_gold", SkRoleSection.TEXT, MR.strings.sk_role_dim_gold, { mix(background, text, 0.78f) }),
  HEADING("heading", SkRoleSection.TEXT, MR.strings.sk_role_heading, { accent }),
  WARNING("warning", SkRoleSection.TEXT, MR.strings.sk_role_warning, { Color(0xFFFF5252) }),

  // ---- buttons
  BUTTON_MAIN_FRAME("button_main_frame", SkRoleSection.BUTTONS, MR.strings.sk_role_button_main_frame, { accent }),
  BUTTON_MAIN_LABEL("button_main_label", SkRoleSection.BUTTONS, MR.strings.sk_role_button_main_label, { accent }),
  BUTTON_FRAME("button_frame", SkRoleSection.BUTTONS, MR.strings.sk_role_button_frame, { accent }),
  BUTTON_LABEL("button_label", SkRoleSection.BUTTONS, MR.strings.sk_role_button_label, { accent }),
  BUTTON_GROUND("button_ground", SkRoleSection.BUTTONS, MR.strings.sk_role_button_ground, { background }),
  DELETE("delete", SkRoleSection.BUTTONS, MR.strings.sk_role_delete, { RED }),
  FAB_FRAME("fab_frame", SkRoleSection.BUTTONS, MR.strings.sk_role_fab_frame, { accent }),
  FAB_ICON("fab_icon", SkRoleSection.BUTTONS, MR.strings.sk_role_fab_icon, { accent }),

  // ---- dialogs
  DIALOG_GROUND("dialog_ground", SkRoleSection.DIALOGS, MR.strings.sk_role_dialog_ground, { background }),
  DIALOG_FRAME("dialog_frame", SkRoleSection.DIALOGS, MR.strings.sk_role_dialog_frame, { accent }),
  DIALOG_TITLE("dialog_title", SkRoleSection.DIALOGS, MR.strings.sk_role_dialog_title, { text }),
  DIALOG_TEXT("dialog_text", SkRoleSection.DIALOGS, MR.strings.sk_role_dialog_text, { text }),
  DIALOG_HAIRLINE("dialog_hairline", SkRoleSection.DIALOGS, MR.strings.sk_role_dialog_hairline, { mix(background, accent, 0.7f) }),

  // ---- switches
  SWITCH_ON_FRAME("switch_on_frame", SkRoleSection.SWITCHES, MR.strings.sk_role_switch_on_frame, { accent }),
  SWITCH_ON_DOT("switch_on_dot", SkRoleSection.SWITCHES, MR.strings.sk_role_switch_on_dot, { accent }),
  SWITCH_OFF_FRAME("switch_off_frame", SkRoleSection.SWITCHES, MR.strings.sk_role_switch_off_frame, { mix(background, text, 0.55f) }),
  SWITCH_OFF_DOT("switch_off_dot", SkRoleSection.SWITCHES, MR.strings.sk_role_switch_off_dot, { this[SWITCH_OFF_FRAME] }),

  // ---- check boxes and radio buttons
  CHECK_ON("check_on", SkRoleSection.MARKS, MR.strings.sk_role_check_on, { accent }),
  CHECK_OFF("check_off", SkRoleSection.MARKS, MR.strings.sk_role_check_off, { mix(background, text, 0.55f) }),
  CHECK_MARK("check_mark", SkRoleSection.MARKS, MR.strings.sk_role_check_mark, { background }),
  CHECK_LABEL("check_label", SkRoleSection.MARKS, MR.strings.sk_role_check_label, { text }),

  // ---- menus
  MENU_GROUND("menu_ground", SkRoleSection.MENUS, MR.strings.sk_role_menu_ground, { background }),
  MENU_FRAME("menu_frame", SkRoleSection.MENUS, MR.strings.sk_role_menu_frame, { accent }),
  MENU_ROW_FRAME("menu_row_frame", SkRoleSection.MENUS, MR.strings.sk_role_menu_row_frame, { accent }),
  MENU_LABEL("menu_label", SkRoleSection.MENUS, MR.strings.sk_role_menu_label, { text }),
  MENU_DIVIDER("menu_divider", SkRoleSection.MENUS, MR.strings.sk_role_menu_divider, { mix(background, accent, 0.7f) }),
  ICON_CONNECT("icon_connect", SkRoleSection.MENUS, MR.strings.sk_role_icon_connect, { HEAVY_GREEN }),
  ICON_MESSAGE("icon_message", SkRoleSection.MENUS, MR.strings.sk_role_icon_message, { HEAVY_BLUE }),
  ICON_CONTACT("icon_contact", SkRoleSection.MENUS, MR.strings.sk_role_icon_contact, { LIGHT_BLUE }),
  ICON_SHARE("icon_share", SkRoleSection.MENUS, MR.strings.sk_role_icon_share, { ORANGE }),
  ICON_VIEW("icon_view", SkRoleSection.MENUS, MR.strings.sk_role_icon_view, { accent }),
  ICON_BLOCK("icon_block", SkRoleSection.MENUS, MR.strings.sk_role_icon_block, { ROSE }),

  // ---- lists
  CARD_FRAME("card_frame", SkRoleSection.LISTS, MR.strings.sk_role_card_frame, { accent }),
  CARD_DIVIDER("card_divider", SkRoleSection.LISTS, MR.strings.sk_role_card_divider, { mix(background, accent, 0.35f) }),
  ROW_ICON_DISABLED("row_icon_disabled", SkRoleSection.LISTS, MR.strings.sk_role_row_icon_disabled, { muted }),

  // ---- this page
  PAGE_DIVIDER("page_divider", SkRoleSection.PAGE, MR.strings.sk_role_page_divider, { mix(background, accent, 0.7f) }),
  PAGE_RULE("page_rule", SkRoleSection.PAGE, MR.strings.sk_role_page_rule, { this[DIM_GOLD] }),
  PAGE_LABEL("page_label", SkRoleSection.PAGE, MR.strings.sk_role_page_label, { text }),
  PAGE_CHIP_FRAME("page_chip_frame", SkRoleSection.PAGE, MR.strings.sk_role_page_chip_frame, { accent }),
  PAGE_CHIP_LABEL("page_chip_label", SkRoleSection.PAGE, MR.strings.sk_role_page_chip_label, { text }),
  SECTION_BASE("section_base", SkRoleSection.PAGE, MR.strings.sk_role_section_base, { accent }),
  SECTION_CONTROLS("section_controls", SkRoleSection.PAGE, MR.strings.sk_role_section_controls, { HEAVY_GREEN }),
  SECTION_WORDS("section_words", SkRoleSection.PAGE, MR.strings.sk_role_section_words, { LIGHT_BLUE }),
  SECTION_FRAME("section_frame", SkRoleSection.PAGE, MR.strings.sk_role_section_frame, { HEAVY_BLUE }),
  SECTION_REACH("section_reach", SkRoleSection.PAGE, MR.strings.sk_role_section_reach, { ORANGE }),
  SECTION_WARNING("section_warning", SkRoleSection.PAGE, MR.strings.sk_role_section_warning, { RED }),
  SECTION_FLASH("section_flash", SkRoleSection.PAGE, MR.strings.sk_role_section_flash, { ROSE }),

  // ---- screens: what upstream's screens read (the mixed way)
  SCHEME_PRIMARY("scheme_primary", SkRoleSection.SCREENS, MR.strings.sk_role_scheme_primary, { accent }),
  SCHEME_PRIMARY_VARIANT("scheme_primary_variant", SkRoleSection.SCREENS, MR.strings.sk_role_scheme_primary_variant, { Color.Unspecified }),
  SCHEME_SECONDARY("scheme_secondary", SkRoleSection.SCREENS, MR.strings.sk_role_scheme_secondary, { muted }),
  SCHEME_SECONDARY_VARIANT("scheme_secondary_variant", SkRoleSection.SCREENS, MR.strings.sk_role_scheme_secondary_variant, { Color.Unspecified }),
  SCHEME_BACKGROUND("scheme_background", SkRoleSection.SCREENS, MR.strings.sk_role_scheme_background, { background }),
  SCHEME_SURFACE("scheme_surface", SkRoleSection.SCREENS, MR.strings.sk_role_scheme_surface, { background }),
  SCHEME_ERROR("scheme_error", SkRoleSection.SCREENS, MR.strings.sk_role_scheme_error, { Color.Unspecified }),
  SCHEME_ON_PRIMARY("scheme_on_primary", SkRoleSection.SCREENS, MR.strings.sk_role_scheme_on_primary, { background }),
  SCHEME_ON_BACKGROUND("scheme_on_background", SkRoleSection.SCREENS, MR.strings.sk_role_scheme_on_background, { text }),
  SCHEME_ON_SURFACE("scheme_on_surface", SkRoleSection.SCREENS, MR.strings.sk_role_scheme_on_surface, { text }),
  SCHEME_TITLE("scheme_title", SkRoleSection.SCREENS, MR.strings.sk_role_scheme_title, { text }),
  SCHEME_PRIMARY_VARIANT2("scheme_primary_variant2", SkRoleSection.SCREENS, MR.strings.sk_role_scheme_primary_variant2, { Color.Unspecified }),
  SCHEME_SENT_QUOTE("scheme_sent_quote", SkRoleSection.SCREENS, MR.strings.sk_role_scheme_sent_quote, { Color.Unspecified }),
  SCHEME_RECEIVED_QUOTE("scheme_received_quote", SkRoleSection.SCREENS, MR.strings.sk_role_scheme_received_quote, { Color.Unspecified }),
  UP_BLUE("up_blue", SkRoleSection.SCREENS, MR.strings.sk_role_up_blue, { Color(0, 136, 255, 255) }),
  UP_GREEN("up_green", SkRoleSection.SCREENS, MR.strings.sk_role_up_green, { Color(77, 218, 103, 255) }),
  UP_ORANGE("up_orange", SkRoleSection.SCREENS, MR.strings.sk_role_up_orange, { Color(255, 127, 0, 255) }),
  UP_YELLOW("up_yellow", SkRoleSection.SCREENS, MR.strings.sk_role_up_yellow, { Color(255, 192, 0, 255) }),
  UP_INDIGO("up_indigo", SkRoleSection.SCREENS, MR.strings.sk_role_up_indigo, { Color(0xFF9966FF) }),
  // Compose's own constants in upstream's screens (scripts/shiroikuma/apply_imports.py points them here)
  UP_RED("up_red", SkRoleSection.SCREENS, MR.strings.sk_role_up_red, { RED }),
  // upstream's pure green reads as yellow to 白い熊, so the default is the heavy green
  UP_STATUS_OK("up_status_ok", SkRoleSection.SCREENS, MR.strings.sk_role_up_status_ok, { HEAVY_GREEN }),
  UP_ON_MEDIA("up_on_media", SkRoleSection.SCREENS, MR.strings.sk_role_up_on_media, { Color(0xFFFFFFFF) }),
  UP_SCRIM("up_scrim", SkRoleSection.SCREENS, MR.strings.sk_role_up_scrim, { Color(0xFF000000) }),
  NTF_ACCENT("ntf_accent", SkRoleSection.SCREENS, MR.strings.sk_role_ntf_accent, { accent }),
  ;

  companion object {
    fun inSection(section: SkRoleSection): List<SkRole> = entries.filter { it.section == section }
  }
}

object SkRoles {
  private val scope = SkRoleScope()

  /**
   * Set once `ChatController.appPrefs` exists. Until then every role answers with its default
   * from the two primaries: a colour asked for while the preferences are being built (upstream
   * parses the theme files there, and its theme tables name role-backed colours) must not reach
   * for the preferences, or their lazy initialiser would call itself without end.
   */
  @Volatile
  var prefsReady = false

  // The overrides, held as state so that every composable reading a role follows a change at once.
  private val overrides: MutableState<Map<String, Color>> by lazy { mutableStateOf(parse(appPrefs.uiRoleOverrides.get())) }

  private fun parse(stored: String?): Map<String, Color> =
    stored?.split(";")?.mapNotNull { entry ->
      val (k, v) = entry.split("=").takeIf { it.size == 2 } ?: return@mapNotNull null
      try { k.trim() to v.trim().colorFromReadableHex() } catch (e: Exception) { null }
    }?.toMap() ?: emptyMap()

  private fun store(map: Map<String, Color>) {
    overrides.value = map
    appPrefs.uiRoleOverrides.set(if (map.isEmpty()) null else map.entries.joinToString(";") { "${it.key}=${it.value.toReadableHex()}" })
  }

  /** [role] as it stands now. [Color.Unspecified] only for a screen role that follows upstream's theme. */
  fun color(role: SkRole): Color = (if (prefsReady) overrides.value[role.key] else null) ?: role.default(scope)

  fun default(role: SkRole): Color = role.default(scope)

  fun isSet(role: SkRole): Boolean = overrides.value.containsKey(role.key)

  fun set(role: SkRole, color: Color) = store(overrides.value + (role.key to color))

  fun reset(role: SkRole) = store(overrides.value - role.key)

  fun resetAll() = store(emptyMap())

  /** After an import wrote the preference behind our back. */
  fun reload() {
    overrides.value = parse(appPrefs.uiRoleOverrides.get())
  }

  fun argb(role: SkRole): Int = color(role).toArgb()
}

/** [role]'s colour; a composable that reads it follows every change. */
@Composable
@ReadOnlyComposable
fun skRole(role: SkRole): Color = SkRoles.color(role)
