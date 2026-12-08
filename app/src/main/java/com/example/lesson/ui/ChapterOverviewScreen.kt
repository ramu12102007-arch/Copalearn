package com.example.lesson.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Slideshow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.TableView
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.Button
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lesson.db.TestAttemptEntity
import com.example.lesson.db.TopicProgressEntity
import com.example.lesson.model.AppLanguage
import com.example.lesson.model.Chapter
import com.example.lesson.model.LessonTopic
import com.example.ui.theme.AppBackground
import com.example.ui.theme.AppBorder
import com.example.ui.theme.DarkBlue
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.PrimaryText
import com.example.ui.theme.SecondaryBlue
import com.example.ui.theme.SecondaryText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChapterOverviewScreen(
    chapter: Chapter,
    currentLanguage: AppLanguage,
    completedTopics: List<TopicProgressEntity>,
    latestTestAttempt: TestAttemptEntity? = null,
    onLanguageChange: (AppLanguage) -> Unit,
    onTopicClick: (Int) -> Unit,
    onStartTest: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler {
        onBackClick()
    }

    var showLanguageMenu by remember { mutableStateOf(false) }

    val completedTopicIds = remember(completedTopics, chapter.id) {
        completedTopics.filter { it.chapterId == chapter.id }.map { it.topicId }.toSet()
    }

    val completedCount = chapter.topics.count { it.id in completedTopicIds }
    val totalCount = chapter.topics.size
    val progressFraction = if (totalCount > 0) completedCount.toFloat() / totalCount.toFloat() else 0f

    val chapterIcon = remember(chapter.id) {
        getChapterIcon(chapter.id)
    }

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("chapter_overview_screen_${chapter.id}"),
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
                                imageVector = chapterIcon,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "अध्याय ${chapter.chapterNumber}"
                                    AppLanguage.GUJARATI -> "પ્રકરણ ${chapter.chapterNumber}"
                                    AppLanguage.ENGLISH -> "Chapter ${chapter.chapterNumber}"
                                },
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = Color.White.copy(alpha = 0.85f),
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 11.sp
                                )
                            )
                            Text(
                                text = chapter.title.get(currentLanguage),
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    fontSize = 15.sp
                                ),
                                maxLines = 1
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier.testTag("chapter_overview_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                actions = {
                    Box {
                        FilledTonalButton(
                            onClick = { showLanguageMenu = true },
                            shape = RoundedCornerShape(20.dp),
                            colors = ButtonDefaults.filledTonalButtonColors(
                                containerColor = Color.White.copy(alpha = 0.2f),
                                contentColor = Color.White
                            ),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                            modifier = Modifier
                                .padding(end = 8.dp)
                                .testTag("chapter_overview_lang_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Language,
                                contentDescription = "Language",
                                modifier = Modifier.size(16.dp),
                                tint = Color.White
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = currentLanguage.nativeName,
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White
                            )
                        }

                        DropdownMenu(
                            expanded = showLanguageMenu,
                            onDismissRequest = { showLanguageMenu = false }
                        ) {
                            AppLanguage.entries.forEach { lang ->
                                DropdownMenuItem(
                                    text = {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text(
                                                text = "${lang.nativeName} (${lang.displayName})",
                                                fontWeight = if (lang == currentLanguage) FontWeight.Bold else FontWeight.Normal
                                            )
                                            if (lang == currentLanguage) {
                                                Spacer(modifier = Modifier.width(8.dp))
                                                Icon(
                                                    imageVector = Icons.Default.CheckCircle,
                                                    contentDescription = null,
                                                    tint = PrimaryBlue,
                                                    modifier = Modifier.size(16.dp)
                                                )
                                            }
                                        }
                                    },
                                    onClick = {
                                        onLanguageChange(lang)
                                        showLanguageMenu = false
                                    }
                                )
                            }
                        }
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
                .padding(innerPadding)
                .testTag("chapter_overview_scroll_list"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Chapter Header Banner Card
            item {
                ChapterHeaderBannerCard(
                    chapter = chapter,
                    language = currentLanguage,
                    icon = chapterIcon,
                    completedCount = completedCount,
                    totalCount = totalCount,
                    progressFraction = progressFraction
                )
            }

            // 2. Chapter Overview Card (Introduction, Learning Objectives, Key Concepts)
            item {
                ChapterOverviewCard(
                    chapter = chapter,
                    language = currentLanguage,
                    latestTestAttempt = latestTestAttempt,
                    onStartTest = onStartTest
                )
            }

            // 3. Section Title: Topics to Study
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(PrimaryBlue)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = when (currentLanguage) {
                                AppLanguage.HINDI -> "अध्ययन के विषय (Topic List)"
                                AppLanguage.GUJARATI -> "અભ્યાસના વિષયો (Topic List)"
                                AppLanguage.ENGLISH -> "Chapter Topics"
                            },
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = DarkBlue,
                                fontSize = 16.sp
                            )
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFFEFF6FF)
                    ) {
                        Text(
                            text = when (currentLanguage) {
                                AppLanguage.HINDI -> "$totalCount विषय उपलब्ध"
                                AppLanguage.GUJARATI -> "$totalCount વિષયો ઉપલબ્ધ"
                                AppLanguage.ENGLISH -> "$totalCount Topics"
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

            // 4. Topic List: Clean separate cards for all topics
            itemsIndexed(chapter.topics) { index, topic ->
                val isCompleted = topic.id in completedTopicIds
                TopicItemCard(
                    topic = topic,
                    index = index,
                    isCompleted = isCompleted,
                    language = currentLanguage,
                    onClick = { onTopicClick(index) }
                )
            }

            // 5. Quiz / Test Callout Card at bottom
            item {
                ChapterQuizCalloutCard(
                    chapter = chapter,
                    language = currentLanguage,
                    latestAttempt = latestTestAttempt,
                    onStartTest = onStartTest
                )
            }
        }
    }
}

@Composable
private fun ChapterHeaderBannerCard(
    chapter: Chapter,
    language: AppLanguage,
    icon: ImageVector,
    completedCount: Int,
    totalCount: Int,
    progressFraction: Float
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = PrimaryBlue),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("chapter_header_banner")
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.horizontalGradient(listOf(DarkBlue, PrimaryBlue)))
                .padding(18.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color.White.copy(alpha = 0.18f))
                            .border(1.dp, Color.White.copy(alpha = 0.3f), RoundedCornerShape(14.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Color.White.copy(alpha = 0.22f)
                        ) {
                            Text(
                                text = "CHAPTER ${chapter.chapterNumber}",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    fontSize = 11.sp,
                                    letterSpacing = 0.8.sp
                                ),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = chapter.title.get(language),
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                fontSize = 17.sp,
                                lineHeight = 22.sp
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Progress Bar & Stats
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = when (language) {
                            AppLanguage.HINDI -> "प्रगति: $completedCount / $totalCount विषय पूरे"
                            AppLanguage.GUJARATI -> "પ્રગતિ: $completedCount / $totalCount વિષયો પૂર્ણ"
                            AppLanguage.ENGLISH -> "Progress: $completedCount of $totalCount topics completed"
                        },
                        style = MaterialTheme.typography.labelMedium.copy(
                            color = Color.White.copy(alpha = 0.9f),
                            fontWeight = FontWeight.Medium,
                            fontSize = 12.sp
                        )
                    )
                    Text(
                        text = "${(progressFraction * 100).toInt()}%",
                        style = MaterialTheme.typography.labelMedium.copy(
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                LinearProgressIndicator(
                    progress = { progressFraction },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = Color(0xFF60A5FA),
                    trackColor = Color.White.copy(alpha = 0.25f)
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ChapterOverviewCard(
    chapter: Chapter,
    language: AppLanguage,
    latestTestAttempt: TestAttemptEntity?,
    onStartTest: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, AppBorder, RoundedCornerShape(18.dp))
            .testTag("chapter_overview_card")
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Overview Header
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "📖", fontSize = 16.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = when (language) {
                        AppLanguage.HINDI -> "अध्याय विवरण (Chapter Overview)"
                        AppLanguage.GUJARATI -> "પ્રકરણ વિહંગાવલોકન (Chapter Overview)"
                        AppLanguage.ENGLISH -> "Chapter Overview"
                    },
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = DarkBlue,
                        fontSize = 15.sp
                    )
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Short Description / Introduction
            Text(
                text = chapter.description.get(language),
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = PrimaryText,
                    fontSize = 13.5.sp,
                    lineHeight = 20.sp
                )
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Learning Objectives Section
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFFF0FDF4),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFBBF7D0)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "🎯", fontSize = 14.sp)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = when (language) {
                                AppLanguage.HINDI -> "सीखने के उद्देश्य (Learning Objectives)"
                                AppLanguage.GUJARATI -> "શીખવાના હેતુઓ (Learning Objectives)"
                                AppLanguage.ENGLISH -> "Learning Objectives"
                            },
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF166534),
                                fontSize = 12.5.sp
                            )
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    val objectives = getObjectivesForChapter(chapter.id, language)
                    objectives.forEach { obj ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 2.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Text(
                                text = "✔",
                                color = Color(0xFF16A34A),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(end = 6.dp, top = 1.dp)
                            )
                            Text(
                                text = obj,
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = Color(0xFF14532D),
                                    fontSize = 12.sp,
                                    lineHeight = 16.sp
                                )
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Important Concepts Covered
            Text(
                text = when (language) {
                    AppLanguage.HINDI -> "प्रमुख अवधारणाएं (Key Concepts Covered)"
                    AppLanguage.GUJARATI -> "મુખ્ય ખ્યાલો (Key Concepts Covered)"
                    AppLanguage.ENGLISH -> "Key Concepts Covered"
                },
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = SecondaryText,
                    fontSize = 11.5.sp
                )
            )

            Spacer(modifier = Modifier.height(6.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                chapter.topics.take(6).forEach { t ->
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0xFFEFF6FF),
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFBFDBFE))
                    ) {
                        Text(
                            text = t.title.get(language).take(28).let { if (t.title.get(language).length > 28) "$it..." else it },
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = PrimaryBlue,
                                fontWeight = FontWeight.Medium,
                                fontSize = 11.sp
                            ),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TopicItemCard(
    topic: LessonTopic,
    index: Int,
    isCompleted: Boolean,
    language: AppLanguage,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(
                1.dp,
                if (isCompleted) Color(0xFF86EFAC) else AppBorder,
                RoundedCornerShape(16.dp)
            )
            .clickable(onClick = onClick)
            .testTag("topic_card_${topic.id}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Topic Number Pill / Icon Box
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(if (isCompleted) Color(0xFFDCFCE7) else Color(0xFFEFF6FF))
                    .border(
                        1.dp,
                        if (isCompleted) Color(0xFF86EFAC) else Color(0xFFBFDBFE),
                        RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (isCompleted) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = "Completed",
                        tint = Color(0xFF16A34A),
                        modifier = Modifier.size(24.dp)
                    )
                } else {
                    Text(
                        text = "${index + 1}",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue,
                            fontSize = 16.sp
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = when (language) {
                            AppLanguage.HINDI -> "विषय ${index + 1}"
                            AppLanguage.GUJARATI -> "વિષય ${index + 1}"
                            AppLanguage.ENGLISH -> "Topic ${index + 1}"
                        },
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = if (isCompleted) Color(0xFF16A34A) else PrimaryBlue,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp
                        )
                    )
                    if (isCompleted) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = Color(0xFFDCFCE7)
                        ) {
                            Text(
                                text = when (language) {
                                    AppLanguage.HINDI -> "पूर्ण"
                                    AppLanguage.GUJARATI -> "પૂર્ણ"
                                    AppLanguage.ENGLISH -> "Completed"
                                },
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = Color(0xFF15803D),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 9.5.sp
                                ),
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = topic.title.get(language),
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.SemiBold,
                        color = PrimaryText,
                        fontSize = 14.5.sp,
                        lineHeight = 19.sp
                    ),
                    maxLines = 2
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Navigation Arrow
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
private fun ChapterQuizCalloutCard(
    chapter: Chapter,
    language: AppLanguage,
    latestAttempt: TestAttemptEntity?,
    onStartTest: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("chapter_quiz_callout_card")
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.horizontalGradient(listOf(DarkBlue, Color(0xFF1E3A8A))))
                .padding(18.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Quiz,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = when (language) {
                                AppLanguage.HINDI -> "अध्याय क्विज़ परीक्षा"
                                AppLanguage.GUJARATI -> "પ્રકરણ ક્વિઝ પરીક્ષા"
                                AppLanguage.ENGLISH -> "Chapter Test / Quiz"
                            },
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                fontSize = 15.sp
                            )
                        )
                        Text(
                            text = when (language) {
                                AppLanguage.HINDI -> "15 बहुविकल्पीय प्रश्न (80% उत्तीर्ण अंक)"
                                AppLanguage.GUJARATI -> "15 બહુવિકલ્પી પ્રશ્નો (80% ઉત્તીર્ણ ગુણ)"
                                AppLanguage.ENGLISH -> "15 MCQs (80% Passing Criteria)"
                            },
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = Color(0xFF93C5FD),
                                fontSize = 11.5.sp
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Button(
                    onClick = onStartTest,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                        .testTag("start_chapter_quiz_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = null,
                        tint = PrimaryBlue,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = when (language) {
                            AppLanguage.HINDI -> "अध्याय क्विज प्रारंभ करें"
                            AppLanguage.GUJARATI -> "પ્રકરણ ક્વિઝ શરૂ કરો"
                            AppLanguage.ENGLISH -> "Start Chapter Quiz"
                        },
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue,
                            fontSize = 14.sp
                        )
                    )
                }
            }
        }
    }
}

private fun getChapterIcon(chapterId: Int): ImageVector {
    return when (chapterId) {
        1 -> Icons.Default.Security
        2 -> Icons.Default.Computer
        3 -> Icons.Default.Terminal
        4 -> Icons.Default.Storage
        5 -> Icons.Default.Description
        6 -> Icons.Default.TableView
        7 -> Icons.Default.Slideshow
        8 -> Icons.Default.Storage
        9 -> Icons.Default.Wifi
        10 -> Icons.Default.School
        11 -> Icons.Default.Terminal
        12 -> Icons.Default.Analytics
        13 -> Icons.Default.Language
        14 -> Icons.Default.Security
        15 -> Icons.Default.Computer
        16 -> Icons.Default.Terminal
        else -> Icons.Default.MenuBook
    }
}

private fun getObjectivesForChapter(chapterId: Int, language: AppLanguage): List<String> {
    return when (chapterId) {
        1 -> when (language) {
            AppLanguage.HINDI -> listOf(
                "कंप्यूटर प्रयोगशाला सुरक्षा नियमों को समझना",
                "विद्युत खतरों और अग्नि सुरक्षा उपकरणों का सही उपयोग",
                "प्राथमिक चिकित्सा (First Aid) एवं कार्यस्थल सुरक्षा प्रोटोकॉल"
            )
            AppLanguage.GUJARATI -> listOf(
                "કોમ્પ્યુટર લેબ સુરક્ષા નિયમો સમજવા",
                "ઇલેક્ટ્રિકલ જોખમો અને અગ્નિશામક સાધનોનો સાચો ઉપયોગ",
                "પ્રાથમિક સારવાર (First Aid) અને કાર્યસ્થળ સુરક્ષા પદ્ધતિઓ"
            )
            AppLanguage.ENGLISH -> listOf(
                "Understand computer laboratory safety standards and protocols",
                "Identify electrical hazards and operate fire extinguishers safely",
                "Master First Aid procedures and occupational health practices"
            )
        }
        2 -> when (language) {
            AppLanguage.HINDI -> listOf(
                "कंप्यूटर के बुनियादी घटकों (हार्डवेयर, सॉफ्टवेयर, सीपीयू) को जानना",
                "इनपुट, आउटपुट और प्राथमिक व द्वितीयक मेमोरी का अध्ययन",
                "कंप्यूटर की पीढ़ियां एवं विभिन्न वर्गीकरणों की पहचान"
            )
            AppLanguage.GUJARATI -> listOf(
                "કોમ્પ્યુટરના મૂળભૂત ભાગો (હાર્ડવેર, સોફ્ટવેર, CPU) ઓળખવા",
                "ઇનપુટ, આઉટપુટ અને મેમરીના પ્રકારો સમજવા",
                "કોમ્પ્યુટરની પેઢીઓ અને વર્ગીકરણ જાણવા"
            )
            AppLanguage.ENGLISH -> listOf(
                "Identify fundamental computer hardware and software components",
                "Understand input, output, CPU architecture, and storage memory hierarchy",
                "Differentiate computer generations, types, and data representation"
            )
        }
        3 -> when (language) {
            AppLanguage.HINDI -> listOf(
                "विंडोज ऑपरेटिंग सिस्टम के कार्य और GUI का उपयोग",
                "फाइल एक्सप्लोरर, कंट्रोल पैनल और सिस्टम सेटिंग्स का प्रबंधन",
                "मल्टीटास्किंग और डेस्कटॉप कस्टमाइजेशन में दक्षता प्राप्त करना"
            )
            AppLanguage.GUJARATI -> listOf(
                "Windows ઓપરેટિંગ સિસ્ટમ અને GUI ની કામગીરી સમજવી",
                "ફાઈલ એક્સપ્લોરર, કંટ્રોલ પેનલ અને સેટિંગ્સ મેનેજ કરવું",
                "મલ્ટીટાસ્કિંગ અને ડેસ્કટોપ કસ્ટમાઈઝેશનમાં નિપુણતા મેળવવી"
            )
            AppLanguage.ENGLISH -> listOf(
                "Master Windows Operating System GUI and desktop environment",
                "Manage files, folders, Control Panel settings, and administrative tools",
                "Utilize multitasking features, shortcuts, and personalization settings"
            )
        }
        else -> when (language) {
            AppLanguage.HINDI -> listOf(
                "अध्याय की मुख्य अवधारणाओं और सिद्धांतों को समझना",
                "व्यावहारिक कौशल और औद्योगिक अनुप्रयोगों में दक्षता",
                "परीक्षा एवं इंटरव्यू के महत्वपूर्ण प्रश्नों की तैयारी"
            )
            AppLanguage.GUJARATI -> listOf(
                "પ્રકરણના મુખ્ય સિદ્ધાંતો અને ખ્યાલો સમજવા",
                "વ્યવહારુ કૌશલ્ય અને ઔદ્યોગિક ઉપયોગોમાં નિપુણતા",
                "પરીક્ષા અને ઇન્ટરવ્યુ માટે મહત્વના પ્રશ્નોની તૈયારી"
            )
            AppLanguage.ENGLISH -> listOf(
                "Understand core concepts, principles, and professional workflows",
                "Apply hands-on skills in real-world IT and office environments",
                "Prepare for ITI COPA examination questions and industry viva"
            )
        }
    }
}
