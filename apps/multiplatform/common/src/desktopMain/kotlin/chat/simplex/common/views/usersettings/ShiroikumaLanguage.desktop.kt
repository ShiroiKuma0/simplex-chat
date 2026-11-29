package chat.simplex.common.views.usersettings

import chat.simplex.common.model.ChatController.appPrefs
import chat.simplex.common.platform.defaultLocale
import java.util.Locale

actual fun skSetAppLanguage(tag: String?) {
  appPrefs.appLanguage.set(tag)
  Locale.setDefault(if (tag == null) defaultLocale else Locale.forLanguageTag(tag))
}
