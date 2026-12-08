package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Help
import androidx.compose.material.icons.filled.Lan
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material.icons.filled.Window
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.LanguagePreferences
import com.example.lesson.data.LessonRepository
import com.example.lesson.db.LessonDatabase
import com.example.lesson.db.LessonProgressRepository
import com.example.lesson.db.TestAttemptEntity
import com.example.lesson.model.AppLanguage
import com.example.lesson.model.Chapter
import com.example.practical.data.PracticalChapterProgress
import com.example.practical.data.PracticalProgressRepository
import com.example.practical.data.PracticalProgressSummary
import com.example.quiz.data.MainQuizRepository
import com.example.quiz.model.MainQuizType
import com.example.quiz.ui.FullMockTestHistoryCard
import com.example.quiz.ui.FullMockTestHistoryEmptyCard
import com.example.ui.components.CopaBottomNavigationBar
import com.example.ui.components.CopaNavSection
import com.example.ui.theme.AppBackground
import com.example.ui.theme.AppBorder
import com.example.ui.theme.DarkBlue
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.PrimaryText
import com.example.ui.theme.SecondaryBlue
import com.example.ui.theme.SecondaryText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProgressScreen(
    currentLanguage: AppLanguage,
    onBackClick: () -> Unit,
    onOpenLessonSection: () -> Unit,
    onNavigateSection: (CopaNavSection) -> Unit = {},
    modifier: Modifier = Modifier
) {
    BackHandler {
        onBackClick()
    }

    val context = LocalContext.current
    val db = remember(context) { LessonDatabase.getInstance(context) }
    val repository = remember(context) {
        val prefs = LanguagePreferences.getInstance(context)
        LessonProgressRepository(db.lessonDao(), prefs)
    }
    val mainQuizRepository = remember(context) {
        MainQuizRepository(db.lessonDao())
    }
    val practicalProgressRepository = remember(context) {
        PracticalProgressRepository(db.lessonDao())
    }

    val allCompletedTopics by repository.allCompletedTopics.collectAsStateWithLifecycle(initialValue = emptyList())
    // Used strictly for Lesson chapter completion status (never displayed as Quiz History)
    val chapterCompletionRecords by repository.allTestAttempts.collectAsStateWithLifecycle(initialValue = emptyList())
    val unlockedChapterIds by repository.unlockedChapterIds.collectAsStateWithLifecycle(initialValue = setOf(1))
    val isTestingMode by repository.isTestingMode.collectAsStateWithLifecycle(initialValue = false)

    // Quiz History is exclusively Full COPA Mock Test attempts
    val mockTestHistory by mainQuizRepository
        .observeAttemptHistory(MainQuizType.FULL_MOCK_TEST)
        .collectAsStateWithLifecycle(initialValue = emptyList())

    val chapters = remember { LessonRepository.getAllChapters() }
    val practicalChapters = remember { getPracticalChapters() }
    val initialPracticalSummary = remember(practicalChapters) {
        PracticalProgressSummary(
            totalChapters = practicalChapters.size,
            completedChapters = 0,
            incompleteChapters = practicalChapters.size,
            completionPercentage = 0,
            chapterStatuses = practicalChapters.map { ch ->
                PracticalChapterProgress(
                    chapter = ch,
                    completedTopicsCount = 0,
                    totalTopicsCount = ch.topicCount,
                    isCompleted = false,
                    percentage = 0
                )
            }
        )
    }
    val practicalProgress by practicalProgressRepository
        .observePracticalProgress(practicalChapters)
        .collectAsStateWithLifecycle(initialValue = initialPracticalSummary)

    val totalTopicsAllChapters = chapters.sumOf { it.topics.size }
    val totalCompletedTopicsCount = allCompletedTopics.size.coerceAtMost(totalTopicsAllChapters)

    val statusBarPadding = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("progress_screen_root"),
        bottomBar = {
            CopaBottomNavigationBar(
                currentSection = CopaNavSection.PROGRESS,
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
                .testTag("progress_lazy_column"),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            // Header Top Bar with Wave Gradient & Calendar Icon
            item {
                ProgressHeaderSection(
                    statusBarPadding = statusBarPadding,
                    onBackClick = onBackClick
                )
            }

            // Chapter Progress Section Header with Bar Chart Icon
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.BarChart,
                        contentDescription = null,
                        tint = PrimaryBlue,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = when (currentLanguage) {
                            AppLanguage.HINDI -> "अध्याय प्रगति (Chapter Progress)"
                            AppLanguage.GUJARATI -> "પ્રકરણ પ્રગતિ (Chapter Progress)"
                            AppLanguage.ENGLISH -> "Chapter Progress"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryText
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    Text(
                        text = "$totalCompletedTopicsCount / $totalTopicsAllChapters Topics",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = SecondaryText
                    )
                }
            }

            // Chapter Progress List Items (Matches Reference Image 1 exactly)
            itemsIndexed(chapters) { _, chapter ->
                val chapterAttempts = chapterCompletionRecords.filter { it.chapterId == chapter.id }
                val completedChapterTopics = allCompletedTopics.filter { it.chapterId == chapter.id }
                val isUnlocked = isTestingMode || unlockedChapterIds.contains(chapter.id)

                Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 5.dp)) {
                    ModernChapterProgressRow(
                        chapter = chapter,
                        completedTopicsCount = completedChapterTopics.size,
                        attempts = chapterAttempts,
                        isUnlocked = isUnlocked,
                        currentLanguage = currentLanguage,
                        onOpenLessonSection = onOpenLessonSection
                    )
                }
            }

            // Practical Chapter-wise Progress Section (11 Practical Chapters)
            item {
                Spacer(modifier = Modifier.height(14.dp))
                PracticalChapterProgressHeader(
                    completedChapters = practicalProgress.completedChapters,
                    totalChapters = practicalProgress.totalChapters,
                    currentLanguage = currentLanguage
                )
            }

            itemsIndexed(practicalProgress.chapterStatuses) { _, practicalChapterStatus ->
                Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 5.dp)) {
                    PracticalChapterProgressRow(
                        item = practicalChapterStatus,
                        currentLanguage = currentLanguage
                    )
                }
            }

            // Quiz History Section Header (Exclusively Full COPA Mock Test)
            item {
                Spacer(modifier = Modifier.height(14.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .testTag("progress_mock_history_header"),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = when (currentLanguage) {
                            AppLanguage.HINDI -> "फुल कोपा मॉक टेस्ट इतिहास"
                            AppLanguage.GUJARATI -> "ફુલ કોપા મોક ટેસ્ટ ઇતિહાસ"
                            AppLanguage.ENGLISH -> "Full COPA Mock Test History"
                        },
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryText
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    Text(
                        text = "${mockTestHistory.size} ${if (mockTestHistory.size == 1) "Attempt" else "Attempts"}",
                        style = MaterialTheme.typography.labelSmall,
                        color = SecondaryText
                    )
                }
            }

            if (mockTestHistory.isEmpty()) {
                item {
                    Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                        FullMockTestHistoryEmptyCard(currentLanguage = currentLanguage)
                    }
                }
            } else {
                itemsIndexed(mockTestHistory) { index, attempt ->
                    Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 5.dp)) {
                        FullMockTestHistoryCard(
                            attemptNumber = mockTestHistory.size - index,
                            attempt = attempt,
                            currentLanguage = currentLanguage
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ProgressHeaderSection(
    statusBarPadding: androidx.compose.ui.unit.Dp,
    onBackClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(130.dp + statusBarPadding)
    ) {
        // Deep blue wave gradient
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height

            val gradientBrush = Brush.verticalGradient(
                colors = listOf(DarkBlue, PrimaryBlue, Color(0xFF1E88E5)),
                startY = 0f,
                endY = height
            )

            val path = Path().apply {
                moveTo(0f, 0f)
                lineTo(width, 0f)
                lineTo(width, height - 25.dp.toPx())
                cubicTo(
                    width * 0.75f, height - 5.dp.toPx(),
                    width * 0.35f, height - 40.dp.toPx(),
                    0f, height - 15.dp.toPx()
                )
                close()
            }
            drawPath(path, brush = gradientBrush)

            val secondaryPath = Path().apply {
                moveTo(0f, height - 20.dp.toPx())
                cubicTo(
                    width * 0.3f, height - 50.dp.toPx(),
                    width * 0.7f, height - 5.dp.toPx(),
                    width, height - 35.dp.toPx()
                )
                lineTo(width, height)
                lineTo(0f, height)
                close()
            }
            drawPath(secondaryPath, color = Color(0x3342A5F5))
        }

        // Top Bar Row with Back Arrow, Chart icon, Title, and Calendar Icon
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = statusBarPadding + 10.dp, start = 12.dp, end = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBackClick,
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.15f))
                    .testTag("progress_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.BarChart,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            Text(
                text = "Your Progress",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                ),
                color = Color.White
            )

            Spacer(modifier = Modifier.weight(1f))

            // Calendar icon on right (matches reference image)
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.CalendarMonth,
                    contentDescription = "Calendar",
                    tint = Color.White,
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }
}

@Composable
private fun ModernChapterProgressRow(
    chapter: Chapter,
    completedTopicsCount: Int,
    attempts: List<TestAttemptEntity>,
    isUnlocked: Boolean,
    currentLanguage: AppLanguage,
    onOpenLessonSection: () -> Unit
) {
    val totalTopics = chapter.topics.size
    val safeCompleted = completedTopicsCount.coerceAtMost(totalTopics)
    val topicFraction = if (totalTopics > 0) safeCompleted.toFloat() / totalTopics else 0f

    val passingThreshold = if (chapter.id == 1) 12 else 16
    val hasPassed = attempts.any { it.passed || it.score >= passingThreshold }

    // Combined completion fraction (topics + quiz)
    val progressFraction = (topicFraction * 0.5f + (if (hasPassed) 0.5f else 0f)).coerceIn(0f, 1f)
    val percentageInt = (progressFraction * 100).toInt()

    val (icon, badgeColor) = when (chapter.id) {
        1 -> Pair(Icons.Default.Security, Color(0xFF0072F5))
        2 -> Pair(Icons.Default.Memory, Color(0xFF10B981))
        3 -> Pair(Icons.Default.Window, Color(0xFF8B5CF6))
        4 -> Pair(Icons.Default.Terminal, Color(0xFFF59E0B))
        5 -> Pair(Icons.Default.Description, Color(0xFF0284C7))
        6 -> Pair(Icons.Default.TableChart, Color(0xFF10B981))
        7 -> Pair(Icons.Default.Computer, Color(0xFFEF4444))
        8 -> Pair(Icons.Default.Computer, Color(0xFF6366F1))
        9 -> Pair(Icons.Default.Lan, Color(0xFF0EA5E9))
        10, 11 -> Pair(Icons.Default.Code, Color(0xFFEC4899))
        else -> Pair(Icons.Default.Help, PrimaryBlue)
    }

    val cardTag = "chapter${chapter.id}_progress_card"

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(elevation = 2.dp, shape = RoundedCornerShape(16.dp))
            .border(width = 1.dp, color = AppBorder, shape = RoundedCornerShape(16.dp))
            .testTag(cardTag),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icon in colored rounded container
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(badgeColor.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = badgeColor,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Chapter Title & Progress Bar
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Chapter ${chapter.id} - ${chapter.title.get(currentLanguage)}",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    ),
                    color = PrimaryText,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(6.dp))

                // Modern Linear Progress Indicator
                LinearProgressIndicator(
                    progress = { progressFraction },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(7.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = if (percentageInt == 100) Color(0xFF10B981) else badgeColor,
                    trackColor = Color(0xFFE2E8F0)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            // Percentage Text
            Text(
                text = "$percentageInt%",
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                ),
                color = PrimaryText
            )

            Spacer(modifier = Modifier.width(10.dp))

            // Status Indicator (Green Checkmark if 100%, or Circular Progress if in progress)
            if (percentageInt == 100 || hasPassed) {
                Box(
                    modifier = Modifier
                        .size(26.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF10B981)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Completed",
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                }
            } else {
                Box(
                    modifier = Modifier.size(26.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        drawArc(
                            color = Color(0xFFE2E8F0),
                            startAngle = 0f,
                            sweepAngle = 360f,
                            useCenter = false,
                            style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
                        )
                        drawArc(
                            color = badgeColor,
                            startAngle = -90f,
                            sweepAngle = (percentageInt / 100f) * 360f,
                            useCenter = false,
                            style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
                        )
                    }
                }
            }
        }
    }
}
