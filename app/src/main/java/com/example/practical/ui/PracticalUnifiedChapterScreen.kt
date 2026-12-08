package com.example.practical.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.BrokenImage
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Help
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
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
import coil.compose.AsyncImage
import coil.compose.SubcomposeAsyncImage
import coil.request.ImageRequest
import com.example.data.LanguagePreferences
import com.example.lesson.db.LessonDatabase
import com.example.lesson.db.LessonProgressRepository
import com.example.lesson.db.TestAttemptEntity
import com.example.lesson.model.AppLanguage
import com.example.lesson.model.LocalizedText
import com.example.practical.data.PracticalProgressRepository
import com.example.practical.data.PracticalQuizRegistry
import com.example.practical.model.PracticalQuizQuestion
import com.example.practical.model.PracticalTopic
import com.example.practical.model.PracticalVivaQuestion
import com.example.ui.components.UnifiedModernResultScreen
import com.example.ui.components.UnifiedQuestionReviewData
import com.example.ui.theme.AppBackground
import com.example.ui.theme.AppBorder
import com.example.ui.theme.DarkBlue
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.PrimaryText
import com.example.ui.theme.SecondaryBlue
import com.example.ui.theme.SecondaryText
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PracticalUnifiedChapterScreen(
    chapterNumber: Int,
    chapterTitle: LocalizedText,
    chapterSubtitle: LocalizedText,
    topics: List<PracticalTopic>,
    initialTopicId: Int = 1,
    currentLanguage: AppLanguage,
    onBackClick: () -> Unit,
    quizQuestionsProvider: () -> List<PracticalQuizQuestion>,
    passingScore: Int = 10,
    modifier: Modifier = Modifier,
    questionBank: List<PracticalQuizQuestion> = PracticalQuizRegistry.getQuestionBank(chapterNumber),
    quizQuestionCount: Int = PracticalQuizRegistry.getQuizQuestionCount(chapterNumber)
) {
    var activeLanguage by remember { mutableStateOf(currentLanguage) }
    var selectedTopicId by remember { mutableIntStateOf(initialTopicId) }
    val activeTopic = topics.find { it.id == selectedTopicId } ?: topics.first()
    var zoomedImageInfo by remember { mutableStateOf<Pair<String, LocalizedText>?>(null) }

    // Quiz States
    var isQuizActive by remember { mutableStateOf(false) }
    var quizQuestions by remember { mutableStateOf<List<PracticalQuizQuestion>>(emptyList()) }
    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    val userAnswers = remember { mutableStateMapOf<Int, Int>() } // questionIndex -> optionIndex
    var isQuizFinished by remember { mutableStateOf(false) }

    // Confirmation for destructive operations
    var showDestructiveConfirmDialog by remember { mutableStateOf(false) }
    var hasConfirmedDestructiveNotice by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val repository = remember(context) {
        val db = LessonDatabase.getInstance(context)
        val prefs = LanguagePreferences.getInstance(context)
        LessonProgressRepository(db.lessonDao(), prefs)
    }
    val practicalProgressRepository = remember(context) {
        val db = LessonDatabase.getInstance(context)
        PracticalProgressRepository(db.lessonDao())
    }
    var isStartingQuiz by remember { mutableStateOf(false) }

    LaunchedEffect(chapterNumber, selectedTopicId) {
        withContext(Dispatchers.IO) {
            practicalProgressRepository.markPracticalTopicCompleted(chapterNumber, selectedTopicId)
        }
    }

    fun startPracticalQuiz() {
        if (isStartingQuiz) return
        isStartingQuiz = true
        coroutineScope.launch {
            try {
                val selected = withContext(Dispatchers.IO) {
                    if (questionBank.isNotEmpty()) {
                        repository.selectPracticalQuestionsForQuiz(
                            chapterNumber = chapterNumber,
                            allQuestions = questionBank,
                            attemptQuestionsCount = quizQuestionCount
                        )
                    } else {
                        quizQuestionsProvider()
                    }
                }
                quizQuestions = selected
                currentQuestionIndex = 0
                userAnswers.clear()
                isQuizFinished = false
                isQuizActive = true
            } finally {
                isStartingQuiz = false
            }
        }
    }

    BackHandler {
        when {
            zoomedImageInfo != null -> zoomedImageInfo = null
            isQuizFinished -> isQuizFinished = false
            isQuizActive -> isQuizActive = false
            else -> onBackClick()
        }
    }

    // 1. If Quiz Finished -> Show UnifiedModernResultScreen with full Q-by-Q Review!
    if (isQuizFinished) {
        val totalQs = quizQuestions.size
        var correctCount = 0
        quizQuestions.forEachIndexed { idx, q ->
            if (userAnswers[idx] == q.correctAnswerIndex) {
                correctCount++
            }
        }
        val incorrectCount = totalQs - correctCount
        val percentage = if (totalQs > 0) (correctCount.toFloat() / totalQs.toFloat()) * 100f else 0f
        val passed = correctCount >= passingScore

        val reviewList = quizQuestions.mapIndexed { idx, q ->
            UnifiedQuestionReviewData(
                questionNumber = idx + 1,
                questionText = q.question,
                selectedOptionIndex = userAnswers[idx],
                correctOptionIndex = q.correctAnswerIndex,
                options = q.options,
                explanation = q.explanation
            )
        }

        UnifiedModernResultScreen(
            title = chapterTitle,
            categoryName = LocalizedText(
                "Practical Chapter $chapterNumber Test",
                "प्रैक्टिकल अध्याय $chapterNumber टेस्ट",
                "પ્રેક્ટિકલ પ્રકરણ $chapterNumber ટેસ્ટ"
            ),
            totalQuestions = totalQs,
            score = correctCount,
            incorrectCount = incorrectCount,
            percentage = percentage,
            passed = passed,
            passingCriteriaPercent = 80,
            passingRequiredCount = passingScore,
            questions = reviewList,
            currentLanguage = activeLanguage,
            onLanguageChange = { activeLanguage = it },
            onStudyAgain = {
                isQuizFinished = false
                isQuizActive = false
            },
            onRetakeTest = {
                startPracticalQuiz()
            },
            onBack = {
                isQuizFinished = false
                isQuizActive = false
            },
            modifier = modifier
        )
        return
    }

    // 2. If Quiz is Active -> Run Quiz Screen
    if (isQuizActive && quizQuestions.isNotEmpty()) {
        PracticalQuizRunnerScreen(
            chapterNumber = chapterNumber,
            questions = quizQuestions,
            currentIndex = currentQuestionIndex,
            userAnswers = userAnswers,
            currentLanguage = activeLanguage,
            onSelectOption = { qIdx, optIdx ->
                if (!userAnswers.containsKey(qIdx)) {
                    userAnswers[qIdx] = optIdx
                }
            },
            onPrevious = {
                if (currentQuestionIndex > 0) currentQuestionIndex--
            },
            onNext = {
                if (currentQuestionIndex < quizQuestions.size - 1) {
                    currentQuestionIndex++
                }
            },
            onFinish = {
                // Quiz history is restricted exclusively to Full COPA Mock Test;
                // only Practical chapter completion progress is updated when passed.
                var correctCount = 0
                quizQuestions.forEachIndexed { idx, q ->
                    if (userAnswers[idx] == q.correctAnswerIndex) {
                        correctCount++
                    }
                }
                if (correctCount >= passingScore) {
                    coroutineScope.launch(Dispatchers.IO) {
                        practicalProgressRepository.markPracticalChapterCompleted(chapterNumber)
                    }
                }
                isQuizFinished = true
            },
            onClose = { isQuizActive = false },
            modifier = modifier
        )
        return
    }

    // 3. Main Topic Learning Content Screen
    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("practical_unified_chapter_screen"),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "CHAPTER $chapterNumber • TOPIC ${activeTopic.topicNumber}",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = Color.White.copy(alpha = 0.85f),
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp
                            )
                        )
                        Text(
                            text = chapterTitle.get(activeLanguage),
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            ),
                            maxLines = 1
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier.testTag("practical_topic_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                actions = {
                    // Take Test Action Button in TopBar
                    FilledTonalButton(
                        onClick = {
                            startPracticalQuiz()
                        },
                        shape = RoundedCornerShape(20.dp),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = Color.White.copy(alpha = 0.25f),
                            contentColor = Color.White
                        ),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                        modifier = Modifier
                            .padding(end = 8.dp)
                            .testTag("chapter_take_quiz_top_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Quiz,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = when (activeLanguage) {
                                AppLanguage.HINDI -> "क्विज़ दें"
                                AppLanguage.GUJARATI -> "ક્વિઝ આપો"
                                AppLanguage.ENGLISH -> "Take Quiz"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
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
            Surface(
                color = Color.White,
                tonalElevation = 8.dp,
                shadowElevation = 8.dp,
                modifier = Modifier.border(1.dp, AppBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = when (activeLanguage) {
                                AppLanguage.HINDI -> "प्रैक्टिकल अध्याय $chapterNumber क्विज़"
                                AppLanguage.GUJARATI -> "પ્રેક્ટિકલ પ્રકરણ $chapterNumber ક્વિઝ"
                                AppLanguage.ENGLISH -> "Chapter $chapterNumber Practical Quiz"
                            },
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = DarkBlue
                            )
                        )
                        Text(
                            text = when (activeLanguage) {
                                AppLanguage.HINDI -> "12 प्रश्न • 80% (10/12) उत्तीर्ण नियम"
                                AppLanguage.GUJARATI -> "12 પ્રશ્નો • 80% (10/12) પાસિંગ નિયમ"
                                AppLanguage.ENGLISH -> "12 Questions • 80% (10/12) passing"
                            },
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = SecondaryText,
                                fontSize = 11.5.sp
                            )
                        )
                    }

                    Button(
                        onClick = {
                            startPracticalQuiz()
                        },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                        modifier = Modifier.testTag("practical_start_quiz_bottom_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Quiz,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = when (activeLanguage) {
                                AppLanguage.HINDI -> "टेस्ट शुरू करें"
                                AppLanguage.GUJARATI -> "ટેસ્ટ શરૂ કરો"
                                AppLanguage.ENGLISH -> "Start Quiz"
                            },
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        },
        containerColor = AppBackground
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .testTag("practical_topic_content_column"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Horizontal Topics Navigation Row
            item {
                Text(
                    text = when (activeLanguage) {
                        AppLanguage.HINDI -> "अध्याय के सभी विषय (${topics.size})"
                        AppLanguage.GUJARATI -> "પ્રકરણના તમામ વિષયો (${topics.size})"
                        AppLanguage.ENGLISH -> "Chapter Topics (${topics.size})"
                    },
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = DarkBlue
                    )
                )
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(topics) { topic ->
                        val isSelected = topic.id == selectedTopicId
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (isSelected) PrimaryBlue else Color.White,
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (isSelected) PrimaryBlue else AppBorder
                            ),
                            modifier = Modifier
                                .clickable {
                                    selectedTopicId = topic.id
                                    hasConfirmedDestructiveNotice = false
                                }
                                .testTag("topic_tab_${topic.id}")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(22.dp)
                                        .clip(CircleShape)
                                        .background(if (isSelected) Color.White.copy(alpha = 0.25f) else Color(0xFFEFF6FF)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${topic.id}",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = if (isSelected) Color.White else PrimaryBlue,
                                            fontSize = 11.sp
                                        )
                                    )
                                }
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Topic ${topic.id}",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        color = if (isSelected) Color.White else PrimaryText
                                    )
                                )
                            }
                        }
                    }
                }
            }

            // Destructive / System Operation Warning Banner & Confirmation
            if (activeTopic.isDestructiveOperation) {
                item {
                    DestructiveOperationBanner(
                        warning = activeTopic.destructiveWarning ?: LocalizedText(
                            "CRITICAL DATA LOSS & SYSTEM INTEGRITY NOTICE: This practical involves system BIOS, disk formatting, or OS installation. Actual hardware modification is guarded. Safe Interactive Demonstration Mode is active.",
                            "महत्वपूर्ण डेटा हानि और सिस्टम अखंडता सूचना: इस प्रैक्टिकल में BIOS या डिस्क प्रारूपण शामिल है। सुरक्षित प्रदर्शन मोड सक्रिय है।",
                            "ગંભીર ડેટા લોસ ચેતવણી: આ પ્રેક્ટિકલમાં BIOS અને ડિસ્ક ફોર્મેટિંગ સામેલ છે. સેફ ડેમોન્સ્ટ્રેશન મોડ સક્રિય છે."
                        ),
                        language = activeLanguage,
                        hasConfirmed = hasConfirmedDestructiveNotice,
                        onConfirm = { hasConfirmedDestructiveNotice = true }
                    )
                }
            }

            // Topic Header Banner
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, AppBorder, RoundedCornerShape(18.dp))
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = PrimaryBlue
                            ) {
                                Text(
                                    text = "TOPIC ${activeTopic.topicNumber}",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                        fontSize = 10.5.sp
                                    ),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }

                            if (activeTopic.isDestructiveOperation) {
                                Spacer(modifier = Modifier.width(8.dp))
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = Color(0xFFFEF3C7),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFDE68A))
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Security,
                                            contentDescription = null,
                                            tint = Color(0xFFB45309),
                                            modifier = Modifier.size(12.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = "Safe Demonstration Mode",
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                fontWeight = FontWeight.Bold,
                                                color = Color(0xFF92400E),
                                                fontSize = 10.sp
                                            )
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = activeTopic.title.get(activeLanguage),
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = DarkBlue,
                                fontSize = 17.sp,
                                lineHeight = 23.sp
                            )
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = activeTopic.shortDescription.get(activeLanguage),
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = SecondaryText,
                                fontSize = 12.5.sp
                            )
                        )
                    }
                }
            }

            // Aim Card
            item {
                SectionCard(
                    title = when (activeLanguage) {
                        AppLanguage.HINDI -> "1. उद्देश्य (Aim)"
                        AppLanguage.GUJARATI -> "1. હેતુ (Aim)"
                        AppLanguage.ENGLISH -> "1. Aim"
                    },
                    icon = Icons.Default.Assignment,
                    accentColor = PrimaryBlue
                ) {
                    Text(
                        text = activeTopic.aim.get(activeLanguage),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = PrimaryText,
                            lineHeight = 20.sp
                        )
                    )
                }
            }

            // Learning Objectives Card
            item {
                SectionCard(
                    title = when (activeLanguage) {
                        AppLanguage.HINDI -> "2. सीखने के उद्देश्य (Learning Objectives)"
                        AppLanguage.GUJARATI -> "2. શીખવાના હેતુઓ (Learning Objectives)"
                        AppLanguage.ENGLISH -> "2. Learning Objectives"
                    },
                    icon = Icons.Default.Lightbulb,
                    accentColor = Color(0xFF0284C7)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        activeTopic.learningObjectives.forEachIndexed { idx, obj ->
                            Row(verticalAlignment = Alignment.Top) {
                                Box(
                                    modifier = Modifier
                                        .size(20.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFFE0F2FE)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${idx + 1}",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = Color(0xFF0369A1),
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 10.sp
                                        )
                                    )
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = obj.get(activeLanguage),
                                    style = MaterialTheme.typography.bodySmall.copy(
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

            // Requirements / Materials
            item {
                SectionCard(
                    title = when (activeLanguage) {
                        AppLanguage.HINDI -> "3. आवश्यकताएं / सामग्री (Requirements)"
                        AppLanguage.GUJARATI -> "3. જરૂરિયાતો / સાધનસામગ્રી (Requirements)"
                        AppLanguage.ENGLISH -> "3. Requirements / Materials"
                    },
                    icon = Icons.Default.Info,
                    accentColor = Color(0xFF475569)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        activeTopic.requirements.forEach { req ->
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(6.dp)
                                        .clip(CircleShape)
                                        .background(PrimaryBlue)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = req.get(activeLanguage),
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = PrimaryText
                                    )
                                )
                            }
                        }
                    }
                }
            }

            // Introduction Card
            item {
                SectionCard(
                    title = when (activeLanguage) {
                        AppLanguage.HINDI -> "4. परिचय (Introduction)"
                        AppLanguage.GUJARATI -> "4. પરિચય (Introduction)"
                        AppLanguage.ENGLISH -> "4. Introduction"
                    },
                    icon = Icons.Default.Info,
                    accentColor = DarkBlue
                ) {
                    Text(
                        text = activeTopic.introduction.get(activeLanguage),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = PrimaryText,
                            lineHeight = 20.sp
                        )
                    )
                }
            }

            // Detailed Explanation with Sections
            item {
                SectionCard(
                    title = when (activeLanguage) {
                        AppLanguage.HINDI -> "5. विस्तृत व्याख्या (Detailed Explanation)"
                        AppLanguage.GUJARATI -> "5. વિગતવાર સમજૂતી (Detailed Explanation)"
                        AppLanguage.ENGLISH -> "5. Detailed Explanation"
                    },
                    icon = Icons.Default.Assignment,
                    accentColor = PrimaryBlue
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        activeTopic.detailedExplanation.forEachIndexed { secIdx, section ->
                            Column {
                                Text(
                                    text = section.heading.get(activeLanguage),
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = DarkBlue
                                    )
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = section.content.get(activeLanguage),
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = PrimaryText,
                                        lineHeight = 19.sp
                                    )
                                )
                                if (section.imageAssetPath != null && section.imageCaption != null) {
                                    Spacer(modifier = Modifier.height(8.dp))
                                    EducationalImageCard(
                                        imageAssetPath = section.imageAssetPath,
                                        caption = section.imageCaption,
                                        language = activeLanguage,
                                        imageTestTag = "unified_section_image_$secIdx",
                                        onZoomClick = {
                                            zoomedImageInfo = Pair(section.imageAssetPath, section.imageCaption)
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Step-by-Step Procedure Steps
            item {
                SectionCard(
                    title = when (activeLanguage) {
                        AppLanguage.HINDI -> "6. व्यावहारिक प्रक्रिया (Step-by-Step Procedure)"
                        AppLanguage.GUJARATI -> "6. પ્રાયોગિક પદ્ધતિ (Step-by-Step Procedure)"
                        AppLanguage.ENGLISH -> "6. Practical Procedure"
                    },
                    icon = Icons.Default.Assignment,
                    accentColor = Color(0xFF0D9488)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        activeTopic.procedureSteps.forEach { step ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color(0xFFF8FAFC),
                                border = androidx.compose.foundation.BorderStroke(1.dp, AppBorder),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(26.dp)
                                            .clip(CircleShape)
                                            .background(Color(0xFF0D9488)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = "${step.stepNumber}",
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                fontWeight = FontWeight.Bold,
                                                color = Color.White
                                            )
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = step.actionTitle.get(activeLanguage),
                                            style = MaterialTheme.typography.titleSmall.copy(
                                                fontWeight = FontWeight.Bold,
                                                color = DarkBlue,
                                                fontSize = 13.5.sp
                                            )
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = step.description.get(activeLanguage),
                                            style = MaterialTheme.typography.bodySmall.copy(
                                                color = PrimaryText,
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
            }

            // Section 7: Educational Images and Diagrams
            if (activeTopic.imageAssetPath.isNotEmpty()) {
                item {
                    SectionCard(
                        title = when (activeLanguage) {
                            AppLanguage.HINDI -> "7. शैक्षिक चित्र एवं आरेख (Educational Images & Diagrams)"
                            AppLanguage.GUJARATI -> "7. શૈક્ષણિક ચિત્રો અને આકૃતિઓ (Educational Images & Diagrams)"
                            AppLanguage.ENGLISH -> "7. Educational Images and Diagrams"
                        },
                        icon = Icons.Default.Image,
                        accentColor = PrimaryBlue
                    ) {
                        EducationalImageCard(
                            imageAssetPath = activeTopic.imageAssetPath,
                            caption = activeTopic.imageCaption,
                            language = activeLanguage,
                            imageTestTag = "unified_overview_image",
                            onZoomClick = {
                                zoomedImageInfo = Pair(activeTopic.imageAssetPath, activeTopic.imageCaption)
                            }
                        )
                    }
                }
            }

            // Observation Table (if present)
            if (activeTopic.observationTable != null) {
                item {
                    val obs = activeTopic.observationTable!!
                    SectionCard(
                        title = when (activeLanguage) {
                            AppLanguage.HINDI -> "8. अवलोकन तालिका (Observation Table)"
                            AppLanguage.GUJARATI -> "8. અવલોકન કોષ્ટક (Observation Table)"
                            AppLanguage.ENGLISH -> "8. Observation Table"
                        },
                        icon = Icons.Default.Assignment,
                        accentColor = PrimaryBlue
                    ) {
                        Column {
                            Text(
                                text = obs.title.get(activeLanguage),
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = DarkBlue
                                )
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                border = androidx.compose.foundation.BorderStroke(1.dp, AppBorder),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column {
                                    // Headers
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .background(Color(0xFFEFF6FF))
                                            .padding(8.dp)
                                    ) {
                                        obs.headers.forEach { h ->
                                            Text(
                                                text = h.get(activeLanguage),
                                                style = MaterialTheme.typography.labelSmall.copy(
                                                    fontWeight = FontWeight.Bold,
                                                    color = DarkBlue
                                                ),
                                                modifier = Modifier.weight(1f)
                                            )
                                        }
                                    }
                                    // Rows
                                    obs.rows.forEachIndexed { rIdx, row ->
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .background(if (rIdx % 2 == 0) Color.White else Color(0xFFF8FAFC))
                                                .padding(8.dp)
                                        ) {
                                            row.forEach { cell ->
                                                Text(
                                                    text = cell.get(activeLanguage),
                                                    style = MaterialTheme.typography.bodySmall.copy(
                                                        fontSize = 11.5.sp,
                                                        color = PrimaryText
                                                    ),
                                                    modifier = Modifier.weight(1f)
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

            // Safety Precautions
            item {
                SectionCard(
                    title = when (activeLanguage) {
                        AppLanguage.HINDI -> "9. सुरक्षा सावधानियां (Safety Precautions)"
                        AppLanguage.GUJARATI -> "9. સલામતી સાવચેતીઓ (Safety Precautions)"
                        AppLanguage.ENGLISH -> "9. Safety Precautions"
                    },
                    icon = Icons.Default.Security,
                    accentColor = Color(0xFFDC2626)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        activeTopic.precautions.forEach { prec ->
                            Row(verticalAlignment = Alignment.Top) {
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
                                    text = prec.get(activeLanguage),
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = Color(0xFF991B1B),
                                        lineHeight = 17.sp
                                    )
                                )
                            }
                        }
                    }
                }
            }

            // Do's & Don'ts (if available)
            if (activeTopic.dosAndDonts.isNotEmpty()) {
                item {
                    SectionCard(
                        title = when (activeLanguage) {
                            AppLanguage.HINDI -> "9. क्या करें और क्या न करें (Do's & Don'ts)"
                            AppLanguage.GUJARATI -> "9. શું કરવું અને શું ન કરવું (Do's & Don'ts)"
                            AppLanguage.ENGLISH -> "9. Do's & Don'ts"
                        },
                        icon = Icons.Default.CheckCircle,
                        accentColor = Color(0xFF059669)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            activeTopic.dosAndDonts.forEach { (doItem, dontItem) ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    // Do Item
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = Color(0xFFECFDF5),
                                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFA7F3D0)),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(8.dp),
                                            verticalAlignment = Alignment.Top
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Check,
                                                contentDescription = null,
                                                tint = Color(0xFF059669),
                                                modifier = Modifier.size(14.dp)
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(
                                                text = doItem.get(activeLanguage),
                                                style = MaterialTheme.typography.bodySmall.copy(
                                                    color = Color(0xFF065F46),
                                                    fontSize = 11.5.sp
                                                )
                                            )
                                        }
                                    }

                                    // Don't Item
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = Color(0xFFFEF2F2),
                                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFECACA)),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(8.dp),
                                            verticalAlignment = Alignment.Top
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Close,
                                                contentDescription = null,
                                                tint = Color(0xFFDC2626),
                                                modifier = Modifier.size(14.dp)
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(
                                                text = dontItem.get(activeLanguage),
                                                style = MaterialTheme.typography.bodySmall.copy(
                                                    color = Color(0xFF991B1B),
                                                    fontSize = 11.5.sp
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

            // Result Card
            item {
                SectionCard(
                    title = when (activeLanguage) {
                        AppLanguage.HINDI -> "10. परिणाम (Result)"
                        AppLanguage.GUJARATI -> "10. પરિણામ (Result)"
                        AppLanguage.ENGLISH -> "10. Result"
                    },
                    icon = Icons.Default.CheckCircle,
                    accentColor = Color(0xFF059669)
                ) {
                    Text(
                        text = activeTopic.result.get(activeLanguage),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = PrimaryText,
                            lineHeight = 20.sp
                        )
                    )
                }
            }

            // Viva Questions Card
            item {
                SectionCard(
                    title = when (activeLanguage) {
                        AppLanguage.HINDI -> "11. मौखिक प्रश्न और उत्तर (Viva Questions)"
                        AppLanguage.GUJARATI -> "11. મૌખિક પ્રશ્નોત્તરી (Viva Questions)"
                        AppLanguage.ENGLISH -> "11. Viva Questions with Answers"
                    },
                    icon = Icons.Default.Help,
                    accentColor = PrimaryBlue
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        activeTopic.vivaQuestions.forEach { viva ->
                            VivaQuestionItem(viva = viva, language = activeLanguage)
                        }
                    }
                }
            }

            // Important Points to Remember
            item {
                SectionCard(
                    title = when (activeLanguage) {
                        AppLanguage.HINDI -> "12. याद रखने योग्य महत्वपूर्ण बिंदु"
                        AppLanguage.GUJARATI -> "12. યાદ રાખવાના મહત્વપૂર્ણ મુદ્દા"
                        AppLanguage.ENGLISH -> "12. Important Points to Remember"
                    },
                    icon = Icons.Default.Lightbulb,
                    accentColor = DarkBlue
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        activeTopic.importantPoints.forEach { pt ->
                            Row(verticalAlignment = Alignment.Top) {
                                Box(
                                    modifier = Modifier
                                        .size(6.dp)
                                        .clip(CircleShape)
                                        .background(PrimaryBlue)
                                        .padding(top = 4.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = pt.get(activeLanguage),
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = PrimaryText,
                                        lineHeight = 17.sp
                                    )
                                )
                            }
                        }
                    }
                }
            }

            // Bottom Spacing for Action Bar
            item {
                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }

    if (zoomedImageInfo != null) {
        FullscreenImageDialog(
            imagePath = zoomedImageInfo!!.first,
            caption = zoomedImageInfo!!.second,
            language = activeLanguage,
            onDismiss = { zoomedImageInfo = null }
        )
    }
}

@Composable
private fun SectionCard(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    accentColor: Color,
    content: @Composable () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, AppBorder, RoundedCornerShape(16.dp))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(30.dp)
                        .clip(CircleShape)
                        .background(accentColor.copy(alpha = 0.12f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = accentColor,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = DarkBlue,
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
private fun DestructiveOperationBanner(
    warning: LocalizedText,
    language: AppLanguage,
    hasConfirmed: Boolean,
    onConfirm: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFEF2F2)),
        border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFFFCA5A5)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                Icon(
                    imageVector = Icons.Default.Warning,
                    contentDescription = "Warning",
                    tint = Color(0xFFDC2626),
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = when (language) {
                            AppLanguage.HINDI -> "सुरक्षा एवं डेटा हानि चेतावनी"
                            AppLanguage.GUJARATI -> "સુરક્ષા અને ડેટા લોસ ચેતવણી"
                            AppLanguage.ENGLISH -> "Safety & Data-Loss Warning"
                        },
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF991B1B)
                        )
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = warning.get(language),
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = Color(0xFF7F1D1D),
                            fontSize = 12.sp,
                            lineHeight = 17.sp
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Surface(
                shape = RoundedCornerShape(10.dp),
                color = Color.White,
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFECACA)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Security,
                            contentDescription = null,
                            tint = Color(0xFF059669),
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = when (language) {
                                AppLanguage.HINDI -> "सुरक्षित सिमुलेशन मोड सक्रिय है"
                                AppLanguage.GUJARATI -> "સુરક્ષિત સિમ્યુલેશન મોડ ચાલુ છે"
                                AppLanguage.ENGLISH -> "Safe Simulation Mode Active"
                            },
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF065F46)
                            )
                        )
                    }

                    if (!hasConfirmed) {
                        FilledTonalButton(
                            onClick = onConfirm,
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = when (language) {
                                    AppLanguage.HINDI -> "स्वीकारें"
                                    AppLanguage.GUJARATI -> "સ્વીકારો"
                                    AppLanguage.ENGLISH -> "Acknowledge"
                                },
                                fontSize = 11.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun VivaQuestionItem(
    viva: PracticalVivaQuestion,
    language: AppLanguage
) {
    var expanded by remember { mutableStateOf(false) }

    Surface(
        shape = RoundedCornerShape(10.dp),
        color = Color(0xFFF8FAFC),
        border = androidx.compose.foundation.BorderStroke(1.dp, AppBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expanded = !expanded },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Q. ${viva.question.get(language)}",
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = DarkBlue
                    ),
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = null,
                    tint = PrimaryBlue
                )
            }

            AnimatedVisibility(visible = expanded) {
                Column(modifier = Modifier.padding(top = 8.dp)) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0xFFEFF6FF)
                    ) {
                        Text(
                            text = "Ans: ${viva.answer.get(language)}",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = Color(0xFF1E3A8A),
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PracticalQuizRunnerScreen(
    chapterNumber: Int,
    questions: List<PracticalQuizQuestion>,
    currentIndex: Int,
    userAnswers: Map<Int, Int>,
    currentLanguage: AppLanguage,
    onSelectOption: (Int, Int) -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onFinish: () -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    val currentQuestion = questions[currentIndex]
    val selectedOption = userAnswers[currentIndex]
    val hasAnswered = selectedOption != null

    val totalQs = questions.size
    val answeredCount = userAnswers.size
    val progress = (currentIndex + 1).toFloat() / totalQs.toFloat()

    val correctCount = questions.indices.count { idx -> userAnswers[idx] == questions[idx].correctAnswerIndex }
    val wrongCount = questions.indices.count { idx -> userAnswers.containsKey(idx) && userAnswers[idx] != questions[idx].correctAnswerIndex }
    val remainingCount = totalQs - answeredCount

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("practical_quiz_runner_screen"),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Practical Chapter $chapterNumber Quiz",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = Color.White.copy(alpha = 0.85f),
                                fontWeight = FontWeight.SemiBold
                            )
                        )
                        Text(
                            text = "Question ${currentIndex + 1} of $totalQs",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onClose) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = Color.White
                        )
                    }
                },
                actions = {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White.copy(alpha = 0.2f),
                        modifier = Modifier.padding(end = 12.dp)
                    ) {
                        Text(
                            text = "Passing: 80% (10/12)",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            ),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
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
            Surface(
                color = Color.White,
                shadowElevation = 8.dp,
                modifier = Modifier.border(1.dp, AppBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = onPrevious,
                        enabled = currentIndex > 0,
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Previous")
                    }

                    if (currentIndex == totalQs - 1 || answeredCount == totalQs) {
                        Button(
                            onClick = onFinish,
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF059669)),
                            modifier = Modifier.testTag("submit_practical_quiz_button")
                        ) {
                            Text("Submit Test", fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(imageVector = Icons.Default.Check, contentDescription = null, modifier = Modifier.size(16.dp))
                        }
                    } else {
                        Button(
                            onClick = onNext,
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
                        ) {
                            Text("Next")
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(imageVector = Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                        }
                    }
                }
            }
        },
        containerColor = AppBackground
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Linear Progress Bar
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFF38BDF8),
                trackColor = Color(0xFFE2E8F0)
            )

            // Stat counters: Correct (green), Wrong (red), Remaining
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Text(
                    text = "Correct: $correctCount",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF059669)
                    )
                )
                Text(
                    text = "Wrong: $wrongCount",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFDC2626)
                    )
                )
                Text(
                    text = "Remaining: $remainingCount",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = SecondaryText
                    )
                )
            }

            // Question Chips Navigation
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                items(questions.size) { idx ->
                    val isCurrent = idx == currentIndex
                    val ans = userAnswers[idx]
                    val isCorrect = ans != null && ans == questions[idx].correctAnswerIndex
                    val isWrong = ans != null && ans != questions[idx].correctAnswerIndex

                    val chipColor = when {
                        isCurrent -> PrimaryBlue
                        isCorrect -> Color(0xFF059669)
                        isWrong -> Color(0xFFDC2626)
                        else -> Color(0xFFF1F5F9)
                    }
                    val textColor = if (isCurrent || isCorrect || isWrong) Color.White else SecondaryText

                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(chipColor),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${idx + 1}",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = textColor
                            )
                        )
                    }
                }
            }

            // Main Question and Options Area
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Question Card
                item {
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, AppBorder, RoundedCornerShape(16.dp))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "Question ${currentIndex + 1}",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = PrimaryBlue
                                )
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = currentQuestion.question.get(currentLanguage),
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = DarkBlue,
                                    fontSize = 15.sp,
                                    lineHeight = 22.sp
                                )
                            )
                        }
                    }
                }

                // 4 Selectable Option Cards
                items(currentQuestion.options.size) { optIdx ->
                    val optionText = currentQuestion.options[optIdx].get(currentLanguage)
                    val isSelected = selectedOption == optIdx
                    val isCorrectOption = optIdx == currentQuestion.correctAnswerIndex

                    // Option styling: immediate feedback if answered
                    val cardBg = when {
                        hasAnswered && isCorrectOption -> Color(0xFFECFDF5)
                        hasAnswered && isSelected && !isCorrectOption -> Color(0xFFFEF2F2)
                        isSelected -> Color(0xFFEFF6FF)
                        else -> Color.White
                    }

                    val cardBorder = when {
                        hasAnswered && isCorrectOption -> Color(0xFF059669)
                        hasAnswered && isSelected && !isCorrectOption -> Color(0xFFDC2626)
                        isSelected -> PrimaryBlue
                        else -> AppBorder
                    }

                    Card(
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = cardBg),
                        border = androidx.compose.foundation.BorderStroke(1.5.dp, cardBorder),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = !hasAnswered) {
                                onSelectOption(currentIndex, optIdx)
                            }
                            .testTag("practical_option_${optIdx}_q_${currentIndex + 1}")
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(28.dp)
                                    .clip(CircleShape)
                                    .background(cardBorder.copy(alpha = 0.15f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${('A' + optIdx)}",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = if (hasAnswered && isCorrectOption) Color(0xFF059669) else DarkBlue
                                    )
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = optionText,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    color = PrimaryText,
                                    fontWeight = if (isSelected || (hasAnswered && isCorrectOption)) FontWeight.Bold else FontWeight.Normal,
                                    fontSize = 13.5.sp
                                ),
                                modifier = Modifier.weight(1f)
                            )
                            if (hasAnswered && isCorrectOption) {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = "Correct",
                                    tint = Color(0xFF059669),
                                    modifier = Modifier.size(20.dp)
                                )
                            } else if (hasAnswered && isSelected && !isCorrectOption) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Incorrect",
                                    tint = Color(0xFFDC2626),
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }

                // If Answered: Reveal Explanation Immediately!
                if (hasAnswered) {
                    item {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color(0xFFF1F5F9),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Info,
                                    contentDescription = null,
                                    tint = PrimaryBlue,
                                    modifier = Modifier.size(16.dp).padding(top = 1.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Explanation: ${currentQuestion.explanation.get(currentLanguage)}",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = DarkBlue,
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
    }
}

@Composable
private fun EducationalImageCard(
    imageAssetPath: String,
    caption: LocalizedText,
    language: AppLanguage,
    imageTestTag: String? = null,
    onZoomClick: () -> Unit
) {
    val context = LocalContext.current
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
                    .then(if (imageTestTag != null) Modifier.testTag(imageTestTag) else Modifier)
            ) {
                SubcomposeAsyncImage(
                    model = ImageRequest.Builder(context)
                        .data(imageAssetPath)
                        .crossfade(true)
                        .build(),
                    contentDescription = caption.get(language),
                    contentScale = ContentScale.Fit, // Preserves natural aspect ratio, never stretches or crops!
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight()
                        .clip(RoundedCornerShape(topStart = 14.dp, topEnd = 14.dp)),
                    loading = {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(220.dp),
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

