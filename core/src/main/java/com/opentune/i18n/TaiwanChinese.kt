package com.opentune.i18n

/**
 * Chinese script conversion for Taiwan. Japanese and Korean are deliberately
 * left untouched because their text can also contain Han characters.
 */
object TaiwanChinese {
    fun toTraditional(value: String): String {
        if (value.none { Character.UnicodeScript.of(it.code) == Character.UnicodeScript.HAN }) return value
        if (value.any {
            val script = Character.UnicodeScript.of(it.code)
            script == Character.UnicodeScript.HIRAGANA || script == Character.UnicodeScript.KATAKANA ||
                script == Character.UnicodeScript.HANGUL
        }) return value
        val transliteratorClass = try {
            // JVM unit tests use ICU4J; Android production uses the platform ICU API.
            Class.forName("com.ibm.icu.text.Transliterator")
        } catch (_: ClassNotFoundException) {
            Class.forName("android.icu.text.Transliterator")
        }
        val transliterator = transliteratorClass
            .getMethod("getInstance", String::class.java)
            .invoke(null, "Simplified-Traditional")
        val converted = transliteratorClass
            .getMethod("transliterate", String::class.java)
            .invoke(transliterator, value) as String
        // Preserve the established Taiwan spelling of this artist name.
        return converted.replace("周傑倫", "周杰倫")
    }

    /** Adds Taiwan wording corrections for interface text, not for song lyrics. */
    fun toTaiwanUiText(value: String): String =
        toTraditional(value)
            .replace("軟件", "軟體")
            .replace("視頻", "影片")
            .replace("網絡", "網路")
            .replace("默認", "預設")
            .replace("文件夾", "資料夾")
            .replace("文件", "檔案")
            .replace("用戶", "使用者")
            .replace("賬號", "帳號")
            .replace("歌單", "播放清單")
            .replace("播放列表", "播放清單")
            .replace("音頻", "音訊")
            .replace("搜索", "搜尋")
            .replace("質量", "品質")
            .replace("設置", "設定")
            .replace("設備", "裝置")
            .replace("鼠標", "滑鼠")
}
