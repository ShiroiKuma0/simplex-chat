package chat.simplex.common.views.helpers

import chat.simplex.common.ui.sk.Icon
import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import chat.simplex.common.ui.sk.painterResource
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import chat.simplex.common.platform.appPlatform
import chat.simplex.common.ui.theme.SimpleXTheme
import chat.simplex.common.ui.theme.SkRole
import chat.simplex.common.ui.theme.skRole
import chat.simplex.res.*

@Composable
fun SimpleButton(text: String, icon: Painter,
                 color: Color = MaterialTheme.colors.primary,
                 click: () -> Unit) {
  SimpleButtonFrame(click) {
    Icon(
      icon, text, tint = color,
      modifier = Modifier.padding(end = 8.dp)
    )
    Text(text, style = MaterialTheme.typography.caption, color = color)
  }
}

@Composable
fun SimpleButtonDecorated(text: String, icon: Painter,
  color: Color = MaterialTheme.colors.primary,
  textDecoration: TextDecoration = TextDecoration.Underline,
  fontWeight: FontWeight = FontWeight.Normal,
  click: () -> Unit) {
  SimpleButtonFrame(click) {
    Icon(
      icon, text, tint = color,
      modifier = Modifier.padding(end = 8.dp)
    )
    Text(text, style = MaterialTheme.typography.caption, fontWeight = fontWeight, color = color, textDecoration = textDecoration)
  }
}

@Composable
fun SimpleButton(
  text: String, icon: Painter,
  color: Color = MaterialTheme.colors.primary,
  disabled: Boolean,
  click: () -> Unit
) {
  SimpleButtonFrame(click, disabled = disabled) {
    Icon(
      icon, text, tint = if (disabled) MaterialTheme.colors.secondary else color,
      modifier = Modifier.padding(end = 8.dp)
    )
    Text(text, style = MaterialTheme.typography.caption, color = if (disabled) MaterialTheme.colors.secondary else color)
  }
}

@Composable
fun SimpleButtonIconEnded(
  text: String,
  icon: Painter,
  style: TextStyle = MaterialTheme.typography.caption,
  color: Color = MaterialTheme.colors.primary,
  disabled: Boolean = false,
  click: () -> Unit
) {
  SimpleButtonFrame(click, disabled = disabled) {
    Text(text, style = style, color = color)
    Icon(
      icon, text, tint = color,
      modifier = Modifier.padding(start = 8.dp)
    )
  }
}

@Composable
fun SimpleButtonFrame(click: () -> Unit, modifier: Modifier = Modifier, disabled: Boolean = false, content: @Composable RowScope.() -> Unit) {
  // downstream (shiroikuma): a tappable word is a button, so it is drawn as the theme's regular
  // pill — a thin frame, never filled; icon and label keep the colour the caller gave them.
  val shape = RoundedCornerShape(50)
  val frame = skRole(SkRole.BUTTON_FRAME).let { if (disabled) it.copy(alpha = 0.38f) else it }
  Box(Modifier.padding(vertical = 2.dp).clip(shape).border(1.25.dp, frame, shape)) {
    val modifier = if (disabled) modifier else modifier.clickable { click() }
    Row(
      verticalAlignment = Alignment.CenterVertically,
      modifier = modifier.padding(horizontal = 14.dp, vertical = 7.dp)
    ) { content() }
  }
}

@Preview
@Composable
fun PreviewShareButton() {
  SimpleXTheme {
    SimpleButton(text = "Share", icon = painterResource(MR.images.ic_share), click = {})
  }
}
