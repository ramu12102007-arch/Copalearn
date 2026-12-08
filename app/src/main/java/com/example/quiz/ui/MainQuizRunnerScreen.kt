package com.example.quiz.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Verified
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
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lesson.model.AppLanguage
import com.example.quiz.model.MainQuizQuestion
import com.example.quiz.model.MainQuizSource
import com.example.quiz.model.MainQuizType
import com.example.quiz.model.computeMainQuizLiveScore
import com.example.quiz.model.formatQuizDuration
import com.example.ui.theme.AppBackground
import com.example.ui.theme.AppBorder
import com.example.ui.theme.DarkBlue
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.PrimaryText
import com.example.ui.theme.SecondaryText
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainQuizRunnerScreen(
    quizType: MainQuizType,
    questions: List<MainQuizQuestion>,
    currentLanguage: AppLanguage,
    onLanguageChange: (AppLanguage) -> Unit,
    onSubmitQuiz: (selectedAnswers: Map<Int, Int>, elapsedSeconds: Long) -> Unit,
    onExitQuiz: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (questions.isEmpty()) return

    var currentIndex by remember(questions) { mutableIntStateOf(0) }
    val selectedAnswers = remember(questions) { mutableStateMapOf<Int, Int>() }
    var elapsedSeconds by remember(questions) { mutableLongStateOf(0L) }
    var showSubmitDialog by remember(questions) { mutableStateOf(false) }
    var showExitDialog by remember(questions) { mutableStateOf(false) }
    var showLanguageMenu by remember(questions) { mutableStateOf(false) }

    val navRowState = rememberLazyListState()
    val questionListState = rememberLazyListState()

    // Live elapsed timer
    LaunchedEffect(questions) {
        while (true) {
            delay(1000L)
            elapsedSeconds++
        }
    }

    // Keep question navigator strip centered on current question and reset question scroll to top
    LaunchedEffect(currentIndex) {
        val target = (currentIndex - 2).coerceAtLeast(0)
        navRowState.animateScrollToItem(target)
        questionListState.scrollToItem(0)
    }

    BackHandler {
        showExitDialog = true
    }

    val liveScore = computeMainQuizLiveScore(questions, selectedAnswers)
    val totalQuestions = liveScore.totalQuestions
    val passingMarks = quizType.passingMarksFor(totalQuestions)
    val passingMarksText = "$passingMarks/$totalQuestions"
    val safeIndex = currentIndex.coerceIn(0, totalQuestions - 1)
    val currentQuestion = questions[safeIndex]
    val attemptedCount = liveScore.attemptedQuestions
    val correctCount = liveScore.correctAnswers
    val wrongCount = liveScore.wrongAnswers
    val unattemptedCount = liveScore.remainingQuestions
    val selectedForCurrent = selectedAnswers[safeIndex]
    val hasAnsweredCurrent = selectedForCurrent != null
    val isCurrentCorrect = hasAnsweredCurrent && selectedForCurrent == currentQuestion.correctOptionIndex
    val progressFraction = (safeIndex + 1).toFloat() / totalQuestions.toFloat()
    val isLastQuestion = safeIndex == totalQuestions - 1

    val headerGradient = when (quizType) {
        MainQuizType.LESSON_QUIZ -> listOf(DarkBlue, PrimaryBlue)
        MainQuizType.PRACTICAL_QUIZ -> listOf(Color(0xFF065F46), Color(0xFF0D9488))
        MainQuizType.FULL_MOCK_TEST -> listOf(Color(0xFF0F2C67), Color(0xFF1D4ED8))
    }

    // Exit Confirmation Dialog
    if (showExitDialog) {
        AlertDialog(
            onDismissRequest = { showExitDialog = false },
            containerColor = Color.White,
            title = {
                Text(
                    text = when (currentLanguage) {
                        AppLanguage.HINDI -> "क्विज़ से बाहर निकलें?"
                        AppLanguage.GUJARATI -> "ક્વિઝમાંથી બહાર નીકળવું છે?"
                        AppLanguage.ENGLISH -> "Exit Quiz?"
                    },
                    fontWeight = FontWeight.Bold,
                    color = PrimaryText
                )
            },
            text = {
                Text(
                    text = when (currentLanguage) {
                        AppLanguage.HINDI -> "यदि आप अभी बाहर निकलते हैं, तो आपका वर्तमान प्रयास सहेजा नहीं जाएगा। क्या आप जारी रखना चाहते हैं?"
                        AppLanguage.GUJARATI -> "જો તમે હમણાં બહાર નીકળશો તો તમારો હાલનો પ્રયાસ સેવ થશે નહીં. શું તમે બહાર નીકળવા માંગો છો?"
                        AppLanguage.ENGLISH -> "If you exit now, your current quiz progress will not be saved. Are you sure you want to exit?"
                    },
                    color = SecondaryText
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showExitDialog = false
                        onExitQuiz()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFDC2626)),
                    modifier = Modifier.testTag("main_quiz_confirm_exit_button")
                ) {
                    Text(
                        text = when (currentLanguage) {
                            AppLanguage.HINDI -> "बाहर निकलें"
                            AppLanguage.GUJARATI -> "બહાર નીકળો"
                            AppLanguage.ENGLISH -> "Exit"
                        },
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showExitDialog = false },
                    modifier = Modifier.testTag("main_quiz_cancel_exit_button")
                ) {
                    Text(
                        text = when (currentLanguage) {
                            AppLanguage.HINDI -> "क्विज़ जारी रखें"
                            AppLanguage.GUJARATI -> "ક્વિઝ ચાલુ રાખો"
                            AppLanguage.ENGLISH -> "Continue Quiz"
                        },
                        color = PrimaryBlue,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        )
    }

    // Final Submit Confirmation Dialog
    if (showSubmitDialog) {
        AlertDialog(
            onDismissRequest = { showSubmitDialog = false },
            containerColor = Color.White,
            title = {
                Text(
                    text = when (currentLanguage) {
                        AppLanguage.HINDI -> "टेस्ट सबमिट करें?"
                        AppLanguage.GUJARATI -> "ટેસ્ટ સબમિટ કરવી છે?"
                        AppLanguage.ENGLISH -> "Submit Test?"
                    },
                    fontWeight = FontWeight.Bold,
                    color = PrimaryText
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = when (currentLanguage) {
                            AppLanguage.HINDI -> "आपने $totalQuestions में से $attemptedCount प्रश्नों के उत्तर दिए हैं।"
                            AppLanguage.GUJARATI -> "તમે $totalQuestions માંથી $attemptedCount પ્રશ્નોના ઉત્તર આપ્યા છે."
                            AppLanguage.ENGLISH -> "You have attempted $attemptedCount out of $totalQuestions questions."
                        },
                        color = PrimaryText,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = when (currentLanguage) {
                            AppLanguage.HINDI -> "सही: $correctCount • गलत: $wrongCount • लाइव स्कोर: ${liveScore.liveScoreDisplay}"
                            AppLanguage.GUJARATI -> "સાચા: $correctCount • ખોટા: $wrongCount • લાઇવ સ્કોર: ${liveScore.liveScoreDisplay}"
                            AppLanguage.ENGLISH -> "Correct: $correctCount • Wrong: $wrongCount • Live Score: ${liveScore.liveScoreDisplay}"
                        },
                        color = DarkBlue,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                    Text(
                        text = when (currentLanguage) {
                            AppLanguage.HINDI -> "पासिंग मार्क्स: $passingMarksText (${quizType.passingPercent}%)"
                            AppLanguage.GUJARATI -> "પાસિંગ માર્ક્સ: $passingMarksText (${quizType.passingPercent}%)"
                            AppLanguage.ENGLISH -> "Passing Marks: $passingMarksText (${quizType.passingPercent}%)"
                        },
                        color = PrimaryBlue,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 12.5.sp
                    )
                    if (unattemptedCount > 0) {
                        Text(
                            text = when (currentLanguage) {
                                AppLanguage.HINDI -> "$unattemptedCount प्रश्न अभी अनुत्तरित (Remaining) हैं।"
                                AppLanguage.GUJARATI -> "$unattemptedCount પ્રશ્નો હજી બાકી (Remaining) છે."
                                AppLanguage.ENGLISH -> "$unattemptedCount question(s) are still unattempted."
                            },
                            color = Color(0xFFB45309),
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Text(
                        text = when (currentLanguage) {
                            AppLanguage.HINDI -> "समय: ${formatQuizDuration(elapsedSeconds)} • क्या आप अंतिम परिणाम देखना चाहते हैं?"
                            AppLanguage.GUJARATI -> "સમય: ${formatQuizDuration(elapsedSeconds)} • શું તમે અંતિમ પરિણામ જોવા માંગો છો?"
                            AppLanguage.ENGLISH -> "Time elapsed: ${formatQuizDuration(elapsedSeconds)} • Submit now to view your final result and review?"
                        },
                        color = SecondaryText,
                        fontSize = 13.sp
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        showSubmitDialog = false
                        onSubmitQuiz(selectedAnswers.toMap(), elapsedSeconds)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF059669)),
                    modifier = Modifier.testTag("main_quiz_confirm_submit_button")
                ) {
                    Text(
                        text = when (currentLanguage) {
                            AppLanguage.HINDI -> "हाँ, सबमिट करें"
                            AppLanguage.GUJARATI -> "હા, સબમિટ કરો"
                            AppLanguage.ENGLISH -> "Submit Test"
                        },
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showSubmitDialog = false },
                    modifier = Modifier.testTag("main_quiz_cancel_submit_button")
                ) {
                    Text(
                        text = when (currentLanguage) {
                            AppLanguage.HINDI -> "वापस जाएं"
                            AppLanguage.GUJARATI -> "પાછા જાઓ"
                            AppLanguage.ENGLISH -> "Review Questions"
                        },
                        color = PrimaryBlue,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        )
    }

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("main_quiz_runner_screen_${quizType.id}"),
        containerColor = AppBackground,
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.horizontalGradient(headerGradient))
            ) {
                TopAppBar(
                    title = {
                        Column {
                            Text(
                                text = quizType.shortTitle(currentLanguage),
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    fontSize = 16.sp
                                ),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "प्रश्न ${safeIndex + 1} / $totalQuestions"
                                    AppLanguage.GUJARATI -> "પ્રશ્ન ${safeIndex + 1} / $totalQuestions"
                                    AppLanguage.ENGLISH -> "Question ${safeIndex + 1} of $totalQuestions"
                                },
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = Color.White.copy(alpha = 0.9f),
                                    fontSize = 12.sp
                                )
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(
                            onClick = { showExitDialog = true },
                            modifier = Modifier.testTag("main_quiz_exit_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Exit Quiz",
                                tint = Color.White
                            )
                        }
                    },
                    actions = {
                        // Timer Pill
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = Color.White.copy(alpha = 0.2f),
                            modifier = Modifier.padding(end = 6.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Schedule,
                                    contentDescription = "Elapsed Time",
                                    tint = Color.White,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = formatQuizDuration(elapsedSeconds),
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                            }
                        }

                        // Language Switcher
                        Box {
                            FilledTonalButton(
                                onClick = { showLanguageMenu = true },
                                shape = RoundedCornerShape(16.dp),
                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                                colors = ButtonDefaults.filledTonalButtonColors(
                                    containerColor = Color.White.copy(alpha = 0.2f),
                                    contentColor = Color.White
                                ),
                                modifier = Modifier
                                    .padding(end = 8.dp)
                                    .testTag("main_quiz_language_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Language,
                                    contentDescription = "Change Language",
                                    tint = Color.White,
                                    modifier = Modifier.size(15.dp)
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
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Transparent,
                        titleContentColor = Color.White,
                        navigationIconContentColor = Color.White
                    )
                )
            }
        },
        bottomBar = {
            Surface(
                color = Color.White,
                shadowElevation = 8.dp,
                border = BorderStroke(1.dp, AppBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = { if (safeIndex > 0) currentIndex = safeIndex - 1 },
                        enabled = safeIndex > 0,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(
                            1.5.dp,
                            if (safeIndex > 0) PrimaryBlue else Color(0xFFCBD5E1)
                        ),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("main_quiz_prev_button")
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
                                AppLanguage.GUJARATI -> "પાછળ"
                                AppLanguage.ENGLISH -> "Previous"
                            },
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 13.sp
                        )
                    }

                    // Always-accessible Submit Test button in center/right
                    Button(
                        onClick = { showSubmitDialog = true },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isLastQuestion) Color(0xFF059669) else Color(0xFF0F766E)
                        ),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("main_quiz_submit_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(5.dp))
                        Text(
                            text = when (currentLanguage) {
                                AppLanguage.HINDI -> "टेस्ट सबमिट करें"
                                AppLanguage.GUJARATI -> "ટેસ્ટ સબમિટ કરો"
                                AppLanguage.ENGLISH -> "Submit Test"
                            },
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            fontSize = 13.sp,
                            maxLines = 1
                        )
                    }

                    if (!isLastQuestion) {
                        Button(
                            onClick = { currentIndex = safeIndex + 1 },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("main_quiz_next_button")
                        ) {
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "अगला"
                                    AppLanguage.GUJARATI -> "આગળ"
                                    AppLanguage.ENGLISH -> "Next"
                                },
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White,
                                fontSize = 13.sp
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Top Progress Bar
            LinearProgressIndicator(
                progress = { progressFraction },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(5.dp),
                color = PrimaryBlue,
                trackColor = Color(0xFFDBEAFE)
            )

            // Live Score & Progress Dashboard (Total, Attempted, Remaining, Correct, Wrong, Score)
            Surface(
                color = Color.White,
                border = BorderStroke(1.dp, AppBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("main_quiz_live_score_panel")
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    // Row 1: Total, Attempted, Remaining
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        LiveStatChip(
                            text = when (currentLanguage) {
                                AppLanguage.HINDI -> "कुल: $totalQuestions"
                                AppLanguage.GUJARATI -> "કુલ: $totalQuestions"
                                AppLanguage.ENGLISH -> "Total: $totalQuestions"
                            },
                            bgColor = Color(0xFFF1F5F9),
                            borderColor = Color(0xFFCBD5E1),
                            textColor = DarkBlue,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("main_quiz_live_total")
                        )
                        LiveStatChip(
                            text = when (currentLanguage) {
                                AppLanguage.HINDI -> "प्रयास: $attemptedCount"
                                AppLanguage.GUJARATI -> "પ્રયાસ: $attemptedCount"
                                AppLanguage.ENGLISH -> "Attempted: $attemptedCount"
                            },
                            bgColor = Color(0xFFEFF6FF),
                            borderColor = Color(0xFFBFDBFE),
                            textColor = PrimaryBlue,
                            modifier = Modifier
                                .weight(1.15f)
                                .testTag("main_quiz_live_attempted")
                        )
                        LiveStatChip(
                            text = when (currentLanguage) {
                                AppLanguage.HINDI -> "शेष: $unattemptedCount"
                                AppLanguage.GUJARATI -> "બાકી: $unattemptedCount"
                                AppLanguage.ENGLISH -> "Remaining: $unattemptedCount"
                            },
                            bgColor = Color(0xFFF8FAFC),
                            borderColor = AppBorder,
                            textColor = SecondaryText,
                            modifier = Modifier
                                .weight(1.15f)
                                .testTag("main_quiz_live_remaining")
                        )
                    }

                    // Row 2: Correct, Wrong
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        LiveStatChip(
                            text = when (currentLanguage) {
                                AppLanguage.HINDI -> "सही उत्तर: $correctCount"
                                AppLanguage.GUJARATI -> "સાચા જવાબ: $correctCount"
                                AppLanguage.ENGLISH -> "Correct: $correctCount"
                            },
                            bgColor = Color(0xFFECFDF5),
                            borderColor = Color(0xFF86EFAC),
                            textColor = Color(0xFF15803D),
                            icon = Icons.Default.CheckCircle,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("main_quiz_live_correct")
                        )
                        LiveStatChip(
                            text = when (currentLanguage) {
                                AppLanguage.HINDI -> "गलत उत्तर: $wrongCount"
                                AppLanguage.GUJARATI -> "ખોટા જવાબ: $wrongCount"
                                AppLanguage.ENGLISH -> "Wrong: $wrongCount"
                            },
                            bgColor = Color(0xFFFEF2F2),
                            borderColor = Color(0xFFFCA5A5),
                            textColor = Color(0xFFDC2626),
                            icon = Icons.Default.Cancel,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("main_quiz_live_wrong")
                        )
                    }

                    // Row 3: Live Score (Correct / Total) & Fixed Passing Marks (30/50 or 60/100)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        LiveStatChip(
                            text = when (currentLanguage) {
                                AppLanguage.HINDI -> "लाइव स्कोर: ${liveScore.liveScoreDisplay}"
                                AppLanguage.GUJARATI -> "લાઇવ સ્કોર: ${liveScore.liveScoreDisplay}"
                                AppLanguage.ENGLISH -> "Live Score: ${liveScore.liveScoreDisplay}"
                            },
                            bgColor = Color(0xFFE0F2FE),
                            borderColor = Color(0xFF7DD3FC),
                            textColor = DarkBlue,
                            icon = Icons.Default.EmojiEvents,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("main_quiz_live_score")
                        )
                        LiveStatChip(
                            text = when (currentLanguage) {
                                AppLanguage.HINDI -> "पासिंग मार्क्स: $passingMarksText"
                                AppLanguage.GUJARATI -> "પાસિંગ માર્ક્સ: $passingMarksText"
                                AppLanguage.ENGLISH -> "Passing Marks: $passingMarksText"
                            },
                            bgColor = Color(0xFFEFF6FF),
                            borderColor = Color(0xFF93C5FD),
                            textColor = PrimaryBlue,
                            icon = Icons.Default.Verified,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("main_quiz_live_passing_marks")
                        )
                    }
                }
            }

            // Question Navigator Strip (Green = Correct, Red = Wrong, Blue = Current, White = Unanswered)
            LazyRow(
                state = navRowState,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFF8FAFC))
                    .padding(vertical = 6.dp),
                contentPadding = PaddingValues(horizontal = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(totalQuestions) { idx ->
                    val isCurrent = idx == safeIndex
                    val chosen = selectedAnswers[idx]
                    val isAnswered = chosen != null
                    val isChipCorrect = isAnswered && chosen == questions[idx].correctOptionIndex

                    val bgColor = when {
                        isCurrent -> PrimaryBlue
                        isAnswered && isChipCorrect -> Color(0xFFDCFCE7)
                        isAnswered && !isChipCorrect -> Color(0xFFFEE2E2)
                        else -> Color.White
                    }
                    val borderColor = when {
                        isCurrent && isAnswered && isChipCorrect -> Color(0xFF16A34A)
                        isCurrent && isAnswered && !isChipCorrect -> Color(0xFFDC2626)
                        isCurrent -> PrimaryBlue
                        isAnswered && isChipCorrect -> Color(0xFF16A34A)
                        isAnswered && !isChipCorrect -> Color(0xFFDC2626)
                        else -> AppBorder
                    }
                    val textColor = when {
                        isCurrent -> Color.White
                        isAnswered && isChipCorrect -> Color(0xFF15803D)
                        isAnswered && !isChipCorrect -> Color(0xFFDC2626)
                        else -> SecondaryText
                    }

                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(bgColor)
                            .border(if (isCurrent) 2.dp else 1.5.dp, borderColor, CircleShape)
                            .clickable { currentIndex = idx }
                            .testTag("main_quiz_q_chip_${idx + 1}"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${idx + 1}",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = textColor,
                                fontSize = 11.5.sp
                            )
                        )
                    }
                }
            }

            // Scrollable Question + Spaced Answer Options
            LazyColumn(
                state = questionListState,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
                    .testTag("main_quiz_question_content_list"),
                contentPadding = PaddingValues(top = 10.dp, bottom = 20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Question Card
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
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Question number pill
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = Color(0xFFEFF6FF),
                                    border = BorderStroke(1.dp, Color(0xFFBFDBFE))
                                ) {
                                    Text(
                                        text = when (currentLanguage) {
                                            AppLanguage.HINDI -> "प्रश्न ${safeIndex + 1}"
                                            AppLanguage.GUJARATI -> "પ્રશ્ન ${safeIndex + 1}"
                                            AppLanguage.ENGLISH -> "Question ${safeIndex + 1}"
                                        },
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = PrimaryBlue
                                        ),
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }

                                // Source & Chapter Tag (shows Lesson/Practical + Ch # internally preserved)
                                val isLesson = currentQuestion.source == MainQuizSource.LESSON
                                val sourceColor = if (isLesson) PrimaryBlue else Color(0xFF059669)
                                val sourceBg = if (isLesson) Color(0xFFEFF6FF) else Color(0xFFECFDF5)
                                val sourceLabel = if (isLesson) {
                                    when (currentLanguage) {
                                        AppLanguage.HINDI -> "लेसन • अ.${currentQuestion.chapterNumber}"
                                        AppLanguage.GUJARATI -> "લેસન • પ્ર.${currentQuestion.chapterNumber}"
                                        AppLanguage.ENGLISH -> "Lesson • Ch ${currentQuestion.chapterNumber}"
                                    }
                                } else {
                                    when (currentLanguage) {
                                        AppLanguage.HINDI -> "प्रैक्टिकल • अ.${currentQuestion.chapterNumber}"
                                        AppLanguage.GUJARATI -> "પ્રેક્ટિકલ • પ્ર.${currentQuestion.chapterNumber}"
                                        AppLanguage.ENGLISH -> "Practical • Ch ${currentQuestion.chapterNumber}"
                                    }
                                }
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = sourceBg
                                ) {
                                    Text(
                                        text = sourceLabel,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.SemiBold,
                                            color = sourceColor,
                                            fontSize = 11.sp
                                        ),
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            Text(
                                text = currentQuestion.questionText.get(currentLanguage),
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = DarkBlue,
                                    fontSize = 16.sp,
                                    lineHeight = 24.sp
                                ),
                                modifier = Modifier.testTag("main_quiz_question_text")
                            )
                        }
                    }
                }

                // Clearly Separated Answer Options (A, B, C, D) with Instant Live Feedback & Lock
                items(currentQuestion.options.size) { optIdx ->
                    val optionText = currentQuestion.options[optIdx].get(currentLanguage)
                    val isSelected = selectedForCurrent == optIdx
                    val isCorrectOption = optIdx == currentQuestion.correctOptionIndex
                    val optionLetter = ('A' + optIdx).toString()

                    val containerBg = when {
                        !hasAnsweredCurrent -> Color.White
                        isCorrectOption -> Color(0xFFDCFCE7)
                        isSelected -> Color(0xFFFEE2E2)
                        else -> Color(0xFFF8FAFC)
                    }
                    val borderColor = when {
                        !hasAnsweredCurrent -> AppBorder
                        isCorrectOption -> Color(0xFF16A34A)
                        isSelected -> Color(0xFFDC2626)
                        else -> AppBorder
                    }
                    val badgeBg = when {
                        !hasAnsweredCurrent -> Color(0xFFF1F5F9)
                        isCorrectOption -> Color(0xFF16A34A)
                        isSelected -> Color(0xFFDC2626)
                        else -> Color(0xFFE2E8F0)
                    }
                    val badgeText = when {
                        !hasAnsweredCurrent -> DarkBlue
                        isCorrectOption || isSelected -> Color.White
                        else -> SecondaryText
                    }
                    val optionTextColor = when {
                        !hasAnsweredCurrent -> PrimaryText
                        isCorrectOption -> Color(0xFF14532D)
                        isSelected -> Color(0xFF991B1B)
                        else -> SecondaryText
                    }

                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = containerBg),
                        border = BorderStroke(
                            if (hasAnsweredCurrent && (isCorrectOption || isSelected)) 2.dp else 1.dp,
                            borderColor
                        ),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = if (hasAnsweredCurrent && (isCorrectOption || isSelected)) 3.dp else 1.dp
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 58.dp)
                            .clickable(enabled = !hasAnsweredCurrent) {
                                // Lock answer on first selection to prevent accidental re-selection or double scoring
                                if (!selectedAnswers.containsKey(safeIndex)) {
                                    selectedAnswers[safeIndex] = optIdx
                                }
                            }
                            .testTag("main_quiz_option_${optIdx}_q_${safeIndex + 1}")
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(CircleShape)
                                    .background(badgeBg),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = optionLetter,
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = badgeText
                                    )
                                )
                            }

                            Spacer(modifier = Modifier.width(14.dp))

                            Text(
                                text = optionText,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    color = optionTextColor,
                                    fontWeight = if (hasAnsweredCurrent && (isCorrectOption || isSelected)) {
                                        FontWeight.Bold
                                    } else {
                                        FontWeight.Medium
                                    },
                                    fontSize = 14.5.sp,
                                    lineHeight = 20.sp
                                ),
                                modifier = Modifier.weight(1f)
                            )

                            Spacer(modifier = Modifier.width(10.dp))

                            when {
                                !hasAnsweredCurrent -> {
                                    Icon(
                                        imageVector = Icons.Default.RadioButtonUnchecked,
                                        contentDescription = "Not selected",
                                        tint = Color(0xFF94A3B8),
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                                isCorrectOption -> {
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = "Correct Answer",
                                        tint = Color(0xFF16A34A),
                                        modifier = Modifier
                                            .size(24.dp)
                                            .testTag("main_quiz_option_correct_icon_${optIdx}_q_${safeIndex + 1}")
                                    )
                                }
                                isSelected -> {
                                    Icon(
                                        imageVector = Icons.Default.Cancel,
                                        contentDescription = "Wrong Answer",
                                        tint = Color(0xFFDC2626),
                                        modifier = Modifier
                                            .size(24.dp)
                                            .testTag("main_quiz_option_wrong_icon_${optIdx}_q_${safeIndex + 1}")
                                    )
                                }
                                else -> {
                                    Icon(
                                        imageVector = Icons.Default.RadioButtonUnchecked,
                                        contentDescription = "Not selected",
                                        tint = Color(0xFFCBD5E1),
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // Instant Live Answer Feedback Banner + Explanation Card
                if (hasAnsweredCurrent) {
                    val correctIdx = currentQuestion.correctOptionIndex
                    val correctLetter = ('A' + correctIdx).toString()
                    val correctOptionText = currentQuestion.options.getOrNull(correctIdx)?.get(currentLanguage) ?: ""
                    val explanationText = currentQuestion.explanation.get(currentLanguage).trim()

                    item(key = "instant_feedback_$safeIndex") {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = if (isCurrentCorrect) Color(0xFFDCFCE7) else Color(0xFFFEE2E2),
                            border = BorderStroke(
                                1.5.dp,
                                if (isCurrentCorrect) Color(0xFF16A34A) else Color(0xFFDC2626)
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("main_quiz_instant_feedback_card")
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Icon(
                                        imageVector = if (isCurrentCorrect) Icons.Default.CheckCircle else Icons.Default.Cancel,
                                        contentDescription = if (isCurrentCorrect) "Correct Answer" else "Wrong Answer",
                                        tint = if (isCurrentCorrect) Color(0xFF15803D) else Color(0xFFDC2626),
                                        modifier = Modifier.size(26.dp)
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = if (isCurrentCorrect) {
                                                when (currentLanguage) {
                                                    AppLanguage.HINDI -> "सही उत्तर!"
                                                    AppLanguage.GUJARATI -> "સાચો જવાબ!"
                                                    AppLanguage.ENGLISH -> "Correct Answer!"
                                                }
                                            } else {
                                                when (currentLanguage) {
                                                    AppLanguage.HINDI -> "गलत उत्तर!"
                                                    AppLanguage.GUJARATI -> "ખોટો જવાબ!"
                                                    AppLanguage.ENGLISH -> "Wrong Answer!"
                                                }
                                            },
                                            style = MaterialTheme.typography.titleSmall.copy(
                                                fontWeight = FontWeight.ExtraBold,
                                                fontSize = 15.sp,
                                                color = if (isCurrentCorrect) Color(0xFF15803D) else Color(0xFFDC2626)
                                            ),
                                            modifier = Modifier.testTag("main_quiz_instant_feedback_title")
                                        )
                                        if (!isCurrentCorrect) {
                                            Text(
                                                text = when (currentLanguage) {
                                                    AppLanguage.HINDI -> "सही उत्तर: $correctLetter. $correctOptionText"
                                                    AppLanguage.GUJARATI -> "સાચો જવાબ: $correctLetter. $correctOptionText"
                                                    AppLanguage.ENGLISH -> "Correct Answer: $correctLetter. $correctOptionText"
                                                },
                                                style = MaterialTheme.typography.bodySmall.copy(
                                                    fontWeight = FontWeight.Bold,
                                                    color = Color(0xFF15803D),
                                                    lineHeight = 18.sp
                                                ),
                                                modifier = Modifier
                                                    .padding(top = 2.dp)
                                                    .testTag("main_quiz_instant_correct_reveal")
                                            )
                                        }
                                    }
                                }

                                if (explanationText.isNotBlank()) {
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = Color.White,
                                        border = BorderStroke(1.dp, AppBorder),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("main_quiz_explanation_card")
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(12.dp),
                                            verticalAlignment = Alignment.Top,
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Lightbulb,
                                                contentDescription = null,
                                                tint = PrimaryBlue,
                                                modifier = Modifier
                                                    .padding(top = 2.dp)
                                                    .size(18.dp)
                                            )
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(
                                                    text = when (currentLanguage) {
                                                        AppLanguage.HINDI -> "व्याख्या:"
                                                        AppLanguage.GUJARATI -> "સમજૂતી:"
                                                        AppLanguage.ENGLISH -> "Explanation:"
                                                    },
                                                    style = MaterialTheme.typography.labelSmall.copy(
                                                        fontWeight = FontWeight.Bold,
                                                        color = PrimaryBlue
                                                    )
                                                )
                                                Spacer(modifier = Modifier.height(2.dp))
                                                Text(
                                                    text = explanationText,
                                                    style = MaterialTheme.typography.bodySmall.copy(
                                                        color = PrimaryText,
                                                        lineHeight = 18.sp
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
            }
        }
    }
}

@Composable
private fun LiveStatChip(
    text: String,
    bgColor: Color,
    borderColor: Color,
    textColor: Color,
    modifier: Modifier = Modifier,
    icon: androidx.compose.ui.graphics.vector.ImageVector? = null
) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = bgColor,
        border = BorderStroke(1.dp, borderColor),
        modifier = modifier
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = textColor,
                    modifier = Modifier.size(13.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = textColor,
                    fontSize = 11.sp
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
