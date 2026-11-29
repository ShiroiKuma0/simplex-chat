package chat.simplex.common.views.usersettings

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import chat.simplex.common.model.ChatController.appPrefs
import chat.simplex.common.ui.sk.SkPill
import chat.simplex.common.ui.sk.painterResource
import chat.simplex.common.ui.theme.SkRole
import chat.simplex.common.ui.theme.skRole
import chat.simplex.common.views.helpers.AlertManager
import chat.simplex.common.views.helpers.generalGetString
import chat.simplex.res.*
import dev.icerock.moko.resources.ImageResource
import dev.icerock.moko.resources.compose.stringResource
import java.util.Locale

// downstream (shiroikuma): “App language” — the first section of the UI page (白い熊, 2026-11-24) and
// its picker in the settled look (2026-11-27): 日本語 and English as two pinned pills that never
// scroll, and under them one framed box that scrolls by itself, with “System default” first and
// the rest of the short list by their own names.
//
// The short list is written once, here. Listed are Japanese and English, then only the languages
// in which upstream is translated to four fifths or more (measured against base/strings.xml at
// v7.1.5), one row per language — Portuguese is Portugal's — and two rows only where the script
// differs (Chinese). Upstream's own dropdown on the Appearance screen offers the same list
// ([skOfferedLanguages]), and both set the one stored value, upstream's `appLanguage`.

/** [tag] is what is stored and applied; [shownTag], [region] and [flag] follow the language's main country. */
class SkLanguage(val tag: String, val name: String, val region: String, val shownTag: String, val flag: ImageResource)

private val PINNED: List<SkLanguage> by lazy {
  listOf(
    SkLanguage("ja", "日本語", "日本", "ja-JP", MR.images.sk_flag_jp),
    SkLanguage("en", "English", "United States", "en-US", MR.images.sk_flag_us),
  )
}

private val LISTED: List<SkLanguage> by lazy {
  listOf(
    SkLanguage("ar", "العربية", "مصر", "ar-EG", MR.images.sk_flag_eg),
    SkLanguage("ca", "Català", "Espanya", "ca-ES", MR.images.sk_flag_es),
    SkLanguage("cs", "Čeština", "Česko", "cs-CZ", MR.images.sk_flag_cz),
    SkLanguage("de", "Deutsch", "Deutschland", "de-DE", MR.images.sk_flag_de),
    SkLanguage("es", "Español", "España", "es-ES", MR.images.sk_flag_es),
    SkLanguage("fa", "فارسی", "ایران", "fa-IR", MR.images.sk_flag_ir),
    SkLanguage("fr", "Français", "France", "fr-FR", MR.images.sk_flag_fr),
    SkLanguage("hu", "Magyar", "Magyarország", "hu-HU", MR.images.sk_flag_hu),
    SkLanguage("in", "Indonesia", "Indonesia", "id-ID", MR.images.sk_flag_id),
    SkLanguage("it", "Italiano", "Italia", "it-IT", MR.images.sk_flag_it),
    SkLanguage("lv", "Latviešu", "Latvija", "lv-LV", MR.images.sk_flag_lv),
    SkLanguage("nl", "Nederlands", "Nederland", "nl-NL", MR.images.sk_flag_nl),
    SkLanguage("pl", "Polski", "Polska", "pl-PL", MR.images.sk_flag_pl),
    SkLanguage("pt", "Português", "Portugal", "pt-PT", MR.images.sk_flag_pt),
    SkLanguage("ro", "Română", "România", "ro-RO", MR.images.sk_flag_ro),
    SkLanguage("ru", "Русский", "Россия", "ru-RU", MR.images.sk_flag_ru),
    SkLanguage("tr", "Türkçe", "Türkiye", "tr-TR", MR.images.sk_flag_tr),
    SkLanguage("uk", "Українська", "Україна", "uk-UA", MR.images.sk_flag_ua),
    SkLanguage("vi", "Tiếng Việt", "Việt Nam", "vi-VN", MR.images.sk_flag_vn),
    SkLanguage("zh-CN", "简体中文", "中国", "zh-CN", MR.images.sk_flag_cn),
    SkLanguage("zh-TW", "繁體中文", "台灣", "zh-TW", MR.images.sk_flag_tw),
  ).sortedBy { it.name.lowercase(Locale.ROOT) }
}

/** A language chosen earlier that is no longer listed stays in force and is shown, with the globe. */
private fun unlisted(tag: String): SkLanguage {
  val locale = Locale.forLanguageTag(tag)
  return SkLanguage(tag, locale.getDisplayLanguage(locale).replaceFirstChar { it.titlecase(locale) }, locale.getDisplayCountry(locale), tag, MR.images.sk_flag_globe)
}

private fun known(tag: String?): SkLanguage? = (PINNED + LISTED).firstOrNull { it.tag == tag }

/** The box's rows: the listed languages, and a language chosen earlier that left the list. */
private fun boxed(current: String?): List<SkLanguage> =
  if (current != null && known(current) == null) LISTED + unlisted(current) else LISTED

/** What upstream's dropdown offers: the same short list, as its (key, title) pairs. */
fun skOfferedLanguages(current: String?): List<Pair<String, String>> =
  listOf("system" to generalGetString(MR.strings.sk_ui_lang_system)) + (PINNED + boxed(current)).map { it.tag to it.name }

/** The current language's own name, or “System default”. */
@Composable
fun skCurrentLanguageName(): String {
  val tag = remember { appPrefs.appLanguage.state }.value
  return if (tag.isNullOrEmpty()) stringResource(MR.strings.sk_ui_lang_system) else (known(tag) ?: unlisted(tag)).name
}

/** Applies [tag] (null: follow the system) for this app only, at once. */
expect fun skSetAppLanguage(tag: String?)

fun showSkLanguagePicker() {
  AlertManager.shared.showAlert { SkLanguageDialog(AlertManager.shared::hideAlert) }
}

@Composable
private fun SkLanguageDialog(close: () -> Unit) {
  val current = remember { appPrefs.appLanguage.state }.value?.takeIf { it.isNotEmpty() }
  val choose: (String?) -> Unit = { tag -> close(); if (tag != current) skSetAppLanguage(tag) }
  val shape = RoundedCornerShape(25.dp)
  val hairline = with(LocalDensity.current) { 1f.toDp() }
  Dialog(onDismissRequest = close) {
    Column(
      Modifier
        .clip(shape)
        .background(skRole(SkRole.DIALOG_GROUND))
        .border(2.dp, skRole(SkRole.DIALOG_FRAME), shape)
        .padding(horizontal = 14.dp, vertical = 14.dp)
    ) {
      Row(Modifier.padding(start = 6.dp, bottom = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(painterResource(MR.images.ic_language), null, Modifier.size(24.dp), tint = skRole(SkRole.SECTION_WORDS))
        Spacer(Modifier.width(10.dp))
        Text(stringResource(MR.strings.sk_ui_sec_language), fontSize = 20.sp, fontWeight = FontWeight.Bold, color = skRole(SkRole.DIALOG_TITLE))
      }
      // the pinned pair: outside the box, so it never scrolls
      PINNED.forEach { LanguageRow(it.name, it.region, it.shownTag, it.flag, selected = it.tag == current, pill = true) { choose(it.tag) } }
      Spacer(Modifier.height(8.dp))
      val boxShape = RoundedCornerShape(16.dp)
      val scroll = rememberScrollState()
      val rows = remember(current) { boxed(current) }
      Column(
        Modifier
          .weight(1f, fill = false)
          .clip(boxShape)
          .border(1.dp, skRole(SkRole.DIALOG_FRAME), boxShape)
          .verticalScroll(scroll)
          .padding(vertical = 4.dp)
      ) {
        LanguageRow(stringResource(MR.strings.sk_ui_lang_system), null, null, MR.images.sk_flag_globe, selected = current == null, pill = false) { choose(null) }
        rows.forEachIndexed { i, l ->
          val selected = l.tag == current
          val previousSelected = if (i == 0) current == null else rows[i - 1].tag == current
          // no hairline touches the thick pill of the current row
          if (!selected && !previousSelected) {
            Box(Modifier.fillMaxWidth().padding(horizontal = 12.dp).height(hairline).background(skRole(SkRole.DIALOG_HAIRLINE)))
          }
          LanguageRow(l.name, l.region, l.shownTag, l.flag, selected, pill = false) { choose(l.tag) }
        }
      }
      Spacer(Modifier.height(10.dp))
      SkPill(stringResource(MR.strings.cancel_verb), onClick = close, modifier = Modifier.align(Alignment.End))
    }
  }
}

/**
 * One language: the selection mark, the flag, the name in its own language with the country
 * beneath in dim gold, and the tag in dim-gold monospace in a column of its own at the right.
 * A pinned row is always a pill — thick and bold when current; a row of the box is plain, and a
 * thick pill only when it is the current one.
 */
@Composable
private fun LanguageRow(name: String, region: String?, tag: String?, flag: ImageResource, selected: Boolean, pill: Boolean, onClick: () -> Unit) {
  val pillShape = RoundedCornerShape(50)
  val framed = pill || selected
  Row(
    Modifier
      .fillMaxWidth()
      .padding(horizontal = if (pill) 0.dp else 6.dp, vertical = 3.dp)
      .clip(pillShape)
      .then(if (framed) Modifier.border(if (selected) 3.dp else 1.25.dp, skRole(if (selected) SkRole.BUTTON_MAIN_FRAME else SkRole.BUTTON_FRAME), pillShape) else Modifier)
      .clickable(onClick = onClick)
      .padding(horizontal = 12.dp, vertical = 6.dp),
    verticalAlignment = Alignment.CenterVertically
  ) {
    // a radio ring: the accent with a dot on the current one, the dim switch-off yellow on the others
    val mark = skRole(if (selected) SkRole.CHECK_ON else SkRole.CHECK_OFF)
    Box(Modifier.size(18.dp).border(2.dp, mark, CircleShape), contentAlignment = Alignment.Center) {
      if (selected) Box(Modifier.size(8.dp).background(mark, CircleShape))
    }
    Spacer(Modifier.width(10.dp))
    Image(dev.icerock.moko.resources.compose.painterResource(flag), null, Modifier.size(width = 27.dp, height = 25.dp))
    Spacer(Modifier.width(10.dp))
    Column(Modifier.weight(1f)) {
      Text(name, fontSize = 16.sp, fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal, color = skRole(SkRole.DIALOG_TEXT), maxLines = 1)
      if (region != null) Text(region, fontSize = 12.sp, color = skRole(SkRole.DIM_GOLD), maxLines = 1)
    }
    if (tag != null) {
      Spacer(Modifier.width(8.dp))
      Text(tag, fontSize = 12.sp, fontFamily = FontFamily.Monospace, color = skRole(SkRole.DIM_GOLD), maxLines = 1)
    }
  }
}
