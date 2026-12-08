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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.BrokenImage
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import com.example.data.LanguagePreferences
import com.example.lesson.db.LessonDatabase
import com.example.lesson.db.LessonProgressRepository
import com.example.lesson.db.TestAttemptEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import com.example.lesson.model.AppLanguage
import com.example.lesson.model.LocalizedText
import com.example.practical.data.PracticalChapter1Data
import com.example.practical.data.PracticalChapter1Quiz
import com.example.practical.model.PracticalObservationTable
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
fun PracticalChapter1Screen(
    currentLanguage: AppLanguage,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    initialTopicId: Int = 1
) {
    BackHandler {
        onBackClick()
    }

    var selectedTopicId by remember { mutableIntStateOf(initialTopicId) }
    var showQuizModal by remember { mutableStateOf(false) }
    var zoomedImageInfo by remember { mutableStateOf<Pair<String, LocalizedText>?>(null) }

    val currentTopic = remember(selectedTopicId) {
        PracticalChapter1Data.allTopics.find { it.id == selectedTopicId }
            ?: PracticalChapter1Data.topic1
    }

    val listState = rememberLazyListState()

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("practical_chapter1_screen"),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = PracticalChapter1Data.chapterTitle.get(currentLanguage),
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                fontSize = 17.sp
                            ),
                            maxLines = 1
                        )
                        Text(
                            text = PracticalChapter1Data.chapterSubtitle.get(currentLanguage),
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
                        modifier = Modifier.testTag("practical_chapter1_back_btn")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back to Practicals",
                            tint = Color.White
                        )
                    }
                },
                actions = {
                    Surface(
                        onClick = { showQuizModal = true },
                        shape = RoundedCornerShape(20.dp),
                        color = Color.White.copy(alpha = 0.2f),
                        modifier = Modifier
                            .padding(end = 12.dp)
                            .testTag("take_chapter1_quiz_btn")
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Quiz,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "क्विज़"
                                    AppLanguage.GUJARATI -> "ક્વિઝ"
                                    AppLanguage.ENGLISH -> "Quiz"
                                },
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            )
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Topic Selector Horizontal Chips
            TopicSelectorTabs(
                topics = PracticalChapter1Data.allTopics,
                selectedTopicId = selectedTopicId,
                language = currentLanguage,
                onTopicSelected = { selectedTopicId = it }
            )

            // Topic Educational Content List
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("practical_topic_content_list"),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Topic Header Badge & Title
                item {
                    TopicHeaderCard(
                        topic = currentTopic,
                        language = currentLanguage,
                        onOpenQuiz = { showQuizModal = true }
                    )
                }

                // Section 1: Aim
                item {
                    AimCard(aim = currentTopic.aim, language = currentLanguage)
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
                        introduction = currentTopic.introduction,
                        language = currentLanguage
                    )
                }

                // Section 5: Detailed Explanation
                item {
                    DetailedExplanationCard(
                        sections = currentTopic.detailedExplanation,
                        language = currentLanguage,
                        onZoomImage = { path, cap -> zoomedImageInfo = Pair(path, cap) }
                    )
                }

                // Section 6: Practical Procedure
                item {
                    ProcedureStepsCard(
                        steps = currentTopic.procedureSteps,
                        language = currentLanguage
                    )
                }

                // Section 7: Educational Images and Diagrams (User uploaded image asset)
                item {
                    EducationalImageCard(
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

                // Bottom Action: Take Quiz for Chapter 1
                item {
                    QuizCalloutCard(
                        language = currentLanguage,
                        onStartQuiz = { showQuizModal = true }
                    )
                }
            }
        }
    }

    // Interactive Quiz Dialog Modal
    if (showQuizModal) {
        PracticalQuizDialog(
            language = currentLanguage,
            onDismiss = { showQuizModal = false }
        )
    }

    // Fullscreen Image Zoom Dialog Modal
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
    topics: List<PracticalTopic>,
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
            topics.forEach { topic ->
                val isSelected = topic.id == selectedTopicId
                FilterChip(
                    selected = isSelected,
                    onClick = { onTopicSelected(topic.id) },
                    label = {
                        Text(
                            text = "${topic.topicNumber}: ${topic.title.get(language).substringBefore(" (")}",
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
                    modifier = Modifier.testTag("topic_chip_${topic.id}")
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
                            text = topic.topicNumber.uppercase(),
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            ),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }

                    Text(
                        text = "Practical Chapter 1",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = SecondaryText,
                            fontWeight = FontWeight.SemiBold
                        )
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = topic.title.get(language),
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Black,
                        fontSize = 19.sp,
                        color = PrimaryText
                    )
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = topic.shortDescription.get(language),
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontSize = 13.sp,
                        color = SecondaryText,
                        lineHeight = 18.sp
                    )
                )
            }
        }
    }
}

@Composable
private fun AimCard(aim: LocalizedText, language: AppLanguage) {
    SectionCard(
        title = when (language) {
            AppLanguage.HINDI -> "1. उद्देश्य (Aim)"
            AppLanguage.GUJARATI -> "1. હેતુ (Aim)"
            AppLanguage.ENGLISH -> "1. Aim"
        },
        titleColor = Color(0xFF1D4ED8),
        icon = "🎯",
        backgroundColor = Color(0xFFEFF6FF),
        borderColor = Color(0xFFBFDBFE)
    ) {
        Text(
            text = aim.get(language),
            style = MaterialTheme.typography.bodyMedium.copy(
                fontSize = 14.sp,
                color = PrimaryText,
                lineHeight = 20.sp,
                fontWeight = FontWeight.Medium
            )
        )
    }
}

@Composable
private fun ObjectivesCard(objectives: List<LocalizedText>, language: AppLanguage) {
    SectionCard(
        title = when (language) {
            AppLanguage.HINDI -> "2. सीखने के उद्देश्य (Learning Objectives)"
            AppLanguage.GUJARATI -> "2. શીખવાના ઉદ્દેશ્યો (Learning Objectives)"
            AppLanguage.ENGLISH -> "2. Learning Objectives"
        },
        titleColor = Color(0xFF047857),
        icon = "💡",
        backgroundColor = Color(0xFFECFDF5),
        borderColor = Color(0xFFA7F3D0)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            objectives.forEachIndexed { index, objective ->
                Row(verticalAlignment = Alignment.Top) {
                    Box(
                        modifier = Modifier
                            .size(20.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF10B981).copy(alpha = 0.15f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${index + 1}",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF047857),
                                fontSize = 11.sp
                            )
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = objective.get(language),
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 13.sp,
                            color = PrimaryText,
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
private fun RequirementsCard(requirements: List<LocalizedText>, language: AppLanguage) {
    SectionCard(
        title = when (language) {
            AppLanguage.HINDI -> "3. आवश्यक सामग्री / उपकरण (Requirements / Materials)"
            AppLanguage.GUJARATI -> "3. જરૂરી સાધનો / સામગ્રી (Requirements / Materials)"
            AppLanguage.ENGLISH -> "3. Requirements / Materials"
        },
        titleColor = Color(0xFFB45309),
        icon = "🛠️",
        backgroundColor = Color(0xFFFFFBEB),
        borderColor = Color(0xFFFDE68A)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            requirements.forEach { item ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color.White)
                        .border(1.dp, Color(0xFFFDE68A), RoundedCornerShape(8.dp))
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFD97706))
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = item.get(language),
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = FontWeight.Medium,
                            fontSize = 13.sp,
                            color = PrimaryText
                        )
                    )
                }
            }
        }
    }
}

@Composable
private fun IntroductionCard(introduction: LocalizedText, language: AppLanguage) {
    SectionCard(
        title = when (language) {
            AppLanguage.HINDI -> "4. परिचय (Introduction)"
            AppLanguage.GUJARATI -> "4. પ્રસ્તાવના (Introduction)"
            AppLanguage.ENGLISH -> "4. Introduction"
        },
        titleColor = Color(0xFF4338CA),
        icon = "📖",
        backgroundColor = Color(0xFFEEF2FF),
        borderColor = Color(0xFFC7D2FE)
    ) {
        Text(
            text = introduction.get(language),
            style = MaterialTheme.typography.bodyMedium.copy(
                fontSize = 13.sp,
                color = PrimaryText,
                lineHeight = 20.sp
            )
        )
    }
}

@Composable
private fun DetailedExplanationCard(
    sections: List<com.example.practical.model.PracticalExplanationSection>,
    language: AppLanguage,
    onZoomImage: (String, LocalizedText) -> Unit
) {
    val context = LocalContext.current
    SectionCard(
        title = when (language) {
            AppLanguage.HINDI -> "5. विस्तृत व्याख्या (Detailed Explanation)"
            AppLanguage.GUJARATI -> "5. વિગતવાર સમજૂતી (Detailed Explanation)"
            AppLanguage.ENGLISH -> "5. Detailed Explanation"
        },
        titleColor = DarkBlue,
        icon = "🔍",
        backgroundColor = Color.White,
        borderColor = AppBorder
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            sections.forEachIndexed { index, section ->
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFFF8FAFC),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = section.heading.get(language),
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = DarkBlue,
                                fontSize = 14.sp
                            )
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = section.content.get(language),
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontSize = 13.sp,
                                color = PrimaryText,
                                lineHeight = 19.sp
                            )
                        )
                        if (section.bulletPoints.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(8.dp))
                            section.bulletPoints.forEach { point ->
                                Row(
                                    modifier = Modifier.padding(vertical = 3.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Text(
                                        text = "•",
                                        fontWeight = FontWeight.Bold,
                                        color = PrimaryBlue,
                                        modifier = Modifier.padding(end = 8.dp)
                                    )
                                    Text(
                                        text = point.get(language),
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            fontSize = 12.sp,
                                            color = PrimaryText,
                                            lineHeight = 17.sp
                                        ),
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }

                        if (!section.imageAssetPath.isNullOrBlank() && section.imageCaption != null) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Card(
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(1.dp, Color(0xFFCBD5E1), RoundedCornerShape(12.dp))
                            ) {
                                Column {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable {
                                                onZoomImage(section.imageAssetPath, section.imageCaption)
                                            }
                                            .testTag("ch1_section_image_$index")
                                    ) {
                                        SubcomposeAsyncImage(
                                            model = ImageRequest.Builder(context)
                                                .data(section.imageAssetPath)
                                                .crossfade(true)
                                                .build(),
                                            contentDescription = section.imageCaption.get(language),
                                            contentScale = ContentScale.Fit,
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
                                                        modifier = Modifier.size(30.dp),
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
                                                            modifier = Modifier.size(22.dp)
                                                        )
                                                        Spacer(modifier = Modifier.width(8.dp))
                                                        Text(
                                                            text = when (language) {
                                                                AppLanguage.HINDI -> "छवि लोड करने में त्रुटि"
                                                                AppLanguage.GUJARATI -> "છબી લોડ કરવામાં ભૂલ"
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
        }
    }
}

@Composable
private fun ProcedureStepsCard(
    steps: List<com.example.practical.model.PracticalProcedureStep>,
    language: AppLanguage
) {
    SectionCard(
        title = when (language) {
            AppLanguage.HINDI -> "6. प्रैक्टिकल प्रक्रिया (Practical Procedure)"
            AppLanguage.GUJARATI -> "6. પ્રેક્ટિકલ પ્રક્રિયા (Practical Procedure)"
            AppLanguage.ENGLISH -> "6. Practical Procedure"
        },
        titleColor = PrimaryBlue,
        icon = "📋",
        backgroundColor = Color.White,
        borderColor = AppBorder
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            steps.forEach { step ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFF8FAFC))
                        .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(12.dp))
                        .padding(12.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                            .background(PrimaryBlue),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${step.stepNumber}",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                fontSize = 13.sp
                            )
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = step.actionTitle.get(language),
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = PrimaryText,
                                fontSize = 14.sp
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = step.description.get(language),
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontSize = 12.sp,
                                color = SecondaryText,
                                lineHeight = 18.sp
                            )
                        )
                        if (step.tipOrNote != null) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "💡 ${step.tipOrNote.get(language)}",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontSize = 11.sp,
                                    color = Color(0xFF1D4ED8)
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
private fun EducationalImageCard(
    imageAssetPath: String,
    caption: LocalizedText,
    language: AppLanguage,
    onZoomClick: () -> Unit
) {
    val context = LocalContext.current
    SectionCard(
        title = when (language) {
            AppLanguage.HINDI -> "7. शैक्षिक चित्र एवं आरेख (Educational Images & Diagrams)"
            AppLanguage.GUJARATI -> "7. શૈક્ષણિક ચિત્રો અને આકૃતિઓ (Educational Images & Diagrams)"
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
                        .testTag("ch1_overview_image")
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
                                            AppLanguage.HINDI -> "छवि लोड करने में त्रुटि"
                                            AppLanguage.GUJARATI -> "છબી લોડ કરવામાં ભૂલ"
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

                    // Zoom overlay badge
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

                // Official Caption Bar
                Surface(
                    color = Color(0xFF0F172A),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = caption.get(language),
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                fontSize = 13.sp
                            ),
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(
                            onClick = onZoomClick,
                            modifier = Modifier.size(24.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.ZoomIn,
                                contentDescription = "Zoom",
                                tint = Color(0xFF93C5FD),
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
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
        titleColor = PrimaryBlue,
        icon = "📊",
        backgroundColor = Color.White,
        borderColor = AppBorder
    ) {
        Column {
            Text(
                text = table.title.get(language),
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = DarkBlue,
                    fontSize = 13.sp
                )
            )
            Spacer(modifier = Modifier.height(10.dp))

            // Scrollable Table Container
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .border(1.dp, Color(0xFFCBD5E1), RoundedCornerShape(12.dp))
                    .horizontalScroll(rememberScrollState())
            ) {
                Column {
                    // Header Row
                    Row(
                        modifier = Modifier
                            .background(DarkBlue)
                            .padding(vertical = 10.dp, horizontal = 8.dp)
                    ) {
                        table.headers.forEachIndexed { index, header ->
                            Text(
                                text = header.get(language),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    fontSize = 12.sp
                                ),
                                modifier = Modifier
                                    .width(if (index == 0) 50.dp else 160.dp)
                                    .padding(horizontal = 6.dp),
                                textAlign = if (index == 0) TextAlign.Center else TextAlign.Start
                            )
                        }
                    }

                    // Data Rows
                    table.rows.forEachIndexed { rowIndex, row ->
                        Row(
                            modifier = Modifier
                                .background(if (rowIndex % 2 == 0) Color.White else Color(0xFFF8FAFC))
                                .padding(vertical = 10.dp, horizontal = 8.dp)
                        ) {
                            row.forEachIndexed { colIndex, cell ->
                                Text(
                                    text = cell.get(language),
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontSize = 12.sp,
                                        color = PrimaryText,
                                        lineHeight = 16.sp
                                    ),
                                    modifier = Modifier
                                        .width(if (colIndex == 0) 50.dp else 160.dp)
                                        .padding(horizontal = 6.dp),
                                    textAlign = if (colIndex == 0) TextAlign.Center else TextAlign.Start
                                )
                            }
                        }
                        if (rowIndex < table.rows.size - 1) {
                            HorizontalDivider(color = Color(0xFFE2E8F0), thickness = 1.dp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PrecautionsCard(precautions: List<LocalizedText>, language: AppLanguage) {
    SectionCard(
        title = when (language) {
            AppLanguage.HINDI -> "9. सुरक्षा सावधानियां (Safety Precautions)"
            AppLanguage.GUJARATI -> "9. સલામતી સાવચેતીઓ (Safety Precautions)"
            AppLanguage.ENGLISH -> "9. Safety Precautions"
        },
        titleColor = Color(0xFFDC2626),
        icon = "⚠️",
        backgroundColor = Color(0xFFFEF2F2),
        borderColor = Color(0xFFFECACA)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            precautions.forEach { item ->
                Row(verticalAlignment = Alignment.Top) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = null,
                        tint = Color(0xFFDC2626),
                        modifier = Modifier
                            .size(18.dp)
                            .padding(top = 2.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = item.get(language),
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 13.sp,
                            color = Color(0xFF7F1D1D),
                            lineHeight = 18.sp,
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
private fun ResultCard(result: LocalizedText, language: AppLanguage) {
    SectionCard(
        title = when (language) {
            AppLanguage.HINDI -> "10. परिणाम एवं निष्कर्ष (Result)"
            AppLanguage.GUJARATI -> "10. પરિણામ અને નિષ્કર્ષ (Result)"
            AppLanguage.ENGLISH -> "10. Result"
        },
        titleColor = Color(0xFF047857),
        icon = "✅",
        backgroundColor = Color(0xFFECFDF5),
        borderColor = Color(0xFFA7F3D0)
    ) {
        Text(
            text = result.get(language),
            style = MaterialTheme.typography.bodyMedium.copy(
                fontSize = 13.sp,
                color = Color(0xFF065F46),
                lineHeight = 20.sp,
                fontWeight = FontWeight.Medium
            )
        )
    }
}

@Composable
private fun VivaQuestionsCard(vivaQuestions: List<PracticalVivaQuestion>, language: AppLanguage) {
    val expandedStates = remember { mutableStateMapOf<Int, Boolean>() }

    SectionCard(
        title = when (language) {
            AppLanguage.HINDI -> "11. मौखिक प्रश्नोत्तरी (Viva Questions with Answers)"
            AppLanguage.GUJARATI -> "11. મૌખિક પ્રશ્નોત્તરી (Viva Questions with Answers)"
            AppLanguage.ENGLISH -> "11. Viva Questions with Answers"
        },
        titleColor = DarkBlue,
        icon = "❓",
        backgroundColor = Color.White,
        borderColor = AppBorder
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = when (language) {
                    AppLanguage.HINDI -> "प्रश्नों पर टैप करके सही उत्तर देखें:"
                    AppLanguage.GUJARATI -> "સાચો જવાબ જોવા પ્રશ્ન પર ટેપ કરો:"
                    AppLanguage.ENGLISH -> "Tap each question to reveal the correct answer:"
                },
                style = MaterialTheme.typography.labelSmall.copy(
                    color = SecondaryText,
                    fontSize = 11.sp
                )
            )

            vivaQuestions.forEach { item ->
                val isExpanded = expandedStates[item.id] ?: false
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (isExpanded) Color(0xFFEFF6FF) else Color(0xFFF8FAFC),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        if (isExpanded) Color(0xFFBFDBFE) else Color(0xFFE2E8F0)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { expandedStates[item.id] = !isExpanded }
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                verticalAlignment = Alignment.Top,
                                modifier = Modifier.weight(1f)
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = if (isExpanded) PrimaryBlue else Color(0xFF94A3B8),
                                    modifier = Modifier.size(22.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = "Q${item.id}",
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                color = Color.White,
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = item.question.get(language),
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 13.sp,
                                        color = PrimaryText
                                    )
                                )
                            }
                            Icon(
                                imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                contentDescription = null,
                                tint = if (isExpanded) PrimaryBlue else SecondaryText,
                                modifier = Modifier.size(20.dp)
                            )
                        }

                        AnimatedVisibility(visible = isExpanded) {
                            Column(modifier = Modifier.padding(top = 10.dp, start = 32.dp)) {
                                HorizontalDivider(
                                    color = Color(0xFFBFDBFE),
                                    thickness = 1.dp,
                                    modifier = Modifier.padding(bottom = 8.dp)
                                )
                                Text(
                                    text = "💡 ${item.answer.get(language)}",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontSize = 13.sp,
                                        color = Color(0xFF1E3A8A),
                                        lineHeight = 18.sp,
                                        fontWeight = FontWeight.Medium
                                    )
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
private fun ImportantPointsCard(points: List<LocalizedText>, language: AppLanguage) {
    SectionCard(
        title = when (language) {
            AppLanguage.HINDI -> "12. याद रखने योग्य महत्वपूर्ण बिंदु (Important Points)"
            AppLanguage.GUJARATI -> "12. યાદ રાખવાના મહત્વના મુદ્દા (Important Points)"
            AppLanguage.ENGLISH -> "12. Important Points to Remember"
        },
        titleColor = Color(0xFF7C3AED),
        icon = "⭐",
        backgroundColor = Color(0xFFF5F3FF),
        borderColor = Color(0xFFDDD6FE)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            points.forEach { point ->
                Row(verticalAlignment = Alignment.Top) {
                    Text(
                        text = "★",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF7C3AED),
                        fontSize = 14.sp,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Text(
                        text = point.get(language),
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 13.sp,
                            color = PrimaryText,
                            lineHeight = 18.sp,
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
private fun QuizCalloutCard(language: AppLanguage, onStartQuiz: () -> Unit) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = PrimaryBlue),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("quiz_callout_card")
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(listOf(DarkBlue, PrimaryBlue))
                )
                .padding(20.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Default.EmojiEvents,
                    contentDescription = null,
                    tint = Color(0xFFFBBF24),
                    modifier = Modifier.size(44.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = when (language) {
                        AppLanguage.HINDI -> "प्रैक्टिकल अध्याय 1 क्विज़ टेस्ट"
                        AppLanguage.GUJARATI -> "પ્રેક્ટિકલ પ્રકરણ 1 ક્વિઝ ટેસ્ટ"
                        AppLanguage.ENGLISH -> "Practical Chapter 1 Quiz Test"
                    },
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        fontSize = 17.sp
                    )
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = when (language) {
                        AppLanguage.HINDI -> "12 बहुविकल्पीय प्रश्न • पासिंग स्कोर: 10/12 (80%)"
                        AppLanguage.GUJARATI -> "12 બહુવિકલ્પી પ્રશ્નો • પાસિંગ સ્કોર: 10/12 (80%)"
                        AppLanguage.ENGLISH -> "12 Random MCQs • Passing Score: 10/12 (80%)"
                    },
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = Color.White.copy(alpha = 0.85f),
                        fontSize = 12.sp
                    )
                )
                Spacer(modifier = Modifier.height(14.dp))
                Button(
                    onClick = onStartQuiz,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth(0.8f)
                        .testTag("start_practical_quiz_btn")
                ) {
                    Text(
                        text = when (language) {
                            AppLanguage.HINDI -> "क्विज़ शुरू करें"
                            AppLanguage.GUJARATI -> "ક્વિઝ શરૂ કરો"
                            AppLanguage.ENGLISH -> "Start Practical Quiz"
                        },
                        style = MaterialTheme.typography.titleSmall.copy(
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
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = icon, fontSize = 16.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = titleColor,
                        fontSize = 15.sp
                    )
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            content()
        }
    }
}

@Composable
private fun PracticalQuizDialog(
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

    suspend fun loadCycleQuestions(): List<PracticalQuizQuestion> = withContext(Dispatchers.IO) {
        repository.selectPracticalQuestionsForQuiz(
            chapterNumber = 1,
            allQuestions = PracticalChapter1Quiz.questionBank,
            attemptQuestionsCount = PracticalChapter1Quiz.QUIZ_QUESTION_COUNT
        )
    }

    LaunchedEffect(Unit) {
        quizQuestions = loadCycleQuestions()
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = Color.White,
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .height(680.dp)
                .shadow(16.dp, RoundedCornerShape(24.dp))
                .testTag("practical_quiz_dialog")
        ) {
            if (quizQuestions.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    androidx.compose.material3.CircularProgressIndicator(color = PrimaryBlue)
                }
            } else if (isQuizCompleted) {
                // Quiz Result Summary with Full Q-by-Q Review!
                QuizResultView(
                    score = correctAnswersCount,
                    total = quizQuestions.size,
                    passingScore = PracticalChapter1Quiz.PASSING_SCORE,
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
                                text = "Practical Quiz: Chapter 1",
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

                    // Progress Bar
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFF10B981),
                        trackColor = Color(0xFFE2E8F0)
                    )

                    // Question & Options in scrollable area
                    LazyColumn(
                        modifier = Modifier
                            .weight(1f)
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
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
                                        fontSize = 15.sp,
                                        color = PrimaryText,
                                        lineHeight = 22.sp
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
                                        hasAnswered = true
                                        userAnswers[currentQuestionIndex] = optIndex
                                        if (optIndex == question.correctAnswerIndex) {
                                            correctAnswersCount++
                                        }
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

                        // Explanation Card (Reveals upon answering)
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
                                                        AppLanguage.HINDI -> "व्याख्या (Explanation)"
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

                    // Bottom Bar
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
                                .testTag("quiz_next_button")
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
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp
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
                        text = "Practical Chapter 1: Safe Working Practices",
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
                        .testTag("quiz_done_button")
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
                        .testTag("quiz_retake_button")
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
