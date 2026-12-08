package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.test.core.app.ApplicationProvider
import com.example.lesson.model.AppLanguage
import com.example.lesson.model.LocalizedText
import com.example.practical.data.PracticalChapter10Data
import com.example.practical.data.PracticalChapter11Data
import com.example.practical.data.PracticalChapter1Data
import com.example.practical.data.PracticalChapter2Data
import com.example.practical.data.PracticalChapter3Data
import com.example.practical.data.PracticalChapter4Data
import com.example.practical.data.PracticalChapter5Data
import com.example.practical.data.PracticalChapter6Data
import com.example.practical.data.PracticalChapter7Data
import com.example.practical.data.PracticalChapter8Data
import com.example.practical.data.PracticalChapter9Data
import com.example.practical.model.PracticalTopic
import com.example.practical.ui.PracticalChapter1Screen
import com.example.practical.ui.PracticalChapter2Screen
import com.example.practical.ui.PracticalUnifiedChapterScreen
import com.example.ui.theme.CopaLearnTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w411dp-h891dp-xxhdpi")
class PracticalImagesTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private fun getAllPracticalChapters(): List<Pair<Int, List<PracticalTopic>>> = listOf(
        1 to PracticalChapter1Data.getTopics(),
        2 to PracticalChapter2Data.getTopics(),
        3 to PracticalChapter3Data.getTopics(),
        4 to PracticalChapter4Data.getTopics(),
        5 to PracticalChapter5Data.getTopics(),
        6 to PracticalChapter6Data.getTopics(),
        7 to PracticalChapter7Data.getTopics(),
        8 to PracticalChapter8Data.getTopics(),
        9 to PracticalChapter9Data.getTopics(),
        10 to PracticalChapter10Data.getTopics(),
        11 to PracticalChapter11Data.getTopics()
    )

    private fun collectAssetFilesRecursively(context: Context, dir: String): Set<String> {
        val result = mutableSetOf<String>()
        val entries = context.assets.list(dir) ?: return result
        for (entry in entries) {
            val childPath = if (dir.isEmpty()) entry else "$dir/$entry"
            val subEntries = context.assets.list(childPath)
            if (subEntries != null && subEntries.isNotEmpty()) {
                result.addAll(collectAssetFilesRecursively(context, childPath))
            } else {
                result.add(childPath)
            }
        }
        return result
    }

    @Test
    fun `all 11 Practical chapters and 49 topics have unique topic-specific multi-images with zero duplicates and zero orphans`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val bundledPracticalAssets = collectAssetFilesRecursively(context, "practical")

        assertTrue(
            "Expected bundled high-resolution Practical visuals in assets/practical/",
            bundledPracticalAssets.size >= 180
        )

        val chapters = getAllPracticalChapters()
        assertEquals("Practical curriculum must retain all 11 chapters", 11, chapters.size)

        val assetPrefix = "file:///android_asset/"
        val usedAssetToOwner = mutableMapOf<String, String>()
        var totalTopicsChecked = 0
        var totalVisualReferences = 0

        chapters.forEach { (chapterNum, topics) ->
            assertTrue("Practical Chapter $chapterNum must have topics", topics.isNotEmpty())

            topics.forEach { topic ->
                totalTopicsChecked++
                val topicOwner = "Practical Ch$chapterNum Topic ${topic.topicNumber}"
                val topicVisuals = mutableListOf<Pair<String, LocalizedText>>()

                // Collect all Section 5 per-section images
                topic.detailedExplanation.forEachIndexed { idx, section ->
                    if (!section.imageAssetPath.isNullOrBlank()) {
                        assertTrue(
                            "$topicOwner Section ${idx + 1} image must have a non-null caption",
                            section.imageCaption != null
                        )
                        topicVisuals.add(section.imageAssetPath to section.imageCaption!!)
                    }
                }

                // Collect Section 7 topic visual
                assertTrue(
                    "$topicOwner must have a non-blank Section 7 imageAssetPath",
                    topic.imageAssetPath.isNotBlank()
                )
                topicVisuals.add(topic.imageAssetPath to topic.imageCaption)

                // Every topic must have multiple unique visuals (>= 2)
                assertTrue(
                    "$topicOwner must have at least 2 unique educational visuals (found ${topicVisuals.size})",
                    topicVisuals.size >= 2
                )

                topicVisuals.forEach { (fullPath, caption) ->
                    totalVisualReferences++
                    assertTrue(
                        "$topicOwner path '$fullPath' must point inside assets/practical/",
                        fullPath.startsWith("${assetPrefix}practical/")
                    )
                    val relativeAssetPath = fullPath.removePrefix(assetPrefix)

                    assertTrue(
                        "Asset '$relativeAssetPath' for $topicOwner must exist in assets/practical/",
                        relativeAssetPath in bundledPracticalAssets
                    )

                    // Trilingual captions required
                    assertTrue(
                        "Caption for '$relativeAssetPath' in $topicOwner must be non-blank in EN/HI/GU",
                        caption.en.isNotBlank() && caption.hi.isNotBlank() && caption.gu.isNotBlank()
                    )

                    // STRICT ZERO-REUSE GUARANTEE across the entire Practical section (within & across topics)
                    val previousOwner = usedAssetToOwner.put(relativeAssetPath, topicOwner)
                    assertNull(
                        "Duplicate Practical image '$relativeAssetPath' reused in both '$previousOwner' and '$topicOwner'!",
                        previousOwner
                    )

                    // Verify bundled file is valid non-empty high-res image data (> 10 KB)
                    val byteCount = context.assets.open(relativeAssetPath).use { it.readBytes().size }
                    assertTrue(
                        "Asset '$relativeAssetPath' should be a valid non-empty image (got $byteCount bytes)",
                        byteCount > 10_000
                    )
                }
            }
        }

        assertEquals("All 49 Practical topics must remain intact", 49, totalTopicsChecked)
        assertEquals(
            "Total visual references must equal unique mapped images (zero duplicates)",
            usedAssetToOwner.size,
            totalVisualReferences
        )

        val orphanedFiles = bundledPracticalAssets - usedAssetToOwner.keys
        assertEquals(
            "Zero orphaned files allowed in assets/practical/ (found: $orphanedFiles)",
            emptySet<String>(),
            orphanedFiles
        )
    }

    @Test
    fun `PracticalChapter1Screen renders per-section and overview images and opens zoom viewer`() {
        composeTestRule.setContent {
            CopaLearnTheme {
                PracticalChapter1Screen(
                    currentLanguage = AppLanguage.ENGLISH,
                    onBackClick = {},
                    initialTopicId = 1
                )
            }
        }
        composeTestRule.waitForIdle()

        // Scroll to Section 5 image inside DetailedExplanationCard
        composeTestRule.onNodeWithTag("practical_topic_content_list")
            .performScrollToNode(hasTestTag("ch1_section_image_0"))
        composeTestRule.onNodeWithTag("ch1_section_image_0").assertIsDisplayed()

        // Scroll to Section 7 overview image and open zoom viewer
        composeTestRule.onNodeWithTag("practical_topic_content_list")
            .performScrollToNode(hasTestTag("ch1_overview_image"))
        composeTestRule.onNodeWithTag("ch1_overview_image").assertIsDisplayed()
        composeTestRule.onNodeWithTag("ch1_overview_image").performClick()
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("practical_high_quality_zoom_viewer").assertIsDisplayed()
    }

    @Test
    fun `PracticalChapter2Screen renders multiple hardware images and opens zoom viewer`() {
        composeTestRule.setContent {
            CopaLearnTheme {
                PracticalChapter2Screen(
                    currentLanguage = AppLanguage.ENGLISH,
                    initialTopicId = 1,
                    onBackClick = {}
                )
            }
        }
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("practical_ch2_content_list")
            .performScrollToNode(hasTestTag("ch2_section_image"))
        composeTestRule.onAllNodesWithTag("ch2_section_image").onFirst().assertIsDisplayed()
        composeTestRule.onAllNodesWithTag("ch2_section_image").onFirst().performClick()
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("practical_high_quality_zoom_viewer").assertIsDisplayed()
    }

    @Test
    fun `PracticalUnifiedChapterScreen renders Section 5 and Section 7 images and opens zoom viewer`() {
        val ch6Topics = PracticalChapter6Data.getTopics()
        composeTestRule.setContent {
            CopaLearnTheme {
                PracticalUnifiedChapterScreen(
                    chapterNumber = 6,
                    chapterTitle = LocalizedText("Ubuntu Linux", "उबंटू लिनक्स", "ઉબુન્ટુ લિનક્સ"),
                    chapterSubtitle = LocalizedText("Linux Practicals", "लिनक्स प्रैक्टिकल", "લિનક્સ પ્રેક્ટિકલ"),
                    topics = ch6Topics,
                    initialTopicId = 1,
                    currentLanguage = AppLanguage.ENGLISH,
                    onBackClick = {},
                    quizQuestionsProvider = { emptyList() }
                )
            }
        }
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("practical_topic_content_column")
            .performScrollToNode(hasTestTag("unified_section_image_0"))
        composeTestRule.onNodeWithTag("unified_section_image_0").assertIsDisplayed()

        composeTestRule.onNodeWithTag("practical_topic_content_column")
            .performScrollToNode(hasTestTag("unified_overview_image"))
        composeTestRule.onNodeWithTag("unified_overview_image").assertIsDisplayed()
        composeTestRule.onNodeWithTag("unified_overview_image").performClick()
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("practical_high_quality_zoom_viewer").assertIsDisplayed()
    }
}
