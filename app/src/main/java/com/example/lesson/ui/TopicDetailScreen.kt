package com.example.lesson.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CleaningServices
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Keyboard
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Recycling
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.SubcomposeAsyncImage
import coil.request.ImageRequest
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
fun TopicDetailScreen(
    chapter: Chapter,
    topicIndex: Int,
    currentLanguage: AppLanguage,
    completedTopics: List<TopicProgressEntity> = emptyList(),
    onLanguageChange: (AppLanguage) -> Unit,
    onTopicSelect: (Int) -> Unit,
    onPrevTopic: () -> Unit,
    onNextTopic: () -> Unit,
    onToggleTopicCompleted: (String, Boolean) -> Unit = { _, _ -> },
    onStartTest: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showLanguageMenu by remember { mutableStateOf(false) }
    val topic = chapter.topics.getOrNull(topicIndex) ?: return

    val completedTopicIds = remember(completedTopics, chapter.id) {
        completedTopics.filter { it.chapterId == chapter.id }.map { it.topicId }.toSet()
    }
    val isCurrentTopicCompleted = topic.id in completedTopicIds

    val isFirstTopic = topicIndex == 0
    val isLastTopic = topicIndex == chapter.topics.size - 1
    val topicVisuals = remember(chapter.id, topic.topicNumber) {
        LessonTopicImageMapper.getVisualsForTopic(chapter.id, topic.topicNumber)
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.horizontalGradient(listOf(DarkBlue, PrimaryBlue)))
            ) {
                TopAppBar(
                    title = {
                        Column {
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "अध्याय ${chapter.chapterNumber} • विषय ${topicIndex + 1}/${chapter.topics.size}"
                                    AppLanguage.GUJARATI -> "પ્રકરણ ${chapter.chapterNumber} • વિષય ${topicIndex + 1}/${chapter.topics.size}"
                                    AppLanguage.ENGLISH -> "Chapter ${chapter.chapterNumber} • Topic ${topicIndex + 1} of ${chapter.topics.size}"
                                },
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = Color.White.copy(alpha = 0.9f),
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 11.sp
                                )
                            )
                            Spacer(modifier = Modifier.height(2.dp))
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
                            modifier = Modifier.testTag("topic_back_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back to Topics",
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
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                                modifier = Modifier
                                    .padding(end = 8.dp)
                                    .testTag("topic_language_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Language,
                                    contentDescription = "Language",
                                    modifier = Modifier.size(16.dp),
                                    tint = Color.White
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = currentLanguage.nativeName,
                                    fontWeight = FontWeight.Bold,
                                    style = MaterialTheme.typography.labelMedium,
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
                        containerColor = Color.Transparent,
                        titleContentColor = Color.White,
                        navigationIconContentColor = Color.White
                    )
                )
            }
        },
        containerColor = AppBackground,
        bottomBar = {
            Surface(
                color = Color.White,
                tonalElevation = 6.dp,
                shadowElevation = 8.dp,
                border = androidx.compose.foundation.BorderStroke(1.dp, AppBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Previous Button
                    OutlinedButton(
                        onClick = onPrevTopic,
                        enabled = !isFirstTopic,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = PrimaryBlue,
                            disabledContentColor = Color(0xFF94A3B8)
                        ),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (!isFirstTopic) PrimaryBlue else Color(0xFFE2E8F0)
                        ),
                        modifier = Modifier.testTag("prev_topic_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = when (currentLanguage) {
                                AppLanguage.HINDI -> "पिछला"
                                AppLanguage.GUJARATI -> "પાછલો"
                                AppLanguage.ENGLISH -> "Previous"
                            },
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                        )
                    }

                    // All Topics / Back to Chapter Overview Button
                    FilledTonalButton(
                        onClick = onBackClick,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = Color(0xFFEFF6FF),
                            contentColor = PrimaryBlue
                        ),
                        modifier = Modifier.testTag("all_topics_btn")
                    ) {
                        Text(
                            text = when (currentLanguage) {
                                AppLanguage.HINDI -> "विषय सूची"
                                AppLanguage.GUJARATI -> "વિષય યાદી"
                                AppLanguage.ENGLISH -> "All Topics"
                            },
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                        )
                    }

                    // Next or Start Quiz Button
                    if (isLastTopic) {
                        Button(
                            onClick = onStartTest,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF16A34A)
                            ),
                            modifier = Modifier.testTag("end_chapter_start_test_btn")
                        ) {
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "क्विज शुरू करें"
                                    AppLanguage.GUJARATI -> "ક્વિઝ શરૂ કરો"
                                    AppLanguage.ENGLISH -> "Start Quiz"
                                },
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.Default.PlayArrow,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    } else {
                        Button(
                            onClick = onNextTopic,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = PrimaryBlue
                            ),
                            modifier = Modifier.testTag("next_topic_button")
                        ) {
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "अगला"
                                    AppLanguage.GUJARATI -> "આગળનો"
                                    AppLanguage.ENGLISH -> "Next"
                                },
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .testTag("topic_content_column"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Horizontal Topic Numbers Navigation Bar (T1 to T12)
            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(vertical = 4.dp)
                ) {
                    itemsIndexed(chapter.topics) { index, t ->
                        val isSelected = index == topicIndex
                        val isDone = t.id in completedTopicIds
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = when {
                                isSelected -> PrimaryBlue
                                isDone -> Color(0xFFDCFCE7)
                                else -> Color.White
                            },
                            shadowElevation = if (isSelected) 3.dp else 1.dp,
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                when {
                                    isSelected -> PrimaryBlue
                                    isDone -> Color(0xFF86EFAC)
                                    else -> AppBorder
                                }
                            ),
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { onTopicSelect(index) }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                if (isDone && !isSelected) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = null,
                                        tint = Color(0xFF16A34A),
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                }
                                Text(
                                    text = "T${index + 1}",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
                                    color = when {
                                        isSelected -> Color.White
                                        isDone -> Color(0xFF15803D)
                                        else -> PrimaryText
                                    }
                                )
                            }
                        }
                    }
                }
            }

            // Topic Header & Title Card with Completion Toggle
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, AppBorder, RoundedCornerShape(16.dp))
                        .testTag("topic_header_card")
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(38.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(if (isCurrentTopicCompleted) Color(0xFFDCFCE7) else Color(0xFFEFF6FF)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${topic.topicNumber}",
                                        fontWeight = FontWeight.Bold,
                                        color = if (isCurrentTopicCompleted) Color(0xFF16A34A) else PrimaryBlue,
                                        style = MaterialTheme.typography.titleMedium.copy(fontSize = 16.sp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = when (currentLanguage) {
                                        AppLanguage.HINDI -> "विषय ${topic.topicNumber}"
                                        AppLanguage.GUJARATI -> "વિષય ${topic.topicNumber}"
                                        AppLanguage.ENGLISH -> "Topic ${topic.topicNumber}"
                                    },
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        color = SecondaryText,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                )
                            }

                            // Topic Completion Toggle
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (isCurrentTopicCompleted) Color(0xFFDCFCE7) else Color(0xFFF8FAFC),
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    if (isCurrentTopicCompleted) Color(0xFF86EFAC) else AppBorder
                                ),
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable {
                                        onToggleTopicCompleted(topic.id, isCurrentTopicCompleted)
                                    }
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = if (isCurrentTopicCompleted) Icons.Default.CheckCircle else Icons.Default.Check,
                                        contentDescription = null,
                                        tint = if (isCurrentTopicCompleted) Color(0xFF16A34A) else SecondaryText,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = when (currentLanguage) {
                                            AppLanguage.HINDI -> if (isCurrentTopicCompleted) "पूर्ण" else "पूर्ण करें"
                                            AppLanguage.GUJARATI -> if (isCurrentTopicCompleted) "પૂર્ણ" else "પૂર્ણ કરો"
                                            AppLanguage.ENGLISH -> if (isCurrentTopicCompleted) "Completed" else "Mark Done"
                                        },
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = if (isCurrentTopicCompleted) Color(0xFF15803D) else PrimaryText,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 12.sp
                                        )
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = topic.title.get(currentLanguage),
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                color = DarkBlue,
                                fontSize = 19.sp,
                                lineHeight = 26.sp
                            )
                        )
                    }
                }
            }

            // Topic Introduction
            if (topic.introduction.get(currentLanguage).isNotBlank()) {
                item {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = Color(0xFFEFF6FF),
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFBFDBFE)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(18.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(PrimaryBlue.copy(alpha = 0.15f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Info,
                                    contentDescription = null,
                                    tint = PrimaryBlue,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = when (currentLanguage) {
                                        AppLanguage.HINDI -> "विषय परिचय (Topic Introduction)"
                                        AppLanguage.GUJARATI -> "વિષય પરિચય (Topic Introduction)"
                                        AppLanguage.ENGLISH -> "Topic Introduction"
                                    },
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = DarkBlue
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = topic.introduction.get(currentLanguage),
                                    style = MaterialTheme.typography.bodyMedium,
                                    lineHeight = 22.sp,
                                    color = PrimaryText
                                )
                            }
                        }
                    }
                }
            }

            // Primary Educational Visual Section (Placed immediately after Topic Introduction)
            item(key = "primary_visual_${chapter.id}_${topic.topicNumber}") {
                EducationalVisualSection(
                    topic = topic,
                    chapterId = chapter.id,
                    language = currentLanguage,
                    visual = topicVisuals.first(),
                    figureIndex = 1,
                    totalFigures = topicVisuals.size
                )
            }

            // Simple & Detailed Theory Section
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, AppBorder, RoundedCornerShape(16.dp))
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFFEFF6FF)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Description,
                                    contentDescription = null,
                                    tint = PrimaryBlue,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "सरल और विस्तृत सिद्धांत (Detailed Theory)"
                                    AppLanguage.GUJARATI -> "સરળ અને વિગતવાર સિદ્ધાંત (Detailed Theory)"
                                    AppLanguage.ENGLISH -> "Simple & Detailed Theory"
                                },
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = DarkBlue
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = topic.explanation.get(currentLanguage),
                            style = MaterialTheme.typography.bodyLarge,
                            lineHeight = 24.sp,
                            color = PrimaryText
                        )
                    }
                }
            }

            // Supporting Educational Visuals (Placed after Detailed Theory when a topic uses multiple images)
            if (topicVisuals.size > 1) {
                topicVisuals.drop(1).forEachIndexed { idx, supportingVisual ->
                    val figNumber = idx + 2
                    item(key = "supporting_visual_${chapter.id}_${topic.topicNumber}_$figNumber") {
                        EducationalVisualSection(
                            topic = topic,
                            chapterId = chapter.id,
                            language = currentLanguage,
                            visual = supportingVisual,
                            figureIndex = figNumber,
                            totalFigures = topicVisuals.size,
                            cardTestTag = "educational_supporting_visual_$figNumber",
                            photoTestTag = "lesson_supporting_photo_$figNumber",
                            zoomButtonTestTag = "zoom_supporting_visual_$figNumber"
                        )
                    }
                }
            }

            // Important Points Section
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, AppBorder, RoundedCornerShape(16.dp))
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFFFEF3C7)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = null,
                                    tint = Color(0xFFD97706),
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "महत्वपूर्ण बिंदु (Important Points)"
                                    AppLanguage.GUJARATI -> "મહત્વપૂર્ણ મુદ્દાઓ (Important Points)"
                                    AppLanguage.ENGLISH -> "Important Points"
                                },
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = DarkBlue
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        topic.importantPoints.get(currentLanguage).forEachIndexed { index, point ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 5.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(22.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFFEFF6FF)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${index + 1}",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = PrimaryBlue,
                                        fontSize = 11.sp
                                    )
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = point,
                                    style = MaterialTheme.typography.bodyMedium,
                                    lineHeight = 22.sp,
                                    color = PrimaryText
                                )
                            }
                        }
                    }
                }
            }

            // Real-life Practical Example
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color(0xFFF0FDF4),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFBBF7D0)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFFDCFCE7)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Lightbulb,
                                    contentDescription = null,
                                    tint = Color(0xFF15803D),
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "व्यावहारिक उदाहरण (Real-Life Example)"
                                    AppLanguage.GUJARATI -> "વાસ્તવિક ઉદાહરણ (Real-Life Example)"
                                    AppLanguage.ENGLISH -> "Real-Life Example"
                                },
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF166534)
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = topic.realLifeExample.get(currentLanguage),
                            style = MaterialTheme.typography.bodyMedium,
                            lineHeight = 22.sp,
                            color = Color(0xFF14532D)
                        )
                    }
                }
            }

            // Important Definitions / Key Terms
            if (topic.keyTerms.isNotEmpty()) {
                item {
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, AppBorder, RoundedCornerShape(16.dp))
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(34.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFFEFF6FF)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Bookmark,
                                        contentDescription = null,
                                        tint = PrimaryBlue,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = when (currentLanguage) {
                                        AppLanguage.HINDI -> "प्रमुख शब्दावली और परिभाषाएं (Key Definitions)"
                                        AppLanguage.GUJARATI -> "મુખ્ય શબ્દાવલી અને વ્યાખ્યાઓ (Key Definitions)"
                                        AppLanguage.ENGLISH -> "Important Definitions"
                                    },
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = DarkBlue
                                )
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            topic.keyTerms.forEach { keyTerm ->
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = Color(0xFFF8FAFC),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, AppBorder),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp)
                                ) {
                                    Column(modifier = Modifier.padding(14.dp)) {
                                        Text(
                                            text = keyTerm.term.get(currentLanguage),
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = DarkBlue
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = keyTerm.definition.get(currentLanguage),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = SecondaryText,
                                            lineHeight = 19.sp
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Key Takeaways Section
            if (topic.keyTakeaways.get(currentLanguage).isNotEmpty()) {
                item {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = Color(0xFFEFF6FF), // Soft Blue
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFBFDBFE)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(34.dp)
                                        .clip(CircleShape)
                                        .background(PrimaryBlue.copy(alpha = 0.15f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.ThumbUp,
                                        contentDescription = null,
                                        tint = PrimaryBlue,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = when (currentLanguage) {
                                        AppLanguage.HINDI -> "मुख्य निष्कर्ष (Key Takeaways)"
                                        AppLanguage.GUJARATI -> "મુખ્ય તારણો (Key Takeaways)"
                                        AppLanguage.ENGLISH -> "Key Takeaways"
                                    },
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = DarkBlue
                                )
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            topic.keyTakeaways.get(currentLanguage).forEach { takeaway ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = null,
                                        tint = PrimaryBlue,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(
                                        text = takeaway,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = PrimaryText,
                                        lineHeight = 22.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
fun EducationalVisualSection(
    topic: LessonTopic,
    chapterId: Int,
    language: AppLanguage,
    visual: LessonVisual = LessonTopicImageMapper.getVisualsForTopic(chapterId, topic.topicNumber).first(),
    figureIndex: Int = 1,
    totalFigures: Int = 1,
    cardTestTag: String = "educational_visual_card",
    photoTestTag: String = "lesson_topic_photo",
    zoomButtonTestTag: String = "zoom_diagram_button",
    modifier: Modifier = Modifier
) {
    var isZoomed by remember { mutableStateOf(false) }
    val cardData = remember(chapterId, topic.topicNumber, language) {
        EducationalCardHelper.getCardData(chapterId, topic.topicNumber, language)
    }

    val resolvedImageUrl = remember(visual.assetPath, figureIndex, topic.imageUrl) {
        if (figureIndex == 1 && !topic.imageUrl.isNullOrBlank()) {
            topic.imageUrl
        } else {
            visual.assetPath
        }
    }

    val headerLabel = remember(visual.badge, figureIndex, totalFigures, language) {
        val badgeText = visual.badge.get(language)
        if (totalFigures > 1) {
            when (language) {
                AppLanguage.HINDI -> "चित्र $figureIndex/$totalFigures • $badgeText"
                AppLanguage.GUJARATI -> "આકૃતિ $figureIndex/$totalFigures • $badgeText"
                AppLanguage.ENGLISH -> "Figure $figureIndex of $totalFigures • $badgeText"
            }
        } else {
            badgeText
        }
    }

    val captionText = remember(visual.caption, figureIndex, totalFigures, language) {
        val baseCaption = visual.caption.get(language)
        if (totalFigures > 1) {
            when (language) {
                AppLanguage.HINDI -> "चित्र $figureIndex: $baseCaption"
                AppLanguage.GUJARATI -> "આકૃતિ $figureIndex: $baseCaption"
                AppLanguage.ENGLISH -> "Figure $figureIndex: $baseCaption"
            }
        } else {
            when (language) {
                AppLanguage.HINDI -> "चित्र: $baseCaption"
                AppLanguage.GUJARATI -> "આકૃતિ: $baseCaption"
                AppLanguage.ENGLISH -> "Figure: $baseCaption"
            }
        }
    }

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, AppBorder, RoundedCornerShape(16.dp))
            .testTag(cardTestTag)
    ) {
        Column {
            // Visual Header Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFEFF6FF))
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.Default.Image,
                        contentDescription = null,
                        tint = PrimaryBlue,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = headerLabel,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = DarkBlue,
                        maxLines = 1
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                FilledTonalButton(
                    onClick = { isZoomed = true },
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = Color.White,
                        contentColor = PrimaryBlue
                    ),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                    modifier = Modifier.testTag(zoomButtonTestTag)
                ) {
                    Icon(
                        imageVector = Icons.Default.ZoomIn,
                        contentDescription = "Zoom Image",
                        tint = PrimaryBlue,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = when (language) {
                            AppLanguage.HINDI -> "बड़ा करें"
                            AppLanguage.GUJARATI -> "ઝૂમ"
                            AppLanguage.ENGLISH -> "Zoom"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlue
                    )
                }
            }

            // High-Resolution Photograph / Authentic Software Screenshot / Technical Diagram (16:9 proportional container)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f)
                    .clickable { isZoomed = true }
                    .background(Color(0xFFF8FAFC))
                    .testTag(photoTestTag),
                contentAlignment = Alignment.Center
            ) {
                SubcomposeAsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(resolvedImageUrl)
                        .crossfade(true)
                        .build(),
                    contentDescription = captionText,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.fillMaxSize(),
                    loading = {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color(0xFFF1F5F9)),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                CircularProgressIndicator(
                                    color = PrimaryBlue,
                                    modifier = Modifier.size(32.dp)
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = when (language) {
                                        AppLanguage.HINDI -> "चित्र लोड हो रहा है..."
                                        AppLanguage.GUJARATI -> "ચિત્ર લોડ થઈ રહ્યું છે..."
                                        AppLanguage.ENGLISH -> "Loading Image..."
                                    },
                                    style = MaterialTheme.typography.labelSmall,
                                    color = PrimaryBlue
                                )
                            }
                        }
                    },
                    error = {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color(0xFFF1F5F9))
                                .padding(16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(
                                    imageVector = Icons.Default.BrokenImage,
                                    contentDescription = "Image unavailable",
                                    tint = SecondaryText,
                                    modifier = Modifier.size(36.dp)
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = captionText,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Medium,
                                    color = SecondaryText,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                )
            }

            // Trilingual Caption Bar
            Surface(
                color = Color.White,
                border = androidx.compose.foundation.BorderStroke(1.dp, AppBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = cardData.icon,
                        contentDescription = null,
                        tint = PrimaryBlue,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = captionText,
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Medium,
                        color = SecondaryText,
                        lineHeight = 18.sp
                    )
                }
            }
        }
    }

    // High-Resolution Interactive Zoom Viewer (Pinch-to-Zoom, Double-Tap & Pan)
    if (isZoomed) {
        com.example.practical.ui.PracticalHighQualityImageZoomViewer(
            imagePath = resolvedImageUrl,
            caption = com.example.lesson.model.LocalizedText(
                en = captionText,
                hi = captionText,
                gu = captionText
            ),
            language = language,
            onDismiss = { isZoomed = false }
        )
    }
}
