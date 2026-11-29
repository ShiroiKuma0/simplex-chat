package chat.simplex.common.views.usersettings

import chat.simplex.common.helpers.saveAppLocale
import chat.simplex.common.model.ChatController.appPrefs
import chat.simplex.common.platform.mainActivity

// downstream (shiroikuma): the one stored value is upstream's `appLanguage`; upstream applies it to
// the application context and to every activity at each start, so nothing more is re-asserted.
actual fun skSetAppLanguage(tag: String?) {
  val activity = mainActivity.get()
  if (activity != null) activity.saveAppLocale(appPrefs.appLanguage, tag) else appPrefs.appLanguage.set(tag)
}
