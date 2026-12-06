package com.opentune.i18n

import com.ibm.icu.text.Transliterator

/** JVM implementation of the shared Chinese conversion API used by desktop lyrics. */
object TaiwanChinese {
    private val simplifiedToTraditional by lazy {
        Transliterator.getInstance("Simplified-Traditional")
    }

    fun toTraditional(value: String): String {
        if (value.none { Character.UnicodeScript.of(it.code) == Character.UnicodeScript.HAN }) return value
        if (value.any {
            val script = Character.UnicodeScript.of(it.code)
            script == Character.UnicodeScript.HIRAGANA || script == Character.UnicodeScript.KATAKANA ||
                script == Character.UnicodeScript.HANGUL
        }) return value
        return simplifiedToTraditional.transliterate(value)
    }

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
