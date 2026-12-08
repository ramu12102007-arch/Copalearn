package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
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
import androidx.compose.foundation.layout.heightIn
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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Help
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AssignmentTurnedIn
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.AlertDialog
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.LanguagePreferences
import com.example.lesson.db.LessonDatabase
import com.example.lesson.model.AppLanguage
import com.example.quiz.data.MainQuizRepository
import com.example.quiz.model.MainQuizAttemptRecord
import com.example.quiz.model.MainQuizQuestion
import com.example.quiz.model.MainQuizSelectionResult
import com.example.quiz.model.MainQuizSubmissionResult
import com.example.quiz.model.MainQuizType
import com.example.quiz.model.formatQuizDuration
import com.example.quiz.ui.FullMockTestHistoryCard
import com.example.quiz.ui.FullMockTestHistoryEmptyCard
import com.example.quiz.ui.MainQuizResultScreen
import com.example.quiz.ui.MainQuizRunnerScreen
import com.example.ui.components.CopaBottomNavigationBar
import com.example.ui.components.CopaNavSection
import com.example.ui.theme.AppBackground
import com.example.ui.theme.AppBorder
import com.example.ui.theme.DarkBlue
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.PrimaryText
import com.example.ui.theme.SecondaryText
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private sealed interface MainQuizScreenState {
    data object Home : MainQuizScreenState
    data class ActiveQuiz(
        val quizType: MainQuizType,
        val questions: List<MainQuizQuestion>
    ) : MainQuizScreenState
    data class Result(
        val submissionResult: MainQuizSubmissionResult
    ) : MainQuizScreenState
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    currentLanguage: AppLanguage,
    onBackClick: () -> Unit,
    onNavigateSection: (CopaNavSection) -> Unit,
    onStartQuiz: (chapterId: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    val languagePreferences = remember(context) {
        LanguagePreferences.getInstance(context)
    }
    val mainQuizRepository = remember(context) {
        val db = LessonDatabase.getInstance(context)
        MainQuizRepository(db.lessonDao())
    }

    // Quiz history is strictly restricted to Full COPA Mock Test only.
    val mockAttempts by mainQuizRepository
        .observeAttemptHistory(MainQuizType.FULL_MOCK_TEST)
        .collectAsStateWithLifecycle(initialValue = emptyList())

    LaunchedEffect(mainQuizRepository) {
        withContext(Dispatchers.IO) {
            mainQuizRepository.clearNonMockAttemptHistory()
        }
    }

    var screenState by remember { mutableStateOf<MainQuizScreenState>(MainQuizScreenState.Home) }
    var isLoadingQuiz by remember { mutableStateOf(false) }
    var insufficientError by remember { mutableStateOf<MainQuizSelectionResult.InsufficientQuestions?>(null) }

    fun handleLanguageChange(newLanguage: AppLanguage) {
        coroutineScope.launch {
            languagePreferences.saveLanguage(newLanguage)
        }
    }

    fun launchMainQuiz(quizType: MainQuizType) {
        if (isLoadingQuiz) return
        isLoadingQuiz = true
        coroutineScope.launch {
            try {
                val selection = withContext(Dispatchers.IO) {
                    mainQuizRepository.selectQuestionsForMainQuiz(quizType)
                }
                when (selection) {
                    is MainQuizSelectionResult.Success -> {
                        screenState = MainQuizScreenState.ActiveQuiz(
                            quizType = quizType,
                            questions = selection.questions
                        )
                    }
                    is MainQuizSelectionResult.InsufficientQuestions -> {
                        insufficientError = selection
                    }
                }
            } finally {
                isLoadingQuiz = false
            }
        }
    }

    // Route to Active Quiz Screen or Result Screen when selected
    when (val state = screenState) {
        is MainQuizScreenState.ActiveQuiz -> {
            MainQuizRunnerScreen(
                quizType = state.quizType,
                questions = state.questions,
                currentLanguage = currentLanguage,
                onLanguageChange = ::handleLanguageChange,
                onSubmitQuiz = { selectedAnswers, elapsedSeconds ->
                    val evaluated = mainQuizRepository.evaluateSubmission(
                        quizType = state.quizType,
                        questions = state.questions,
                        selectedAnswers = selectedAnswers,
                        timeTakenSeconds = elapsedSeconds
                    )
                    if (state.quizType == MainQuizType.FULL_MOCK_TEST) {
                        coroutineScope.launch(Dispatchers.IO) {
                            mainQuizRepository.saveAttemptRecord(evaluated.attemptRecord)
                        }
                    }
                    screenState = MainQuizScreenState.Result(evaluated)
                },
                onExitQuiz = {
                    screenState = MainQuizScreenState.Home
                },
                modifier = modifier
            )
            return
        }

        is MainQuizScreenState.Result -> {
            MainQuizResultScreen(
                result = state.submissionResult,
                currentLanguage = currentLanguage,
                onLanguageChange = ::handleLanguageChange,
                onRetakeQuiz = {
                    launchMainQuiz(state.submissionResult.attemptRecord.quizType)
                },
                onReturnToMainQuiz = {
                    screenState = MainQuizScreenState.Home
                },
                modifier = modifier
            )
            return
        }

        is MainQuizScreenState.Home -> {
            // Render Main QUIZ Home Screen with 3 distinct sections
        }
    }

    BackHandler {
        onBackClick()
    }

    // Clear notice dialog if any question bank has fewer questions than required
    insufficientError?.let { error ->
        AlertDialog(
            onDismissRequest = { insufficientError = null },
            containerColor = Color.White,
            title = {
                Text(
                    text = when (currentLanguage) {
                        AppLanguage.HINDI -> "पर्याप्त प्रश्न उपलब्ध नहीं हैं"
                        AppLanguage.GUJARATI -> "પૂરતા પ્રશ્નો ઉપલબ્ધ નથી"
                        AppLanguage.ENGLISH -> "Not Enough Questions Available"
                    },
                    fontWeight = FontWeight.Bold,
                    color = PrimaryText
                )
            },
            text = {
                Text(
                    text = error.detailMessage.get(currentLanguage),
                    color = SecondaryText
                )
            },
            confirmButton = {
                Button(
                    onClick = { insufficientError = null },
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
                ) {
                    Text(
                        text = when (currentLanguage) {
                            AppLanguage.HINDI -> "ठीक है"
                            AppLanguage.GUJARATI -> "બરાબર"
                            AppLanguage.ENGLISH -> "OK"
                        },
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        )
    }

    val totalMockAttempts = mockAttempts.size
    val statusBarPadding = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("quiz_screen_root"),
        bottomBar = {
            CopaBottomNavigationBar(
                currentSection = CopaNavSection.QUIZ,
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
                .testTag("main_quiz_sections_list"),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            // 1. Curved Blue Header with Language Switcher
            item {
                QuizHeaderSection(
                    statusBarPadding = statusBarPadding,
                    currentLanguage = currentLanguage,
                    onLanguageChange = ::handleLanguageChange,
                    onBackClick = onBackClick
                )
            }

            // 2. Hero Banner
            item {
                Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
                    QuizHeroBanner(
                        currentLanguage = currentLanguage,
                        totalAttempts = totalMockAttempts
                    )
                }
            }

            // 3. Section Heading
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = when (currentLanguage) {
                            AppLanguage.HINDI -> "मुख्य क्विज़ अनुभाग (3 सेक्शन)"
                            AppLanguage.GUJARATI -> "મુખ્ય ક્વિઝ વિભાગો (3 સેક્શન)"
                            AppLanguage.ENGLISH -> "Main Quiz Sections"
                        },
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = DarkBlue,
                            fontSize = 16.sp
                        )
                    )
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = Color(0xFFEFF6FF),
                        border = BorderStroke(1.dp, Color(0xFFBFDBFE))
                    ) {
                        Text(
                            text = when (currentLanguage) {
                                AppLanguage.HINDI -> "यादृच्छिक प्रश्न"
                                AppLanguage.GUJARATI -> "રેન્ડમ પ્રશ્નો"
                                AppLanguage.ENGLISH -> "Randomized"
                            },
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlue,
                                fontSize = 11.sp
                            ),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
            }

            // 4. Card 1: LESSON QUIZ – 50 Questions
            item {
                Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                    MainQuizSectionCard(
                        quizType = MainQuizType.LESSON_QUIZ,
                        currentLanguage = currentLanguage,
                        icon = Icons.AutoMirrored.Filled.MenuBook,
                        accentColor = PrimaryBlue,
                        gradientColors = listOf(DarkBlue, PrimaryBlue),
                        badgeBg = Color(0xFFEFF6FF),
                        description = when (currentLanguage) {
                            AppLanguage.HINDI -> "सभी 16 लेसन अध्यायों से 50 यादृच्छिक सिद्धांत प्रश्न। प्रत्येक प्रयास में नए प्रश्न और शफ़ल विकल्प।"
                            AppLanguage.GUJARATI -> "તમામ 16 લેસન પ્રકરણોમાંથી 50 રેન્ડમ થિયરી પ્રશ્નો. દરેક પ્રયાસમાં નવા પ્રશ્નો અને શફલ વિકલ્પો."
                            AppLanguage.ENGLISH -> "50 randomized theory questions drawn fairly across all 16 Lesson chapters with shuffled options."
                        },
                        attempts = emptyList(),
                        showHistorySummary = false,
                        isLoading = isLoadingQuiz,
                        onStartClick = { launchMainQuiz(MainQuizType.LESSON_QUIZ) }
                    )
                }
            }

            // 5. Card 2: PRACTICAL QUIZ – 50 Questions
            item {
                Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                    MainQuizSectionCard(
                        quizType = MainQuizType.PRACTICAL_QUIZ,
                        currentLanguage = currentLanguage,
                        icon = Icons.Default.Build,
                        accentColor = Color(0xFF0D9488),
                        gradientColors = listOf(Color(0xFF065F46), Color(0xFF0D9488)),
                        badgeBg = Color(0xFFECFDF5),
                        description = when (currentLanguage) {
                            AppLanguage.HINDI -> "सभी 11 प्रैक्टिकल अध्यायों से 50 यादृच्छिक प्रैक्टिकल प्रश्न। लैब, विंडोज, लिनक्स व ऑफिस प्रैक्टिकल का अभ्यास।"
                            AppLanguage.GUJARATI -> "તમામ 11 પ્રેક્ટિકલ પ્રકરણોમાંથી 50 રેન્ડમ પ્રેક્ટિકલ પ્રશ્નો. લેબ, વિન્ડોઝ, લિનક્સ અને ઓફિસનો અભ્યાસ."
                            AppLanguage.ENGLISH -> "50 randomized practical questions distributed fairly across all 11 Practical chapters."
                        },
                        attempts = emptyList(),
                        showHistorySummary = false,
                        isLoading = isLoadingQuiz,
                        onStartClick = { launchMainQuiz(MainQuizType.PRACTICAL_QUIZ) }
                    )
                }
            }

            // 6. Card 3: FULL COPA MOCK TEST – 100 Questions
            item {
                Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                    MainQuizSectionCard(
                        quizType = MainQuizType.FULL_MOCK_TEST,
                        currentLanguage = currentLanguage,
                        icon = Icons.Default.WorkspacePremium,
                        accentColor = Color(0xFF1D4ED8),
                        gradientColors = listOf(Color(0xFF0F2C67), Color(0xFF1D4ED8)),
                        badgeBg = Color(0xFFEEF2FF),
                        description = when (currentLanguage) {
                            AppLanguage.HINDI -> "पूर्ण ITI COPA परीक्षा पैटर्न: 50 लेसन + 50 प्रैक्टिकल प्रश्न एक साथ मिश्रित क्रम में।"
                            AppLanguage.GUJARATI -> "સંપૂર્ણ ITI COPA પરીક્ષા પેટર્ન: 50 લેસન + 50 પ્રેક્ટિકલ પ્રશ્નો એકસાથે મિશ્રિત ક્રમમાં."
                            AppLanguage.ENGLISH -> "Complete ITI COPA exam simulation: 50 Lesson + 50 Practical questions shuffled together in mixed order."
                        },
                        attempts = mockAttempts,
                        showHistorySummary = true,
                        isLoading = isLoadingQuiz,
                        onStartClick = { launchMainQuiz(MainQuizType.FULL_MOCK_TEST) }
                    )
                }
            }

            // 6B. Full COPA Mock Test History Section (Exclusively Full COPA Mock Test)
            item {
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp, vertical = 6.dp)
                        .testTag("quiz_screen_mock_history_header"),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = when (currentLanguage) {
                            AppLanguage.HINDI -> "फुल कोपा मॉक टेस्ट इतिहास"
                            AppLanguage.GUJARATI -> "ફુલ કોપા મોક ટેસ્ટ ઇતિહાસ"
                            AppLanguage.ENGLISH -> "Full COPA Mock Test History"
                        },
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = DarkBlue,
                            fontSize = 15.5.sp
                        )
                    )
                    Text(
                        text = "${mockAttempts.size} ${if (mockAttempts.size == 1) "Attempt" else "Attempts"}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue
                        )
                    )
                }
            }

            if (mockAttempts.isEmpty()) {
                item {
                    Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)) {
                        FullMockTestHistoryEmptyCard(currentLanguage = currentLanguage)
                    }
                }
            } else {
                itemsIndexed(mockAttempts) { index, attempt ->
                    Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 5.dp)) {
                        FullMockTestHistoryCard(
                            attemptNumber = mockAttempts.size - index,
                            attempt = attempt,
                            currentLanguage = currentLanguage
                        )
                    }
                }
            }

            // 7. Helpful Info Footer Note
            item {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = Color.White,
                    border = BorderStroke(1.dp, AppBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            tint = PrimaryBlue,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = when (currentLanguage) {
                                AppLanguage.HINDI -> "नोट: अध्याय-वार क्विज़ प्रत्येक लेसन और प्रैक्टिकल अध्याय के अंदर अलग से उपलब्ध हैं।"
                                AppLanguage.GUJARATI -> "નોંધ: પ્રકરણ-વાર ક્વિઝ દરેક લેસન અને પ્રેક્ટિકલ પ્રકરણની અંદર અલગથી ઉપલબ્ધ છે."
                                AppLanguage.ENGLISH -> "Note: Chapter-wise quizzes remain available inside each Lesson and Practical chapter with separate progress."
                            },
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = SecondaryText,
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
private fun QuizHeaderSection(
    statusBarPadding: Dp,
    currentLanguage: AppLanguage,
    onLanguageChange: (AppLanguage) -> Unit,
    onBackClick: () -> Unit
) {
    var showLanguageMenu by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(126.dp + statusBarPadding)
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
                lineTo(width, height - 24.dp.toPx())
                cubicTo(
                    width * 0.75f, height - 4.dp.toPx(),
                    width * 0.35f, height - 38.dp.toPx(),
                    0f, height - 14.dp.toPx()
                )
                close()
            }
            drawPath(path, brush = gradientBrush)

            val secondaryPath = Path().apply {
                moveTo(0f, height - 18.dp.toPx())
                cubicTo(
                    width * 0.3f, height - 48.dp.toPx(),
                    width * 0.7f, height - 4.dp.toPx(),
                    width, height - 32.dp.toPx()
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
                .padding(top = statusBarPadding + 10.dp, start = 12.dp, end = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBackClick,
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.15f))
                    .testTag("quiz_back_button")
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
                    imageVector = Icons.AutoMirrored.Filled.Help,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            Text(
                text = when (currentLanguage) {
                    AppLanguage.HINDI -> "क्विज़"
                    AppLanguage.GUJARATI -> "ક્વિઝ"
                    AppLanguage.ENGLISH -> "Quiz"
                },
                style = MaterialTheme.typography.titleLarge.copy(
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold
                ),
                color = Color.White
            )

            Spacer(modifier = Modifier.weight(1f))

            // Inline Language Selector
            Box {
                FilledTonalButton(
                    onClick = { showLanguageMenu = true },
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = Color.White.copy(alpha = 0.2f),
                        contentColor = Color.White
                    ),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                    modifier = Modifier.testTag("quiz_home_language_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Language,
                        contentDescription = "Change Language",
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = currentLanguage.nativeName,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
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
private fun QuizHeroBanner(
    currentLanguage: AppLanguage,
    totalAttempts: Int
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(elevation = 5.dp, shape = RoundedCornerShape(22.dp)),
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
                            Color(0xFFFFF7E6)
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
                        text = when (currentLanguage) {
                            AppLanguage.HINDI -> "अपने ज्ञान का परीक्षण करें"
                            AppLanguage.GUJARATI -> "તમારા જ્ઞાનની કસોટી કરો"
                            AppLanguage.ENGLISH -> "Test Your Knowledge"
                        },
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 19.sp
                        ),
                        color = PrimaryText
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = when (currentLanguage) {
                            AppLanguage.HINDI -> "लेसन, प्रैक्टिकल और फुल कोपा मॉक टेस्ट दें"
                            AppLanguage.GUJARATI -> "લેસન, પ્રેક્ટિકલ અને ફુલ કોપા મોક ટેસ્ટ આપો"
                            AppLanguage.ENGLISH -> "Practice Lesson, Practical & Full COPA Mock Tests"
                        },
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium
                        ),
                        color = SecondaryText
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = PrimaryBlue.copy(alpha = 0.1f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = null,
                                tint = PrimaryBlue,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "मॉक टेस्ट प्रयास: $totalAttempts"
                                    AppLanguage.GUJARATI -> "મોક ટેસ્ટ પ્રયાસો: $totalAttempts"
                                    AppLanguage.ENGLISH -> "Mock Test Attempts: $totalAttempts"
                                },
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.5.sp
                                ),
                                color = PrimaryBlue
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.width(10.dp))

                Box(
                    modifier = Modifier
                        .size(84.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(
                            Brush.linearGradient(
                                colors = listOf(Color(0xFFFFF8E1), Color(0xFFFFECB3))
                            )
                        )
                        .border(1.dp, Color(0xFFFFD54F).copy(alpha = 0.6f), RoundedCornerShape(18.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.EmojiEvents,
                            contentDescription = null,
                            tint = Color(0xFFF59E0B),
                            modifier = Modifier.size(42.dp)
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Icon(
                            imageVector = Icons.Default.AssignmentTurnedIn,
                            contentDescription = null,
                            tint = PrimaryBlue,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MainQuizSectionCard(
    quizType: MainQuizType,
    currentLanguage: AppLanguage,
    icon: ImageVector,
    accentColor: Color,
    gradientColors: List<Color>,
    badgeBg: Color,
    description: String,
    attempts: List<MainQuizAttemptRecord>,
    showHistorySummary: Boolean = (quizType == MainQuizType.FULL_MOCK_TEST),
    isLoading: Boolean,
    onStartClick: () -> Unit
) {
    val bestAttempt = remember(attempts, showHistorySummary) {
        if (showHistorySummary) attempts.maxByOrNull { it.correctAnswers } else null
    }
    val latestAttempt = if (showHistorySummary) attempts.firstOrNull() else null

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(elevation = 4.dp, shape = RoundedCornerShape(20.dp))
            .border(1.2.dp, accentColor.copy(alpha = 0.25f), RoundedCornerShape(20.dp))
            .clickable(
                enabled = !isLoading,
                interactionSource = remember { MutableInteractionSource() },
                indication = ripple(bounded = true, color = accentColor.copy(alpha = 0.2f)),
                onClick = onStartClick
            )
            .testTag("main_quiz_card_${quizType.id}"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Top Gradient Accent Header Band
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.horizontalGradient(gradientColors))
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color.White.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(28.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = quizType.shortTitle(currentLanguage),
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White,
                                fontSize = 17.sp
                            )
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = quizType.subtitle(currentLanguage),
                            style = MaterialTheme.typography.labelMedium.copy(
                                color = Color.White.copy(alpha = 0.9f),
                                fontSize = 12.sp
                            )
                        )
                    }

                    // Question Count Pill
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "${quizType.requiredQuestions}",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    color = accentColor,
                                    fontSize = 16.sp
                                )
                            )
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "प्रश्न"
                                    AppLanguage.GUJARATI -> "પ્રશ્નો"
                                    AppLanguage.ENGLISH -> "Qs"
                                },
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = SecondaryText,
                                    fontSize = 10.sp
                                )
                            )
                        }
                    }
                }
            }

            // Card Body
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = PrimaryText,
                        fontSize = 13.sp,
                        lineHeight = 19.sp
                    )
                )

                // Passing Marks Info + Saved Independent Attempt Summary Strip
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = badgeBg,
                    border = BorderStroke(1.dp, accentColor.copy(alpha = 0.18f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 9.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = when (currentLanguage) {
                                AppLanguage.HINDI -> "पासिंग मार्क्स: ${quizType.passingMarksDisplay} (${quizType.passingPercent}%)"
                                AppLanguage.GUJARATI -> "પાસિંગ માર્ક્સ: ${quizType.passingMarksDisplay} (${quizType.passingPercent}%)"
                                AppLanguage.ENGLISH -> "Passing Marks: ${quizType.passingMarksDisplay} (${quizType.passingPercent}%)"
                            },
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = accentColor,
                                fontSize = 11.5.sp
                            )
                        )
                        if (showHistorySummary) {
                            if (bestAttempt != null && latestAttempt != null) {
                                val bestStatusLabel = if (bestAttempt.passed) "PASS" else "FAIL"
                                Text(
                                    text = when (currentLanguage) {
                                        AppLanguage.HINDI -> "सर्वश्रेष्ठ: ${bestAttempt.correctAnswers}/${bestAttempt.totalQuestions} (${bestAttempt.percentage.toInt()}%) • $bestStatusLabel"
                                        AppLanguage.GUJARATI -> "શ્રેષ્ઠ: ${bestAttempt.correctAnswers}/${bestAttempt.totalQuestions} (${bestAttempt.percentage.toInt()}%) • $bestStatusLabel"
                                        AppLanguage.ENGLISH -> "Best: ${bestAttempt.correctAnswers}/${bestAttempt.totalQuestions} (${bestAttempt.percentage.toInt()}%) • $bestStatusLabel"
                                    },
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = DarkBlue
                                    )
                                )
                                Text(
                                    text = when (currentLanguage) {
                                        AppLanguage.HINDI -> "कुल प्रयास: ${attempts.size} • अंतिम समय: ${formatQuizDuration(latestAttempt.timeTakenSeconds)}"
                                        AppLanguage.GUJARATI -> "કુલ પ્રયાસો: ${attempts.size} • છેલ્લો સમય: ${formatQuizDuration(latestAttempt.timeTakenSeconds)}"
                                        AppLanguage.ENGLISH -> "Attempts: ${attempts.size} • Last time: ${formatQuizDuration(latestAttempt.timeTakenSeconds)}"
                                    },
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = SecondaryText,
                                        fontSize = 11.sp
                                    )
                                )
                            } else {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Schedule,
                                        contentDescription = null,
                                        tint = accentColor,
                                        modifier = Modifier.size(15.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = when (currentLanguage) {
                                            AppLanguage.HINDI -> "अभी तक कोई मॉक टेस्ट प्रयास नहीं • अभ्यास शुरू करें"
                                            AppLanguage.GUJARATI -> "હજી સુધી કોઈ મોક ટેસ્ટ પ્રયાસ નથી • પ્રેક્ટિસ શરૂ કરો"
                                            AppLanguage.ENGLISH -> "No mock test attempts yet • Ready to begin"
                                        },
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.SemiBold,
                                            color = DarkBlue
                                        )
                                    )
                                }
                            }
                        } else {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Schedule,
                                    contentDescription = null,
                                    tint = accentColor,
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = when (currentLanguage) {
                                        AppLanguage.HINDI -> "अभ्यास मोड • सबमिट करने पर तुरंत परिणाम देखें"
                                        AppLanguage.GUJARATI -> "પ્રેક્ટિસ મોડ • સબમિટ કર્યા પછી તરત પરિણામ જુઓ"
                                        AppLanguage.ENGLISH -> "Practice Mode • Instant score & review on submit"
                                    },
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.SemiBold,
                                        color = DarkBlue
                                    )
                                )
                            }
                        }
                    }
                }

                // Primary Action Button
                Button(
                    onClick = onStartClick,
                    enabled = !isLoading,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = accentColor),
                    contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag("start_main_quiz_${quizType.id}")
                ) {
                    Text(
                        text = if (showHistorySummary && attempts.isNotEmpty()) {
                            when (currentLanguage) {
                                AppLanguage.HINDI -> "नया प्रयास शुरू करें"
                                AppLanguage.GUJARATI -> "નવો પ્રયાસ શરૂ કરો"
                                AppLanguage.ENGLISH -> "Start New Attempt"
                            }
                        } else {
                            when (currentLanguage) {
                                AppLanguage.HINDI -> "क्विज़ शुरू करें"
                                AppLanguage.GUJARATI -> "ક્વિઝ શરૂ કરો"
                                AppLanguage.ENGLISH -> "Start Quiz"
                            }
                        },
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.5.sp
                        ),
                        color = Color.White,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}
