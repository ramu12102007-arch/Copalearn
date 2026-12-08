package com.example.practical.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.BrokenImage
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import com.example.data.LanguagePreferences
import com.example.lesson.db.LessonDatabase
import com.example.lesson.db.LessonProgressRepository
import com.example.lesson.db.TestAttemptEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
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
import com.example.lesson.model.AppLanguage
import com.example.lesson.model.LocalizedText
import com.example.practical.data.PracticalChapter2Data
import com.example.practical.data.PracticalChapter2Quiz
import com.example.practical.model.PracticalExplanationSection
import com.example.practical.model.PracticalObservationTable
import com.example.practical.model.PracticalProcedureStep
import com.example.practical.model.PracticalQuizQuestion
import com.example.practical.model.PracticalTopic
import com.example.practical.model.PracticalVivaQuestion
import com.example.ui.theme.AppBackground
import com.example.ui.theme.AppBorder
import com.example.ui.theme.DarkBlue
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.PrimaryText
import com.example.ui.theme.SecondaryBlue
import com.example.ui.theme.SecondaryText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PracticalChapter2Screen(
    currentLanguage: AppLanguage,
    initialTopicId: Int = 1,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler {
        onBackClick()
    }

    var selectedTopicId by remember { mutableIntStateOf(initialTopicId) }
    var showQuizModal by remember { mutableStateOf(false) }
    var zoomedImageInfo by remember { mutableStateOf<Pair<String, LocalizedText>?>(null) }

    val currentTopic = remember(selectedTopicId) {
        PracticalChapter2Data.getTopic(selectedTopicId) ?: PracticalChapter2Data.topic1
    }

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("practical_chapter2_root"),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = PracticalChapter2Data.chapterTitle.get(currentLanguage),
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                fontSize = 16.sp
                            ),
                            maxLines = 1
                        )
                        Text(
                            text = PracticalChapter2Data.chapterSubtitle.get(currentLanguage),
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = Color.White.copy(alpha = 0.85f),
                                fontSize = 11.sp
                            ),
                            maxLines = 1
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier.testTag("practical_ch2_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = { showQuizModal = true },
                        modifier = Modifier.testTag("practical_ch2_quiz_action_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Quiz,
                            contentDescription = "Quiz",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = PrimaryBlue,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White,
                    actionIconContentColor = Color.White
                ),
                modifier = Modifier.background(
                    Brush.horizontalGradient(listOf(DarkBlue, PrimaryBlue))
                )
            )
        },
        containerColor = AppBackground
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Horizontal Topic Selector Tabs (Topic 1 & Topic 2)
            TopicSelectorTabs(
                selectedTopicId = selectedTopicId,
                language = currentLanguage,
                onTopicSelected = { selectedTopicId = it }
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("practical_ch2_content_list"),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Section 1: Topic Header & Aim
                item {
                    TopicHeaderCard(
                        topic = currentTopic,
                        language = currentLanguage,
                        onOpenQuiz = { showQuizModal = true }
                    )
                }

                // Section 2: Learning Objectives
                item {
                    ObjectivesCard(
                        objectives = currentTopic.learningObjectives,
                        language = currentLanguage
                    )
                }

                // Section 3: Requirements / Materials
                item {
                    RequirementsCard(
                        requirements = currentTopic.requirements,
                        language = currentLanguage
                    )
                }

                // Section 4: Introduction
                item {
                    IntroductionCard(
                        intro = currentTopic.introduction,
                        language = currentLanguage
                    )
                }

                // Section 5: Detailed Explanations with embedded educational images
                items(currentTopic.detailedExplanation) { section ->
                    DetailedExplanationSectionCard(
                        section = section,
                        language = currentLanguage,
                        onZoomImage = { path, cap -> zoomedImageInfo = Pair(path, cap) }
                    )
                }

                // Section 6: Practical Procedure Steps
                item {
                    ProcedureStepsCard(
                        steps = currentTopic.procedureSteps,
                        language = currentLanguage
                    )
                }

                // Section 7: Topic Overview Image
                item {
                    TopicOverviewImageCard(
                        imageAssetPath = currentTopic.imageAssetPath,
                        caption = currentTopic.imageCaption,
                        language = currentLanguage,
                        onZoomClick = {
                            zoomedImageInfo = Pair(currentTopic.imageAssetPath, currentTopic.imageCaption)
                        }
                    )
                }

                // Section 8: Observation Table
                if (currentTopic.observationTable != null) {
                    item {
                        ObservationTableCard(
                            table = currentTopic.observationTable!!,
                            language = currentLanguage
                        )
                    }
                }

                // Section 9: Safety Precautions
                item {
                    PrecautionsCard(
                        precautions = currentTopic.precautions,
                        language = currentLanguage
                    )
                }

                // Section 10: Result
                item {
                    ResultCard(
                        result = currentTopic.result,
                        language = currentLanguage
                    )
                }

                // Section 11: Viva Questions with Answers (Accordion)
                item {
                    VivaQuestionsCard(
                        vivaQuestions = currentTopic.vivaQuestions,
                        language = currentLanguage
                    )
                }

                // Section 12: Important Points to Remember
                item {
                    ImportantPointsCard(
                        points = currentTopic.importantPoints,
                        language = currentLanguage
                    )
                }

                // Bottom Callout: Take Practical Chapter 2 Quiz
                item {
                    QuizCalloutCard(
                        language = currentLanguage,
                        onStartQuiz = { showQuizModal = true }
                    )
                }
            }
        }
    }

    // Interactive Practical Quiz Dialog
    if (showQuizModal) {
        PracticalChapter2QuizDialog(
            language = currentLanguage,
            onDismiss = { showQuizModal = false }
        )
    }

    // Fullscreen Image Zoom Modal Dialog
    if (zoomedImageInfo != null) {
        FullscreenImageDialog(
            imagePath = zoomedImageInfo!!.first,
            caption = zoomedImageInfo!!.second,
            language = currentLanguage,
            onDismiss = { zoomedImageInfo = null }
        )
    }
}

@Composable
private fun TopicSelectorTabs(
    selectedTopicId: Int,
    language: AppLanguage,
    onTopicSelected: (Int) -> Unit
) {
    Surface(
        color = Color.White,
        shadowElevation = 2.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val topics = listOf(PracticalChapter2Data.topic1, PracticalChapter2Data.topic2)
            topics.forEach { topic ->
                val isSelected = topic.id == selectedTopicId
                FilterChip(
                    selected = isSelected,
                    onClick = { onTopicSelected(topic.id) },
                    label = {
                        Text(
                            text = "${topic.topicNumber}: ${if (topic.id == 1) "Identify Peripherals" else "Assemble Desktop PC"}",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                fontSize = 12.sp
                            )
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = PrimaryBlue,
                        selectedLabelColor = Color.White,
                        containerColor = Color(0xFFF1F5F9),
                        labelColor = PrimaryText
                    ),
                    shape = RoundedCornerShape(20.dp),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = isSelected,
                        borderColor = if (isSelected) PrimaryBlue else AppBorder
                    ),
                    modifier = Modifier.testTag("ch2_topic_chip_${topic.id}")
                )
            }
        }
    }
}

@Composable
private fun TopicHeaderCard(
    topic: PracticalTopic,
    language: AppLanguage,
    onOpenQuiz: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, AppBorder, RoundedCornerShape(20.dp))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFFEFF6FF), Color.White)
                    )
                )
                .padding(18.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = PrimaryBlue
                    ) {
                        Text(
                            text = topic.topicNumber,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                fontSize = 11.sp
                            ),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }

                    Button(
                        onClick = onOpenQuiz,
                        shape = RoundedCornerShape(20.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = SecondaryBlue),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                        modifier = Modifier.height(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Quiz,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Take Quiz",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                fontSize = 11.sp
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = topic.title.get(language),
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = DarkBlue,
                        fontSize = 18.sp,
                        lineHeight = 24.sp
                    )
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = topic.shortDescription.get(language),
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = SecondaryText,
                        fontSize = 13.sp,
                        lineHeight = 18.sp
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Aim Section inside Header Card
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
                                    AppLanguage.HINDI -> "उद्देश्य (Aim)"
                                    AppLanguage.GUJARATI -> "હેતુ (Aim)"
                                    AppLanguage.ENGLISH -> "Aim"
                                },
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF166534)
                                )
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = topic.aim.get(language),
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = Color(0xFF14532D),
                                fontSize = 12.sp,
                                lineHeight = 17.sp
                            )
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ObjectivesCard(
    objectives: List<LocalizedText>,
    language: AppLanguage
) {
    SectionCard(
        title = when (language) {
            AppLanguage.HINDI -> "2. सीखने के उद्देश्य (Learning Objectives)"
            AppLanguage.GUJARATI -> "2. શીખવાના હેતુઓ (Learning Objectives)"
            AppLanguage.ENGLISH -> "2. Learning Objectives"
        },
        titleColor = DarkBlue,
        icon = "🎓",
        backgroundColor = Color.White,
        borderColor = AppBorder
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            objectives.forEachIndexed { index, objective ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier
                            .size(22.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFE0E7FF)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${index + 1}",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlue,
                                fontSize = 11.sp
                            )
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = objective.get(language),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = PrimaryText,
                            fontSize = 13.sp,
                            lineHeight = 18.sp
                        ),
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun RequirementsCard(
    requirements: List<LocalizedText>,
    language: AppLanguage
) {
    SectionCard(
        title = when (language) {
            AppLanguage.HINDI -> "3. आवश्यक सामग्री एवं उपकरण (Requirements)"
            AppLanguage.GUJARATI -> "3. જરૂરી સાધનો અને સામગ્રી (Requirements)"
            AppLanguage.ENGLISH -> "3. Requirements / Materials"
        },
        titleColor = DarkBlue,
        icon = "🧰",
        backgroundColor = Color.White,
        borderColor = AppBorder
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            requirements.forEach { item ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        tint = Color(0xFF10B981),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = item.get(language),
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = PrimaryText,
                            fontSize = 12.5.sp
                        )
                    )
                }
            }
        }
    }
}

@Composable
private fun IntroductionCard(
    intro: LocalizedText,
    language: AppLanguage
) {
    SectionCard(
        title = when (language) {
            AppLanguage.HINDI -> "4. परिचय (Introduction)"
            AppLanguage.GUJARATI -> "4. પરિચય (Introduction)"
            AppLanguage.ENGLISH -> "4. Introduction"
        },
        titleColor = DarkBlue,
        icon = "📖",
        backgroundColor = Color.White,
        borderColor = AppBorder
    ) {
        Text(
            text = intro.get(language),
            style = MaterialTheme.typography.bodyMedium.copy(
                color = PrimaryText,
                fontSize = 13.sp,
                lineHeight = 20.sp
            )
        )
    }
}

@Composable
private fun DetailedExplanationSectionCard(
    section: PracticalExplanationSection,
    language: AppLanguage,
    onZoomImage: (String, LocalizedText) -> Unit
) {
    val context = LocalContext.current
    SectionCard(
        title = section.heading.get(language),
        titleColor = DarkBlue,
        icon = "💡",
        backgroundColor = Color.White,
        borderColor = AppBorder
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = section.content.get(language),
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = PrimaryText,
                    fontSize = 13.sp,
                    lineHeight = 19.sp
                )
            )

            if (section.bulletPoints.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    section.bulletPoints.forEach { bp ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.Top
                        ) {
                            Text(
                                text = "•",
                                color = PrimaryBlue,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                modifier = Modifier.padding(end = 6.dp)
                            )
                            Text(
                                text = bp.get(language),
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = PrimaryText,
                                    fontSize = 12.5.sp,
                                    lineHeight = 17.sp
                                ),
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            // If an uploaded image is attached to this explanation, place it immediately after!
            if (section.imageAssetPath != null && section.imageCaption != null) {
                Spacer(modifier = Modifier.height(4.dp))
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, Color(0xFFCBD5E1), RoundedCornerShape(12.dp))
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onZoomImage(section.imageAssetPath, section.imageCaption) }
                                .testTag("ch2_section_image")
                        ) {
                            SubcomposeAsyncImage(
                                model = ImageRequest.Builder(context)
                                    .data(section.imageAssetPath)
                                    .crossfade(true)
                                    .build(),
                                contentDescription = section.imageCaption.get(language),
                                contentScale = ContentScale.Fit, // Preserves original aspect ratio, never stretches or crops!
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .wrapContentHeight()
                                    .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)),
                                loading = {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(180.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(32.dp),
                                            color = PrimaryBlue
                                        )
                                    }
                                },
                                error = {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .background(Color(0xFFFEF2F2))
                                            .padding(16.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                imageVector = Icons.Default.BrokenImage,
                                                contentDescription = "Error",
                                                tint = Color(0xFFDC2626),
                                                modifier = Modifier.size(24.dp)
                                            )
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(
                                                text = when (language) {
                                                    AppLanguage.HINDI -> "छवि लोड करने में त्रुटि (Failed to load image asset)"
                                                    AppLanguage.GUJARATI -> "છબી લોડ કરવામાં ભૂલ (Failed to load image asset)"
                                                    AppLanguage.ENGLISH -> "Failed to load image asset"
                                                },
                                                style = MaterialTheme.typography.bodySmall.copy(
                                                    color = Color(0xFFDC2626),
                                                    fontWeight = FontWeight.SemiBold
                                                )
                                            )
                                        }
                                    }
                                }
                            )

                            // Tap to Zoom Badge
                            Surface(
                                shape = RoundedCornerShape(20.dp),
                                color = Color.Black.copy(alpha = 0.65f),
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .padding(8.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.ZoomIn,
                                        contentDescription = "Tap to Zoom",
                                        tint = Color.White,
                                        modifier = Modifier.size(13.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = when (language) {
                                            AppLanguage.HINDI -> "बड़ा करें"
                                            AppLanguage.GUJARATI -> "મોટું કરો"
                                            AppLanguage.ENGLISH -> "Zoom"
                                        },
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = Color.White,
                                            fontSize = 10.sp
                                        )
                                    )
                                }
                            }
                        }

                        // Image Caption Bar
                        Surface(
                            color = Color(0xFFF1F5F9),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = section.imageCaption.get(language),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF334155),
                                    fontSize = 11.5.sp
                                ),
                                textAlign = TextAlign.Center,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ProcedureStepsCard(
    steps: List<PracticalProcedureStep>,
    language: AppLanguage
) {
    SectionCard(
        title = when (language) {
            AppLanguage.HINDI -> "6. प्रैक्टिकल प्रक्रिया (Procedure Steps)"
            AppLanguage.GUJARATI -> "6. પ્રેક્ટિકલ પ્રક્રિયા (Procedure Steps)"
            AppLanguage.ENGLISH -> "6. Practical Procedure"
        },
        titleColor = DarkBlue,
        icon = "⚙️",
        backgroundColor = Color.White,
        borderColor = AppBorder
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            steps.forEach { step ->
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = PrimaryBlue
                            ) {
                                Text(
                                    text = "Step ${step.stepNumber}",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                        fontSize = 10.5.sp
                                    ),
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = step.actionTitle.get(language),
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = DarkBlue,
                                    fontSize = 13.sp
                                ),
                                modifier = Modifier.weight(1f)
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = step.description.get(language),
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = PrimaryText,
                                fontSize = 12.5.sp,
                                lineHeight = 18.sp
                            )
                        )

                        if (step.tipOrNote != null) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = Color(0xFFEFF6FF),
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFBFDBFE)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = step.tipOrNote.get(language),
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = PrimaryBlue,
                                        fontSize = 11.5.sp,
                                        fontWeight = FontWeight.Medium
                                    ),
                                    modifier = Modifier.padding(8.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TopicOverviewImageCard(
    imageAssetPath: String,
    caption: LocalizedText,
    language: AppLanguage,
    onZoomClick: () -> Unit
) {
    val context = LocalContext.current
    SectionCard(
        title = when (language) {
            AppLanguage.HINDI -> "7. शैक्षिक चित्र एवं आरेख (Educational Overview)"
            AppLanguage.GUJARATI -> "7. શૈક્ષણિક ચિત્રો અને આકૃતિઓ (Educational Overview)"
            AppLanguage.ENGLISH -> "7. Educational Images and Diagrams"
        },
        titleColor = DarkBlue,
        icon = "🖼️",
        backgroundColor = Color.White,
        borderColor = AppBorder
    ) {
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC)),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Color(0xFFCBD5E1), RoundedCornerShape(14.dp))
        ) {
            Column {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = onZoomClick)
                        .testTag("ch2_overview_image")
                ) {
                    SubcomposeAsyncImage(
                        model = ImageRequest.Builder(context)
                            .data(imageAssetPath)
                            .crossfade(true)
                            .build(),
                        contentDescription = caption.get(language),
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentHeight()
                            .clip(RoundedCornerShape(topStart = 14.dp, topEnd = 14.dp)),
                        loading = {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(200.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(32.dp),
                                    color = PrimaryBlue
                                )
                            }
                        },
                        error = {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color(0xFFFEF2F2))
                                    .padding(16.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.BrokenImage,
                                        contentDescription = "Error",
                                        tint = Color(0xFFDC2626),
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = when (language) {
                                            AppLanguage.HINDI -> "छवि लोड करने में त्रुटि (Failed to load image asset)"
                                            AppLanguage.GUJARATI -> "છબી લોડ કરવામાં ભૂલ (Failed to load image asset)"
                                            AppLanguage.ENGLISH -> "Failed to load image asset"
                                        },
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            color = Color(0xFFDC2626),
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    )
                                }
                            }
                        }
                    )

                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = Color.Black.copy(alpha = 0.65f),
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.ZoomIn,
                                contentDescription = "Tap to Zoom",
                                tint = Color.White,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = when (language) {
                                    AppLanguage.HINDI -> "बड़ा करें"
                                    AppLanguage.GUJARATI -> "મોટું કરો"
                                    AppLanguage.ENGLISH -> "Zoom"
                                },
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = Color.White,
                                    fontSize = 10.sp
                                )
                            )
                        }
                    }
                }

                Surface(
                    color = Color(0xFFF1F5F9),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = caption.get(language),
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF334155),
                            fontSize = 12.sp
                        ),
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 10.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun ObservationTableCard(
    table: PracticalObservationTable,
    language: AppLanguage
) {
    SectionCard(
        title = when (language) {
            AppLanguage.HINDI -> "8. अवलोकन तालिका (Observation Table)"
            AppLanguage.GUJARATI -> "8. અવલોકન કોષ્ટક (Observation Table)"
            AppLanguage.ENGLISH -> "8. Observation Table"
        },
        titleColor = DarkBlue,
        icon = "📊",
        backgroundColor = Color.White,
        borderColor = AppBorder
    ) {
        Column {
            Text(
                text = table.title.get(language),
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = DarkBlue,
                    fontSize = 12.5.sp
                )
            )

            Spacer(modifier = Modifier.height(10.dp))

            Surface(
                shape = RoundedCornerShape(10.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFCBD5E1)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column {
                    // Header Row
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFFE2E8F0))
                            .padding(8.dp)
                    ) {
                        table.headers.forEachIndexed { i, header ->
                            val weight = when (i) {
                                0 -> 0.7f
                                1 -> 1.5f
                                2 -> 1.2f
                                3 -> 1.3f
                                else -> 2.0f
                            }
                            Text(
                                text = header.get(language),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1E293B),
                                    fontSize = 11.sp
                                ),
                                modifier = Modifier.weight(weight)
                            )
                        }
                    }

                    // Data Rows
                    table.rows.forEachIndexed { rowIndex, row ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(if (rowIndex % 2 == 0) Color.White else Color(0xFFF8FAFC))
                                .padding(8.dp)
                        ) {
                            row.forEachIndexed { colIndex, cell ->
                                val weight = when (colIndex) {
                                    0 -> 0.7f
                                    1 -> 1.5f
                                    2 -> 1.2f
                                    3 -> 1.3f
                                    else -> 2.0f
                                }
                                Text(
                                    text = cell.get(language),
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = PrimaryText,
                                        fontSize = 11.sp,
                                        lineHeight = 15.sp
                                    ),
                                    modifier = Modifier.weight(weight)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PrecautionsCard(
    precautions: List<LocalizedText>,
    language: AppLanguage
) {
    SectionCard(
        title = when (language) {
            AppLanguage.HINDI -> "9. सुरक्षा सावधानियां (Safety Precautions)"
            AppLanguage.GUJARATI -> "9. સલામતીના પગલાં (Safety Precautions)"
            AppLanguage.ENGLISH -> "9. Safety Precautions"
        },
        titleColor = Color(0xFFB91C1C),
        icon = "⚠️",
        backgroundColor = Color(0xFFFEF2F2),
        borderColor = Color(0xFFFECACA)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            precautions.forEach { item ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = null,
                        tint = Color(0xFFDC2626),
                        modifier = Modifier
                            .size(16.dp)
                            .padding(top = 2.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = item.get(language),
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = Color(0xFF7F1D1D),
                            fontSize = 12.5.sp,
                            lineHeight = 17.sp,
                            fontWeight = FontWeight.Medium
                        ),
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun ResultCard(
    result: LocalizedText,
    language: AppLanguage
) {
    SectionCard(
        title = when (language) {
            AppLanguage.HINDI -> "10. परिणाम (Result)"
            AppLanguage.GUJARATI -> "10. પરિણામ (Result)"
            AppLanguage.ENGLISH -> "10. Result"
        },
        titleColor = Color(0xFF047857),
        icon = "🏆",
        backgroundColor = Color(0xFFECFDF5),
        borderColor = Color(0xFFA7F3D0)
    ) {
        Row(
            verticalAlignment = Alignment.Top,
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = null,
                tint = Color(0xFF10B981),
                modifier = Modifier
                    .size(20.dp)
                    .padding(top = 2.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = result.get(language),
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = Color(0xFF065F46),
                    fontWeight = FontWeight.Medium,
                    fontSize = 13.sp,
                    lineHeight = 19.sp
                ),
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun VivaQuestionsCard(
    vivaQuestions: List<PracticalVivaQuestion>,
    language: AppLanguage
) {
    SectionCard(
        title = when (language) {
            AppLanguage.HINDI -> "11. मौखिक प्रश्न एवं उत्तर (Viva Questions)"
            AppLanguage.GUJARATI -> "11. મૌખિક પ્રશ્નો અને જવાબો (Viva Questions)"
            AppLanguage.ENGLISH -> "11. Viva Questions with Answers"
        },
        titleColor = DarkBlue,
        icon = "❓",
        backgroundColor = Color.White,
        borderColor = AppBorder
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            vivaQuestions.forEach { item ->
                var expanded by remember { mutableStateOf(false) }

                Card(
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { expanded = !expanded }
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            verticalAlignment = Alignment.Top,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = PrimaryBlue,
                                modifier = Modifier.size(20.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = "${item.id}",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 10.sp
                                        )
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                if (item.category != null) {
                                    Text(
                                        text = item.category.get(language),
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = SecondaryBlue,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 10.5.sp
                                        )
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                }
                                Text(
                                    text = item.question.get(language),
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontWeight = FontWeight.SemiBold,
                                        color = DarkBlue,
                                        fontSize = 12.5.sp,
                                        lineHeight = 17.sp
                                    )
                                )
                            }
                            Icon(
                                imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                contentDescription = if (expanded) "Collapse" else "Expand",
                                tint = PrimaryBlue,
                                modifier = Modifier.size(20.dp)
                            )
                        }

                        AnimatedVisibility(visible = expanded) {
                            Column {
                                Spacer(modifier = Modifier.height(8.dp))
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = Color(0xFFF0FDF4),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFDCFCE7)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = "Ans: " + item.answer.get(language),
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            color = Color(0xFF166534),
                                            fontSize = 12.sp,
                                            lineHeight = 17.sp
                                        ),
                                        modifier = Modifier.padding(10.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ImportantPointsCard(
    points: List<LocalizedText>,
    language: AppLanguage
) {
    SectionCard(
        title = when (language) {
            AppLanguage.HINDI -> "12. याद रखने योग्य महत्वपूर्ण बिंदु (Important Points)"
            AppLanguage.GUJARATI -> "12. યાદ રાખવાના મહત્વપૂર્ણ મુદ્દા (Important Points)"
            AppLanguage.ENGLISH -> "12. Important Points to Remember"
        },
        titleColor = DarkBlue,
        icon = "⭐",
        backgroundColor = Color(0xFFFFFBEB),
        borderColor = Color(0xFFFDE68A)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            points.forEach { point ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        text = "★",
                        color = Color(0xFFD97706),
                        fontSize = 14.sp,
                        modifier = Modifier.padding(end = 6.dp)
                    )
                    Text(
                        text = point.get(language),
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = Color(0xFF92400E),
                            fontWeight = FontWeight.Medium,
                            fontSize = 12.5.sp,
                            lineHeight = 17.sp
                        ),
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun QuizCalloutCard(
    language: AppLanguage,
    onStartQuiz: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = PrimaryBlue),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("ch2_quiz_callout_card")
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.horizontalGradient(listOf(Color(0xFF0756D9), Color(0xFF1E3A8A))))
                .padding(20.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "🏆",
                    fontSize = 32.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = when (language) {
                        AppLanguage.HINDI -> "प्रैक्टिकल क्विज़: चैप्टर 2"
                        AppLanguage.GUJARATI -> "પ્રેક્ટિકલ ક્વિઝ: પ્રકરણ 2"
                        AppLanguage.ENGLISH -> "Chapter 2 Practical Quiz"
                    },
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        fontSize = 16.sp
                    ),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = when (language) {
                        AppLanguage.HINDI -> "12 यादृच्छिक प्रश्नों के उत्तर दें और अपना स्कोर जानें (पास स्कोर: 10/12)"
                        AppLanguage.GUJARATI -> "12 રેન્ડમ પ્રશ્નોના જવાબો આપો અને સ્કોર ચકાસો (પાસ સ્કોર: 10/12)"
                        AppLanguage.ENGLISH -> "Answer 12 randomized questions to test PC assembly skills (Pass: 10/12)"
                    },
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = Color.White.copy(alpha = 0.9f),
                        fontSize = 12.sp
                    ),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(14.dp))
                Button(
                    onClick = onStartQuiz,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth(0.85f)
                        .height(44.dp)
                        .testTag("start_ch2_quiz_button")
                ) {
                    Text(
                        text = when (language) {
                            AppLanguage.HINDI -> "क्विज़ शुरू करें"
                            AppLanguage.GUJARATI -> "ક્વિઝ શરૂ કરો"
                            AppLanguage.ENGLISH -> "Start Practical Quiz"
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

@Composable
private fun SectionCard(
    title: String,
    titleColor: Color,
    icon: String,
    backgroundColor: Color,
    borderColor: Color,
    content: @Composable () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, borderColor, RoundedCornerShape(16.dp))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = icon, fontSize = 16.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = titleColor,
                        fontSize = 14.5.sp
                    )
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            content()
        }
    }
}

@Composable
private fun PracticalChapter2QuizDialog(
    language: AppLanguage,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val repository = remember(context) {
        val db = LessonDatabase.getInstance(context)
        val prefs = LanguagePreferences.getInstance(context)
        LessonProgressRepository(db.lessonDao(), prefs)
    }

    var quizQuestions by remember { mutableStateOf<List<PracticalQuizQuestion>>(emptyList()) }
    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    var selectedOptionIndex by remember { mutableStateOf<Int?>(null) }
    var hasAnswered by remember { mutableStateOf(false) }
    var correctAnswersCount by remember { mutableIntStateOf(0) }
    var isQuizCompleted by remember { mutableStateOf(false) }
    val userAnswers = remember { mutableStateMapOf<Int, Int>() }
    // Record results for each question: null = unanswered, true = correct, false = incorrect
    val questionResults = remember { mutableStateOf(BooleanArray(PracticalChapter2Quiz.QUIZ_QUESTION_COUNT)) }

    suspend fun loadCycleQuestions(): List<PracticalQuizQuestion> = withContext(Dispatchers.IO) {
        repository.selectPracticalQuestionsForQuiz(
            chapterNumber = 2,
            allQuestions = PracticalChapter2Quiz.questionBank,
            attemptQuestionsCount = PracticalChapter2Quiz.QUIZ_QUESTION_COUNT
        )
    }

    LaunchedEffect(Unit) {
        quizQuestions = loadCycleQuestions()
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .fillMaxSize(0.95f)
                .border(1.dp, Color(0xFFCBD5E1), RoundedCornerShape(20.dp))
                .testTag("practical_ch2_quiz_dialog")
        ) {
            if (quizQuestions.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    androidx.compose.material3.CircularProgressIndicator(color = PrimaryBlue)
                }
            } else if (isQuizCompleted) {
                QuizResultView(
                    score = correctAnswersCount,
                    total = quizQuestions.size,
                    passingScore = PracticalChapter2Quiz.PASSING_SCORE,
                    language = language,
                    questions = quizQuestions,
                    userAnswers = userAnswers,
                    onRetake = {
                        coroutineScope.launch {
                            quizQuestions = loadCycleQuestions()
                            currentQuestionIndex = 0
                            selectedOptionIndex = null
                            hasAnswered = false
                            correctAnswersCount = 0
                            userAnswers.clear()
                            isQuizCompleted = false
                            questionResults.value = BooleanArray(PracticalChapter2Quiz.QUIZ_QUESTION_COUNT)
                        }
                    },
                    onClose = onDismiss
                )
            } else {
                val question = quizQuestions[currentQuestionIndex]
                val progress = (currentQuestionIndex + 1).toFloat() / quizQuestions.size

                Column(modifier = Modifier.fillMaxSize()) {
                    // Header Bar
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Brush.horizontalGradient(listOf(DarkBlue, PrimaryBlue)))
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = "Practical Quiz: Assemble Desktop PC",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    fontSize = 15.sp
                                )
                            )
                            Text(
                                text = "Question ${currentQuestionIndex + 1} of ${quizQuestions.size}",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = Color.White.copy(alpha = 0.85f),
                                    fontSize = 12.sp
                                )
                            )
                        }

                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.2f))
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Close",
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }

                    // Linear Progress Indicator
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFF10B981),
                        trackColor = Color(0xFFE2E8F0)
                    )

                    // Question Progress Indicators (Green tick / Red cross circles)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        for (i in 0 until quizQuestions.size) {
                            val isCurrent = i == currentQuestionIndex
                            val isPast = i < currentQuestionIndex
                            val isCorrectInPast = if (isPast) questionResults.value[i] else false
                            val isAnsweredCurrent = isCurrent && hasAnswered

                            Box(
                                modifier = Modifier
                                    .size(20.dp)
                                    .clip(CircleShape)
                                    .background(
                                        when {
                                            isAnsweredCurrent -> if (selectedOptionIndex == question.correctAnswerIndex) Color(0xFF10B981) else Color(0xFFEF4444)
                                            isPast -> if (isCorrectInPast) Color(0xFF10B981) else Color(0xFFEF4444)
                                            isCurrent -> PrimaryBlue
                                            else -> Color(0xFFE2E8F0)
                                        }
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                if (isPast || (isCurrent && hasAnswered)) {
                                    val passed = if (isCurrent) selectedOptionIndex == question.correctAnswerIndex else isCorrectInPast
                                    Icon(
                                        imageVector = if (passed) Icons.Default.Check else Icons.Default.Close,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(12.dp)
                                    )
                                } else {
                                    Text(
                                        text = "${i + 1}",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = if (isCurrent) Color.White else Color(0xFF64748B),
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                }
                            }
                        }
                    }

                    // Question & Options in scrollable area
                    LazyColumn(
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Question Card
                        item {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = Color(0xFFF1F5F9),
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFCBD5E1)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = question.question.get(language),
                                    style = MaterialTheme.typography.bodyLarge.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.5.sp,
                                        color = PrimaryText,
                                        lineHeight = 21.sp
                                    ),
                                    modifier = Modifier.padding(14.dp)
                                )
                            }
                        }

                        // Options
                        items(question.options.size) { optIndex ->
                            val optionText = question.options[optIndex].get(language)
                            val isSelected = selectedOptionIndex == optIndex
                            val isCorrect = optIndex == question.correctAnswerIndex

                            val backgroundColor = when {
                                !hasAnswered && isSelected -> PrimaryBlue.copy(alpha = 0.1f)
                                hasAnswered && isCorrect -> Color(0xFFD1FAE5) // Green
                                hasAnswered && isSelected && !isCorrect -> Color(0xFFFEE2E2) // Red
                                else -> Color.White
                            }

                            val borderColor = when {
                                !hasAnswered && isSelected -> PrimaryBlue
                                hasAnswered && isCorrect -> Color(0xFF10B981)
                                hasAnswered && isSelected && !isCorrect -> Color(0xFFEF4444)
                                else -> Color(0xFFE2E8F0)
                            }

                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = backgroundColor,
                                border = androidx.compose.foundation.BorderStroke(1.5.dp, borderColor),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable(enabled = !hasAnswered) {
                                        selectedOptionIndex = optIndex
                                        userAnswers[currentQuestionIndex] = optIndex
                                        hasAnswered = true
                                        val correct = optIndex == question.correctAnswerIndex
                                        if (correct) {
                                            correctAnswersCount++
                                        }
                                        questionResults.value[currentQuestionIndex] = correct
                                    }
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(28.dp)
                                            .clip(CircleShape)
                                            .background(
                                                when {
                                                    hasAnswered && isCorrect -> Color(0xFF10B981)
                                                    hasAnswered && isSelected && !isCorrect -> Color(0xFFEF4444)
                                                    isSelected -> PrimaryBlue
                                                    else -> Color(0xFFF1F5F9)
                                                }
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = ('A'.code + optIndex).toChar().toString(),
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                fontWeight = FontWeight.Bold,
                                                color = if (isSelected || (hasAnswered && isCorrect)) Color.White else PrimaryText,
                                                fontSize = 12.sp
                                            )
                                        )
                                    }

                                    Spacer(modifier = Modifier.width(10.dp))

                                    Text(
                                        text = optionText,
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            fontSize = 13.sp,
                                            fontWeight = if (isSelected || (hasAnswered && isCorrect)) FontWeight.Bold else FontWeight.Normal,
                                            color = PrimaryText
                                        ),
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }

                        // Immediate Feedback & Detailed Explanation
                        if (hasAnswered) {
                            item {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (selectedOptionIndex == question.correctAnswerIndex) Color(0xFFECFDF5) else Color(0xFFFFFBEB),
                                    border = androidx.compose.foundation.BorderStroke(
                                        1.dp,
                                        if (selectedOptionIndex == question.correctAnswerIndex) Color(0xFFA7F3D0) else Color(0xFFFDE68A)
                                    ),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                imageVector = if (selectedOptionIndex == question.correctAnswerIndex) Icons.Default.CheckCircle else Icons.Default.Info,
                                                contentDescription = null,
                                                tint = if (selectedOptionIndex == question.correctAnswerIndex) Color(0xFF047857) else Color(0xFFB45309),
                                                modifier = Modifier.size(16.dp)
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(
                                                text = if (selectedOptionIndex == question.correctAnswerIndex) {
                                                    when (language) {
                                                        AppLanguage.HINDI -> "सही उत्तर! (Correct)"
                                                        AppLanguage.GUJARATI -> "સાચો જવાબ! (Correct)"
                                                        AppLanguage.ENGLISH -> "Correct Answer!"
                                                    }
                                                } else {
                                                    when (language) {
                                                        AppLanguage.HINDI -> "स्पष्टीकरण (Explanation)"
                                                        AppLanguage.GUJARATI -> "સમજૂતી (Explanation)"
                                                        AppLanguage.ENGLISH -> "Explanation"
                                                    }
                                                },
                                                style = MaterialTheme.typography.labelMedium.copy(
                                                    fontWeight = FontWeight.Bold,
                                                    color = if (selectedOptionIndex == question.correctAnswerIndex) Color(0xFF047857) else Color(0xFFB45309)
                                                )
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = question.explanation.get(language),
                                            style = MaterialTheme.typography.bodySmall.copy(
                                                fontSize = 12.sp,
                                                color = PrimaryText,
                                                lineHeight = 17.sp
                                            )
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Bottom Navigation Bar
                    Box(modifier = Modifier.padding(16.dp)) {
                        Button(
                            onClick = {
                                if (currentQuestionIndex < quizQuestions.size - 1) {
                                    currentQuestionIndex++
                                    selectedOptionIndex = null
                                    hasAnswered = false
                                } else {
                                    isQuizCompleted = true
                                }
                            },
                            enabled = hasAnswered,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("ch2_quiz_next_button")
                        ) {
                            Text(
                                text = if (currentQuestionIndex < quizQuestions.size - 1) {
                                    when (language) {
                                        AppLanguage.HINDI -> "अगला प्रश्न"
                                        AppLanguage.GUJARATI -> "આગળનો પ્રશ્ન"
                                        AppLanguage.ENGLISH -> "Next Question"
                                    }
                                } else {
                                    when (language) {
                                        AppLanguage.HINDI -> "परिणाम देखें"
                                        AppLanguage.GUJARATI -> "પરિણામ જુઓ"
                                        AppLanguage.ENGLISH -> "View Results"
                                    }
                                },
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun QuizResultView(
    score: Int,
    total: Int,
    passingScore: Int,
    language: AppLanguage,
    questions: List<PracticalQuizQuestion>,
    userAnswers: Map<Int, Int>,
    onRetake: () -> Unit,
    onClose: () -> Unit
) {
    val isPassed = score >= passingScore
    val percentage = (score * 100) / total
    val statusColor = if (isPassed) Color(0xFF059669) else Color(0xFFDC2626)
    val statusBg = if (isPassed) Color(0xFFECFDF5) else Color(0xFFFEF2F2)
    val statusBorder = if (isPassed) Color(0xFF86EFAC) else Color(0xFFFCA5A5)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Status & Score Overview Card
        item {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.5.dp, statusBorder, RoundedCornerShape(18.dp))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .background(statusBg)
                            .border(2.dp, statusBorder, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isPassed) Icons.Default.EmojiEvents else Icons.Default.Warning,
                            contentDescription = null,
                            tint = statusColor,
                            modifier = Modifier.size(42.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = statusBg,
                        border = androidx.compose.foundation.BorderStroke(1.dp, statusBorder)
                    ) {
                        Text(
                            text = if (isPassed) "PASSED" else "NEEDS PRACTICE",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Black,
                                color = statusColor
                            ),
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Practical Chapter 2: Assemble Desktop PC",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = DarkBlue,
                            textAlign = TextAlign.Center
                        )
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // 4 Metric Boxes
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFFF8FAFC),
                        border = androidx.compose.foundation.BorderStroke(1.dp, AppBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("$total", fontWeight = FontWeight.Black, fontSize = 17.sp, color = DarkBlue)
                                Text("Total", style = MaterialTheme.typography.labelSmall, color = SecondaryText)
                            }
                            Box(modifier = Modifier.height(24.dp).width(1.dp).background(Color(0xFFE2E8F0)))
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("$score", fontWeight = FontWeight.Black, fontSize = 17.sp, color = Color(0xFF059669))
                                Text("Correct", style = MaterialTheme.typography.labelSmall, color = SecondaryText)
                            }
                            Box(modifier = Modifier.height(24.dp).width(1.dp).background(Color(0xFFE2E8F0)))
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("${total - score}", fontWeight = FontWeight.Black, fontSize = 17.sp, color = Color(0xFFDC2626))
                                Text("Incorrect", style = MaterialTheme.typography.labelSmall, color = SecondaryText)
                            }
                            Box(modifier = Modifier.height(24.dp).width(1.dp).background(Color(0xFFE2E8F0)))
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("$percentage%", fontWeight = FontWeight.Black, fontSize = 17.sp, color = statusColor)
                                Text("Percentage", style = MaterialTheme.typography.labelSmall, color = SecondaryText)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Passing Criteria: 80% ($passingScore/$total needed)",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = SecondaryText,
                            fontWeight = FontWeight.SemiBold
                        )
                    )
                }
            }
        }

        // Section Header: Detailed Question Review
        item {
            Text(
                text = when (language) {
                    AppLanguage.HINDI -> "विस्तृत प्रश्न एवं उत्तर समीक्षा"
                    AppLanguage.GUJARATI -> "વિગતવાર પ્રશ્ન અને ઉત્તર સમીક્ષા"
                    AppLanguage.ENGLISH -> "Detailed Question & Answer Review"
                },
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = DarkBlue
                )
            )
        }

        // Questions List
        itemsIndexed(questions) { qIdx, question ->
            val userSelected = userAnswers[qIdx]
            val isCorrect = userSelected == question.correctAnswerIndex
            val itemBorder = if (isCorrect) Color(0xFF86EFAC) else Color(0xFFFCA5A5)

            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = androidx.compose.foundation.BorderStroke(1.dp, itemBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(verticalAlignment = Alignment.Top) {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .clip(CircleShape)
                                .background(if (isCorrect) Color(0xFF059669) else Color(0xFFDC2626)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isCorrect) Icons.Default.Check else Icons.Default.Close,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Q${qIdx + 1}. ${question.question.get(language)}",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = DarkBlue,
                                fontSize = 13.5.sp
                            ),
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    val chosenText = userSelected?.let { question.options.getOrNull(it)?.get(language) } ?: "Not Answered"
                    val correctText = question.options[question.correctAnswerIndex].get(language)

                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = if (isCorrect) Color(0xFFECFDF5) else Color(0xFFFEF2F2),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(8.dp)) {
                            Text(
                                text = "Your Answer: $chosenText",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (isCorrect) Color(0xFF059669) else Color(0xFFDC2626),
                                    fontSize = 12.sp
                                )
                            )
                            if (!isCorrect) {
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = "Correct Answer: $correctText",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF059669),
                                        fontSize = 12.sp
                                    )
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Explanation: ${question.explanation.get(language)}",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = SecondaryText,
                            fontSize = 11.5.sp,
                            lineHeight = 16.sp
                        )
                    )
                }
            }
        }

        // Actions: Retake and Back
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onClose,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(46.dp)
                        .testTag("ch2_quiz_done_button")
                ) {
                    Text("Back to Practical", fontWeight = FontWeight.Bold, color = PrimaryBlue)
                }

                Button(
                    onClick = onRetake,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                    modifier = Modifier
                        .weight(1f)
                        .height(46.dp)
                        .testTag("ch2_retake_quiz_button")
                ) {
                    Icon(imageVector = Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Retake Test", fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
    }
}

@Composable
private fun FullscreenImageDialog(
    imagePath: String,
    caption: LocalizedText,
    language: AppLanguage,
    onDismiss: () -> Unit
) {
    PracticalHighQualityImageZoomViewer(
        imagePath = imagePath,
        caption = caption,
        language = language,
        onDismiss = onDismiss
    )
}
