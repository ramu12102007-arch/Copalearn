package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.test.core.app.ApplicationProvider
import com.example.lesson.data.LessonRepository
import com.example.lesson.model.AppLanguage
import com.example.lesson.ui.LessonTopicImageMapper
import com.example.lesson.ui.TopicDetailScreen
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
class LessonImagesTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun `all 16 chapters and 174 topics have unique non-repeated valid visuals with zero orphaned assets`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val bundledLessonAssets = context.assets.list("lesson")?.toSet() ?: emptySet()

        assertTrue(
            "Expected bundled topic-specific Lesson visuals in assets/lesson/",
            bundledLessonAssets.size >= 200
        )

        val chapters = LessonRepository.getAllChapters()
        assertEquals("Lesson curriculum must retain all 16 chapters", 16, chapters.size)

        val usedFilesToOwner = mutableMapOf<String, String>()
        var totalTopicsChecked = 0
        var multiImageTopicsCount = 0
        var totalVisualsRendered = 0

        chapters.forEach { chapter ->
            assertTrue("Chapter ${chapter.id} must have topics", chapter.topics.isNotEmpty())
            chapter.topics.forEach { topic ->
                totalTopicsChecked++
                val visuals = LessonTopicImageMapper.getVisualsForTopic(chapter.id, topic.topicNumber)
                assertTrue(
                    "Chapter ${chapter.id} Topic ${topic.topicNumber} must have at least 1 visual",
                    visuals.isNotEmpty()
                )
                if (visuals.size >= 2) multiImageTopicsCount++

                val ownerKey = "Chapter ${chapter.id} Topic ${topic.topicNumber}"
                visuals.forEach { visual ->
                    totalVisualsRendered++
                    assertTrue(
                        "$ownerKey path must use file:///android_asset/lesson/",
                        visual.assetPath.startsWith("file:///android_asset/lesson/")
                    )
                    assertTrue(
                        "Asset '${visual.fileName}' for $ownerKey must exist in assets/lesson/",
                        visual.fileName in bundledLessonAssets
                    )
                    assertTrue(
                        "Caption for '${visual.fileName}' must be non-blank in all 3 languages",
                        visual.caption.en.isNotBlank() && visual.caption.hi.isNotBlank() && visual.caption.gu.isNotBlank()
                    )

                    // STRICT ZERO-REUSE GUARANTEE: No image file may be reused across ANY two topics
                    val previousOwner = usedFilesToOwner.put(visual.fileName, ownerKey)
                    assertTrue(
                        "Duplicate image '${visual.fileName}' reused in both $previousOwner and $ownerKey!",
                        previousOwner == null
                    )

                    // Verify every bundled JPEG is valid non-empty high-res image data
                    val byteCount = context.assets.open("lesson/${visual.fileName}").use { it.readBytes().size }
                    assertTrue(
                        "Asset '${visual.fileName}' should be a valid non-empty high-res JPEG (got $byteCount bytes)",
                        byteCount > 10_000
                    )
                }
            }
        }

        assertEquals("All 174 Lesson topics must remain intact", 174, totalTopicsChecked)
        assertTrue(
            "Expected at least 40 multi-image topics across Chapters 1-16 (found $multiImageTopicsCount)",
            multiImageTopicsCount >= 40
        )
        assertEquals(
            "All cataloged Lesson images must exist 1-to-1 in assets/lesson/",
            LessonTopicImageMapper.allLessonAssetFiles,
            bundledLessonAssets
        )
        assertEquals(
            "Every single bundled Lesson asset must be actively mapped with zero orphaned files",
            LessonTopicImageMapper.allLessonAssetFiles,
            usedFilesToOwner.keys
        )
        assertEquals(
            "Total rendered visual count must match unique file count (zero duplicates)",
            usedFilesToOwner.size,
            totalVisualsRendered
        )
    }

    @Test
    fun `multi-image topics provide complementary real photos, screenshots, and diagrams in sequence`() {
        // Chapter 2 Topic 5: Basic Components of a Computer System (3 visuals: open PC + motherboard photo + labeled diagram)
        val ch2t5 = LessonTopicImageMapper.getVisualsForTopic(2, 5)
        assertEquals(3, ch2t5.size)
        assertEquals(LessonTopicImageMapper.IMG_COMPUTER_HARDWARE, ch2t5[0].fileName)
        assertEquals(LessonTopicImageMapper.IMG_MOTHERBOARD_FULL, ch2t5[1].fileName)
        assertEquals("c2_t5_motherboard_diagram.jpg", ch2t5[2].fileName)

        // Chapter 2 Topic 8: CPU (CPU photo + CPU Machine Cycle diagram)
        val ch2t8 = LessonTopicImageMapper.getVisualsForTopic(2, 8)
        assertEquals(2, ch2t8.size)
        assertEquals(LessonTopicImageMapper.IMG_CPU_MOTHERBOARD, ch2t8[0].fileName)
        assertEquals("c2_t8_cpu_machine_cycle.jpg", ch2t8[1].fileName)

        // Chapter 9 Topic 4 & 5: Networking cables & devices (real hardware photos + reference matrices)
        assertEquals(2, LessonTopicImageMapper.getVisualsForTopic(9, 4).size)
        assertEquals(2, LessonTopicImageMapper.getVisualsForTopic(9, 5).size)

        // Chapter 6 Topic 8 (Excel Charts), Chapter 8 Topic 4 (MySQL), Chapter 10 Topic 8 (HTML5), Chapter 14 Topic 4 (Cybersecurity)
        assertEquals(2, LessonTopicImageMapper.getVisualsForTopic(6, 8).size)
        assertEquals(2, LessonTopicImageMapper.getVisualsForTopic(8, 4).size)
        assertEquals(2, LessonTopicImageMapper.getVisualsForTopic(10, 8).size)
        assertEquals(2, LessonTopicImageMapper.getVisualsForTopic(14, 4).size)
    }

    @Test
    fun `TopicDetailScreen renders primary and supporting visual cards and opens zoom viewer`() {
        val chapter2 = LessonRepository.getChapterById(2)!!
        assertFalse(chapter2.topics.isEmpty())

        composeTestRule.setContent {
            CopaLearnTheme {
                TopicDetailScreen(
                    chapter = chapter2,
                    topicIndex = 4, // Topic 5: Basic Components of a Computer System (3 visuals)
                    currentLanguage = AppLanguage.ENGLISH,
                    onLanguageChange = {},
                    onTopicSelect = {},
                    onPrevTopic = {},
                    onNextTopic = {},
                    onStartTest = {},
                    onBackClick = {}
                )
            }
        }
        composeTestRule.waitForIdle()

        // Verify Primary Visual (Figure 1 of 3) renders after Introduction
        composeTestRule.onNodeWithTag("topic_content_column")
            .performScrollToNode(hasTestTag("educational_visual_card"))
        composeTestRule.onNodeWithTag("educational_visual_card").assertIsDisplayed()
        composeTestRule.onNodeWithTag("lesson_topic_photo").assertIsDisplayed()
        composeTestRule.onNodeWithTag("zoom_diagram_button").assertIsDisplayed()

        // Verify Supporting Visuals (Figure 2 of 3 & Figure 3 of 3) render after Detailed Theory
        composeTestRule.onNodeWithTag("topic_content_column")
            .performScrollToNode(hasTestTag("educational_supporting_visual_2"))
        composeTestRule.onNodeWithTag("educational_supporting_visual_2").assertIsDisplayed()
        composeTestRule.onNodeWithTag("zoom_supporting_visual_2").assertIsDisplayed()

        composeTestRule.onNodeWithTag("topic_content_column")
            .performScrollToNode(hasTestTag("educational_supporting_visual_3"))
        composeTestRule.onNodeWithTag("educational_supporting_visual_3").assertIsDisplayed()
        composeTestRule.onNodeWithTag("zoom_supporting_visual_3").assertIsDisplayed()

        // Tap Supporting Visual Zoom button to verify interactive zoom viewer opens
        composeTestRule.onNodeWithTag("zoom_supporting_visual_3").performClick()
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("practical_high_quality_zoom_viewer").assertIsDisplayed()
    }
}
