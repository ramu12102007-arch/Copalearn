package com.example.lesson.ui

import com.example.lesson.model.LocalizedText

/**
 * Represents one topic-specific educational visual (photograph, software interface screenshot,
 * code + output split view, or technical diagram) bundled under `assets/lesson/`.
 */
data class LessonVisual(
    val fileName: String,
    val caption: LocalizedText,
    val badge: LocalizedText
) {
    val assetPath: String get() = "${LessonTopicImageMapper.ASSET_PREFIX}$fileName"
}

/**
 * Maps every Lesson chapter (1..16) and every topic (174 topics total) in COPA LEARN to
 * 100% unique, topic-specific visual materials with zero repeated images across any two topics.
 * Multi-concept topics include 2 or 3 complementary educational visuals in logical sequence.
 */
object LessonTopicImageMapper {

    internal const val ASSET_PREFIX = "file:///android_asset/lesson/"

    // Base photographic / primary screenshot constants for direct reference & verification
    const val IMG_COMPUTER_LAB = "lesson_computer_lab.jpg"
    const val IMG_ELECTRICAL_SAFETY = "lesson_electrical_safety.jpg"
    const val IMG_COMPUTER_ERGONOMICS = "lesson_computer_ergonomics.jpg"
    const val IMG_FIRE_SAFETY = "lesson_fire_safety.jpg"
    const val IMG_EWASTE_RECYCLING = "lesson_ewaste_recycling.jpg"
    const val IMG_DATA_BACKUP = "lesson_data_backup.jpg"
    const val IMG_COMPUTER_HARDWARE = "lesson_computer_hardware.jpg"
    const val IMG_MOTHERBOARD_FULL = "lesson_photo_motherboard_full.jpg"
    const val IMG_INPUT_DEVICES = "lesson_input_devices.jpg"
    const val IMG_OUTPUT_DEVICES = "lesson_output_devices.jpg"
    const val IMG_CPU_MOTHERBOARD = "lesson_cpu_motherboard.jpg"
    const val IMG_MEMORY_STORAGE = "lesson_memory_storage.jpg"
    const val IMG_WINDOWS_DESKTOP = "lesson_windows_desktop.jpg"
    const val IMG_WINDOWS_EXPLORER = "lesson_windows_explorer.jpg"
    const val IMG_WINDOWS_SETTINGS = "lesson_windows_settings.jpg"
    const val IMG_DOS_COMMAND = "lesson_dos_command.jpg"
    const val IMG_UBUNTU_DESKTOP = "lesson_ubuntu_desktop.jpg"
    const val IMG_LINUX_SHELL = "lesson_linux_shell.jpg"
    const val IMG_MS_WORD = "lesson_ms_word.jpg"
    const val IMG_WORD_FORMATTING = "lesson_word_formatting.jpg"
    const val IMG_MS_EXCEL = "lesson_ms_excel.jpg"
    const val IMG_EXCEL_CHARTS = "lesson_excel_charts.jpg"
    const val IMG_MS_POWERPOINT = "lesson_ms_powerpoint.jpg"
    const val IMG_MYSQL_WORKBENCH = "lesson_mysql_workbench.jpg"
    const val IMG_NETWORK_HARDWARE = "lesson_network_hardware.jpg"
    const val IMG_NETWORK_SERVER = "lesson_network_server.jpg"
    const val IMG_HTML_EDITOR = "lesson_html_editor.jpg"
    const val IMG_JAVASCRIPT_IDE = "lesson_javascript_ide.jpg"
    const val IMG_EXCEL_PIVOT = "lesson_excel_pivot.jpg"
    const val IMG_POWERBI_DASHBOARD = "lesson_powerbi_dashboard.jpg"
    const val IMG_ECOMMERCE_PAYMENT = "lesson_ecommerce_payment.jpg"
    const val IMG_CLOUD_DATACENTER = "lesson_cloud_datacenter.jpg"
    const val IMG_CYBER_SECURITY = "lesson_cyber_security.jpg"
    const val IMG_JAVA_IDE = "lesson_java_ide.jpg"
    const val IMG_PYTHON_IDE = "lesson_python_ide.jpg"

    private val fullCatalog: Map<Pair<Int, Int>, List<LessonVisual>> by lazy {
        buildMap {
            putAll(LessonVisualCatalogPart1.chapters1To8)
            putAll(LessonVisualCatalogPart2.chapters9To16)
        }
    }

    private val fallbackVisual = LessonVisual(
        fileName = IMG_COMPUTER_LAB,
        caption = LocalizedText(
            en = "ITI COPA Computer Training Laboratory",
            hi = "आईटीआई कोपा कंप्यूटर प्रशिक्षण प्रयोगशाला",
            gu = "ITI COPA કમ્પ્યુટર પ્રશિક્ષણ પ્રયોગશાળા"
        ),
        badge = LocalizedText(
            en = "Educational Reference",
            hi = "शैक्षणिक संदर्भ",
            gu = "શૈક્ષણિક સંદર્ભ"
        )
    )

    /**
     * Returns the ordered list of topic-specific educational visuals (1 to 3 items)
     * for [chapterId] (1..16) and [topicNumber].
     */
    fun getVisualsForTopic(chapterId: Int, topicNumber: Int): List<LessonVisual> {
        return fullCatalog[chapterId to topicNumber] ?: listOf(fallbackVisual)
    }

    /**
     * Returns the primary bundled asset filename inside `assets/lesson/` for a given
     * [chapterId] (1..16) and [topicNumber].
     */
    fun getImageFileName(chapterId: Int, topicNumber: Int): String {
        return getVisualsForTopic(chapterId, topicNumber).first().fileName
    }

    /**
     * Returns the primary Coil-compatible Android asset URI for a Lesson topic.
     */
    fun getImageAssetPath(chapterId: Int, topicNumber: Int): String {
        return getVisualsForTopic(chapterId, topicNumber).first().assetPath
    }

    /**
     * Complete deduplicated catalog of every Lesson visual filename across all 16 chapters.
     */
    val allLessonAssetFiles: Set<String> by lazy {
        fullCatalog.values.flatten().map { it.fileName }.toSet()
    }
}
