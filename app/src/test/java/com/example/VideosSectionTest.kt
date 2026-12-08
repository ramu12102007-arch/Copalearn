package com.example

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performTextInput
import com.example.lesson.model.AppLanguage
import com.example.lesson.model.LocalizedText
import com.example.model.VideoRepository
import com.example.model.VideoTutorial
import com.example.model.YouTubeUrlParser
import com.example.ui.screens.VideosScreen
import com.example.ui.screens.buildYouTubeEmbedHtml
import com.example.ui.screens.createBrowserWatchIntent
import com.example.ui.screens.createYouTubeAppIntent
import com.example.ui.theme.CopaLearnTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w411dp-h891dp-xxhdpi")
class VideosSectionTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private data class ExpectedVideoSpec(
        val id: Int,
        val titleEn: String,
        val titleHi: String,
        val titleGu: String,
        val youtubeId: String
    )

    private val expectedVideos = listOf(
        ExpectedVideoSpec(1, "Introduction of Computer", "कप्यूटर का परिचय", "કમ્પ્યુટરનો પરિચય", "wUfvwmqdVgQ"),
        ExpectedVideoSpec(2, "Parts of Computer", "कप्यूटर के भाग", "કમ્પ્યુટરના ભાગો", "98SZVLvYIw4"),
        ExpectedVideoSpec(3, "Keyboard Shortcut Keys", "शॉर्टकट कीज़", "શોર્ટકટ કી", "6vcX2s62yL0"),
        ExpectedVideoSpec(4, "Files and Folders", "फाइल और फोल्डर", "ફાઇલ અને ફોલ્ડર", "oVzRQGXfKtk"),
        ExpectedVideoSpec(5, "PowerPoint Presentation", "पावरपॉइंट प्रेजेंटेशन", "પાવરપોઈન્ટ પ્રેઝન્ટેશન", "WJe_oYa3itE"),
        ExpectedVideoSpec(6, "WordPad", "वर्डपैड", "વર્ડપેડ", "Ha2P3sVkUhw"),
        ExpectedVideoSpec(7, "Notepad", "नोटपैड", "નોટપેડ", "LZnxTrNdB84"),
        ExpectedVideoSpec(8, "Excel", "एक्सेल", "એક્સેલ", "eeDKm9iTE3U")
    )

    @Test
    fun `all eight YouTube videos preserve exact order trilingual titles thumbnails and URLs`() {
        val videos = VideoRepository.videoList
        assertEquals(8, videos.size)

        expectedVideos.forEachIndexed { index, spec ->
            val video = videos[index]
            assertEquals(spec.id, video.id)
            assertEquals(spec.titleEn, video.title.get(AppLanguage.ENGLISH))
            assertEquals(spec.titleHi, video.title.get(AppLanguage.HINDI))
            assertEquals(spec.titleGu, video.title.get(AppLanguage.GUJARATI))
            assertEquals("https://youtu.be/${spec.youtubeId}", video.videoUrl)
            assertEquals("YouTube", video.source)
            assertEquals(spec.youtubeId, video.youtubeVideoId)
            assertEquals("https://img.youtube.com/vi/${spec.youtubeId}/hqdefault.jpg", video.resolvedThumbnailUrl)
            assertEquals("https://youtu.be/${spec.youtubeId}", video.resolvedWatchUrl)
        }
    }

    @Test
    fun `Hindi video titles use exact Unicode spelling without anusvara on first two videos`() {
        val videos = VideoRepository.videoList
        val firstHi = videos[0].title.get(AppLanguage.HINDI)
        val secondHi = videos[1].title.get(AppLanguage.HINDI)

        // Exact Unicode verification: "कप्यूटर" (U+0915 U+092A U+094D U+092F U+0942 U+091F U+0930) without anusvara U+0902
        val exactHindiComputer = "\u0915\u092A\u094D\u092F\u0942\u091F\u0930"
        val forbiddenWithAnusvara = "\u0915\u0902\u092A\u094D\u092F\u0942\u091F\u0930"

        assertEquals("कप्यूटर का परिचय", firstHi)
        assertEquals("कप्यूटर के भाग", secondHi)
        assertTrue("Video 1 Hindi title must contain exact word कप्यूटर", firstHi.contains(exactHindiComputer))
        assertTrue("Video 2 Hindi title must contain exact word कप्यूटर", secondHi.contains(exactHindiComputer))
        assertFalse("Video 1 Hindi title must NOT contain अनुस्वार (ं)", firstHi.contains("\u0902"))
        assertFalse("Video 2 Hindi title must NOT contain अनुस्वार (ं)", secondHi.contains("\u0902"))
        assertFalse("Video 1 Hindi title must NOT contain कंप्यूटर", firstHi.contains(forbiddenWithAnusvara))
        assertFalse("Video 2 Hindi title must NOT contain कंप्यूटर", secondHi.contains(forbiddenWithAnusvara))
    }

    @Test
    fun `YouTube URL parser and deduplication prevent duplicates for all eight videos`() {
        assertEquals("Ha2P3sVkUhw", YouTubeUrlParser.extractVideoId("https://youtu.be/Ha2P3sVkUhw"))
        assertEquals("LZnxTrNdB84", YouTubeUrlParser.extractVideoId("https://youtu.be/LZnxTrNdB84"))
        assertEquals("eeDKm9iTE3U", YouTubeUrlParser.extractVideoId("https://youtu.be/eeDKm9iTE3U"))

        var current = VideoRepository.videoList
        val duplicateUrls = listOf(
            "https://youtu.be/wUfvwmqdVgQ",
            "https://youtu.be/98SZVLvYIw4",
            "https://youtu.be/6vcX2s62yL0",
            "https://youtu.be/oVzRQGXfKtk",
            "https://youtu.be/WJe_oYa3itE",
            "https://youtu.be/Ha2P3sVkUhw",
            "https://www.youtube.com/watch?v=Ha2P3sVkUhw",
            "https://youtu.be/LZnxTrNdB84",
            "https://youtu.be/eeDKm9iTE3U"
        )

        duplicateUrls.forEachIndexed { idx, url ->
            val duplicate = VideoTutorial(
                id = 200 + idx,
                title = LocalizedText("Duplicate $idx", "Duplicate $idx", "Duplicate $idx"),
                chapterName = LocalizedText("YouTube", "YouTube", "YouTube"),
                videoUrl = url
            )
            current = VideoRepository.withAddedVideo(current, duplicate)
            assertEquals("Duplicate URL $url must not be added", 8, current.size)
        }
    }

    @Test
    fun `embedded YouTube HTML and external fallback intents remain functional for all eight videos`() {
        expectedVideos.forEach { spec ->
            val html = buildYouTubeEmbedHtml(spec.youtubeId)
            assertTrue(html.contains("https://www.youtube.com/embed/${spec.youtubeId}"))
            assertTrue(html.contains("allowfullscreen"))
            assertTrue(html.contains("strict-origin-when-cross-origin"))

            val appIntent = createYouTubeAppIntent(spec.youtubeId)
            assertEquals("vnd.youtube:${spec.youtubeId}", appIntent.dataString)

            val browserIntent = createBrowserWatchIntent("https://youtu.be/${spec.youtubeId}")
            assertEquals("https://youtu.be/${spec.youtubeId}", browserIntent.dataString)
        }
    }

    @Test
    fun `VideosScreen updates all eight video titles immediately across English Hindi and Gujarati without restart`() {
        var activeLanguage by mutableStateOf(AppLanguage.ENGLISH)

        composeTestRule.setContent {
            CopaLearnTheme {
                VideosScreen(
                    currentLanguage = activeLanguage,
                    onBackClick = {},
                    onNavigateSection = {}
                )
            }
        }

        // Verify all 8 English titles
        expectedVideos.forEach { spec ->
            composeTestRule.onNodeWithTag("videos_list_column")
                .performScrollToNode(hasTestTag("video_card_${spec.id}"))
            composeTestRule.onNodeWithTag("video_title_${spec.id}", useUnmergedTree = true)
                .assertIsDisplayed()
                .assertTextEquals(spec.titleEn)
        }

        // Switch immediately to Hindi without recreating VideosScreen
        composeTestRule.runOnIdle {
            activeLanguage = AppLanguage.HINDI
        }
        composeTestRule.waitForIdle()

        expectedVideos.forEach { spec ->
            composeTestRule.onNodeWithTag("videos_list_column")
                .performScrollToNode(hasTestTag("video_card_${spec.id}"))
            composeTestRule.onNodeWithTag("video_title_${spec.id}", useUnmergedTree = true)
                .assertIsDisplayed()
                .assertTextEquals(spec.titleHi)
        }

        // Open video 1 in Hindi and verify player title + embedded webview work
        composeTestRule.onNodeWithTag("videos_list_column")
            .performScrollToNode(hasTestTag("video_card_1"))
        composeTestRule.onNodeWithTag("video_card_1").performClick()
        composeTestRule.onNodeWithTag("video_player_dialog").assertIsDisplayed()
        composeTestRule.onNodeWithTag("video_player_title")
            .assertIsDisplayed()
            .assertTextEquals("कप्यूटर का परिचय")
        composeTestRule.onNodeWithTag("youtube_embedded_webview").assertIsDisplayed()
        composeTestRule.onNodeWithTag("video_close_button").performClick()
        composeTestRule.onNodeWithTag("video_player_dialog").assertDoesNotExist()

        // Switch immediately to Gujarati without recreating VideosScreen
        composeTestRule.runOnIdle {
            activeLanguage = AppLanguage.GUJARATI
        }
        composeTestRule.waitForIdle()

        expectedVideos.forEach { spec ->
            composeTestRule.onNodeWithTag("videos_list_column")
                .performScrollToNode(hasTestTag("video_card_${spec.id}"))
            composeTestRule.onNodeWithTag("video_title_${spec.id}", useUnmergedTree = true)
                .assertIsDisplayed()
                .assertTextEquals(spec.titleGu)
        }
    }

    @Test
    fun `VideosScreen search matches localized video titles and clear restores all videos in Light and Dark modes`() {
        var darkMode by mutableStateOf(true)
        var activeLanguage by mutableStateOf(AppLanguage.ENGLISH)

        composeTestRule.setContent {
            CopaLearnTheme(darkTheme = darkMode) {
                VideosScreen(
                    currentLanguage = activeLanguage,
                    onBackClick = {},
                    onNavigateSection = {}
                )
            }
        }

        // Open search in Dark Mode (where white-on-white bug occurred) and test English input
        composeTestRule.onNodeWithTag("videos_search_toggle").performClick()
        composeTestRule.onNodeWithTag("videos_search_input").assertIsDisplayed()
        composeTestRule.onNodeWithTag("videos_search_input").performTextInput("Excel")
        composeTestRule.onNodeWithTag("video_card_8").assertIsDisplayed()
        composeTestRule.onNodeWithTag("video_title_8", useUnmergedTree = true)
            .assertTextEquals("Excel")
        composeTestRule.onNodeWithTag("video_card_1").assertDoesNotExist()

        // Clear search restores all videos
        composeTestRule.onNodeWithTag("videos_search_clear").performClick()
        composeTestRule.onNodeWithTag("video_card_1").assertIsDisplayed()

        // Switch to Light Mode + Hindi input
        composeTestRule.runOnIdle {
            darkMode = false
            activeLanguage = AppLanguage.HINDI
        }
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("videos_search_input").performTextInput("एक्सेल")
        composeTestRule.onNodeWithTag("video_card_8").assertIsDisplayed()
        composeTestRule.onNodeWithTag("video_title_8", useUnmergedTree = true)
            .assertTextEquals("एक्सेल")
        composeTestRule.onNodeWithTag("video_card_1").assertDoesNotExist()

        // Clear and verify Gujarati input
        composeTestRule.onNodeWithTag("videos_search_clear").performClick()
        composeTestRule.runOnIdle {
            activeLanguage = AppLanguage.GUJARATI
        }
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("videos_search_input").performTextInput("એક્સેલ")
        composeTestRule.onNodeWithTag("video_card_8").assertIsDisplayed()
        composeTestRule.onNodeWithTag("video_title_8", useUnmergedTree = true)
            .assertTextEquals("એક્સેલ")
        composeTestRule.onNodeWithTag("video_card_1").assertDoesNotExist()

        // Clear again restores video 1
        composeTestRule.onNodeWithTag("videos_search_clear").performClick()
        composeTestRule.onNodeWithTag("video_card_1").assertIsDisplayed()
    }
}
