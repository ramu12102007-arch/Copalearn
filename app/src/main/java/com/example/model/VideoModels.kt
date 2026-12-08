package com.example.model

import androidx.compose.ui.graphics.Color
import com.example.lesson.model.LocalizedText

object YouTubeUrlParser {
    private val VIDEO_ID_REGEX = Regex("^[A-Za-z0-9_-]{11}$")
    private val URL_PATTERNS = listOf(
        Regex("""(?:https?://)?(?:www\.|m\.)?youtu\.be/([A-Za-z0-9_-]{11})"""),
        Regex("""(?:https?://)?(?:www\.|m\.)?youtube\.com/watch\?(?:[^#]*&)?v=([A-Za-z0-9_-]{11})"""),
        Regex("""(?:https?://)?(?:www\.|m\.)?youtube(?:-nocookie)?\.com/embed/([A-Za-z0-9_-]{11})"""),
        Regex("""(?:https?://)?(?:www\.|m\.)?youtube\.com/shorts/([A-Za-z0-9_-]{11})""")
    )

    fun extractVideoId(url: String?): String? {
        val trimmed = url?.trim().orEmpty()
        if (trimmed.isEmpty()) return null
        if (VIDEO_ID_REGEX.matches(trimmed)) return trimmed
        for (pattern in URL_PATTERNS) {
            val match = pattern.find(trimmed)
            if (match != null) {
                return match.groupValues[1]
            }
        }
        return null
    }

    fun thumbnailUrlFor(videoId: String): String =
        "https://img.youtube.com/vi/$videoId/hqdefault.jpg"

    fun watchUrlFor(videoId: String): String =
        "https://youtu.be/$videoId"

    fun embedUrlFor(videoId: String): String =
        "https://www.youtube.com/embed/$videoId?autoplay=1&playsinline=1&rel=0&modestbranding=1&enablejsapi=1"
}

data class VideoTutorial(
    val id: Int,
    val title: LocalizedText,
    val chapterName: LocalizedText,
    val duration: String = "",
    val views: String = "",
    val description: LocalizedText = LocalizedText("", "", ""),
    val keyTopics: List<LocalizedText> = emptyList(),
    val accentColor: Color = Color(0xFF0756D9),
    val videoUrl: String? = null,
    val source: String = "YouTube",
    val thumbnailUrl: String? = null
) {
    val youtubeVideoId: String?
        get() = YouTubeUrlParser.extractVideoId(videoUrl)

    val resolvedThumbnailUrl: String?
        get() = thumbnailUrl?.takeIf { it.isNotBlank() }
            ?: youtubeVideoId?.let { YouTubeUrlParser.thumbnailUrlFor(it) }

    val resolvedWatchUrl: String?
        get() = videoUrl?.takeIf { it.isNotBlank() }
            ?: youtubeVideoId?.let { YouTubeUrlParser.watchUrlFor(it) }

    val resolvedEmbedUrl: String?
        get() = youtubeVideoId?.let { YouTubeUrlParser.embedUrlFor(it) }

    val deduplicationKey: String
        get() = youtubeVideoId?.let { "youtube:$it" }
            ?: resolvedWatchUrl?.trim()?.lowercase()
            ?: "id:$id"
}

/**
 * Repository for genuine educational videos in COPA LEARN.
 * Automatically prevents duplicate entries by normalized YouTube video ID / URL.
 */
object VideoRepository {
    private val initialVideos: List<VideoTutorial> = listOf(
        VideoTutorial(
            id = 1,
            title = LocalizedText(
                en = "Introduction of Computer",
                hi = "कप्यूटर का परिचय",
                gu = "કમ્પ્યુટરનો પરિચય"
            ),
            chapterName = LocalizedText(
                en = "YouTube",
                hi = "YouTube",
                gu = "YouTube"
            ),
            duration = "",
            views = "",
            description = LocalizedText(
                en = "Watch Computer Ka Parichay to understand fundamental computer concepts for ITI COPA students.",
                hi = "ITI COPA छात्रों के लिए कंप्यूटर की बुनियादी अवधारणाओं को समझने हेतु Computer Ka Parichay वीडियो देखें।",
                gu = "ITI COPA વિદ્યાર્થીઓ માટે કમ્પ્યુટરના મૂળભૂત ખ્યાલો સમજવા Computer Ka Parichay વિડિઓ જુઓ."
            ),
            keyTopics = emptyList(),
            accentColor = Color(0xFF0756D9),
            videoUrl = "https://youtu.be/wUfvwmqdVgQ",
            source = "YouTube"
        ),
        VideoTutorial(
            id = 2,
            title = LocalizedText(
                en = "Parts of Computer",
                hi = "कप्यूटर के भाग",
                gu = "કમ્પ્યુટરના ભાગો"
            ),
            chapterName = LocalizedText(
                en = "YouTube",
                hi = "YouTube",
                gu = "YouTube"
            ),
            duration = "",
            views = "",
            description = LocalizedText(
                en = "Watch Computer Ke Parts to learn about the essential parts and components of a computer for ITI COPA students.",
                hi = "ITI COPA छात्रों के लिए कंप्यूटर के प्रमुख भागों को समझने हेतु Computer Ke Parts वीडियो देखें।",
                gu = "ITI COPA વિદ્યાર્થીઓ માટે કમ્પ્યુટરના મુખ્ય ભાગો સમજવા Computer Ke Parts વિડિઓ જુઓ."
            ),
            keyTopics = emptyList(),
            accentColor = Color(0xFF0756D9),
            videoUrl = "https://youtu.be/98SZVLvYIw4",
            source = "YouTube"
        ),
        VideoTutorial(
            id = 3,
            title = LocalizedText(
                en = "Keyboard Shortcut Keys",
                hi = "शॉर्टकट कीज़",
                gu = "શોર્ટકટ કી"
            ),
            chapterName = LocalizedText(
                en = "YouTube",
                hi = "YouTube",
                gu = "YouTube"
            ),
            duration = "",
            views = "",
            description = LocalizedText(
                en = "Watch Shortcut Keys to master important computer keyboard shortcuts for faster work and ITI COPA exams.",
                hi = "तेज़ कार्य और ITI COPA परीक्षाओं के लिए महत्वपूर्ण कंप्यूटर कीबोर्ड शॉर्टकट कीज़ सीखने हेतु Shortcut Keys वीडियो देखें।",
                gu = "ઝડપી કાર્ય અને ITI COPA પરીક્ષાઓ માટે મહત્વપૂર્ણ કમ્પ્યુટર કીબોર્ડ શોર્ટકટ કીઝ શીખવા Shortcut Keys વિડિઓ જુઓ."
            ),
            keyTopics = emptyList(),
            accentColor = Color(0xFF0756D9),
            videoUrl = "https://youtu.be/6vcX2s62yL0",
            source = "YouTube"
        ),
        VideoTutorial(
            id = 4,
            title = LocalizedText(
                en = "Files and Folders",
                hi = "फाइल और फोल्डर",
                gu = "ફાઇલ અને ફોલ્ડર"
            ),
            chapterName = LocalizedText(
                en = "YouTube",
                hi = "YouTube",
                gu = "YouTube"
            ),
            duration = "",
            views = "",
            description = LocalizedText(
                en = "Watch File Our Folder Kese Banaye to learn how to create and manage files and folders on a computer step by step.",
                hi = "कंप्यूटर में फाइल और फोल्डर बनाना और व्यवस्थित करना सीखने के लिए File Our Folder Kese Banaye वीडियो देखें।",
                gu = "કમ્પ્યુટરમાં ફાઇલ અને ફોલ્ડર બનાવવા તેમજ મેનેજ કરવાનું શીખવા File Our Folder Kese Banaye વિડિઓ જુઓ."
            ),
            keyTopics = emptyList(),
            accentColor = Color(0xFF0756D9),
            videoUrl = "https://youtu.be/oVzRQGXfKtk",
            source = "YouTube"
        ),
        VideoTutorial(
            id = 5,
            title = LocalizedText(
                en = "PowerPoint Presentation",
                hi = "पावरपॉइंट प्रेजेंटेशन",
                gu = "પાવરપોઈન્ટ પ્રેઝન્ટેશન"
            ),
            chapterName = LocalizedText(
                en = "YouTube",
                hi = "YouTube",
                gu = "YouTube"
            ),
            duration = "",
            views = "",
            description = LocalizedText(
                en = "Watch Power Point Me Presentation Kese Banaye to learn how to create clear and effective PowerPoint presentations.",
                hi = "PowerPoint में प्रभावी प्रेजेंटेशन बनाना सीखने के लिए Power Point Me Presentation Kese Banaye वीडियो देखें।",
                gu = "PowerPoint માં અસરકારક પ્રેઝન્ટેશન બનાવવાનું શીખવા Power Point Me Presentation Kese Banaye વિડિઓ જુઓ."
            ),
            keyTopics = emptyList(),
            accentColor = Color(0xFF0756D9),
            videoUrl = "https://youtu.be/WJe_oYa3itE",
            source = "YouTube"
        ),
        VideoTutorial(
            id = 6,
            title = LocalizedText(
                en = "WordPad",
                hi = "वर्डपैड",
                gu = "વર્ડપેડ"
            ),
            chapterName = LocalizedText(
                en = "YouTube",
                hi = "YouTube",
                gu = "YouTube"
            ),
            duration = "",
            views = "",
            description = LocalizedText(
                en = "Watch WordPad to learn document creation, text formatting, and basic editing tools for ITI COPA students.",
                hi = "ITI COPA छात्रों के लिए डॉक्यूमेंट बनाने, टेक्स्ट फ़ॉर्मेटिंग और बुनियादी एडिटिंग सीखने हेतु WordPad वीडियो देखें।",
                gu = "ITI COPA વિદ્યાર્થીઓ માટે ડોક્યુમેન્ટ બનાવવા, ટેક્સ્ટ ફોર્મેટિંગ અને મૂળભૂત એડિટિંગ શીખવા WordPad વિડિઓ જુઓ."
            ),
            keyTopics = emptyList(),
            accentColor = Color(0xFF0756D9),
            videoUrl = "https://youtu.be/Ha2P3sVkUhw",
            source = "YouTube"
        ),
        VideoTutorial(
            id = 7,
            title = LocalizedText(
                en = "Notepad",
                hi = "नोटपैड",
                gu = "નોટપેડ"
            ),
            chapterName = LocalizedText(
                en = "YouTube",
                hi = "YouTube",
                gu = "YouTube"
            ),
            duration = "",
            views = "",
            description = LocalizedText(
                en = "Watch Notepad to learn plain text editing, saving files, and essential Windows Notepad features.",
                hi = "प्लेन टेक्स्ट एडिटिंग, फ़ाइल सेव करना और Windows Notepad की मुख्य सुविधाएँ सीखने हेतु Notepad वीडियो देखें।",
                gu = "પ્લેન ટેક્સ્ટ એડિટિંગ, ફાઇલ સેવ કરવું અને Windows Notepad ના મુખ્ય ફીચર્સ શીખવા Notepad વિડિઓ જુઓ."
            ),
            keyTopics = emptyList(),
            accentColor = Color(0xFF0756D9),
            videoUrl = "https://youtu.be/LZnxTrNdB84",
            source = "YouTube"
        ),
        VideoTutorial(
            id = 8,
            title = LocalizedText(
                en = "Excel",
                hi = "एक्सेल",
                gu = "એક્સેલ"
            ),
            chapterName = LocalizedText(
                en = "YouTube",
                hi = "YouTube",
                gu = "YouTube"
            ),
            duration = "",
            views = "",
            description = LocalizedText(
                en = "Watch Excel to understand spreadsheets, rows, columns, formulas, and practical skills for ITI COPA.",
                hi = "ITI COPA के लिए स्प्रेडशीट, रो, कॉलम, फ़ॉर्मूला और प्रैक्टिकल कौशल सीखने हेतु Excel वीडियो देखें।",
                gu = "ITI COPA માટે સ્પ્રેડશીટ, રો, કોલમ, ફોર્મ્યુલા અને પ્રેક્ટિકલ કૌશલ્ય શીખવા Excel વિડિઓ જુઓ."
            ),
            keyTopics = emptyList(),
            accentColor = Color(0xFF0756D9),
            videoUrl = "https://youtu.be/eeDKm9iTE3U",
            source = "YouTube"
        )
    )

    val videoList: List<VideoTutorial> = deduplicateVideos(initialVideos)

    fun deduplicateVideos(videos: List<VideoTutorial>): List<VideoTutorial> =
        videos.distinctBy { it.deduplicationKey }

    fun withAddedVideo(
        existing: List<VideoTutorial>,
        candidate: VideoTutorial
    ): List<VideoTutorial> {
        val existsAlready = existing.any { it.deduplicationKey == candidate.deduplicationKey }
        return if (existsAlready) existing else existing + candidate
    }
}
