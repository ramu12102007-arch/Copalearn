package com.example.lesson.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.DesktopWindows
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.IntegrationInstructions
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Slideshow
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.TableView
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lesson.db.TestAttemptEntity
import com.example.lesson.db.TopicProgressEntity
import com.example.lesson.model.AppLanguage
import com.example.lesson.model.Chapter
import com.example.ui.components.CopaBottomNavigationBar
import com.example.ui.components.CopaNavSection
import com.example.ui.theme.AppBackground
import com.example.ui.theme.AppBorder
import com.example.ui.theme.DarkBlue
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.PrimaryText
import com.example.ui.theme.SecondaryText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChapterListScreen(
    chapters: List<Chapter>,
    currentLanguage: AppLanguage,
    completedTopics: List<TopicProgressEntity>,
    testAttempts: List<TestAttemptEntity>,
    unlockedChapters: Set<Int>,
    isTestingMode: Boolean = false,
    onLanguageChange: (AppLanguage) -> Unit,
    onChapterClick: (Int) -> Unit,
    onStartTestClick: (Int) -> Unit,
    onBackClick: () -> Unit,
    onNavigateSection: (CopaNavSection) -> Unit = {},
    modifier: Modifier = Modifier
) {
    var showLanguageMenu by remember { mutableStateOf(false) }

    val completedTopicIds = remember(completedTopics) {
        completedTopics.map { it.topicId }.toSet()
    }

    val totalTopicsCount = remember(chapters) {
        chapters.sumOf { it.topics.size }
    }
    val completedCount = completedTopicIds.size
    val overallPercentage = if (totalTopicsCount > 0) {
        completedCount.toFloat() / totalTopicsCount.toFloat()
    } else 0f

    val statusBarPadding = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        bottomBar = {
            CopaBottomNavigationBar(
                currentSection = CopaNavSection.LESSONS,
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
                .testTag("chapter_list_column"),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            // Header Top Bar with Curved Gradient Background (Matches Reference Image 1)
            item {
                LessonsHeaderSection(
                    statusBarPadding = statusBarPadding,
                    currentLanguage = currentLanguage,
                    onBackClick = onBackClick,
                    onLanguageChange = onLanguageChange
                )
            }

            // Hero Banner: "Learn Today... Grow Tomorrow..." (Matches Reference Image 1)
            item {
                Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)) {
                    LessonsHeroBanner(
                        currentLanguage = currentLanguage,
                        completedCount = completedCount,
                        totalTopics = totalTopicsCount
                    )
                }
            }

            // Overall Progress Summary
            item {
                Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)) {
                    OverallProgressCard(
                        completedCount = completedCount,
                        totalCount = totalTopicsCount,
                        percentage = overallPercentage,
                        language = currentLanguage
                    )
                }
            }

            // Section Subheader
            item {
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = when (currentLanguage) {
                            AppLanguage.HINDI -> "सभी 16 अध्याय (Curriculum Chapters)"
                            AppLanguage.GUJARATI -> "તમામ 16 પ્રકરણો (Curriculum Chapters)"
                            AppLanguage.ENGLISH -> "All 16 Chapters"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryText
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = PrimaryBlue.copy(alpha = 0.12f)
                    ) {
                        Text(
                            text = "${chapters.size} Chapters",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            // Chapters List (1 to 16 with big colored number badges matching Reference Image 1)
            items(chapters) { chapter ->
                val chapterCompletedCount = chapter.topics.count {
                    completedTopicIds.contains(it.id)
                }
                val passingScore = if (chapter.id == 1) 12 else 16
                val totalQuizQuestions = if (chapter.id == 1) 15 else 20
                val latestAttempt = testAttempts.filter { it.chapterId == chapter.id }.maxByOrNull { it.timestamp }
                val isChapterPassed = testAttempts.any { it.chapterId == chapter.id && it.score >= passingScore }
                val allTopicsCompleted = chapterCompletedCount >= chapter.topics.size

                Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
                    ModernChapterCardItem(
                        chapter = chapter,
                        completedTopics = chapterCompletedCount,
                        totalTopics = chapter.topics.size,
                        allTopicsCompleted = allTopicsCompleted,
                        isPassed = isChapterPassed,
                        isUnlocked = true,
                        passingScore = passingScore,
                        totalQuizQuestions = totalQuizQuestions,
                        latestAttempt = latestAttempt,
                        language = currentLanguage,
                        onOpenChapter = { onChapterClick(chapter.id) },
                        onStartQuiz = { onStartTestClick(chapter.id) }
                    )
                }
            }

            // Information Note
            item {
                Spacer(modifier = Modifier.height(10.dp))
                Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = Color.White,
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, AppBorder, RoundedCornerShape(16.dp))
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                tint = PrimaryBlue,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "सभी 16 अध्याय अध्ययन के लिए खुले हैं। प्रत्येक अध्याय का अध्ययन करें और 80% उत्तीर्णांक प्राप्त करें।"
                                    AppLanguage.GUJARATI -> "તમામ 16 પ્રકરણો અભ્યાસ માટે ખુલ્લા છે. દરેક પ્રકરણનો અભ્યાસ કરો અને 80% પાસિંગ માર્ક્સ મેળવો."
                                    AppLanguage.ENGLISH -> "All 16 chapters are open for study. Complete topics and achieve 80%+ on quizzes."
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = SecondaryText
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LessonsHeaderSection(
    statusBarPadding: androidx.compose.ui.unit.Dp,
    currentLanguage: AppLanguage,
    onBackClick: () -> Unit,
    onLanguageChange: (AppLanguage) -> Unit
) {
    var showLanguageMenu by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(130.dp + statusBarPadding)
    ) {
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
                    .testTag("lesson_home_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back to Home",
                    tint = Color.White,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = "Lessons",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                ),
                color = Color.White
            )

            Spacer(modifier = Modifier.weight(1f))

            // Open book icon in header (Reference Image 1)
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.18f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.MenuBook,
                    contentDescription = "Lessons",
                    tint = Color.White,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Language switch pill button
            Box {
                FilledTonalButton(
                    onClick = { showLanguageMenu = true },
                    shape = RoundedCornerShape(20.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                    modifier = Modifier.testTag("language_switch_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Language,
                        contentDescription = "Language",
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = currentLanguage.name.take(2),
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.labelSmall
                    )
                }

                DropdownMenu(
                    expanded = showLanguageMenu,
                    onDismissRequest = { showLanguageMenu = false }
                ) {
                    AppLanguage.entries.forEach { lang ->
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = "${lang.nativeName} (${lang.displayName})",
                                    fontWeight = if (lang == currentLanguage) FontWeight.Bold else FontWeight.Normal
                                )
                            },
                            onClick = {
                                onLanguageChange(lang)
                                showLanguageMenu = false
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun LessonsHeroBanner(
    currentLanguage: AppLanguage,
    completedCount: Int,
    totalTopics: Int
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(elevation = 6.dp, shape = RoundedCornerShape(22.dp)),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFFE8F2FF),
                            Color(0xFFF7FAFF),
                            Color(0xFFEFF6FF)
                        )
                    )
                )
                .border(width = 1.dp, color = AppBorder, shape = RoundedCornerShape(22.dp))
                .padding(18.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1.3f)) {
                    Text(
                        text = "Learn Today...\nGrow Tomorrow...",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 18.sp,
                            lineHeight = 22.sp
                        ),
                        color = PrimaryText
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // COPA LEARN pill badge
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = PrimaryBlue
                    ) {
                        Text(
                            text = "COPA LEARN",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp
                            ),
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 5.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))

                // Workstation graphic container (matches Reference Image 1)
                Box(
                    modifier = Modifier
                        .size(92.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(
                            Brush.linearGradient(
                                colors = listOf(Color(0xFFDBEAFE), Color(0xFFBFDBFE))
                            )
                        )
                        .border(1.dp, PrimaryBlue.copy(alpha = 0.3f), RoundedCornerShape(18.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.DesktopWindows,
                            contentDescription = null,
                            tint = PrimaryBlue,
                            modifier = Modifier.size(46.dp)
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Icon(
                            imageVector = Icons.Default.Computer,
                            contentDescription = null,
                            tint = DarkBlue,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun OverallProgressCard(
    completedCount: Int,
    totalCount: Int,
    percentage: Float,
    language: AppLanguage
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = Color.White,
        modifier = Modifier
            .fillMaxWidth()
            .shadow(elevation = 2.dp, shape = RoundedCornerShape(18.dp))
            .border(1.dp, AppBorder, RoundedCornerShape(18.dp))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = when (language) {
                        AppLanguage.HINDI -> "समग्र शिक्षण प्रगति"
                        AppLanguage.GUJARATI -> "સમગ્ર શિક્ષણ પ્રગતિ"
                        AppLanguage.ENGLISH -> "Learning Progress"
                    },
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryText
                )
                Text(
                    text = "${(percentage * 100).toInt()}%",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = PrimaryBlue
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            LinearProgressIndicator(
                progress = { percentage.coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = PrimaryBlue,
                trackColor = Color(0xFFE2E8F0)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "$completedCount / $totalCount Topics Completed",
                style = MaterialTheme.typography.labelSmall,
                color = SecondaryText
            )
        }
    }
}

@Composable
private fun ModernChapterCardItem(
    chapter: Chapter,
    completedTopics: Int,
    totalTopics: Int,
    allTopicsCompleted: Boolean,
    isPassed: Boolean,
    isUnlocked: Boolean,
    passingScore: Int,
    totalQuizQuestions: Int,
    latestAttempt: TestAttemptEntity?,
    language: AppLanguage,
    onOpenChapter: () -> Unit,
    onStartQuiz: () -> Unit
) {
    // Distinct colorful badges matching reference image
    val badgeColor = when (chapter.id) {
        1 -> Color(0xFF0072F5) // Blue (Safe Working Practices)
        2 -> Color(0xFF10B981) // Green (Computer System)
        3 -> Color(0xFF8B5CF6) // Purple (Operating System)
        4 -> Color(0xFFF59E0B) // Orange (DOS, Unix, Linux)
        5 -> Color(0xFF059669) // Emerald (MS Word)
        6 -> Color(0xFF0284C7) // Sky Blue (MS Excel)
        7 -> Color(0xFFEF4444) // Red (PowerPoint)
        8 -> Color(0xFF6366F1) // Indigo (Database MySQL)
        9 -> Color(0xFF0EA5E9) // Cyan (Network & Internet)
        10 -> Color(0xFFEC4899) // Pink (HTML Web Design)
        11 -> Color(0xFFF97316) // Orange (JavaScript)
        12 -> Color(0xFF14B8A6) // Teal (Advance Excel & PowerBI)
        13 -> Color(0xFF3B82F6) // Blue (E-Commerce & Cloud)
        14 -> Color(0xFFDC2626) // Deep Red (Cyber Security)
        15 -> Color(0xFF8B5CF6) // Purple (Java)
        16 -> Color(0xFF10B981) // Green (Python)
        else -> PrimaryBlue
    }

    val subtitle = when (chapter.id) {
        1 -> "Learn about safety in computer lab and workplace."
        2 -> "Know about computer hardware and software."
        3 -> "Learn Windows and its features."
        4 -> "Command line and operating system fundamentals."
        5 -> "Create and edit documents."
        6 -> "Work with spreadsheets, formulas and charts."
        7 -> "Design professional slide presentations."
        8 -> "Relational database concepts & SQL queries."
        9 -> "Networking topology, protocols and web."
        10 -> "Web page design with HTML5 tags."
        11 -> "Interactive client-side web scripting."
        12 -> "Data analysis with Excel & PowerBI."
        13 -> "Online business models and cloud services."
        14 -> "Information security & cyber law."
        15 -> "Object-oriented programming with Java."
        16 -> "Core Python syntax, structures and logic."
        else -> chapter.title.get(language)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(elevation = 3.dp, shape = RoundedCornerShape(20.dp))
            .border(width = 1.dp, color = AppBorder, shape = RoundedCornerShape(20.dp))
            .clickable(onClick = onOpenChapter)
            .testTag("chapter_card_${chapter.id}"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Main Row: Large Number Badge + Title & Subtitle + Chevron Arrow (Reference Image 1)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                // Large circular number badge
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .clip(CircleShape)
                        .background(badgeColor),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${chapter.id}",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 24.sp
                        ),
                        color = Color.White
                    )
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = chapter.title.get(language),
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        ),
                        color = PrimaryText,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(modifier = Modifier.height(2.dp))

                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 12.sp
                        ),
                        color = SecondaryText,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                // Chevron Right in soft circular button
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(PrimaryBlue.copy(alpha = 0.08f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.ChevronRight,
                        contentDescription = "Open Chapter",
                        tint = PrimaryBlue,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Action Buttons row: Start Reading / Continue + Start Quiz
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onOpenChapter,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = when {
                            completedTopics == 0 -> "Start Reading"
                            completedTopics < totalTopics -> "Continue ($completedTopics/$totalTopics)"
                            else -> "Review Topics"
                        },
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold)
                    )
                }

                FilledTonalButton(
                    onClick = onStartQuiz,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("start_test_btn_${chapter.id}"),
                    shape = RoundedCornerShape(12.dp),
                    colors = if (isPassed) {
                        ButtonDefaults.filledTonalButtonColors(containerColor = Color(0xFFDCFCE7))
                    } else {
                        ButtonDefaults.filledTonalButtonColors(containerColor = badgeColor.copy(alpha = 0.15f))
                    }
                ) {
                    Icon(
                        imageVector = if (isPassed) Icons.Default.CheckCircle else Icons.Default.PlayArrow,
                        contentDescription = null,
                        tint = if (isPassed) Color(0xFF15803D) else badgeColor,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (isPassed) "Passed" else "Take Quiz",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = if (isPassed) Color(0xFF15803D) else badgeColor
                        )
                    )
                }
            }
        }
    }
}
