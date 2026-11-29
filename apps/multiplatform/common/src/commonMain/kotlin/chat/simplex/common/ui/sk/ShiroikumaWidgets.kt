package chat.simplex.common.ui.sk

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.*
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import chat.simplex.common.ui.theme.*
import chat.simplex.res.*
import dev.icerock.moko.resources.ImageResource

// downstream (shiroikuma): the shared widgets of the black-yellow theme — the pill, the outlined
// switch, icons coloured by what their row does, and the rows of a menu. Everything here reads
// the role table (ui/theme/ShiroikumaRoles.kt); nothing carries a colour of its own.
//
// How upstream's screens get them without being rewritten: [TextButton], [Button],
// [FloatingActionButton] and [painterResource] below carry the names and the parameters of the
// functions they stand in for ([Icon] too), and a file switches to them by its import line alone (an explicit
// import beats `androidx.compose.material.*`). `scripts/shiroikuma/apply_imports.py` writes those
// import lines and is run again after every rebase.

// ───────────────────────── icons that know what they are ─────────────────────────

/**
 * A painter that remembers the resource it was made from, so that a row handed nothing but a
 * `Painter` — a menu row, a settings row — can still tell what its icon is and colour it by role.
 */
class SkPainter(val resource: ImageResource, private val delegate: Painter): Painter() {
  private var alpha = 1f
  private var colorFilter: ColorFilter? = null
  override val intrinsicSize: Size get() = delegate.intrinsicSize
  override fun applyAlpha(alpha: Float): Boolean { this.alpha = alpha; return true }
  override fun applyColorFilter(colorFilter: ColorFilter?): Boolean { this.colorFilter = colorFilter; return true }
  override fun DrawScope.onDraw() { with(delegate) { draw(size, alpha, colorFilter) } }
}

/** Stands in for moko's `painterResource`: the same painter, wrapped so that it knows its resource. */
@Composable
fun painterResource(imageResource: ImageResource): Painter {
  val painter = dev.icerock.moko.resources.compose.painterResource(imageResource)
  return remember(imageResource, painter) { SkPainter(imageResource, painter) }
}

/** What a row does — which decides the colour of its icon. Each is a settable role. */
enum class SkIconRole(internal val role: SkRole) {
  /** Places a call, connects, confirms, switches on, resets. */
  CONNECT(SkRole.ICON_CONNECT),
  /** Writes: a message, a reply, an edit, something new. */
  MESSAGE(SkRole.ICON_MESSAGE),
  /** Is about a person, a group or a profile. */
  CONTACT(SkRole.ICON_CONTACT),
  /** Copies, shares, forwards, saves, exports, attaches. */
  SHARE(SkRole.ICON_SHARE),
  /** Views or opens a page, leads to settings. */
  VIEW(SkRole.ICON_VIEW),
  /** Blocks, mutes, hides, locks, leaves, reports. */
  BLOCK(SkRole.ICON_BLOCK),
  /** Deletes or removes. */
  DELETE(SkRole.DELETE),
}

private val iconRoles: Map<ImageResource, SkIconRole> by lazy {
  val m = HashMap<ImageResource, SkIconRole>()
  fun put(role: SkIconRole, vararg icons: ImageResource) = icons.forEach { m[it] = role }
  val i = MR.images
  put(
    SkIconRole.CONNECT,
    i.ic_call, i.ic_call_500, i.ic_videocam, i.ic_wifi, i.ic_wifi_tethering, i.ic_cable, i.ic_electrical_services,
    i.ic_settings_ethernet, i.ic_play_arrow_filled, i.ic_power_settings_new, i.ic_sync_problem, i.ic_settings_backup_restore,
    i.ic_check, i.ic_check_circle, i.ic_double_check, i.ic_add_link, i.ic_link, i.ic_qr_code, i.ic_toggle_on, i.ic_avg_pace,
  )
  put(
    SkIconRole.MESSAGE,
    i.ic_reply, i.ic_edit, i.ic_edit_filled, i.ic_edit_note, i.ic_chat_bubble, i.ic_forum, i.ic_maps_ugc, i.ic_mark_chat_unread,
    i.ic_mail, i.ic_note_add, i.ic_draft, i.ic_add, i.ic_tag, i.ic_label, i.ic_code, i.ic_at, i.ic_breaking_news, i.ic_bigtop_updates,
  )
  put(
    SkIconRole.CONTACT,
    i.ic_person, i.ic_person_add_500, i.ic_group, i.ic_theater_comedy, i.ic_theater_comedy_filled, i.ic_verified,
    i.ic_verified_user, i.ic_work, i.ic_engineering,
  )
  put(
    SkIconRole.SHARE,
    i.ic_share, i.ic_share_filled, i.ic_ios_share, i.ic_forward, i.ic_content_copy, i.ic_content_paste, i.ic_download,
    i.ic_drive_folder_upload, i.ic_folder_open, i.ic_inventory_2, i.ic_image, i.ic_add_photo, i.ic_photo_camera,
    i.ic_camera_enhance, i.ic_smart_display, i.ic_open_in_new,
  )
  put(
    SkIconRole.BLOCK,
    i.ic_back_hand, i.ic_do_not_touch, i.ic_lock, i.ic_lock_filled, i.ic_lock_open_right, i.ic_visibility_off,
    i.ic_notifications_off, i.ic_logout, i.ic_close, i.ic_call_end_filled, i.ic_report, i.ic_report_filled, i.ic_flag,
    i.ic_flag_filled, i.ic_star_off, i.ic_wifi_off, i.ic_bolt_off, i.ic_vpn_key_filled, i.ic_security, i.ic_safety_divider,
    i.ic_warning,
  )
  put(SkIconRole.DELETE, i.ic_delete, i.ic_delete_forever)
  m
}

// Icons of rows that open something — a screen, a dialog, a picker, a chooser. A menu row gets a ›.
private val openingIcons: Set<ImageResource> by lazy {
  val i = MR.images
  setOf(
    i.ic_info, i.ic_settings, i.ic_forward, i.ic_search, i.ic_edit, i.ic_edit_filled, i.ic_edit_note, i.ic_share, i.ic_share_filled,
    i.ic_ios_share, i.ic_open_in_new, i.ic_person_add_500, i.ic_more_horiz, i.ic_palette, i.ic_flag, i.ic_report, i.ic_tag,
    i.ic_label, i.ic_qr_code, i.ic_folder_open, i.ic_image, i.ic_add_photo, i.ic_photo_camera, i.ic_help,
  )
}

/** What the row with this icon does: told from the icon itself. An icon nobody listed views. */
fun skIconRole(icon: Painter?): SkIconRole = (icon as? SkPainter)?.let { iconRoles[it.resource] } ?: SkIconRole.VIEW

fun skIconOpens(icon: Painter?): Boolean = (icon as? SkPainter)?.resource in openingIcons

@Composable
fun skIconColor(icon: Painter?): Color = skRole(skIconRole(icon).role)

/** True inside a row of a list that can be pressed: its icon is then coloured by what the row does. */
val LocalSkRowIcons = staticCompositionLocalOf { false }

/**
 * Stands in for Material's `Icon` (the painter form). Inside a pressable list row, an icon that
 * upstream left in the muted colour is coloured by what its row does; everywhere else, and with
 * any colour the caller chose, it is Material's own.
 */
@Composable
fun Icon(
  painter: Painter,
  contentDescription: String?,
  modifier: Modifier = Modifier,
  tint: Color = LocalContentColor.current.copy(alpha = LocalContentAlpha.current),
) {
  val shown = if (LocalSkRowIcons.current && painter is SkPainter && tint == MaterialTheme.colors.secondary) skIconColor(painter) else tint
  androidx.compose.material.Icon(painter, contentDescription, modifier, shown)
}

// ───────────────────────── pills ─────────────────────────

private val PILL: Shape = RoundedCornerShape(50)
private const val DISABLED_ALPHA = 0.38f

/**
 * The theme's button: never filled. The main action of a block has a 3 dp frame and a bold label,
 * every other action 1.25 dp and a normal one; one that deletes lends its red to frame and label.
 * [color] is for an action with a colour of its own, which it lends to its frame the same way.
 */
@Composable
fun SkPill(
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  main: Boolean = false,
  destructive: Boolean = false,
  enabled: Boolean = true,
  color: Color = Color.Unspecified,
  contentPadding: PaddingValues = PaddingValues(horizontal = 18.dp, vertical = 7.dp),
  content: @Composable RowScope.() -> Unit,
) {
  val frame = when {
    destructive -> skRole(SkRole.DELETE)
    color != Color.Unspecified -> color
    main -> skRole(SkRole.BUTTON_MAIN_FRAME)
    else -> skRole(SkRole.BUTTON_FRAME)
  }.shown(enabled)
  val label = when {
    destructive -> skRole(SkRole.DELETE)
    color != Color.Unspecified -> color
    main -> skRole(SkRole.BUTTON_MAIN_LABEL)
    else -> skRole(SkRole.BUTTON_LABEL)
  }.shown(enabled)
  Row(
    modifier
      .clip(PILL)
      .background(skRole(SkRole.BUTTON_GROUND))
      .border(if (main) 3.dp else 1.25.dp, frame, PILL)
      .clickable(enabled = enabled, role = Role.Button, onClick = onClick)
      .padding(contentPadding),
    horizontalArrangement = Arrangement.Center,
    verticalAlignment = Alignment.CenterVertically,
  ) {
    CompositionLocalProvider(LocalContentColor provides label, LocalContentAlpha provides 1f) {
      ProvideTextStyle(MaterialTheme.typography.button.copy(color = label, fontWeight = if (main) FontWeight.Bold else FontWeight.Normal)) {
        content()
      }
    }
  }
}

@Composable
fun SkPill(label: String, onClick: () -> Unit, modifier: Modifier = Modifier, main: Boolean = false, destructive: Boolean = false, enabled: Boolean = true, color: Color = Color.Unspecified) {
  SkPill(onClick, modifier, main, destructive, enabled, color) { Text(label, maxLines = 1) }
}

private fun Color.shown(enabled: Boolean) = if (enabled) this else copy(alpha = DISABLED_ALPHA)

/**
 * Stands in for Material's `TextButton`: a regular pill, since a bare word is not a button. The
 * parameters Material's has are accepted and, where the pill decides, ignored; [main] and
 * [destructive] are ours.
 */
@Composable
fun TextButton(
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  enabled: Boolean = true,
  @Suppress("UNUSED_PARAMETER") interactionSource: MutableInteractionSource? = null,
  @Suppress("UNUSED_PARAMETER") elevation: ButtonElevation? = null,
  @Suppress("UNUSED_PARAMETER") shape: Shape? = null,
  @Suppress("UNUSED_PARAMETER") border: BorderStroke? = null,
  @Suppress("UNUSED_PARAMETER") colors: ButtonColors? = null,
  contentPadding: PaddingValues = PaddingValues(horizontal = 18.dp, vertical = 7.dp),
  main: Boolean = false,
  destructive: Boolean = false,
  content: @Composable RowScope.() -> Unit,
) {
  // buttons of a dialog touch each other, so each pill keeps a small inset of its own
  SkPill(onClick, modifier.padding(horizontal = 4.dp, vertical = 5.dp), main, destructive, enabled, contentPadding = contentPadding, content = content)
}

/** Stands in for Material's filled `Button`: the main pill — thick frame, bold label, never filled. */
@Composable
fun Button(
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  enabled: Boolean = true,
  @Suppress("UNUSED_PARAMETER") interactionSource: MutableInteractionSource? = null,
  @Suppress("UNUSED_PARAMETER") elevation: ButtonElevation? = null,
  @Suppress("UNUSED_PARAMETER") shape: Shape? = null,
  @Suppress("UNUSED_PARAMETER") border: BorderStroke? = null,
  @Suppress("UNUSED_PARAMETER") colors: ButtonColors? = null,
  contentPadding: PaddingValues = PaddingValues(horizontal = 20.dp, vertical = 9.dp),
  content: @Composable RowScope.() -> Unit,
) {
  SkPill(onClick, modifier, main = true, enabled = enabled, contentPadding = contentPadding, content = content)
}

/** Stands in for Material's `FloatingActionButton`: an outlined ring round its glyph, never a filled disc. */
@Composable
fun FloatingActionButton(
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  interactionSource: MutableInteractionSource? = null,
  @Suppress("UNUSED_PARAMETER") shape: Shape? = null,
  @Suppress("UNUSED_PARAMETER") backgroundColor: Color = Color.Unspecified,
  @Suppress("UNUSED_PARAMETER") contentColor: Color = Color.Unspecified,
  @Suppress("UNUSED_PARAMETER") elevation: FloatingActionButtonElevation? = null,
  content: @Composable () -> Unit,
) {
  val glyph = skRole(SkRole.FAB_ICON)
  Box(
    modifier
      .defaultMinSize(minWidth = 40.dp, minHeight = 40.dp)
      .clip(CircleShape)
      .background(skRole(SkRole.BUTTON_GROUND))
      .border(2.dp, skRole(SkRole.FAB_FRAME), CircleShape)
      // a caller may watch the presses itself (the unread counter tells a tap from a long press)
      .clickable(interactionSource = interactionSource ?: remember { MutableInteractionSource() }, indication = LocalIndication.current, role = Role.Button, onClick = onClick),
    contentAlignment = Alignment.Center,
  ) {
    CompositionLocalProvider(LocalContentColor provides glyph, LocalContentAlpha provides 1f) { content() }
  }
}

// ───────────────────────── the switch ─────────────────────────

/**
 * The black-yellow switch. Never filled: both states are an outlined track with a solid dot — on
 * is the accent with the dot at the right, off an opaque darker yellow with the dot at the left.
 * Outline and dot, on and off, are four roles. [compact] is the smaller switch of a menu row.
 */
@Composable
fun SkSwitch(
  checked: Boolean,
  onCheckedChange: ((Boolean) -> Unit)?,
  modifier: Modifier = Modifier,
  enabled: Boolean = true,
  compact: Boolean = false,
) {
  val frameColor by animateColorAsState(skRole(if (checked) SkRole.SWITCH_ON_FRAME else SkRole.SWITCH_OFF_FRAME).shown(enabled))
  val dotColor by animateColorAsState(skRole(if (checked) SkRole.SWITCH_ON_DOT else SkRole.SWITCH_OFF_DOT).shown(enabled))
  val position by animateFloatAsState(if (checked) 1f else 0f)
  val interaction = if (onCheckedChange != null) {
    Modifier
      .clip(PILL)
      .toggleable(value = checked, enabled = enabled, role = Role.Switch, onValueChange = onCheckedChange)
      .padding(if (compact) 0.dp else 4.dp)
  } else Modifier
  Canvas(modifier.then(interaction).size(if (compact) 44.dp else 52.dp, if (compact) 24.dp else 28.dp)) {
    val frame = 2.dp.toPx()
    val radius = size.height / 2
    drawRoundRect(
      color = frameColor,
      topLeft = Offset(frame / 2, frame / 2),
      size = Size(size.width - frame, size.height - frame),
      cornerRadius = CornerRadius(radius - frame / 2),
      style = Stroke(frame),
    )
    // the dot is 46 % of the track's height and sits the same gap from the frame all round
    drawCircle(color = dotColor, radius = size.height * 0.23f, center = Offset(radius + (size.width - 2 * radius) * position, radius))
  }
}

// ───────────────────────── menu rows ─────────────────────────

/**
 * One action row of a menu: an outlined pill as wide as the menu, 1.25 dp, its icon inside at the
 * left and coloured by what the row does; frame and label stay in the menu's own colours. A row
 * that deletes lends its red to frame, icon and label; one that asks for a colour of its own
 * ([color]) lends that to frame and label; [opens] adds a ›.
 */
@Composable
fun SkMenuRow(
  onClick: () -> Unit,
  color: Color = Color.Unspecified,
  destructive: Boolean = false,
  opens: Boolean = false,
  enabled: Boolean = true,
  leading: (@Composable (Color) -> Unit)? = null,
  trailing: (@Composable () -> Unit)? = null,
  label: @Composable RowScope.(Color) -> Unit,
) {
  val ownColor = color != Color.Unspecified
  val frame = (if (destructive) skRole(SkRole.DELETE) else if (ownColor) color else skRole(SkRole.MENU_ROW_FRAME)).shown(enabled)
  val ink = (if (destructive) skRole(SkRole.DELETE) else if (ownColor) color else skRole(SkRole.MENU_LABEL)).shown(enabled)
  Box(Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 3.dp)) {
    Row(
      Modifier
        .fillMaxWidth()
        .heightIn(min = 42.dp)
        .clip(PILL)
        .border(1.25.dp, frame, PILL)
        .clickable(enabled = enabled, role = Role.Button, onClick = onClick)
        .padding(horizontal = 14.dp, vertical = 6.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      if (leading != null) {
        Box(Modifier.sizeIn(minWidth = 22.dp, minHeight = 22.dp), contentAlignment = Alignment.Center) { leading(ink) }
        Spacer(Modifier.width(10.dp))
      }
      label(ink)
      if (trailing != null) {
        Spacer(Modifier.width(8.dp))
        trailing()
      }
      if (opens) {
        Spacer(Modifier.width(8.dp))
        Text("›", color = ink, fontWeight = FontWeight.Bold)
      }
    }
  }
}

/** A checkable row of a menu: plain, 36 dp, icon and label lined up with the pills, the outlined switch at the right. */
@Composable
fun SkMenuToggleRow(text: String, checked: Boolean, icon: Painter? = null, enabled: Boolean = true, onChange: (Boolean) -> Unit) {
  Row(
    Modifier
      .fillMaxWidth()
      .heightIn(min = 36.dp)
      .toggleable(value = checked, enabled = enabled, role = Role.Switch, onValueChange = onChange)
      .padding(start = 22.dp, end = 8.dp),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    if (icon != null) {
      Icon(icon, null, Modifier.size(22.dp), tint = skIconColor(icon).shown(enabled))
      Spacer(Modifier.width(10.dp))
    }
    Text(text, Modifier.weight(1f), color = skRole(SkRole.MENU_LABEL).shown(enabled), maxLines = 1)
    Spacer(Modifier.width(8.dp))
    SkSwitch(checked, null, enabled = enabled, compact = true)
  }
}

/** The line between two groups of menu rows: 1 dp, an opaque darker accent, its ends on the pills' edges. */
@Composable
fun SkMenuDivider() {
  Box(Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 4.dp).height(1.dp).background(skRole(SkRole.MENU_DIVIDER)))
}

// ───────────────────────── rows of lists and pages ─────────────────────────

/** An icon coloured by what its row does, for the rows of lists, sheets and settings pages. */
@Composable
fun SkRoleIcon(icon: Painter, modifier: Modifier = Modifier, size: Dp = 24.dp, enabled: Boolean = true, contentDescription: String? = null) {
  Icon(icon, contentDescription, modifier.size(size), tint = if (enabled) skIconColor(icon) else skRole(SkRole.ROW_ICON_DISABLED))
}
