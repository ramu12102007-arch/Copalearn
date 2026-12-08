package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Handyman
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Slideshow
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.TableView
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.lesson.model.AppLanguage
import com.example.lesson.model.LocalizedText
import com.example.model.PracticalActivity
import com.example.model.PracticalRepository
import com.example.practical.data.PracticalChapter1Data
import com.example.practical.data.PracticalChapter1Quiz
import com.example.practical.data.PracticalChapter2Data
import com.example.practical.data.PracticalChapter2Quiz
import com.example.practical.data.PracticalChapter3Data
import com.example.practical.data.PracticalChapter3Quiz
import com.example.practical.data.PracticalChapter4Data
import com.example.practical.data.PracticalChapter4Quiz
import com.example.practical.data.PracticalChapter5Data
import com.example.practical.data.PracticalChapter5Quiz
import com.example.practical.data.PracticalChapter6Data
import com.example.practical.data.PracticalChapter6Quiz
import com.example.practical.data.PracticalChapter7Data
import com.example.practical.data.PracticalChapter7Quiz
import com.example.practical.data.PracticalChapter8Data
import com.example.practical.data.PracticalChapter8Quiz
import com.example.practical.data.PracticalChapter9Data
import com.example.practical.data.PracticalChapter9Quiz
import com.example.practical.data.PracticalChapter10Data
import com.example.practical.data.PracticalChapter10Quiz
import com.example.practical.data.PracticalChapter11Data
import com.example.practical.data.PracticalChapter11Quiz
import com.example.practical.ui.PracticalChapter1Screen
import com.example.practical.ui.PracticalChapter2Screen
import com.example.practical.ui.PracticalUnifiedChapterScreen
import com.example.ui.components.CopaBottomNavigationBar
import com.example.ui.components.CopaNavSection
import com.example.ui.theme.AppBackground
import com.example.ui.theme.AppBorder
import com.example.ui.theme.DarkBlue
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.PrimaryText
import com.example.ui.theme.SecondaryBlue
import com.example.ui.theme.SecondaryText

data class PracticalChapterItem(
    val id: Int,
    val chapterNumber: Int,
    val title: LocalizedText,
    val subtitle: LocalizedText,
    val topicCount: Int,
    val icon: ImageVector,
    val accentColor: Color = PrimaryBlue,
    val thumbnailAsset: String? = null
)

data class PracticalTopicPreview(
    val id: Int,
    val topicNumber: Int,
    val title: LocalizedText,
    val description: LocalizedText,
    val icon: ImageVector = Icons.Default.Handyman,
    val thumbnailAsset: String? = null
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PracticalScreen(
    currentLanguage: AppLanguage,
    onBackClick: () -> Unit,
    onNavigateSection: (CopaNavSection) -> Unit,
    modifier: Modifier = Modifier
) {
    // Navigation States
    var selectedChapterId by remember { mutableStateOf<Int?>(null) }
    var selectedChapter1Topic by remember { mutableStateOf<Int?>(null) }
    var selectedChapter2Topic by remember { mutableStateOf<Int?>(null) }
    var selectedChapter3Topic by remember { mutableStateOf<Int?>(null) }
    var selectedChapter4Topic by remember { mutableStateOf<Int?>(null) }
    var selectedChapter5Topic by remember { mutableStateOf<Int?>(null) }
    var selectedChapter6Topic by remember { mutableStateOf<Int?>(null) }
    var selectedChapter7Topic by remember { mutableStateOf<Int?>(null) }
    var selectedChapter8Topic by remember { mutableStateOf<Int?>(null) }
    var selectedChapter9Topic by remember { mutableStateOf<Int?>(null) }
    var selectedChapter10Topic by remember { mutableStateOf<Int?>(null) }
    var selectedChapter11Topic by remember { mutableStateOf<Int?>(null) }
    var selectedActivityDetail by remember { mutableStateOf<PracticalActivity?>(null) }

    val chapters = remember { getPracticalChapters() }

    // Android back handler
    BackHandler {
        when {
            selectedChapter1Topic != null -> selectedChapter1Topic = null
            selectedChapter2Topic != null -> selectedChapter2Topic = null
            selectedChapter3Topic != null -> selectedChapter3Topic = null
            selectedChapter4Topic != null -> selectedChapter4Topic = null
            selectedChapter5Topic != null -> selectedChapter5Topic = null
            selectedChapter6Topic != null -> selectedChapter6Topic = null
            selectedChapter7Topic != null -> selectedChapter7Topic = null
            selectedChapter8Topic != null -> selectedChapter8Topic = null
            selectedChapter9Topic != null -> selectedChapter9Topic = null
            selectedChapter10Topic != null -> selectedChapter10Topic = null
            selectedChapter11Topic != null -> selectedChapter11Topic = null
            selectedActivityDetail != null -> selectedActivityDetail = null
            selectedChapterId != null -> selectedChapterId = null
            else -> onBackClick()
        }
    }

    // 1. If Topic in Chapter 1 is opened -> Show PracticalUnifiedChapterScreen (Chapter 1)
    if (selectedChapter1Topic != null) {
        val ch1 = chapters.find { it.id == 1 } ?: chapters.first()
        PracticalUnifiedChapterScreen(
            chapterNumber = 1,
            chapterTitle = ch1.title,
            chapterSubtitle = ch1.subtitle,
            topics = PracticalChapter1Data.getTopics(),
            initialTopicId = selectedChapter1Topic!!,
            currentLanguage = currentLanguage,
            onBackClick = { selectedChapter1Topic = null },
            quizQuestionsProvider = { PracticalChapter1Quiz.getRandomQuiz() },
            passingScore = PracticalChapter1Quiz.PASSING_SCORE,
            modifier = modifier,
            questionBank = PracticalChapter1Quiz.questionBank,
            quizQuestionCount = PracticalChapter1Quiz.QUIZ_QUESTION_COUNT
        )
        return
    }

    // 2. If Topic in Chapter 2 is opened -> Show PracticalUnifiedChapterScreen (Chapter 2)
    if (selectedChapter2Topic != null) {
        val ch2 = chapters.find { it.id == 2 } ?: chapters.first()
        PracticalUnifiedChapterScreen(
            chapterNumber = 2,
            chapterTitle = ch2.title,
            chapterSubtitle = ch2.subtitle,
            topics = PracticalChapter2Data.getTopics(),
            initialTopicId = selectedChapter2Topic!!,
            currentLanguage = currentLanguage,
            onBackClick = { selectedChapter2Topic = null },
            quizQuestionsProvider = { PracticalChapter2Quiz.getRandomQuiz() },
            passingScore = PracticalChapter2Quiz.PASSING_SCORE,
            modifier = modifier,
            questionBank = PracticalChapter2Quiz.questionBank,
            quizQuestionCount = PracticalChapter2Quiz.QUIZ_QUESTION_COUNT
        )
        return
    }

    // 3. If Topic in Chapter 3 is opened -> Show PracticalUnifiedChapterScreen (Chapter 3)
    if (selectedChapter3Topic != null) {
        val ch3 = chapters.find { it.id == 3 } ?: chapters.first()
        PracticalUnifiedChapterScreen(
            chapterNumber = 3,
            chapterTitle = ch3.title,
            chapterSubtitle = ch3.subtitle,
            topics = PracticalChapter3Data.getTopics(),
            initialTopicId = selectedChapter3Topic!!,
            currentLanguage = currentLanguage,
            onBackClick = { selectedChapter3Topic = null },
            quizQuestionsProvider = { PracticalChapter3Quiz.getRandomQuiz() },
            passingScore = PracticalChapter3Quiz.PASSING_SCORE,
            modifier = modifier,
            questionBank = PracticalChapter3Quiz.questionBank,
            quizQuestionCount = PracticalChapter3Quiz.QUIZ_QUESTION_COUNT
        )
        return
    }

    // 4. If Topic in Chapter 4 is opened -> Show PracticalUnifiedChapterScreen (Chapter 4)
    if (selectedChapter4Topic != null) {
        val ch4 = chapters.find { it.id == 4 } ?: chapters.first()
        PracticalUnifiedChapterScreen(
            chapterNumber = 4,
            chapterTitle = ch4.title,
            chapterSubtitle = ch4.subtitle,
            topics = PracticalChapter4Data.getTopics(),
            initialTopicId = selectedChapter4Topic!!,
            currentLanguage = currentLanguage,
            onBackClick = { selectedChapter4Topic = null },
            quizQuestionsProvider = { PracticalChapter4Quiz.getRandomQuiz() },
            passingScore = PracticalChapter4Quiz.PASSING_SCORE,
            modifier = modifier,
            questionBank = PracticalChapter4Quiz.questionBank,
            quizQuestionCount = PracticalChapter4Quiz.QUIZ_QUESTION_COUNT
        )
        return
    }

    // 5. If Topic in Chapter 5 is opened -> Show PracticalUnifiedChapterScreen (Chapter 5)
    if (selectedChapter5Topic != null) {
        val ch5 = chapters.find { it.id == 5 } ?: chapters.first()
        PracticalUnifiedChapterScreen(
            chapterNumber = 5,
            chapterTitle = ch5.title,
            chapterSubtitle = ch5.subtitle,
            topics = PracticalChapter5Data.getTopics(),
            initialTopicId = selectedChapter5Topic!!,
            currentLanguage = currentLanguage,
            onBackClick = { selectedChapter5Topic = null },
            quizQuestionsProvider = { PracticalChapter5Quiz.getRandomQuiz() },
            passingScore = PracticalChapter5Quiz.PASSING_SCORE,
            modifier = modifier,
            questionBank = PracticalChapter5Quiz.questionBank,
            quizQuestionCount = PracticalChapter5Quiz.QUIZ_QUESTION_COUNT
        )
        return
    }

    // 6. If Topic in Chapter 6 is opened -> Show PracticalUnifiedChapterScreen (Chapter 6)
    if (selectedChapter6Topic != null) {
        val ch6 = chapters.find { it.id == 6 } ?: chapters.first()
        PracticalUnifiedChapterScreen(
            chapterNumber = 6,
            chapterTitle = ch6.title,
            chapterSubtitle = ch6.subtitle,
            topics = PracticalChapter6Data.getTopics(),
            initialTopicId = selectedChapter6Topic!!,
            currentLanguage = currentLanguage,
            onBackClick = { selectedChapter6Topic = null },
            quizQuestionsProvider = { PracticalChapter6Quiz.getRandomQuiz() },
            passingScore = PracticalChapter6Quiz.PASSING_SCORE,
            modifier = modifier,
            questionBank = PracticalChapter6Quiz.questionBank,
            quizQuestionCount = PracticalChapter6Quiz.QUIZ_QUESTION_COUNT
        )
        return
    }

    // 7. If Topic in Chapter 7 is opened -> Show PracticalUnifiedChapterScreen (Chapter 7)
    if (selectedChapter7Topic != null) {
        val ch7 = chapters.find { it.id == 7 } ?: chapters.first { it.chapterNumber == 7 }
        PracticalUnifiedChapterScreen(
            chapterNumber = 7,
            chapterTitle = ch7.title,
            chapterSubtitle = ch7.subtitle,
            topics = PracticalChapter7Data.getTopics(),
            initialTopicId = selectedChapter7Topic!!,
            currentLanguage = currentLanguage,
            onBackClick = { selectedChapter7Topic = null },
            quizQuestionsProvider = { PracticalChapter7Quiz.getRandomQuiz() },
            passingScore = PracticalChapter7Quiz.PASSING_SCORE,
            modifier = modifier,
            questionBank = PracticalChapter7Quiz.questionBank,
            quizQuestionCount = PracticalChapter7Quiz.QUIZ_QUESTION_COUNT
        )
        return
    }

    // 8. If Topic in Chapter 8 is opened -> Show PracticalUnifiedChapterScreen (Chapter 8)
    if (selectedChapter8Topic != null) {
        val ch8 = chapters.find { it.id == 8 } ?: chapters.first { it.chapterNumber == 8 }
        PracticalUnifiedChapterScreen(
            chapterNumber = 8,
            chapterTitle = ch8.title,
            chapterSubtitle = ch8.subtitle,
            topics = PracticalChapter8Data.getTopics(),
            initialTopicId = selectedChapter8Topic!!,
            currentLanguage = currentLanguage,
            onBackClick = { selectedChapter8Topic = null },
            quizQuestionsProvider = { PracticalChapter8Quiz.getRandomQuiz() },
            passingScore = PracticalChapter8Quiz.PASSING_SCORE,
            modifier = modifier,
            questionBank = PracticalChapter8Quiz.questionBank,
            quizQuestionCount = PracticalChapter8Quiz.QUIZ_QUESTION_COUNT
        )
        return
    }

    // 9. If Topic in Chapter 9 is opened -> Show PracticalUnifiedChapterScreen (Chapter 9)
    if (selectedChapter9Topic != null) {
        val ch9 = chapters.find { it.id == 9 } ?: chapters.first { it.chapterNumber == 9 }
        PracticalUnifiedChapterScreen(
            chapterNumber = 9,
            chapterTitle = ch9.title,
            chapterSubtitle = ch9.subtitle,
            topics = PracticalChapter9Data.getTopics(),
            initialTopicId = selectedChapter9Topic!!,
            currentLanguage = currentLanguage,
            onBackClick = { selectedChapter9Topic = null },
            quizQuestionsProvider = { PracticalChapter9Quiz.getRandomQuiz() },
            passingScore = PracticalChapter9Quiz.PASSING_SCORE,
            modifier = modifier,
            questionBank = PracticalChapter9Quiz.questionBank,
            quizQuestionCount = PracticalChapter9Quiz.QUIZ_QUESTION_COUNT
        )
        return
    }

    // 10. If Topic in Chapter 10 is opened -> Show PracticalUnifiedChapterScreen (Chapter 10)
    if (selectedChapter10Topic != null) {
        val ch10 = chapters.find { it.id == 10 } ?: chapters.first { it.chapterNumber == 10 }
        PracticalUnifiedChapterScreen(
            chapterNumber = 10,
            chapterTitle = ch10.title,
            chapterSubtitle = ch10.subtitle,
            topics = PracticalChapter10Data.getTopics(),
            initialTopicId = selectedChapter10Topic!!,
            currentLanguage = currentLanguage,
            onBackClick = { selectedChapter10Topic = null },
            quizQuestionsProvider = { PracticalChapter10Quiz.getRandomQuiz() },
            passingScore = PracticalChapter10Quiz.PASSING_SCORE,
            modifier = modifier,
            questionBank = PracticalChapter10Quiz.questionBank,
            quizQuestionCount = PracticalChapter10Quiz.QUIZ_QUESTION_COUNT
        )
        return
    }

    // 11. If Topic in Chapter 11 is opened -> Show PracticalUnifiedChapterScreen (Chapter 11)
    if (selectedChapter11Topic != null) {
        val ch11 = chapters.find { it.id == 11 } ?: chapters.first { it.chapterNumber == 11 }
        PracticalUnifiedChapterScreen(
            chapterNumber = 11,
            chapterTitle = ch11.title,
            chapterSubtitle = ch11.subtitle,
            topics = PracticalChapter11Data.getTopics(),
            initialTopicId = selectedChapter11Topic!!,
            currentLanguage = currentLanguage,
            onBackClick = { selectedChapter11Topic = null },
            quizQuestionsProvider = { PracticalChapter11Quiz.getRandomQuiz() },
            passingScore = PracticalChapter11Quiz.PASSING_SCORE,
            modifier = modifier,
            questionBank = PracticalChapter11Quiz.questionBank,
            quizQuestionCount = PracticalChapter11Quiz.QUIZ_QUESTION_COUNT
        )
        return
    }

    // If a Chapter is opened -> Show that Chapter's own independent Topic Index
    if (selectedChapterId != null) {
        val chapter = chapters.find { it.id == selectedChapterId } ?: chapters.first()
        PracticalChapterTopicIndexScreen(
            chapter = chapter,
            currentLanguage = currentLanguage,
            onBackClick = { selectedChapterId = null },
            onOpenChapter1Topic = { topicId -> selectedChapter1Topic = topicId },
            onOpenChapter2Topic = { topicId -> selectedChapter2Topic = topicId },
            onOpenChapter3Topic = { topicId -> selectedChapter3Topic = topicId },
            onOpenChapter4Topic = { topicId -> selectedChapter4Topic = topicId },
            onOpenChapter5Topic = { topicId -> selectedChapter5Topic = topicId },
            onOpenChapter6Topic = { topicId -> selectedChapter6Topic = topicId },
            onOpenChapter7Topic = { topicId -> selectedChapter7Topic = topicId },
            onOpenChapter8Topic = { topicId -> selectedChapter8Topic = topicId },
            onOpenChapter9Topic = { topicId -> selectedChapter9Topic = topicId },
            onOpenChapter10Topic = { topicId -> selectedChapter10Topic = topicId },
            onOpenChapter11Topic = { topicId -> selectedChapter11Topic = topicId },
            onOpenActivityDetail = { activity -> selectedActivityDetail = activity },
            modifier = modifier
        )

        if (selectedActivityDetail != null) {
            PracticalDetailDialog(
                practical = selectedActivityDetail!!,
                language = currentLanguage,
                onDismiss = { selectedActivityDetail = null }
            )
        }
        return
    }

    // 4. Main PRACTICAL Index Screen (Displays ONLY Chapter Names in separate cards)
    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("practical_screen_root"),
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Build,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = when (currentLanguage) {
                                AppLanguage.HINDI -> "प्रैक्टिकल (Practical)"
                                AppLanguage.GUJARATI -> "પ્રેક્ટિકલ (Practical)"
                                AppLanguage.ENGLISH -> "Practical"
                            },
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier.testTag("practical_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = PrimaryBlue,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                ),
                modifier = Modifier.background(
                    Brush.horizontalGradient(listOf(DarkBlue, PrimaryBlue))
                )
            )
        },
        bottomBar = {
            CopaBottomNavigationBar(
                currentSection = CopaNavSection.PRACTICAL,
                currentLanguage = currentLanguage,
                onSectionSelected = onNavigateSection
            )
        },
        containerColor = AppBackground
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .testTag("practical_list_column"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Hero Banner: Hands-On Learning Build Your Skills
            item {
                PracticalHeroBanner(language = currentLanguage)
            }

            // Section Title: Available Practical Chapters
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = when (currentLanguage) {
                            AppLanguage.HINDI -> "प्रैक्टिकल अध्याय (Chapters)"
                            AppLanguage.GUJARATI -> "પ્રેક્ટિકલ પ્રકરણો (Chapters)"
                            AppLanguage.ENGLISH -> "Practical Chapters"
                        },
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = DarkBlue,
                            fontSize = 16.sp
                        )
                    )
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFFEFF6FF)
                    ) {
                        Text(
                            text = when (currentLanguage) {
                                AppLanguage.HINDI -> "${chapters.size} प्रैक्टिकल अध्याय"
                                AppLanguage.GUJARATI -> "${chapters.size} પ્રેક્ટિકલ પ્રકરણો"
                                AppLanguage.ENGLISH -> "${chapters.size} Practical Chapters"
                            },
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = PrimaryBlue,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp
                            ),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            // ONLY Chapter Cards (No individual topics or topic descriptions on this main screen!)
            items(chapters) { chapter ->
                PracticalChapterCard(
                    chapter = chapter,
                    language = currentLanguage,
                    onClick = { selectedChapterId = chapter.id }
                )
            }
        }
    }
}

/**
 * Clean Chapter Card for the Practical Main Index.
 * Strictly displays only chapter name, chapter number, topic count, and thumbnail.
 * No individual topic names or lesson content appear here.
 */
@Composable
private fun PracticalChapterCard(
    chapter: PracticalChapterItem,
    language: AppLanguage,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("practical_chapter_card_${chapter.id}")
            .clickable(onClick = onClick)
            .border(1.dp, AppBorder, RoundedCornerShape(18.dp))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Left Thumbnail / Icon
            Box(
                modifier = Modifier
                    .size(68.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(
                        when (chapter.id) {
                            1 -> Color(0xFFEFF6FF)
                            2 -> Color(0xFFF0FDF4)
                            3 -> Color(0xFFFEF3C7)
                            else -> Color(0xFFF8FAFC)
                        }
                    )
                    .border(1.dp, AppBorder, RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                if (chapter.thumbnailAsset != null) {
                    val context = LocalContext.current
                    AsyncImage(
                        model = ImageRequest.Builder(context)
                            .data(chapter.thumbnailAsset)
                            .crossfade(true)
                            .build(),
                        contentDescription = chapter.title.get(language),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(RoundedCornerShape(14.dp))
                    )
                } else {
                    Icon(
                        imageVector = chapter.icon,
                        contentDescription = null,
                        tint = chapter.accentColor,
                        modifier = Modifier.size(34.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = chapter.accentColor
                    ) {
                        Text(
                            text = "CHAPTER ${chapter.chapterNumber}",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                fontSize = 10.sp
                            ),
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0xFFEFF6FF)
                    ) {
                        Text(
                            text = when (language) {
                                AppLanguage.HINDI -> "${chapter.topicCount} विषय"
                                AppLanguage.GUJARATI -> "${chapter.topicCount} વિષયો"
                                AppLanguage.ENGLISH -> "${chapter.topicCount} Topics"
                            },
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlue,
                                fontSize = 10.5.sp
                            ),
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = chapter.title.get(language),
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontSize = 15.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryText,
                        lineHeight = 20.sp
                    )
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = chapter.subtitle.get(language),
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = 12.sp,
                        color = SecondaryText
                    ),
                    maxLines = 1
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Navigation Chevron Arrow
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFEFF6FF)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "Open Chapter",
                    tint = PrimaryBlue,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

/**
 * Chapter-wise Topic Navigation Screen.
 * When a student opens a chapter, shows ONLY that chapter's own independent topic list!
 * Chapter 1 shows its 4 topics.
 * Chapter 2 shows its 2 topics.
 * Chapter 3 shows its own topics.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PracticalChapterTopicIndexScreen(
    chapter: PracticalChapterItem,
    currentLanguage: AppLanguage,
    onBackClick: () -> Unit,
    onOpenChapter1Topic: (Int) -> Unit,
    onOpenChapter2Topic: (Int) -> Unit,
    onOpenChapter3Topic: (Int) -> Unit,
    onOpenChapter4Topic: (Int) -> Unit,
    onOpenChapter5Topic: (Int) -> Unit,
    onOpenChapter6Topic: (Int) -> Unit,
    onOpenChapter7Topic: (Int) -> Unit,
    onOpenChapter8Topic: (Int) -> Unit,
    onOpenChapter9Topic: (Int) -> Unit,
    onOpenChapter10Topic: (Int) -> Unit,
    onOpenChapter11Topic: (Int) -> Unit,
    onOpenActivityDetail: (PracticalActivity) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("practical_topic_index_${chapter.id}"),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "CHAPTER ${chapter.chapterNumber}",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = Color.White.copy(alpha = 0.85f),
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp
                            )
                        )
                        Text(
                            text = chapter.title.get(currentLanguage),
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                fontSize = 16.sp
                            ),
                            maxLines = 1
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier.testTag("practical_topic_index_back")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back to Chapters",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = PrimaryBlue,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                ),
                modifier = Modifier.background(
                    Brush.horizontalGradient(listOf(DarkBlue, PrimaryBlue))
                )
            )
        },
        containerColor = AppBackground
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Chapter Header Card
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = PrimaryBlue),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Brush.horizontalGradient(listOf(DarkBlue, PrimaryBlue)))
                            .padding(18.dp)
                    ) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(Color.White.copy(alpha = 0.2f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = chapter.icon,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(26.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(
                                        text = chapter.title.get(currentLanguage),
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White,
                                            fontSize = 17.sp
                                        )
                                    )
                                    Text(
                                        text = chapter.subtitle.get(currentLanguage),
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            color = Color(0xFFBAE6FD),
                                            fontSize = 12.sp
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Section Header: Topic List
            item {
                Text(
                    text = when (currentLanguage) {
                        AppLanguage.HINDI -> "प्रैक्टिकल विषय (Topics)"
                        AppLanguage.GUJARATI -> "પ્રેક્ટિકલ વિષયો (Topics)"
                        AppLanguage.ENGLISH -> "Practical Topics"
                    },
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = DarkBlue,
                        fontSize = 16.sp
                    )
                )
            }

            // LOAD ONLY THIS CHAPTER'S OWN INDEPENDENT TOPIC LIST!
            when (chapter.id) {
                1 -> {
                    // Chapter 1: Safe Working Practices (Strictly 4 topics)
                    val ch1Topics = listOf(
                        PracticalTopicPreview(
                            id = 1,
                            topicNumber = 1,
                            title = LocalizedText("Visit COPA", "कोपा लैब का दौरा (Visit COPA)", "કોપા લેબની મુલાકાત (Visit COPA)"),
                            description = LocalizedText("Visit COPA Lab and locate electrical connections.", "कोपा लैब का दौरा करें और विद्युत कनेक्शन व एमसीबी पैनल की पहचान करें।", "કોપા લેબની મુલાકાત લો અને ઇલેક્ટ્રિકલ કનેક્શન તપાસો."),
                            thumbnailAsset = "file:///android_asset/practical/copa_lab.png"
                        ),
                        PracticalTopicPreview(
                            id = 2,
                            topicNumber = 2,
                            title = LocalizedText("Identify Safety Symbols – Hazard Identification", "सुरक्षा प्रतीकों की पहचान (Safety Symbols)", "સલામતી પ્રતીકોની ઓળખ (Safety Symbols)"),
                            description = LocalizedText("Identify safety symbols and hazards.", "प्रयोगशाला में विभिन्न ISO सुरक्षा संकेतों की पहचान करें।", "લેબોરેટરીમાં વિવિધ સલામતી સંકેતો અને જોખમી પ્રતીકો ઓળખો."),
                            thumbnailAsset = "file:///android_asset/practical/safety_symbols.png"
                        ),
                        PracticalTopicPreview(
                            id = 3,
                            topicNumber = 3,
                            title = LocalizedText("Practice Safe Methods of Fire Fighting in Case of Electrical Fire", "विद्युत आग पर सुरक्षित अग्निशमन", "ઇલેક્ટ્રિકલ આગ પર સલામત અગ્નિશમન"),
                            description = LocalizedText("Practice safe methods of fire fighting.", "आग के विभिन्न वर्गों (Class A, B, C, D) और अग्निशमन विधियों का अध्ययन।", "આગના વિવિધ વર્ગો અને અગ્નિશમન પદ્ધતિઓ સમજો."),
                            thumbnailAsset = "file:///android_asset/practical/fire_safety.png"
                        ),
                        PracticalTopicPreview(
                            id = 4,
                            topicNumber = 4,
                            title = LocalizedText("Use of Fire Extinguishers", "अग्निशामक यंत्रों का उपयोग (Fire Extinguishers)", "અગ્નિશામક સાધનોનો ઉપયોગ (Fire Extinguishers)"),
                            description = LocalizedText("Use of fire extinguishers.", "PASS तकनीक (Pull, Aim, Squeeze, Sweep) द्वारा सुरक्षित संचालन।", "PASS ટેકનિક વડે અગ્નિશામક ચલાવવાનો અભ્યાસ કરો."),
                            thumbnailAsset = "file:///android_asset/practical/fire_extinguishers.png"
                        )
                    )

                    items(ch1Topics) { topic ->
                        PracticalTopicCardItem(
                            topic = topic,
                            language = currentLanguage,
                            onClick = { onOpenChapter1Topic(topic.id) }
                        )
                    }

                    // Chapter 1 Quiz Card
                    item {
                        Chapter1QuizButtonCard(
                            language = currentLanguage,
                            onStartQuiz = { onOpenChapter1Topic(1) }
                        )
                    }
                }

                2 -> {
                    // Chapter 2: Assemble a Desktop PC (Strictly 2 topics)
                    val ch2Topics = listOf(
                        PracticalTopicPreview(
                            id = 1,
                            topicNumber = 1,
                            title = LocalizedText(
                                "Identify computer peripherals and internal components of a desktop computer.",
                                "कंप्यूटर बाह्य उपकरण और आंतरिक घटकों की पहचान (Identify computer peripherals and internal components)",
                                "કોમ્પ્યુટર પેરિફેરલ્સ અને આંતરિક ભાગોની ઓળખ (Identify computer peripherals and internal components)"
                            ),
                            description = LocalizedText(
                                "Identify monitor, keyboard, CPU processor, motherboard, RAM, HDD/SSD, SMPS, cabinet, and cooling fan.",
                                "मॉनिटर, कीबोर्ड, सीपीयू प्रोसेसर, मदरबोर्ड, रैम, स्टोरेज, एसएमपीएस, कैबिनेट और कूलिंग फैन की पहचान।",
                                "મોનિટર, કીબોર્ડ, CPU પ્રોસેસર, મધરબોર્ડ, રેમ, હાર્ડ ડ્રાઇવ, SMPS અને કેબિનેટની ઓળખ."
                            ),
                            thumbnailAsset = "file:///android_asset/practical/ch2/cpu_processor.png"
                        ),
                        PracticalTopicPreview(
                            id = 2,
                            topicNumber = 2,
                            title = LocalizedText(
                                "Assemble components of a desktop computer.",
                                "डेस्कटॉप कंप्यूटर के घटकों को असेंबल करना (Assemble components of desktop computer)",
                                "ડેસ્કટોપ કોમ્પ્યુટરના ઘટકોને એસેમ્બલ કરવું (Assemble components of desktop computer)"
                            ),
                            description = LocalizedText(
                                "Install motherboard, processor, heat sink, RAM, storage, power supply, and route internal cables.",
                                "मदरबोर्ड, प्रोसेसर, हीट सिंक, रैम, स्टोरेज और एसएमपीएस को सही क्रम में कैबिनेट में फिट करना।",
                                "મધરબોર્ડ, પ્રોસેસર, હીટ સિંક, રેમ અને કેબલ્સ યોગ્ય રીતે કેબિનેટમાં ફિટ કરવા."
                            ),
                            thumbnailAsset = "file:///android_asset/practical/ch2/complete_pc.png"
                        )
                    )

                    items(ch2Topics) { topic ->
                        PracticalTopicCardItem(
                            topic = topic,
                            language = currentLanguage,
                            onClick = { onOpenChapter2Topic(topic.id) }
                        )
                    }

                    // Chapter 2 Quiz Card
                    item {
                        Chapter2QuizButtonCard(
                            language = currentLanguage,
                            onStartQuiz = { onOpenChapter2Topic(1) }
                        )
                    }
                }

                3 -> {
                    // Chapter 3: Using Windows Operating Systems (Strictly 9 topics)
                    val ch3Topics = PracticalChapter3Data.getTopics().map { t ->
                        PracticalTopicPreview(
                            id = t.id,
                            topicNumber = t.id,
                            title = t.title,
                            description = t.shortDescription,
                            thumbnailAsset = t.imageAssetPath
                        )
                    }

                    items(ch3Topics) { topic ->
                        PracticalTopicCardItem(
                            topic = topic,
                            language = currentLanguage,
                            onClick = { onOpenChapter3Topic(topic.id) }
                        )
                    }

                    item {
                        GenericChapterQuizButtonCard(
                            chapterNumber = 3,
                            language = currentLanguage,
                            onStartQuiz = { onOpenChapter3Topic(1) }
                        )
                    }
                }

                4 -> {
                    // Chapter 4: Computer Basics and Software Installation (Strictly 8 topics)
                    val ch4Topics = PracticalChapter4Data.getTopics().map { t ->
                        PracticalTopicPreview(
                            id = t.id,
                            topicNumber = t.id,
                            title = t.title,
                            description = t.shortDescription,
                            thumbnailAsset = t.imageAssetPath
                        )
                    }

                    items(ch4Topics) { topic ->
                        PracticalTopicCardItem(
                            topic = topic,
                            language = currentLanguage,
                            onClick = { onOpenChapter4Topic(topic.id) }
                        )
                    }

                    item {
                        GenericChapterQuizButtonCard(
                            chapterNumber = 4,
                            language = currentLanguage,
                            onStartQuiz = { onOpenChapter4Topic(1) }
                        )
                    }
                }

                5 -> {
                    // Chapter 5: DOS & PowerShell Command Line Interface (Strictly 3 topics)
                    val ch5Topics = PracticalChapter5Data.getTopics().map { t ->
                        PracticalTopicPreview(
                            id = t.id,
                            topicNumber = t.id,
                            title = t.title,
                            description = t.shortDescription,
                            thumbnailAsset = t.imageAssetPath
                        )
                    }

                    items(ch5Topics) { topic ->
                        PracticalTopicCardItem(
                            topic = topic,
                            language = currentLanguage,
                            onClick = { onOpenChapter5Topic(topic.id) }
                        )
                    }

                    item {
                        GenericChapterQuizButtonCard(
                            chapterNumber = 5,
                            language = currentLanguage,
                            onStartQuiz = { onOpenChapter5Topic(1) }
                        )
                    }
                }

                6 -> {
                    // Chapter 6: Ubuntu Linux Operating System (Strictly 7 topics)
                    val ch6Topics = PracticalChapter6Data.getTopics().map { t ->
                        PracticalTopicPreview(
                            id = t.id,
                            topicNumber = t.id,
                            title = t.title,
                            description = t.shortDescription,
                            thumbnailAsset = t.imageAssetPath
                        )
                    }

                    items(ch6Topics) { topic ->
                        PracticalTopicCardItem(
                            topic = topic,
                            language = currentLanguage,
                            onClick = { onOpenChapter6Topic(topic.id) }
                        )
                    }

                    item {
                        GenericChapterQuizButtonCard(
                            chapterNumber = 6,
                            language = currentLanguage,
                            onStartQuiz = { onOpenChapter6Topic(1) }
                        )
                    }
                }

                7 -> {
                    // Chapter 7: Using Word Processing Software – Manage Documents (4 topics)
                    val ch7Topics = PracticalChapter7Data.getTopics().map { t ->
                        PracticalTopicPreview(
                            id = t.id,
                            topicNumber = t.id,
                            title = t.title,
                            description = t.shortDescription,
                            thumbnailAsset = t.imageAssetPath
                        )
                    }

                    items(ch7Topics) { topic ->
                        PracticalTopicCardItem(
                            topic = topic,
                            language = currentLanguage,
                            onClick = { onOpenChapter7Topic(topic.id) }
                        )
                    }

                    item {
                        GenericChapterQuizButtonCard(
                            chapterNumber = 7,
                            language = currentLanguage,
                            onStartQuiz = { onOpenChapter7Topic(1) }
                        )
                    }
                }

                8 -> {
                    // Chapter 8: Format Documents (3 topics)
                    val ch8Topics = PracticalChapter8Data.getTopics().map { t ->
                        PracticalTopicPreview(
                            id = t.id,
                            topicNumber = t.id,
                            title = t.title,
                            description = t.shortDescription,
                            thumbnailAsset = t.imageAssetPath
                        )
                    }

                    items(ch8Topics) { topic ->
                        PracticalTopicCardItem(
                            topic = topic,
                            language = currentLanguage,
                            onClick = { onOpenChapter8Topic(topic.id) }
                        )
                    }

                    item {
                        GenericChapterQuizButtonCard(
                            chapterNumber = 8,
                            language = currentLanguage,
                            onStartQuiz = { onOpenChapter8Topic(1) }
                        )
                    }
                }

                9 -> {
                    // Chapter 9: Manage Tables and Lists (3 topics)
                    val ch9Topics = PracticalChapter9Data.getTopics().map { t ->
                        PracticalTopicPreview(
                            id = t.id,
                            topicNumber = t.id,
                            title = t.title,
                            description = t.shortDescription,
                            thumbnailAsset = t.imageAssetPath
                        )
                    }

                    items(ch9Topics) { topic ->
                        PracticalTopicCardItem(
                            topic = topic,
                            language = currentLanguage,
                            onClick = { onOpenChapter9Topic(topic.id) }
                        )
                    }

                    item {
                        GenericChapterQuizButtonCard(
                            chapterNumber = 9,
                            language = currentLanguage,
                            onStartQuiz = { onOpenChapter9Topic(1) }
                        )
                    }
                }

                10 -> {
                    // Chapter 10: Create and Manage References (2 topics)
                    val ch10Topics = PracticalChapter10Data.getTopics().map { t ->
                        PracticalTopicPreview(
                            id = t.id,
                            topicNumber = t.id,
                            title = t.title,
                            description = t.shortDescription,
                            thumbnailAsset = t.imageAssetPath
                        )
                    }

                    items(ch10Topics) { topic ->
                        PracticalTopicCardItem(
                            topic = topic,
                            language = currentLanguage,
                            onClick = { onOpenChapter10Topic(topic.id) }
                        )
                    }

                    item {
                        GenericChapterQuizButtonCard(
                            chapterNumber = 10,
                            language = currentLanguage,
                            onStartQuiz = { onOpenChapter10Topic(1) }
                        )
                    }
                }

                11 -> {
                    // Chapter 11: Manage Graphic Elements (4 topics)
                    val ch11Topics = PracticalChapter11Data.getTopics().map { t ->
                        PracticalTopicPreview(
                            id = t.id,
                            topicNumber = t.id,
                            title = t.title,
                            description = t.shortDescription,
                            thumbnailAsset = t.imageAssetPath
                        )
                    }

                    items(ch11Topics) { topic ->
                        PracticalTopicCardItem(
                            topic = topic,
                            language = currentLanguage,
                            onClick = { onOpenChapter11Topic(topic.id) }
                        )
                    }

                    item {
                        GenericChapterQuizButtonCard(
                            chapterNumber = 11,
                            language = currentLanguage,
                            onStartQuiz = { onOpenChapter11Topic(1) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PracticalTopicCardItem(
    topic: PracticalTopicPreview,
    language: AppLanguage,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("practical_topic_card_${topic.id}")
            .clickable(onClick = onClick)
            .border(1.dp, AppBorder, RoundedCornerShape(16.dp))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Thumbnail / Icon
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFEFF6FF))
                    .border(1.dp, AppBorder, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                if (topic.thumbnailAsset != null) {
                    val context = LocalContext.current
                    AsyncImage(
                        model = ImageRequest.Builder(context)
                            .data(topic.thumbnailAsset)
                            .crossfade(true)
                            .build(),
                        contentDescription = topic.title.get(language),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(RoundedCornerShape(12.dp))
                    )
                } else {
                    Icon(
                        imageVector = topic.icon,
                        contentDescription = null,
                        tint = PrimaryBlue,
                        modifier = Modifier.size(30.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = when (language) {
                        AppLanguage.HINDI -> "विषय ${topic.topicNumber}"
                        AppLanguage.GUJARATI -> "વિષય ${topic.topicNumber}"
                        AppLanguage.ENGLISH -> "Topic ${topic.topicNumber}"
                    },
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = PrimaryBlue,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp
                    )
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = topic.title.get(language),
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontSize = 14.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryText,
                        lineHeight = 19.sp
                    ),
                    maxLines = 2
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = topic.description.get(language),
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = 12.sp,
                        color = SecondaryText
                    ),
                    maxLines = 2
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Open Chevron
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFF1F5F9)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "Open Topic",
                    tint = SecondaryText,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Composable
private fun PracticalActivityCardItem(
    practical: PracticalActivity,
    language: AppLanguage,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("practical_activity_card_${practical.id}")
            .clickable(onClick = onClick)
            .border(1.dp, AppBorder, RoundedCornerShape(16.dp))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFEFF6FF))
                    .border(1.dp, AppBorder, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Handyman,
                    contentDescription = null,
                    tint = PrimaryBlue,
                    modifier = Modifier.size(28.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Activity ${practical.id}",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = PrimaryBlue,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp
                    )
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = practical.title.get(language),
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontSize = 14.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryText
                    )
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = practical.shortDescription.get(language),
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = 12.sp,
                        color = SecondaryText
                    ),
                    maxLines = 2
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFF1F5F9)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "View Details",
                    tint = SecondaryText,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Composable
private fun Chapter1QuizButtonCard(
    language: AppLanguage,
    onStartQuiz: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("ch1_quiz_button_card")
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.horizontalGradient(listOf(DarkBlue, PrimaryBlue)))
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Text(text = "🏆", fontSize = 28.sp)
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = when (language) {
                                AppLanguage.HINDI -> "प्रैक्टिकल क्विज़ 1"
                                AppLanguage.GUJARATI -> "પ્રેક્ટિકલ ક્વિઝ 1"
                                AppLanguage.ENGLISH -> "Practical Quiz 1"
                            },
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        )
                        Text(
                            text = when (language) {
                                AppLanguage.HINDI -> "12 यादृच्छिक प्रश्न (पास: 10/12)"
                                AppLanguage.GUJARATI -> "12 રેન્ડમ પ્રશ્નો (પાસ: 10/12)"
                                AppLanguage.ENGLISH -> "12 Random MCQs (Pass: 10/12)"
                            },
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = Color(0xFF93C5FD),
                                fontSize = 11.sp
                            )
                        )
                    }
                }
                Button(
                    onClick = onStartQuiz,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                    shape = RoundedCornerShape(10.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = when (language) {
                            AppLanguage.HINDI -> "खोलें"
                            AppLanguage.GUJARATI -> "ખોલો"
                            AppLanguage.ENGLISH -> "Open"
                        },
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue
                        )
                    )
                }
            }
        }
    }
}

@Composable
private fun Chapter2QuizButtonCard(
    language: AppLanguage,
    onStartQuiz: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("ch2_quiz_button_card")
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.horizontalGradient(listOf(DarkBlue, Color(0xFF059669))))
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Text(text = "🖥️", fontSize = 28.sp)
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = when (language) {
                                AppLanguage.HINDI -> "प्रैक्टिकल क्विज़ 2"
                                AppLanguage.GUJARATI -> "પ્રેક્ટિકલ ક્વિઝ 2"
                                AppLanguage.ENGLISH -> "Practical Quiz 2"
                            },
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        )
                        Text(
                            text = when (language) {
                                AppLanguage.HINDI -> "12 यादृच्छिक प्रश्न (पास: 10/12)"
                                AppLanguage.GUJARATI -> "12 રેન્ડમ પ્રશ્નો (પાસ: 10/12)"
                                AppLanguage.ENGLISH -> "12 Random MCQs (Pass: 10/12)"
                            },
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = Color(0xFFA7F3D0),
                                fontSize = 11.sp
                            )
                        )
                    }
                }
                Button(
                    onClick = onStartQuiz,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                    shape = RoundedCornerShape(10.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = when (language) {
                            AppLanguage.HINDI -> "खोलें"
                            AppLanguage.GUJARATI -> "ખોલો"
                            AppLanguage.ENGLISH -> "Open"
                        },
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF059669)
                        )
                    )
                }
            }
        }
    }
}

@Composable
private fun GenericChapterQuizButtonCard(
    chapterNumber: Int,
    language: AppLanguage,
    onStartQuiz: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("ch${chapterNumber}_quiz_button_card")
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.horizontalGradient(listOf(DarkBlue, PrimaryBlue)))
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Text(text = "📝", fontSize = 28.sp)
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = when (language) {
                                AppLanguage.HINDI -> "प्रैक्टिकल क्विज़ $chapterNumber"
                                AppLanguage.GUJARATI -> "પ્રેક્ટિકલ ક્વિઝ $chapterNumber"
                                AppLanguage.ENGLISH -> "Practical Quiz $chapterNumber"
                            },
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        )
                        Text(
                            text = when (language) {
                                AppLanguage.HINDI -> "12 प्रश्न • 80% (10/12) उत्तीर्ण नियम"
                                AppLanguage.GUJARATI -> "12 પ્રશ્નો • 80% (10/12) પાસિંગ નિયમ"
                                AppLanguage.ENGLISH -> "12 Questions (Pass: 10/12)"
                            },
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = Color(0xFFBAE6FD),
                                fontSize = 11.sp
                            )
                        )
                    }
                }
                Button(
                    onClick = onStartQuiz,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                    shape = RoundedCornerShape(10.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = when (language) {
                            AppLanguage.HINDI -> "खोलें"
                            AppLanguage.GUJARATI -> "ખોલો"
                            AppLanguage.ENGLISH -> "Open"
                        },
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue
                        )
                    )
                }
            }
        }
    }
}

@Composable
private fun PracticalHeroBanner(language: AppLanguage) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF0F3987)),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(130.dp)
            .testTag("practical_hero_banner")
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        listOf(Color(0xFF0756D9), Color(0xFF1E3A8A), Color(0xFF0F172A))
                    )
                )
                .padding(horizontal = 18.dp, vertical = 14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Hands-On Learning",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Black,
                            fontSize = 20.sp,
                            color = Color.White
                        )
                    )
                    Text(
                        text = "Build Your Skills",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = Color(0xFF93C5FD)
                        )
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = Color.White.copy(alpha = 0.18f)
                    ) {
                        Text(
                            text = when (language) {
                                AppLanguage.HINDI -> "ITI COPA प्रैक्टिकल लैब"
                                AppLanguage.GUJARATI -> "ITI COPA પ્રેક્ટિકલ લેબ"
                                AppLanguage.ENGLISH -> "ITI COPA Practical Lab"
                            },
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White,
                                fontSize = 11.sp
                            ),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color.White.copy(alpha = 0.12f))
                        .border(1.dp, Color.White.copy(alpha = 0.25f), RoundedCornerShape(16.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Default.Memory,
                            contentDescription = null,
                            tint = Color(0xFF60A5FA),
                            modifier = Modifier.size(38.dp)
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "LAB WORK",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFBAE6FD)
                            )
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PracticalDetailDialog(
    practical: PracticalActivity,
    language: AppLanguage,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = Color.White,
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .height(620.dp)
                .shadow(12.dp, RoundedCornerShape(24.dp))
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Header Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Brush.horizontalGradient(listOf(DarkBlue, PrimaryBlue)))
                        .padding(horizontal = 18.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Activity ${practical.id}",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        )
                        Text(
                            text = practical.title.get(language),
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = Color.White.copy(alpha = 0.85f)
                            ),
                            maxLines = 1
                        )
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.2f))
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                // Content
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Objective
                    item {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color(0xFFEFF6FF),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFBFDBFE)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = "🎯 Objective",
                                    fontWeight = FontWeight.Bold,
                                    color = PrimaryBlue,
                                    fontSize = 14.sp
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = practical.objective.get(language),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = PrimaryText
                                )
                            }
                        }
                    }

                    // Tools & Equipment Required
                    item {
                        Text(
                            text = "🛠️ Tools & Equipment Required",
                            fontWeight = FontWeight.Bold,
                            color = PrimaryText,
                            fontSize = 14.sp
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        practical.toolsRequired.forEach { tool ->
                            Row(
                                modifier = Modifier.padding(vertical = 2.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(6.dp)
                                        .clip(CircleShape)
                                        .background(PrimaryBlue)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = tool.get(language),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = PrimaryText
                                )
                            }
                        }
                    }

                    // Step-by-Step Procedure
                    item {
                        Text(
                            text = "📋 Step-by-Step Procedure",
                            fontWeight = FontWeight.Bold,
                            color = PrimaryText,
                            fontSize = 14.sp
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        practical.steps.forEach { step ->
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = Color(0xFFF8FAFC),
                                border = androidx.compose.foundation.BorderStroke(1.dp, AppBorder),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                            ) {
                                Text(
                                    text = step.get(language),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = PrimaryText,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }
                    }

                    // Safety Precautions
                    item {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color(0xFFFEF3C7),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFDE68A)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = "⚠️ Safety Precautions",
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFFB45309),
                                    fontSize = 14.sp
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                practical.precautions.forEach { precaution ->
                                    Text(
                                        text = "• ${precaution.get(language)}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color(0xFF78350F)
                                    )
                                }
                            }
                        }
                    }

                    // Result & Learning Outcome
                    item {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color(0xFFECFDF5),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFA7F3D0)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = "✅ Result & Learning Outcome",
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF047857),
                                    fontSize = 14.sp
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = practical.result.get(language),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFF065F46)
                                )
                            }
                        }
                    }
                }

                // Close Button
                Box(modifier = Modifier.padding(16.dp)) {
                    Button(
                        onClick = onDismiss,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = when (language) {
                                AppLanguage.HINDI -> "पूर्ण (Done)"
                                AppLanguage.GUJARATI -> "પૂર્ણ (Done)"
                                AppLanguage.ENGLISH -> "Done"
                            },
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

/**
 * Returns all Practical chapters shown in the Practical main Index.
 * Exactly eleven chapters in numerical order:
 * 1. Safe Working Practices (4 topics)
 * 2. Assemble a Desktop PC (2 topics)
 * 3. Using Windows Operating Systems (9 topics)
 * 4. Computer Basics and Software Installation (8 topics)
 * 5. DOS & PowerShell Command Line Interface (3 topics)
 * 6. Install Ubuntu Linux Operating System and Execute Basic Linux Commands (7 topics)
 * 7. Using Word Processing Software – Manage Documents (4 topics)
 * 8. Format Documents (3 topics)
 * 9. Manage Tables and Lists (3 topics)
 * 10. Create and Manage References (2 topics)
 * 11. Manage Graphic Elements (4 topics)
 */
internal fun getPracticalChapters(): List<PracticalChapterItem> {
    return listOf(
        PracticalChapterItem(
            id = 1,
            chapterNumber = 1,
            title = LocalizedText("Safe Working Practices", "सुरक्षित कार्य पद्धतियाँ (Safe Working Practices)", "સલામત કાર્ય પદ્ધતિઓ (Safe Working Practices)"),
            subtitle = LocalizedText("4 Practical Topics • Safety, Symbols & Fire Extinguishers", "4 प्रैक्टिकल विषय • सुरक्षा, प्रतीक एवं अग्निशामक", "4 પ્રેક્ટિકલ વિષયો • સુરક્ષા, પ્રતીકો અને અગ્નિશામક"),
            topicCount = 4,
            icon = Icons.Default.Security,
            accentColor = PrimaryBlue,
            thumbnailAsset = "file:///android_asset/practical/copa_lab.png"
        ),
        PracticalChapterItem(
            id = 2,
            chapterNumber = 2,
            title = LocalizedText("Assemble a Desktop PC", "डेस्कटॉप पीसी असेंबल करना (Assemble a Desktop PC)", "ડેસ્કટોપ પીસી એસેમ્બલ કરવું (Assemble a Desktop PC)"),
            subtitle = LocalizedText("2 Practical Topics • Hardware Components & PC Assembly", "2 प्रैक्टिकल विषय • हार्डवेयर घटक एवं पीसी असेंबली", "2 પ્રેક્ટિકલ વિષયો • હાર્ડવેર પાર્ટ્સ અને પીસી એસેમ્બલી"),
            topicCount = 2,
            icon = Icons.Default.Computer,
            accentColor = Color(0xFF059669),
            thumbnailAsset = "file:///android_asset/practical/ch2/complete_pc.png"
        ),
        PracticalChapterItem(
            id = 3,
            chapterNumber = 3,
            title = LocalizedText("Using Windows Operating Systems", "विंडोज़ ऑपरेटिंग सिस्टम का उपयोग", "વિન્ડોઝ ઓપરેટિંગ સિસ્ટમનો ઉપયોગ"),
            subtitle = LocalizedText("9 Practical Topics • Navigation, Files, Customization & Shortcuts", "9 प्रैक्टिकल विषय • नेविगेशन, फ़ाइलें, निजीकरण और शॉर्टकट", "9 પ્રેક્ટિકલ વિષયો • નેવિગેશન, ફાઇલો, કસ્ટમાઇઝેશન અને શોર્ટકટ્સ"),
            topicCount = 9,
            icon = Icons.Default.Computer,
            accentColor = Color(0xFF0284C7),
            thumbnailAsset = "file:///android_asset/practical/ch3/ch3_t1_desktop_interface.jpg"
        ),
        PracticalChapterItem(
            id = 4,
            chapterNumber = 4,
            title = LocalizedText("Computer Basics and Software Installation", "कंप्यूटर बेसिक्स और सॉफ़्टवेयर संस्थापन", "કમ્પ્યુટર બેઝિક્સ અને સોફ્ટવેર ઇન્સ્ટોલેશન"),
            subtitle = LocalizedText("8 Practical Topics • BIOS, OS Install, Partitions, Apps & Drivers", "8 प्रैक्टिकल विषय • BIOS, OS स्थापना, विभाजन, ऐप्स और ड्राइवर", "8 પ્રેક્ટિકલ વિષયો • BIOS, OS ઇન્સ્ટોલ, પાર્ટીશન્સ, એપ્સ અને ડ્રાઇવર્સ"),
            topicCount = 8,
            icon = Icons.Default.Build,
            accentColor = Color(0xFFD97706),
            thumbnailAsset = "file:///android_asset/practical/ch4/ch4_t1_bios_uefi.jpg"
        ),
        PracticalChapterItem(
            id = 5,
            chapterNumber = 5,
            title = LocalizedText("DOS & PowerShell Command Line Interface", "डॉस और पॉवरशेल कमांड लाइन इंटरफ़ेस", "ડોસ અને પાવરશેલ કમાન્ડ લાઇન ઇન્ટરફેસ"),
            subtitle = LocalizedText("3 Practical Topics • Directory Listing, File Commands & PowerShell", "3 प्रैक्टिकल विषय • डायरेक्टरी लिस्टिंग, फ़ाइल कमांड और पॉवरशेल", "3 પ્રેક્ટિકલ વિષયો • ડિરેક્ટરી લિસ્ટિંગ, ફાઇલ કમાન્ડ્સ અને પાવરશેલ"),
            topicCount = 3,
            icon = Icons.Default.Terminal,
            accentColor = Color(0xFF7C3AED),
            thumbnailAsset = "file:///android_asset/practical/ch5/ch5_t1_dos_dir.jpg"
        ),
        PracticalChapterItem(
            id = 6,
            chapterNumber = 6,
            title = LocalizedText(
                "Install Ubuntu Linux Operating System and Execute Basic Linux Commands",
                "उबंटू लिनक्स ऑपरेटिंग सिस्टम स्थापित करना और बुनियादी लिनक्स कमांड निष्पादित करना",
                "ઉબુન્ટુ લિનક્સ ઓપરેટિંગ સિસ્ટમ ઇન્સ્ટોલ કરવી અને બેઝિક લિનક્સ કમાન્ડ્સ ચલાવવા"
            ),
            subtitle = LocalizedText(
                "7 Practical Topics • Ubuntu Installation, Apps, CLI Commands, GUI, Settings & Internet",
                "7 प्रैक्टिकल विषय • उबंटू स्थापना, ऐप्स, सीएलआई कमांड, जीयूआई, सेटिंग्स और इंटरनेट",
                "7 પ્રેક્ટિકલ વિષયો • ઉબુન્ટુ ઇન્સ્ટોલેશન, એપ્સ, CLI કમાન્ડ્સ, GUI, સેટિંગ્સ અને ઇન્ટરનેટ"
            ),
            topicCount = 7,
            icon = Icons.Default.Terminal,
            accentColor = Color(0xFFE95420),
            thumbnailAsset = "file:///android_asset/practical/ch6/ch6_t1_ubuntu_desktop.jpg"
        ),
        PracticalChapterItem(
            id = 7,
            chapterNumber = 7,
            title = LocalizedText(
                "Using Word Processing Software – Manage Documents",
                "वर्ड प्रोसेसिंग सॉफ़्टवेयर का उपयोग – दस्तावेज़ प्रबंधन",
                "વર્ડ પ્રોસેસિંગ સોફ્ટવેરનો ઉપયોગ – દસ્તાવેજ સંચાલન"
            ),
            subtitle = LocalizedText(
                "4 Practical Topics • Navigation, Page Setup, Save & Share, Inspect Document",
                "4 प्रैक्टिकल विषय • नेविगेशन, पेज सेटअप, सेव और शेयर, दस्तावेज़ निरीक्षण",
                "4 પ્રેક્ટિકલ વિષયો • નેવિગેશન, પેજ સેટઅપ, સેવ और શેર, દસ્તાવેજ તપાસ"
            ),
            topicCount = 4,
            icon = Icons.Default.Description,
            accentColor = Color(0xFF2563EB),
            thumbnailAsset = "file:///android_asset/practical/ch7/ch7_t1_find_nav_pane.jpg"
        ),
        PracticalChapterItem(
            id = 8,
            chapterNumber = 8,
            title = LocalizedText(
                "Format Documents",
                "दस्तावेज़ फ़ॉर्मेट करना (Format Documents)",
                "દસ્તાવેજ ફોર્મેટ કરવું (Format Documents)"
            ),
            subtitle = LocalizedText(
                "3 Practical Topics • Insert Text & Symbols, Format Paragraphs, Document Sections",
                "3 प्रैक्टिकल विषय • टेक्स्ट एवं सिंबल इन्सर्ट, पैराग्राफ फ़ॉर्मेट, सेक्शन कॉन्फ़िगर",
                "3 પ્રેક્ટિકલ વિષયો • ટેક્સ્ટ અને પ્રતીકો ઉમેરવા, ફકરા ફોર્મેટિંગ, દસ્તાવેજ વિભાગો"
            ),
            topicCount = 3,
            icon = Icons.Default.Description,
            accentColor = Color(0xFF0D9488),
            thumbnailAsset = "file:///android_asset/practical/ch8/ch8_t1_find_replace.jpg"
        ),
        PracticalChapterItem(
            id = 9,
            chapterNumber = 9,
            title = LocalizedText(
                "Manage Tables and Lists",
                "तालिका और सूचियों का प्रबंधन (Manage Tables and Lists)",
                "કોષ્ટકો અને યાદીઓનું સંચાલન (Manage Tables and Lists)"
            ),
            subtitle = LocalizedText(
                "3 Practical Topics • Create Tables, Modify Tables, Create and Modify Lists",
                "3 प्रैक्टिकल विषय • टेबल बनाएं, टेबल संशोधित करें, सूची बनाएं और बदलें",
                "3 પ્રેક્ટિકલ વિષયો • ટેબલ બનાવો, ટેબલ સુધારો, લિસ્ટ બનાવો અને બદલો"
            ),
            topicCount = 3,
            icon = Icons.Default.TableView,
            accentColor = Color(0xFF0284C7),
            thumbnailAsset = "file:///android_asset/practical/ch9/ch9_t1_convert_text_to_table.jpg"
        ),
        PracticalChapterItem(
            id = 10,
            chapterNumber = 10,
            title = LocalizedText(
                "Create and Manage References",
                "संदर्भ बनाएं और प्रबंधित करें (Create and Manage References)",
                "સંદર્ભો બનાવો અને મેનેજ કરો (Create and Manage References)"
            ),
            subtitle = LocalizedText(
                "2 Practical Topics • Reference Elements, Reference Tables & TOC",
                "2 प्रैक्टिकल विषय • संदर्भ तत्व, संदर्भ तालिकाएँ और विषय-सूची",
                "2 પ્રેક્ટિકલ વિષયો • રેફરન્સ એલિમેન્ટ્સ, રેફરન્સ ટેબલ અને અનુક્રમણિકા"
            ),
            topicCount = 2,
            icon = Icons.Default.Bookmark,
            accentColor = Color(0xFF7C3AED),
            thumbnailAsset = "file:///android_asset/practical/ch10/ch10_t1_insert_footnotes.jpg"
        ),
        PracticalChapterItem(
            id = 11,
            chapterNumber = 11,
            title = LocalizedText(
                "Manage Graphic Elements",
                "ग्राफ़िक तत्वों का प्रबंधन (Manage Graphic Elements)",
                "ગ્રાફિક એલિમેન્ટ્સનું સંચાલન (Manage Graphic Elements)"
            ),
            subtitle = LocalizedText(
                "4 Practical Topics • Illustrations, Format Graphics, Text in Shapes, Modify Elements",
                "4 प्रैक्टिकल विषय • चित्र और टेक्स्ट बॉक्स, ग्राफ़िक्स फ़ॉर्मेटिंग, आकृतियों में टेक्स्ट, संशोधन",
                "4 પ્રેક્ટિકલ વિષયો • ચિત્રો અને ટેક્સ્ટ બોક્સ, ગ્રાફિક્સ ફોર્મેટિંગ, શેપ્સમાં ટેક્સ્ટ, મોડિફાય"
            ),
            topicCount = 4,
            icon = Icons.Default.Image,
            accentColor = Color(0xFFE11D48),
            thumbnailAsset = "file:///android_asset/practical/ch11/ch11_t1_insert_shapes.jpg"
        )
    )
}
