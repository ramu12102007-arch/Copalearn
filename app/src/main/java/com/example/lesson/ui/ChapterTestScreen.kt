package com.example.lesson.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.HourglassBottom
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Quiz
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lesson.model.AppLanguage
import com.example.lesson.model.Chapter
import com.example.lesson.model.Question
import com.example.ui.theme.AppBackground
import com.example.ui.theme.AppBorder
import com.example.ui.theme.DarkBlue
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.PrimaryText
import com.example.ui.theme.SecondaryBlue
import com.example.ui.theme.SecondaryText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChapterTestScreen(
    chapter: Chapter,
    questionIndex: Int,
    questions: List<Question> = chapter.getActiveQuestions(),
    userAnswers: Map<Int, Int>,
    currentLanguage: AppLanguage,
    onLanguageChange: (AppLanguage) -> Unit,
    onSelectAnswer: (questionIndex: Int, optionIndex: Int) -> Unit,
    onPrevQuestion: () -> Unit,
    onNextQuestion: () -> Unit,
    onQuestionIndexSelect: (Int) -> Unit,
    onSubmitTest: () -> Unit,
    onExitTest: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showExitDialog by remember { mutableStateOf(false) }
    var showSubmitConfirmationDialog by remember { mutableStateOf(false) }
    var showLanguageMenu by remember { mutableStateOf(false) }

    val activeQuestions = if (questions.isNotEmpty()) questions else chapter.getActiveQuestions()
    val totalQuestions = activeQuestions.size.coerceAtLeast(1)
    val safeQuestionIndex = questionIndex.coerceIn(0, totalQuestions - 1)
    val question = activeQuestions.getOrNull(safeQuestionIndex) ?: return

    val selectedOptionIndex = userAnswers[safeQuestionIndex]
    val isQuestionAnswered = selectedOptionIndex != null

    val answeredCount = userAnswers.size
    val remainingCount = (totalQuestions - answeredCount).coerceAtLeast(0)
    val isLastQuestion = safeQuestionIndex >= totalQuestions - 1
    val progressFraction = (safeQuestionIndex + 1) / totalQuestions.toFloat()
    val passingRequired = kotlin.math.ceil(totalQuestions * 0.80f).toInt()

    // Android Hardware / Gesture Back Handling -> Triggers confirmation dialog
    BackHandler {
        showExitDialog = true
    }

    // Live counts calculated directly from userAnswers
    val correctCount = remember(userAnswers, activeQuestions) {
        var count = 0
        activeQuestions.forEachIndexed { idx, q ->
            val chosen = userAnswers[idx]
            if (chosen != null && chosen == q.correctOptionIndex) {
                count++
            }
        }
        count
    }

    val wrongCount = remember(userAnswers, activeQuestions) {
        var count = 0
        activeQuestions.forEachIndexed { idx, q ->
            val chosen = userAnswers[idx]
            if (chosen != null && chosen != q.correctOptionIndex) {
                count++
            }
        }
        count
    }

    if (showExitDialog) {
        AlertDialog(
            onDismissRequest = { showExitDialog = false },
            title = {
                Text(
                    text = when (currentLanguage) {
                        AppLanguage.HINDI -> "क्विज से बाहर निकलें?"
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
                        AppLanguage.HINDI -> "यदि आप अभी बाहर निकलते हैं तो आपकी वर्तमान प्रगति खो जाएगी।"
                        AppLanguage.GUJARATI -> "જો તમે અત્યારે બહાર નીકળશો તો તમારી પ્રગતિ ખોવાઈ જશે."
                        AppLanguage.ENGLISH -> "If you exit now, your current quiz progress will be lost."
                    },
                    color = SecondaryText
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    showExitDialog = false
                    onExitTest()
                }) {
                    Text(
                        text = when (currentLanguage) {
                            AppLanguage.HINDI -> "हाँ, बाहर निकलें"
                            AppLanguage.GUJARATI -> "હા, બહાર નીકળો"
                            AppLanguage.ENGLISH -> "Yes, Exit"
                        },
                        color = Color(0xFFDC2626),
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { showExitDialog = false }) {
                    Text(
                        text = when (currentLanguage) {
                            AppLanguage.HINDI -> "नहीं, जारी रखें"
                            AppLanguage.GUJARATI -> "ના, ચાલુ રાખો"
                            AppLanguage.ENGLISH -> "Continue Quiz"
                        },
                        color = PrimaryBlue,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        )
    }

    if (showSubmitConfirmationDialog) {
        val unansweredCount = totalQuestions - answeredCount
        AlertDialog(
            onDismissRequest = { showSubmitConfirmationDialog = false },
            title = {
                Text(
                    text = when (currentLanguage) {
                        AppLanguage.HINDI -> "क्विज सबमिट करें?"
                        AppLanguage.GUJARATI -> "ક્વિઝ સબમિટ કરવી છે?"
                        AppLanguage.ENGLISH -> "Submit Quiz?"
                    },
                    fontWeight = FontWeight.Bold,
                    color = PrimaryText
                )
            },
            text = {
                Text(
                    text = when (currentLanguage) {
                        AppLanguage.HINDI -> "आपने $totalQuestions में से $answeredCount प्रश्नों के उत्तर दिए हैं।" +
                                (if (unansweredCount > 0) " $unansweredCount प्रश्नों के उत्तर अभी बाकी हैं!" else "") +
                                "\nउत्तीर्ण होने के लिए कम से कम $passingRequired सही उत्तर (80%) आवश्यक हैं।"
                        AppLanguage.GUJARATI -> "તમે $totalQuestions માંથી $answeredCount પ્રશ્નોના ઉત્તર આપ્યા છે." +
                                (if (unansweredCount > 0) " $unansweredCount પ્રશ્નો બાકી છે!" else "") +
                                "\nપાસ થવા માટે ઓછામાં ઓછા $passingRequired સાચા જવાબો (80%) જરૂરી છે."
                        AppLanguage.ENGLISH -> "You have answered $answeredCount of $totalQuestions questions." +
                                (if (unansweredCount > 0) " $unansweredCount question(s) remain unanswered!" else "") +
                                "\nYou need at least $passingRequired correct answers (80%) to pass."
                    },
                    color = SecondaryText
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showSubmitConfirmationDialog = false
                        onSubmitTest()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF059669))
                ) {
                    Text(
                        text = when (currentLanguage) {
                            AppLanguage.HINDI -> "सबमिट करें"
                            AppLanguage.GUJARATI -> "સબમિટ કરો"
                            AppLanguage.ENGLISH -> "Submit"
                        },
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { showSubmitConfirmationDialog = false }) {
                    Text(
                        text = when (currentLanguage) {
                            AppLanguage.HINDI -> "समीक्षा करें"
                            AppLanguage.GUJARATI -> "પુનરાવર્તન કરો"
                            AppLanguage.ENGLISH -> "Review"
                        },
                        color = PrimaryBlue,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        )
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "अध्याय ${chapter.chapterNumber} क्विज़"
                                    AppLanguage.GUJARATI -> "પ્રકરણ ${chapter.chapterNumber} ક્વિઝ"
                                    AppLanguage.ENGLISH -> "Chapter ${chapter.chapterNumber} Quiz"
                                },
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            )
                        }
                        Text(
                            text = chapter.title.get(currentLanguage),
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = Color(0xFFBAE6FD),
                                fontSize = 11.sp
                            ),
                            maxLines = 1
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = { showExitDialog = true },
                        modifier = Modifier.testTag("test_exit_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Exit Quiz",
                            tint = Color.White
                        )
                    }
                },
                actions = {
                    Box {
                        FilledTonalButton(
                            onClick = { showLanguageMenu = true },
                            shape = RoundedCornerShape(20.dp),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                            colors = ButtonDefaults.filledTonalButtonColors(
                                containerColor = Color.White.copy(alpha = 0.2f),
                                contentColor = Color.White
                            ),
                            modifier = Modifier.padding(end = 8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Language,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = currentLanguage.nativeName,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        DropdownMenu(
                            expanded = showLanguageMenu,
                            onDismissRequest = { showLanguageMenu = false }
                        ) {
                            AppLanguage.entries.forEach { lang ->
                                DropdownMenuItem(
                                    text = { Text("${lang.nativeName} (${lang.displayName})") },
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
                    containerColor = DarkBlue,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                ),
                modifier = Modifier
                    .background(Brush.horizontalGradient(listOf(DarkBlue, PrimaryBlue)))
                    .shadow(4.dp)
            )
        },
        containerColor = AppBackground,
        bottomBar = {
            Surface(
                color = Color.White,
                tonalElevation = 8.dp,
                shadowElevation = 8.dp,
                border = BorderStroke(1.dp, AppBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = onPrevQuestion,
                        enabled = safeQuestionIndex > 0,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = PrimaryBlue
                        ),
                        border = BorderStroke(1.5.dp, if (safeQuestionIndex > 0) PrimaryBlue else Color(0xFFCBD5E1)),
                        modifier = Modifier.testTag("test_prev_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = when (currentLanguage) {
                                AppLanguage.HINDI -> "पिछला प्रश्न"
                                AppLanguage.GUJARATI -> "પાછળ"
                                AppLanguage.ENGLISH -> "Previous"
                            },
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    if (isLastQuestion) {
                        Button(
                            onClick = { showSubmitConfirmationDialog = true },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF059669)
                            ),
                            elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp),
                            modifier = Modifier.testTag("test_submit_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "क्विज सबमिट करें"
                                    AppLanguage.GUJARATI -> "ક્વિઝ સબમિટ કરો"
                                    AppLanguage.ENGLISH -> "Submit Quiz"
                                },
                                fontWeight = FontWeight.Bold
                            )
                        }
                    } else {
                        Button(
                            onClick = onNextQuestion,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = PrimaryBlue
                            ),
                            elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp),
                            modifier = Modifier.testTag("test_next_button")
                        ) {
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "अगला प्रश्न"
                                    AppLanguage.GUJARATI -> "આગળ"
                                    AppLanguage.ENGLISH -> "Next"
                                },
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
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
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
                .testTag("chapter_test_container")
        ) {
            // 1. Status Card: Current Question Number, Total Questions, Passing Percentage & Counters
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, AppBorder),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("question_progress_indicator_card")
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    // Header Row: "Question X of Y" and "Passing 80%"
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = PrimaryBlue.copy(alpha = 0.12f)
                            ) {
                                Text(
                                    text = when (currentLanguage) {
                                        AppLanguage.HINDI -> "प्रश्न ${safeQuestionIndex + 1} / $totalQuestions"
                                        AppLanguage.GUJARATI -> "પ્રશ્ન ${safeQuestionIndex + 1} / $totalQuestions"
                                        AppLanguage.ENGLISH -> "Question ${safeQuestionIndex + 1} of $totalQuestions"
                                    },
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = PrimaryBlue
                                    ),
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }

                        // Passing Criteria Badge: 80%
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Color(0xFFDCFCE7)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.EmojiEvents,
                                    contentDescription = null,
                                    tint = Color(0xFF15803D),
                                    modifier = Modifier.size(13.dp)
                                )
                                Spacer(modifier = Modifier.width(3.dp))
                                Text(
                                    text = when (currentLanguage) {
                                        AppLanguage.HINDI -> "उत्तीर्णांक: 80% ($passingRequired/$totalQuestions)"
                                        AppLanguage.GUJARATI -> "પાસિંગ: 80% ($passingRequired/$totalQuestions)"
                                        AppLanguage.ENGLISH -> "Passing: 80% ($passingRequired/$totalQuestions)"
                                    },
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF15803D),
                                        fontSize = 11.sp
                                    )
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Progress Bar
                    LinearProgressIndicator(
                        progress = { progressFraction },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp)),
                        color = PrimaryBlue,
                        trackColor = Color(0xFFE2E8F0)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Live Counters Row: Correct, Wrong, Remaining
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Correct Answer Counter
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = Color(0xFFDCFCE7),
                            border = BorderStroke(1.dp, Color(0xFF86EFAC)),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("correct_count_badge")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = null,
                                    tint = Color(0xFF15803D),
                                    modifier = Modifier.size(13.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = when (currentLanguage) {
                                        AppLanguage.HINDI -> "सही: $correctCount"
                                        AppLanguage.GUJARATI -> "સાચા: $correctCount"
                                        AppLanguage.ENGLISH -> "Correct: $correctCount"
                                    },
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF15803D),
                                        fontSize = 11.sp
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(6.dp))

                        // Wrong Answer Counter
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = Color(0xFFFEE2E2),
                            border = BorderStroke(1.dp, Color(0xFFFECDD3)),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("wrong_count_badge")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = null,
                                    tint = Color(0xFFDC2626),
                                    modifier = Modifier.size(13.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = when (currentLanguage) {
                                        AppLanguage.HINDI -> "गलत: $wrongCount"
                                        AppLanguage.GUJARATI -> "ખોટા: $wrongCount"
                                        AppLanguage.ENGLISH -> "Wrong: $wrongCount"
                                    },
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFFDC2626),
                                        fontSize = 11.sp
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(6.dp))

                        // Remaining Questions Counter
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = Color(0xFFF1F5F9),
                            border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("remaining_count_badge")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.HourglassBottom,
                                    contentDescription = null,
                                    tint = Color(0xFF475569),
                                    modifier = Modifier.size(13.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = when (currentLanguage) {
                                        AppLanguage.HINDI -> "शेष: $remainingCount"
                                        AppLanguage.GUJARATI -> "બાકી: $remainingCount"
                                        AppLanguage.ENGLISH -> "Left: $remainingCount"
                                    },
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF475569),
                                        fontSize = 11.sp
                                    )
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Question Number Indicators (Clickable Circular Badges)
                    Text(
                        text = when (currentLanguage) {
                            AppLanguage.HINDI -> "प्रश्न सूची (Question Navigator)"
                            AppLanguage.GUJARATI -> "પ્રશ્ન યાદી (Question Navigator)"
                            AppLanguage.ENGLISH -> "Question Navigator"
                        },
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = SecondaryText,
                            fontSize = 10.sp
                        ),
                        modifier = Modifier.padding(bottom = 6.dp)
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .testTag("circle_indicators_row"),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        for (idx in 0 until totalQuestions) {
                            QuestionCircleBadge(
                                idx = idx,
                                isCurrent = idx == safeQuestionIndex,
                                userAnswer = userAnswers[idx],
                                correctOptionIndex = activeQuestions.getOrNull(idx)?.correctOptionIndex,
                                onSelect = { onQuestionIndexSelect(idx) }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // 2. Clear Question Card
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, AppBorder),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = PrimaryBlue.copy(alpha = 0.10f)
                        ) {
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "विषय ${question.topicNumber} • प्रश्न ${safeQuestionIndex + 1}"
                                    AppLanguage.GUJARATI -> "વિષય ${question.topicNumber} • પ્રશ્ન ${safeQuestionIndex + 1}"
                                    AppLanguage.ENGLISH -> "Topic ${question.topicNumber} • Question ${safeQuestionIndex + 1}"
                                },
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = PrimaryBlue,
                                    fontSize = 11.sp
                                ),
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }

                        Icon(
                            imageVector = Icons.Default.Quiz,
                            contentDescription = null,
                            tint = SecondaryBlue,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = question.questionText.get(currentLanguage),
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = PrimaryText,
                            lineHeight = 24.sp
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // 3. Four Separate Selectable Answer Cards (A, B, C, D)
            question.options.forEachIndexed { optIndex, optionText ->
                val optionLetter = when (optIndex) {
                    0 -> "A"
                    1 -> "B"
                    2 -> "C"
                    3 -> "D"
                    else -> "${optIndex + 1}"
                }

                val isSelected = selectedOptionIndex == optIndex
                val isCorrectOption = optIndex == question.correctOptionIndex

                // Determine container color and border based on selection & answer state
                val cardContainerColor = when {
                    !isQuestionAnswered -> {
                        if (isSelected) Color(0xFFEFF6FF) else Color.White
                    }
                    isCorrectOption -> Color(0xFFF0FDF4) // Mint Green for correct option
                    isSelected -> Color(0xFFFEF2F2) // Soft Red for user's wrong pick
                    else -> Color(0xFFFAFAFA)
                }

                val cardBorderColor = when {
                    !isQuestionAnswered -> {
                        if (isSelected) PrimaryBlue else AppBorder
                    }
                    isCorrectOption -> Color(0xFF16A34A) // Green border for correct answer
                    isSelected -> Color(0xFFDC2626) // Red border for selected wrong answer
                    else -> Color(0xFFE2E8F0)
                }

                val badgeBgColor = when {
                    !isQuestionAnswered -> {
                        if (isSelected) PrimaryBlue else Color(0xFFEFF6FF)
                    }
                    isCorrectOption -> Color(0xFF16A34A)
                    isSelected -> Color(0xFFDC2626)
                    else -> Color(0xFFE2E8F0)
                }

                val badgeTextColor = when {
                    !isQuestionAnswered -> {
                        if (isSelected) Color.White else PrimaryBlue
                    }
                    isCorrectOption || isSelected -> Color.White
                    else -> Color(0xFF64748B)
                }

                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = cardContainerColor),
                    elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 3.dp else 1.dp),
                    border = BorderStroke(if (isQuestionAnswered && (isCorrectOption || isSelected)) 2.dp else 1.dp, cardBorderColor),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 5.dp)
                        .testTag("test_option_${optIndex}")
                        .clickable(enabled = !isQuestionAnswered) {
                            if (!isQuestionAnswered) {
                                onSelectAnswer(safeQuestionIndex, optIndex)
                            }
                        }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 13.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Option Letter Badge (A, B, C, D) with icon on answered
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(badgeBgColor),
                            contentAlignment = Alignment.Center
                        ) {
                            when {
                                isQuestionAnswered && isCorrectOption -> {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = "Correct",
                                        tint = Color.White,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                                isQuestionAnswered && isSelected -> {
                                    Icon(
                                        imageVector = Icons.Default.Close,
                                        contentDescription = "Wrong",
                                        tint = Color.White,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                                else -> {
                                    Text(
                                        text = optionLetter,
                                        style = MaterialTheme.typography.labelMedium.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = badgeTextColor
                                        )
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Text(
                            text = optionText.get(currentLanguage),
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontWeight = if (isQuestionAnswered && (isCorrectOption || isSelected)) FontWeight.Bold else FontWeight.Normal,
                                color = when {
                                    isQuestionAnswered && isCorrectOption -> Color(0xFF14532D)
                                    isQuestionAnswered && isSelected -> Color(0xFF7F1D1D)
                                    else -> PrimaryText
                                },
                                fontSize = 15.sp,
                                lineHeight = 21.sp
                            ),
                            modifier = Modifier.weight(1f)
                        )

                        // Answer Feedback pill tag
                        if (isQuestionAnswered) {
                            if (isCorrectOption) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = Color(0xFF16A34A),
                                    modifier = Modifier.padding(start = 8.dp)
                                ) {
                                    Text(
                                        text = when (currentLanguage) {
                                            AppLanguage.HINDI -> "✓ सही उत्तर"
                                            AppLanguage.GUJARATI -> "✓ સાચો ઉત્તર"
                                            AppLanguage.ENGLISH -> "✓ Correct"
                                        },
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White,
                                            fontSize = 11.sp
                                        ),
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            } else if (isSelected) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = Color(0xFFDC2626),
                                    modifier = Modifier.padding(start = 8.dp)
                                ) {
                                    Text(
                                        text = when (currentLanguage) {
                                            AppLanguage.HINDI -> "✕ आपका उत्तर"
                                            AppLanguage.GUJARATI -> "✕ તમારો ઉત્તર"
                                            AppLanguage.ENGLISH -> "✕ Your Answer"
                                        },
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White,
                                            fontSize = 11.sp
                                        ),
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 4. Immediate Answer Feedback Banner & Explanation
            if (isQuestionAnswered) {
                val isAnswerCorrect = selectedOptionIndex == question.correctOptionIndex
                val correctLetter = when (question.correctOptionIndex) {
                    0 -> "A"
                    1 -> "B"
                    2 -> "C"
                    3 -> "D"
                    else -> ""
                }
                val correctOptionText = question.options.getOrNull(question.correctOptionIndex)?.get(currentLanguage) ?: ""

                Spacer(modifier = Modifier.height(14.dp))

                // Immediate Result Banner
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (isAnswerCorrect) Color(0xFFDCFCE7) else Color(0xFFFEE2E2),
                    border = BorderStroke(1.dp, if (isAnswerCorrect) Color(0xFF86EFAC) else Color(0xFFFECDD3)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("immediate_feedback_banner")
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (isAnswerCorrect) Icons.Default.CheckCircle else Icons.Default.Close,
                            contentDescription = null,
                            tint = if (isAnswerCorrect) Color(0xFF15803D) else Color(0xFFDC2626),
                            modifier = Modifier.size(26.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = if (isAnswerCorrect) {
                                    when (currentLanguage) {
                                        AppLanguage.HINDI -> "✓ सही उत्तर! बहुत बढ़िया!"
                                        AppLanguage.GUJARATI -> "✓ સાચો ઉત્તર! ખૂબ સરસ!"
                                        AppLanguage.ENGLISH -> "✓ Correct Answer! Well done."
                                    }
                                } else {
                                    when (currentLanguage) {
                                        AppLanguage.HINDI -> "✕ गलत उत्तर! सही विकल्प $correctLetter है।"
                                        AppLanguage.GUJARATI -> "✕ ખોટો ઉત્તર! સાચો વિકલ્પ $correctLetter છે."
                                        AppLanguage.ENGLISH -> "✕ Incorrect! Correct option is $correctLetter."
                                    }
                                },
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = if (isAnswerCorrect) Color(0xFF15803D) else Color(0xFFDC2626)
                                )
                            )
                            if (!isAnswerCorrect) {
                                Text(
                                    text = "$correctLetter: $correctOptionText",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontWeight = FontWeight.SemiBold,
                                        color = Color(0xFF15803D)
                                    ),
                                    modifier = Modifier.padding(top = 2.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Short Explanation Card
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, AppBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("question_explanation_card")
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Lightbulb,
                                contentDescription = null,
                                tint = PrimaryBlue,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "व्याख्या (Explanation)"
                                    AppLanguage.GUJARATI -> "સમજૂતી (Explanation)"
                                    AppLanguage.ENGLISH -> "Explanation"
                                },
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = PrimaryBlue
                                )
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = question.explanation.get(currentLanguage),
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = SecondaryText,
                                lineHeight = 19.sp
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun QuestionCircleBadge(
    idx: Int,
    isCurrent: Boolean,
    userAnswer: Int?,
    correctOptionIndex: Int?,
    onSelect: () -> Unit
) {
    val isAnswered = userAnswer != null
    val isCorrect = isAnswered && userAnswer == correctOptionIndex

    val circleBgColor = when {
        !isAnswered -> if (isCurrent) Color(0xFFEFF6FF) else Color(0xFFF1F5F9)
        isCorrect -> Color(0xFF16A34A)
        else -> Color(0xFFDC2626)
    }

    val borderColor = when {
        isCurrent -> PrimaryBlue
        !isAnswered -> Color(0xFFCBD5E1)
        isCorrect -> Color(0xFF15803D)
        else -> Color(0xFFB91C1C)
    }

    Box(
        modifier = Modifier
            .size(30.dp)
            .clip(CircleShape)
            .background(circleBgColor)
            .border(
                BorderStroke(if (isCurrent) 2.dp else 1.dp, borderColor),
                CircleShape
            )
            .clickable(onClick = onSelect)
            .testTag("circle_indicator_${idx + 1}"),
        contentAlignment = Alignment.Center
    ) {
        when {
            !isAnswered -> {
                Text(
                    text = "${idx + 1}",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontSize = if (idx + 1 >= 10) 10.sp else 11.sp,
                        fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.SemiBold,
                        color = if (isCurrent) PrimaryBlue else SecondaryText
                    )
                )
            }
            isCorrect -> {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Q${idx + 1} Correct",
                    tint = Color.White,
                    modifier = Modifier.size(15.dp)
                )
            }
            else -> {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Q${idx + 1} Wrong",
                    tint = Color.White,
                    modifier = Modifier.size(15.dp)
                )
            }
        }
    }
}
