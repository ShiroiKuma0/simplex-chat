#!/usr/bin/env python3
"""The fork's own strings, English and Japanese, written from one table.

Writes apps/multiplatform/common/src/commonMain/moko-resources/{base,ja}/strings_sk.xml (moko picks
up every strings*.xml). One table means the two key sets cannot drift apart: a row without its
Japanese stops the script. Run it after adding a row; it is idempotent.

Not here: the Export / Import panel's strings (strings_sk_exim.xml, key prefix sk_x_) and the
Japanese of upstream strings that upstream's own Japanese lacks (ja/strings_sk_upstream.xml,
see ja_gaps.py).
"""
import pathlib, re, sys

ROOT = pathlib.Path(__file__).resolve().parents[2] / "apps/multiplatform/common/src/commonMain/moko-resources"

# key, English, Japanese
T = [
  # ---- the UI page: top, sections
  ("sk_ui_app_settings", "App settings", "アプリの設定"),
  ("sk_ui_app_settings_desc", "Opens SimpleX's own settings screen.", "SimpleX 本体の設定画面を開きます。"),
  ("sk_ui_sec_language", "App language", "アプリの言語"),
  ("sk_ui_sec_export", "Export / Import", "書き出し / 読み込み"),
  ("sk_ui_sec_foundation", "Foundation", "基本"),
  ("sk_ui_sec_font", "Font", "フォント"),
  ("sk_ui_sec_chat_list", "Chat list", "チャット一覧"),
  ("sk_ui_sec_buttons", "Buttons", "ボタン"),
  ("sk_ui_sec_bubbles", "Chat bubbles", "吹き出し"),
  ("sk_ui_sec_dialogs", "Dialogs", "ダイアログ"),
  ("sk_ui_sec_chat_view", "Chat view", "チャット画面"),
  ("sk_ui_sec_switches", "Switches", "スイッチ"),
  ("sk_ui_sec_text", "Text", "テキスト"),
  ("sk_ui_sec_menus", "Menus", "メニュー"),
  ("sk_ui_sec_ticks", "Delivery ticks", "配信の印"),
  ("sk_ui_sec_marks", "Check boxes and radio buttons", "チェックボックスとラジオボタン"),
  ("sk_ui_sec_lists", "Lists", "リスト"),
  ("sk_ui_sec_page", "This page", "このページ"),
  ("sk_ui_sec_diagnostics", "Diagnostics", "診断"),
  ("sk_ui_sec_screens", "Screens", "画面"),
  ("sk_ui_sec_maintenance", "Maintenance", "保守"),
  # ---- app language
  ("sk_ui_lang_row", "Language: %1$s", "言語: %1$s"),
  ("sk_ui_lang_row_desc", "For this app only. Japanese and English are always on top.", "このアプリだけに適用されます。日本語と英語は常に一番上にあります。"),
  ("sk_ui_lang_system", "System default", "システムの既定"),
  # ---- export / import, automation
  ("sk_ui_export_import", "Export / Import", "書き出し / 読み込み"),
  ("sk_ui_export_import_desc", "Export or import every UI setting, by category.", "UI の設定を種類ごとに書き出し、または読み込みます。"),
  ("sk_ui_automation", "Automation export", "自動書き出し"),
  ("sk_ui_automation_desc", "Sister apps may trigger this app's export (保存復元), and back its data up and restore it (応用管理).", "姉妹アプリがこのアプリの書き出しを起動し(保存復元)、データの保存と復元を行えます(応用管理)。"),
  ("sk_ui_all_files", "Grant all-files access", "すべてのファイルへのアクセスを許可"),
  ("sk_ui_all_files_desc", "Not granted — without it, exports can only go to the directory chosen in the Export / Import panel.", "未許可です。許可しない場合、書き出し先は「書き出し / 読み込み」で選んだディレクトリに限られます。"),
  ("sk_ui_require_token", "Use authorization token?", "認証トークンを使いますか?"),
  ("sk_ui_require_token_desc", "Off: any sister app may drive the automation. On: a caller must also present the token below. The data door checks the caller's identity and signature either way.", "オフ: どの姉妹アプリでも自動処理を動かせます。オン: 呼び出し側は下のトークンも示す必要があります。どちらの場合も、呼び出し元の身元と署名は確認されます。"),
  ("sk_ui_token", "Automation token", "自動処理のトークン"),
  ("sk_ui_token_desc", "Tap to copy.", "タップでコピーします。"),
  ("sk_ui_token_copied", "Automation token copied", "自動処理のトークンをコピーしました"),
  ("sk_ui_token_regenerate", "Regenerate", "作り直す"),
  ("sk_ui_token_regenerate_desc", "Makes a new token; the current one stops working.", "新しいトークンを作ります。今のトークンは使えなくなります。"),
  ("sk_ui_token_regenerate_q", "Regenerate token?", "トークンを作り直しますか?"),
  ("sk_ui_token_regenerate_text", "The current token stops working immediately. Every task that has it pasted — 自由作業盤's 保存復元の設定 — must be updated with the new one.", "今のトークンはすぐに使えなくなります。貼り付けてあるすべてのタスク(自由作業盤の「保存復元の設定」)を新しいトークンに直す必要があります。"),
  ("sk_ui_token_regenerated", "New automation token generated", "新しい自動処理のトークンを作りました"),
  # ---- foundation, font
  ("sk_ui_foundation_note", "The four colours everything else follows until it is set apart.", "ほかのすべての色は、個別に設定するまでこの四色に従います。"),
  ("sk_ui_background", "Background", "背景"),
  ("sk_ui_text", "Text", "文字"),
  ("sk_ui_accent", "Accent", "強調色"),
  ("sk_ui_muted", "Secondary (muted)", "補助色(控えめ)"),
  ("sk_ui_border", "Border", "枠線"),
  ("sk_ui_font", "Font", "フォント"),
  ("sk_ui_font_default", "Inter (default)", "Inter(既定)"),
  ("sk_ui_font_size", "Font size", "文字の大きさ"),
  ("sk_ui_font_add", "Add font (.ttf / .otf)", "フォントを追加(.ttf / .otf)"),
  ("sk_ui_font_add_desc", "Copies a font file into the app and adds it to this list.", "フォントファイルをアプリに取り込み、この一覧に加えます。"),
  ("sk_ui_font_not_font", "Not a font file", "フォントファイルではありません"),
  ("sk_ui_font_not_font_text", "Choose a .ttf or .otf file.", ".ttf または .otf のファイルを選んでください。"),
  ("sk_ui_preview", "Preview", "見本"),
  # ---- chat list, bubbles, chat view
  ("sk_ui_contact_name", "Contact name", "連絡先の名前"),
  ("sk_ui_show_private_notes", "Show Private notes", "プライベートノートを表示"),
  ("sk_ui_avatar_radius", "Avatar corner radius", "アイコンの角の丸み"),
  ("sk_ui_received", "Received", "受信"),
  ("sk_ui_sent", "Sent", "送信"),
  ("sk_ui_shape", "Shape", "形"),
  ("sk_ui_border_width", "Border width", "枠線の太さ"),
  ("sk_ui_roundness", "Corner roundness", "角の丸み"),
  ("sk_ui_tail", "Tail", "しっぽ"),
  ("sk_ui_sender", "Sender (received)", "送信者(受信側)"),
  ("sk_ui_sender_icon_size", "Icon size", "アイコンの大きさ"),
  ("sk_ui_sender_name_size", "Name size", "名前の大きさ"),
  ("sk_ui_sample_received", "こんにちは — received", "こんにちは — 受信"),
  ("sk_ui_sample_sent", "Hello — sent", "Hello — 送信"),
  ("sk_ui_sample_date", "July 7, 2026", "2026年7月7日"),
  ("sk_ui_date_bold", "Date header bold", "日付の見出しを太字に"),
  ("sk_ui_date_underline", "Date header underline", "日付の見出しに下線"),
  ("sk_ui_call_icon_size", "Call icon size", "通話アイコンの大きさ"),
  # ---- ticks
  ("sk_ui_tick_size", "Size", "大きさ"),
  ("sk_ui_tick_thickness", "Thickness", "太さ"),
  ("sk_ui_tick_dot", "Dot size multiplier", "点の大きさの倍率"),
  ("sk_ui_tick_sent_color", "Sent tick's color", "送信の印の色"),
  ("sk_ui_tick_sent_glyph", "Sent glyph", "送信の印"),
  ("sk_ui_tick_delivered_color", "Delivered tick's color", "配信済みの印の色"),
  ("sk_ui_tick_delivered_glyph", "Delivered glyph", "配信済みの印"),
  ("sk_ui_glyph_tick1", "Single tick", "チェック一つ"),
  ("sk_ui_glyph_tick2", "Double tick", "チェック二つ"),
  ("sk_ui_glyph_tick3", "Triple tick", "チェック三つ"),
  ("sk_ui_glyph_dot", "Dot", "点"),
  ("sk_ui_glyph_circle_tick", "Tick in a circle", "丸の中のチェック"),
  ("sk_ui_glyph_arrow_up", "Up arrow", "上向きの矢印"),
  ("sk_ui_glyph_clock", "Clock", "時計"),
  ("sk_ui_glyph_bang", "Exclamation mark", "感嘆符"),
  ("sk_ui_glyph_none", "Hidden", "表示しない"),
  # ---- role sections' extras
  ("sk_ui_sample_main", "Main", "主"),
  ("sk_ui_sample_other", "Other", "その他"),
  ("sk_ui_sample_delete", "Delete", "削除"),
  ("sk_ui_menu_icons", "Menu icons", "メニューのアイコン"),
  ("sk_ui_menu_icons_note", "An icon is coloured by what its row does; frame and label stay in the menu's own colours.", "アイコンの色は、その行の働きを表します。枠と文字はメニューの色のままです。"),
  ("sk_ui_section_icons", "Section icons of this page", "このページの見出しアイコン"),
  ("sk_ui_section_icons_note", "Seven colours, each with one meaning; a heading and its chip share one.", "七色それぞれに意味が一つあります。見出しとそのチップは同じ色です。"),
  ("sk_ui_screens_note", "What SimpleX's own screens read. A role that was never set follows the app's theme.", "SimpleX 本体の画面が使う色です。設定していない色はアプリのテーマに従います。"),
  ("sk_ui_reset_order", "Reset section order", "並び順を元に戻す"),
  ("sk_ui_reset_order_desc", "Puts the sections of this page back in their default order.", "このページの見出しを既定の順に戻します。"),
  ("sk_ui_reset_colors", "Reset all colours", "すべての色を元に戻す"),
  ("sk_ui_reset_colors_desc", "Every colour of this page back to its default.", "このページのすべての色を既定に戻します。"),
  ("sk_ui_reset_colors_q", "Reset all colours?", "すべての色を元に戻しますか?"),
  ("sk_ui_reset_colors_text", "Every colour you have set — the foundation colours, the bubbles, the ticks and every role — goes back to its default.", "設定したすべての色(基本の色、吹き出し、配信の印、各項目の色)が既定に戻ります。"),
  ("sk_ui_reset_default", "Reset to default", "既定に戻す"),
  ("sk_ui_reset_default_desc", "Puts this colour back to its default.", "この色を既定に戻します。"),
  # ---- diagnostics
  ("sk_diag_note", "Nothing is recorded until a switch below is on. Files: Android/data/shiroikuma.simplex/files/diag/, one per kind per day.", "下のスイッチをオンにするまで何も記録されません。ファイル: Android/data/shiroikuma.simplex/files/diag/、種類ごとに一日一つ。"),
  ("sk_diag_sub_service", "Background service", "バックグラウンドサービス"),
  ("sk_diag_sub_network", "Network", "ネットワーク"),
  ("sk_diag_sub_messages", "Messages and calls", "メッセージと通話"),
  ("sk_diag_sub_recorded", "Recorded data", "記録したデータ"),
  ("sk_diag_service", "Service life-cycle", "サービスの起動と終了"),
  ("sk_diag_service_desc", "Process starts and how the previous process ended (Android's exit record), the background service being created, started, destroyed or swiped away, every restart path (boot, update, alarm, the 15-minute watchdog) and whether it took.", "プロセスの起動と前のプロセスの終わり方(Android の終了記録)、バックグラウンドサービスの作成・開始・破棄・スワイプによる終了、すべての再起動の経路(起動時、更新、アラーム、15分ごとの見張り)とその成否。"),
  ("sk_diag_device", "Device and power", "端末と電源"),
  ("sk_diag_device_desc", "Screen on and off, Doze entering and leaving, power-save mode, and at each process start and watchdog run the app's standby bucket, battery-optimisation and background-restriction state.", "画面のオンとオフ、Doze の開始と終了、省電力モード。プロセスの起動時と見張りの実行時には、アプリのスタンバイ区分、電池の最適化、バックグラウンド制限の状態も記録します。"),
  ("sk_diag_network", "Connectivity and relays", "接続とリレー"),
  ("sk_diag_network_desc", "Network changes as Android reports them (Wi-Fi, mobile, lost, validated) and what was passed to the chat core, plus the core's subscription status for the relay connections.", "Android が知らせるネットワークの変化(Wi-Fi、モバイル、切断、確認済み)とチャットコアに渡した内容、リレー接続の購読状態。"),
  ("sk_diag_messages", "Messages and calls", "メッセージと通話"),
  ("sk_diag_messages_desc", "Each message and call invitation as it arrives — chat id, when it was sent and how late it arrived — and whether a notification was shown or why not. No message text is written.", "届いたメッセージと通話の呼び出しごとに、チャットの ID、送信時刻、遅れ、通知を出したかどうかとその理由。メッセージの本文は書き込みません。"),
  ("sk_diag_stored", "Stored", "保存済み"),
  ("sk_diag_counting", "Counting…", "数えています…"),
  ("sk_diag_nothing", "Nothing recorded.", "記録はありません。"),
  ("sk_diag_stored_summary", "%1$d files, %2$s, %3$s – %4$s.", "%1$d件、%2$s、%3$s – %4$s。"),
  ("sk_diag_keep", "Keep for", "保存期間"),
  ("sk_diag_keep_all", "all", "すべて"),
  ("sk_diag_keep_days", "%1$d d", "%1$d日"),
  ("sk_diag_export", "Export", "書き出し"),
  ("sk_diag_export_desc", "Copies every file into a new dated subdirectory of a directory you pick.", "選んだディレクトリの中に日付の付いた新しいサブディレクトリを作り、すべてのファイルをコピーします。"),
  ("sk_diag_exported", "Exported to %1$s", "%1$s に書き出しました"),
  ("sk_diag_export_failed", "Export failed: %1$s", "書き出しに失敗しました: %1$s"),
  ("sk_diag_share", "Share", "共有"),
  ("sk_diag_share_desc", "Sends every file to another app.", "すべてのファイルを別のアプリに送ります。"),
  ("sk_diag_purge", "Purge", "消去"),
  ("sk_diag_purge_desc", "Deletes every recorded file forever, after a confirmation that lists them.", "一覧を確認したうえで、記録したすべてのファイルを完全に削除します。"),
  ("sk_diag_purge_q", "Delete diagnostics forever?", "診断の記録を完全に削除しますか?"),
  ("sk_diag_purge_text", "%1$d files, %2$s, will be deleted forever:", "%1$d件、%2$s を完全に削除します:"),
  ("sk_diag_purge_line", "%1$s: %2$d files, %3$s", "%1$s: %2$d件、%3$s"),
  ("sk_diag_purge_confirm", "Delete forever", "完全に削除"),
  ("sk_diag_purged", "Deleted %1$d files", "%1$d件を削除しました"),
  ("sk_diag_ntf_channel", "Diagnostics recording", "診断の記録"),
  ("sk_diag_ntf_title", "Recording diagnostics", "診断を記録しています"),
  ("sk_diag_ntf_mark", "Mark", "目印"),
  ("sk_diag_ntf_all_off", "Turn all off", "すべてオフ"),
  # ---- automation data service (the notification while a sister app backs data up or restores it)
  ("sk_auto_ntf_channel", "Automation data", "自動化データ"),
  ("sk_auto_ntf_importing", "Restoring data", "データを戻しています"),
  ("sk_auto_ntf_exporting", "Exporting data", "データを書き出しています"),
  # ---- roles: text
  ("sk_role_dim_gold", "Explanations (dim gold)", "説明文(くすんだ金色)"),
  ("sk_role_heading", "Headings", "見出し"),
  ("sk_role_warning", "Warnings", "警告"),
  # ---- roles: buttons
  ("sk_role_button_main_frame", "Main button: frame", "主ボタン: 枠"),
  ("sk_role_button_main_label", "Main button: label", "主ボタン: 文字"),
  ("sk_role_button_frame", "Button: frame", "ボタン: 枠"),
  ("sk_role_button_label", "Button: label", "ボタン: 文字"),
  ("sk_role_button_ground", "Button: ground", "ボタン: 地"),
  ("sk_role_delete", "Delete red", "削除の赤"),
  ("sk_role_fab_frame", "Floating button: ring", "浮きボタン: 輪"),
  ("sk_role_fab_icon", "Floating button: icon", "浮きボタン: アイコン"),
  # ---- roles: dialogs
  ("sk_role_dialog_ground", "Dialog: ground", "ダイアログ: 地"),
  ("sk_role_dialog_frame", "Dialog: frame", "ダイアログ: 枠"),
  ("sk_role_dialog_title", "Dialog: title", "ダイアログ: 題"),
  ("sk_role_dialog_text", "Dialog: text", "ダイアログ: 本文"),
  ("sk_role_dialog_hairline", "Dialog: line between rows", "ダイアログ: 行の間の線"),
  # ---- roles: switches
  ("sk_role_switch_on_frame", "On: outline", "オン: 輪郭"),
  ("sk_role_switch_on_dot", "On: dot", "オン: 点"),
  ("sk_role_switch_off_frame", "Off: outline", "オフ: 輪郭"),
  ("sk_role_switch_off_dot", "Off: dot", "オフ: 点"),
  # ---- roles: marks
  ("sk_role_check_on", "Mark: chosen", "印: 選択中"),
  ("sk_role_check_off", "Mark: not chosen", "印: 未選択"),
  ("sk_role_check_mark", "Mark: tick inside", "印: 中のチェック"),
  ("sk_role_check_label", "Mark: label", "印: 文字"),
  # ---- roles: menus
  ("sk_role_menu_ground", "Menu: ground", "メニュー: 地"),
  ("sk_role_menu_frame", "Menu: frame", "メニュー: 枠"),
  ("sk_role_menu_row_frame", "Menu row: frame", "メニューの行: 枠"),
  ("sk_role_menu_label", "Menu row: label", "メニューの行: 文字"),
  ("sk_role_menu_divider", "Menu: divider", "メニュー: 区切り線"),
  ("sk_role_icon_connect", "Icon: calls, connects, confirms", "アイコン: 通話、接続、確定"),
  ("sk_role_icon_message", "Icon: writes a message", "アイコン: メッセージを書く"),
  ("sk_role_icon_contact", "Icon: a person or a group", "アイコン: 人やグループ"),
  ("sk_role_icon_share", "Icon: copies, shares, exports", "アイコン: コピー、共有、書き出し"),
  ("sk_role_icon_view", "Icon: views, opens, settings", "アイコン: 見る、開く、設定"),
  ("sk_role_icon_block", "Icon: blocks, mutes, leaves, locks", "アイコン: ブロック、消音、退出、鍵"),
  # ---- roles: lists
  ("sk_role_card_frame", "Section card: frame", "区画の枠"),
  ("sk_role_card_divider", "Section card: row divider", "区画の行の区切り線"),
  ("sk_role_row_icon_disabled", "Row icon: disabled", "行のアイコン: 無効"),
  # ---- roles: this page
  ("sk_role_page_divider", "Divider between sections", "見出しの間の線"),
  ("sk_role_page_rule", "Left rule of an explained row", "説明付きの行の左の線"),
  ("sk_role_page_label", "Row label", "行の文字"),
  ("sk_role_page_chip_frame", "Chip: frame", "チップ: 枠"),
  ("sk_role_page_chip_label", "Chip: label", "チップ: 文字"),
  ("sk_role_section_base", "The base: the app and its settings", "基本: アプリとその設定"),
  ("sk_role_section_controls", "Controls: what you operate", "操作するもの"),
  ("sk_role_section_words", "Words, written and read", "言葉: 書くもの、読むもの"),
  ("sk_role_section_frame", "The frame and its boxes", "枠組みとその箱"),
  ("sk_role_section_reach", "The app reaches out", "アプリからの働きかけ"),
  ("sk_role_section_warning", "Warning", "警告"),
  ("sk_role_section_flash", "A brief flash", "一瞬の知らせ"),
  # ---- roles: screens
  ("sk_role_scheme_primary", "Primary (links, active controls)", "主色(リンク、有効な操作部)"),
  ("sk_role_scheme_primary_variant", "Primary variant", "主色の変種"),
  ("sk_role_scheme_secondary", "Secondary (muted text and icons)", "補助色(控えめな文字とアイコン)"),
  ("sk_role_scheme_secondary_variant", "Secondary variant", "補助色の変種"),
  ("sk_role_scheme_background", "Screen background", "画面の背景"),
  ("sk_role_scheme_surface", "Surfaces (cards, sheets)", "面(カード、シート)"),
  ("sk_role_scheme_error", "Errors", "エラー"),
  ("sk_role_scheme_on_primary", "On primary", "主色の上の文字"),
  ("sk_role_scheme_on_background", "Text on the background", "背景の上の文字"),
  ("sk_role_scheme_on_surface", "Text on surfaces", "面の上の文字"),
  ("sk_role_scheme_title", "Screen titles", "画面の題"),
  ("sk_role_scheme_primary_variant2", "Second primary variant", "主色の第二の変種"),
  ("sk_role_scheme_sent_quote", "Quote in a sent message", "送信メッセージの引用"),
  ("sk_role_scheme_received_quote", "Quote in a received message", "受信メッセージの引用"),
  ("sk_role_up_blue", "SimpleX blue", "SimpleX の青"),
  ("sk_role_up_green", "SimpleX green", "SimpleX の緑"),
  ("sk_role_up_orange", "Warning orange", "警告の橙"),
  ("sk_role_up_yellow", "Warning yellow", "警告の黄"),
  ("sk_role_up_indigo", "Indigo", "藍色"),
  ("sk_role_up_red", "Red of errors and deleting", "エラーと削除の赤"),
  ("sk_role_up_status_ok", "Connected status dot", "接続済みの状態の点"),
  ("sk_role_up_on_media", "Text and icons over pictures, video and badges", "写真、動画、バッジの上の文字とアイコン"),
  ("sk_role_up_scrim", "Scrims and the ground behind pictures and video", "幕と、写真や動画の後ろの地"),
  ("sk_role_ntf_accent", "Notification accent", "通知の強調色"),
]

def esc(s: str) -> str:
    return s.replace("&", "&amp;").replace("<", "&lt;").replace("'", "\\'")

def placeholders(s: str):
    return sorted(re.findall(r"%\d+\$[sd]", s))

seen = set()
for key, en, ja in T:
    if key in seen:
        sys.exit(f"duplicate key {key}")
    seen.add(key)
    if not ja.strip():
        sys.exit(f"no Japanese for {key}")
    if placeholders(en) != placeholders(ja):
        sys.exit(f"placeholders differ in {key}")
    if "folder" in en.lower():
        sys.exit(f"'folder' in {key}: it is a directory")

for lang, col in (("base", 1), ("ja", 2)):
    lines = ['<?xml version="1.0" encoding="utf-8"?>', "<!-- GENERATED by scripts/shiroikuma/gen_strings.py: edit the table there. -->", "<resources>"]
    lines += [f'    <string name="{row[0]}">{esc(row[col])}</string>' for row in T]
    lines.append("</resources>")
    (ROOT / lang / "strings_sk.xml").write_text("\n".join(lines) + "\n", encoding="utf-8")
print(f"{len(T)} strings written, English and Japanese")
