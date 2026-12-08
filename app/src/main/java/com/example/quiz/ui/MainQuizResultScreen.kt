package com.example.quiz.ui

import androidx.activity.compose.BackHandler
import java.util.Locale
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Warning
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
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lesson.model.AppLanguage
import com.example.quiz.model.MainQuizQuestion
import com.example.quiz.model.MainQuizSource
import com.example.quiz.model.MainQuizSubmissionResult
import com.example.quiz.model.MainQuizType
import com.example.quiz.model.formatQuizDuration
import com.example.ui.theme.AppBackground
import com.example.ui.theme.AppBorder
import com.example.ui.theme.DarkBlue
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.PrimaryText
import com.example.ui.theme.SecondaryText
import kotlinx.coroutines.launch

private enum class ReviewFilter {
    ALL,
    CORRECT,
    WRONG,
    UNATTEMPTED
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainQuizResultScreen(
    result: MainQuizSubmissionResult,
    currentLanguage: AppLanguage,
    onLanguageChange: (AppLanguage) -> Unit,
    onRetakeQuiz: () -> Unit,
    onReturnToMainQuiz: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler {
        onReturnToMainQuiz()
    }

    var showLanguageMenu by remember { mutableStateOf(false) }
    var showReviewSection by remember { mutableStateOf(true) }
    var selectedFilter by remember { mutableStateOf(ReviewFilter.ALL) }
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    val record = result.attemptRecord
    val quizType = record.quizType
    val passed = record.passed
    val statusColor = if (passed) Color(0xFF059669) else Color(0xFFDC2626)
    val statusBg = if (passed) Color(0xFFECFDF5) else Color(0xFFFEF2F2)
    val statusBorder = if (passed) Color(0xFF86EFAC) else Color(0xFFFCA5A5)

    val indexedQuestions = remember(result) {
        result.questions.mapIndexed { idx, q -> idx to q }
    }

    val filteredReviewItems = remember(indexedQuestions, result.selectedAnswers, selectedFilter) {
        indexedQuestions.filter { (idx, q) ->
            val chosen = result.selectedAnswers[idx]
            when (selectedFilter) {
                ReviewFilter.ALL -> true
                ReviewFilter.CORRECT -> chosen != null && chosen == q.correctOptionIndex
                ReviewFilter.WRONG -> chosen != null && chosen != q.correctOptionIndex
                ReviewFilter.UNATTEMPTED -> chosen == null
            }
        }
    }

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("main_quiz_result_screen_${quizType.id}"),
        containerColor = AppBackground,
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
                                text = quizType.shortTitle(currentLanguage),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = Color.White.copy(alpha = 0.85f),
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 11.sp
                                )
                            )
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "क्विज़ परिणाम"
                                    AppLanguage.GUJARATI -> "ક્વિઝ પરિણામ"
                                    AppLanguage.ENGLISH -> "Quiz Result"
                                },
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(
                            onClick = onReturnToMainQuiz,
                            modifier = Modifier.testTag("main_quiz_result_back_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Return to Main Quiz",
                                tint = Color.White
                            )
                        }
                    },
                    actions = {
                        Box {
                            FilledTonalButton(
                                onClick = { showLanguageMenu = true },
                                shape = RoundedCornerShape(18.dp),
                                colors = ButtonDefaults.filledTonalButtonColors(
                                    containerColor = Color.White.copy(alpha = 0.2f),
                                    contentColor = Color.White
                                ),
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                modifier = Modifier.padding(end = 8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Language,
                                    contentDescription = "Language",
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
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                showReviewSection = true
                                selectedFilter = ReviewFilter.ALL
                                coroutineScope.launch {
                                    listState.animateScrollToItem(1)
                                }
                            },
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.5.dp, PrimaryBlue),
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                                .testTag("main_quiz_review_answers_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.MenuBook,
                                contentDescription = null,
                                tint = PrimaryBlue,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "उत्तर समीक्षा"
                                    AppLanguage.GUJARATI -> "જવાબ સમીક્ષા"
                                    AppLanguage.ENGLISH -> "Review Answers"
                                },
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlue,
                                fontSize = 13.sp,
                                maxLines = 1
                            )
                        }

                        Button(
                            onClick = onRetakeQuiz,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                                .testTag("main_quiz_retake_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "पुनः क्विज़ दें"
                                    AppLanguage.GUJARATI -> "ફરી ક્વિઝ આપો"
                                    AppLanguage.ENGLISH -> "Retake Quiz"
                                },
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                fontSize = 13.sp,
                                maxLines = 1
                            )
                        }
                    }

                    OutlinedButton(
                        onClick = onReturnToMainQuiz,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, AppBorder),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 46.dp)
                            .testTag("main_quiz_return_home_button")
                    ) {
                        Text(
                            text = when (currentLanguage) {
                                AppLanguage.HINDI -> "मुख्य क्विज़ स्क्रीन पर वापस जाएं"
                                AppLanguage.GUJARATI -> "મુખ્ય ક્વિઝ સ્ક્રીન પર પાછા જાઓ"
                                AppLanguage.ENGLISH -> "Return to Main QUIZ"
                            },
                            fontWeight = FontWeight.SemiBold,
                            color = DarkBlue,
                            fontSize = 13.sp
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .testTag("main_quiz_result_list"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // 1. Score Summary Card with all 8 required metrics
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(3.dp, RoundedCornerShape(20.dp))
                        .border(1.5.dp, statusBorder, RoundedCornerShape(20.dp))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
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
                                imageVector = if (passed) Icons.Default.EmojiEvents else Icons.Default.Warning,
                                contentDescription = null,
                                tint = statusColor,
                                modifier = Modifier.size(40.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = quizType.displayTitle(currentLanguage),
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                color = DarkBlue,
                                fontSize = 17.sp,
                                textAlign = TextAlign.Center
                            )
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        // Prominent Final PASS / FAIL Status Badge (Green for PASS, Red for FAIL)
                        Surface(
                            shape = RoundedCornerShape(24.dp),
                            color = if (passed) Color(0xFF16A34A) else Color(0xFFDC2626),
                            modifier = Modifier.testTag("main_quiz_result_status_badge")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 20.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = if (passed) Icons.Default.CheckCircle else Icons.Default.Cancel,
                                    contentDescription = if (passed) "PASS" else "FAIL",
                                    tint = Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = if (passed) {
                                        when (currentLanguage) {
                                            AppLanguage.HINDI -> "उत्तीर्ण (PASS)"
                                            AppLanguage.GUJARATI -> "પાસ (PASS)"
                                            AppLanguage.ENGLISH -> "PASS"
                                        }
                                    } else {
                                        when (currentLanguage) {
                                            AppLanguage.HINDI -> "अनुत्तीर्ण (FAIL)"
                                            AppLanguage.GUJARATI -> "નાપાસ (FAIL)"
                                            AppLanguage.ENGLISH -> "FAIL"
                                        }
                                    },
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontWeight = FontWeight.ExtraBold,
                                        color = Color.White,
                                        letterSpacing = 0.8.sp
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Final Score + Percentage Highlight
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color(0xFFEFF6FF),
                                border = BorderStroke(1.dp, Color(0xFFBFDBFE)),
                                modifier = Modifier.testTag("main_quiz_result_final_score")
                            ) {
                                Text(
                                    text = when (currentLanguage) {
                                        AppLanguage.HINDI -> "अंतिम स्कोर: ${record.correctAnswers}/${record.totalQuestions}"
                                        AppLanguage.GUJARATI -> "અંતિમ સ્કોર: ${record.correctAnswers}/${record.totalQuestions}"
                                        AppLanguage.ENGLISH -> "Final Score: ${record.correctAnswers}/${record.totalQuestions}"
                                    },
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontWeight = FontWeight.ExtraBold,
                                        color = DarkBlue
                                    ),
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }

                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = statusBg,
                                border = BorderStroke(1.dp, statusBorder),
                                modifier = Modifier.testTag("main_quiz_result_percentage")
                            ) {
                                Text(
                                    text = String.format(Locale.US, "%.1f%%", record.percentage),
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontWeight = FontWeight.ExtraBold,
                                        color = statusColor
                                    ),
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Passing Marks + Time Taken Row
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(20.dp),
                                color = Color(0xFFEFF6FF),
                                border = BorderStroke(1.dp, Color(0xFFBFDBFE)),
                                modifier = Modifier.testTag("main_quiz_result_passing_marks")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 11.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Verified,
                                        contentDescription = null,
                                        tint = PrimaryBlue,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(5.dp))
                                    Text(
                                        text = when (currentLanguage) {
                                            AppLanguage.HINDI -> "पासिंग मार्क्स: ${record.passingMarks}/${record.totalQuestions}"
                                            AppLanguage.GUJARATI -> "પાસિંગ માર્ક્સ: ${record.passingMarks}/${record.totalQuestions}"
                                            AppLanguage.ENGLISH -> "Passing Marks: ${record.passingMarks}/${record.totalQuestions}"
                                        },
                                        style = MaterialTheme.typography.labelMedium.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = DarkBlue,
                                            fontSize = 11.5.sp
                                        )
                                    )
                                }
                            }

                            Surface(
                                shape = RoundedCornerShape(20.dp),
                                color = Color(0xFFF8FAFC),
                                border = BorderStroke(1.dp, AppBorder)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 11.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Schedule,
                                        contentDescription = null,
                                        tint = PrimaryBlue,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(5.dp))
                                    Text(
                                        text = when (currentLanguage) {
                                            AppLanguage.HINDI -> "समय: ${formatQuizDuration(record.timeTakenSeconds)}"
                                            AppLanguage.GUJARATI -> "સમય: ${formatQuizDuration(record.timeTakenSeconds)}"
                                            AppLanguage.ENGLISH -> "Time Taken: ${formatQuizDuration(record.timeTakenSeconds)}"
                                        },
                                        style = MaterialTheme.typography.labelMedium.copy(
                                            fontWeight = FontWeight.SemiBold,
                                            color = PrimaryText,
                                            fontSize = 11.5.sp
                                        )
                                    )
                                }
                            }
                        }

                        // If student FAILED, clearly state how many more correct answers were needed to pass
                        if (!passed && record.moreCorrectNeededToPass > 0) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color(0xFFFEF2F2),
                                border = BorderStroke(1.dp, Color(0xFFFCA5A5)),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("main_quiz_result_needed_to_pass")
                            ) {
                                Text(
                                    text = when (currentLanguage) {
                                        AppLanguage.HINDI -> "पास होने के लिए और सही उत्तर आवश्यक: ${record.moreCorrectNeededToPass}"
                                        AppLanguage.GUJARATI -> "પાસ થવા માટે વધુ સાચા જવાબો જરૂરી: ${record.moreCorrectNeededToPass}"
                                        AppLanguage.ENGLISH -> "More correct answers needed to pass: ${record.moreCorrectNeededToPass}"
                                    },
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFFDC2626),
                                        textAlign = TextAlign.Center
                                    ),
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Metrics Grid Row 1: Total, Attempted, Unattempted
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ResultMetricTile(
                                value = "${record.totalQuestions}",
                                label = when (currentLanguage) {
                                    AppLanguage.HINDI -> "कुल प्रश्न"
                                    AppLanguage.GUJARATI -> "કુલ પ્રશ્નો"
                                    AppLanguage.ENGLISH -> "Total"
                                },
                                accent = DarkBlue,
                                bg = Color(0xFFF8FAFC),
                                modifier = Modifier.weight(1f)
                            )
                            ResultMetricTile(
                                value = "${record.attemptedQuestions}",
                                label = when (currentLanguage) {
                                    AppLanguage.HINDI -> "प्रयास किए"
                                    AppLanguage.GUJARATI -> "પ્રયાસ કર્યા"
                                    AppLanguage.ENGLISH -> "Attempted"
                                },
                                accent = PrimaryBlue,
                                bg = Color(0xFFEFF6FF),
                                modifier = Modifier.weight(1f)
                            )
                            ResultMetricTile(
                                value = "${record.unattemptedQuestions}",
                                label = when (currentLanguage) {
                                    AppLanguage.HINDI -> "अनुत्तरित"
                                    AppLanguage.GUJARATI -> "બાકી"
                                    AppLanguage.ENGLISH -> "Unattempted"
                                },
                                accent = Color(0xFFB45309),
                                bg = Color(0xFFFFFBEB),
                                modifier = Modifier.weight(1f)
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        // Metrics Grid Row 2: Correct, Wrong, Final Score
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ResultMetricTile(
                                value = "${record.correctAnswers}",
                                label = when (currentLanguage) {
                                    AppLanguage.HINDI -> "सही उत्तर"
                                    AppLanguage.GUJARATI -> "સાચા જવાબ"
                                    AppLanguage.ENGLISH -> "Correct"
                                },
                                accent = Color(0xFF059669),
                                bg = Color(0xFFECFDF5),
                                modifier = Modifier.weight(1f)
                            )
                            ResultMetricTile(
                                value = "${record.wrongAnswers}",
                                label = when (currentLanguage) {
                                    AppLanguage.HINDI -> "गलत उत्तर"
                                    AppLanguage.GUJARATI -> "ખોટા જવાબ"
                                    AppLanguage.ENGLISH -> "Wrong"
                                },
                                accent = Color(0xFFDC2626),
                                bg = Color(0xFFFEF2F2),
                                modifier = Modifier.weight(1f)
                            )
                            ResultMetricTile(
                                value = "${record.correctAnswers}/${record.totalQuestions}",
                                label = when (currentLanguage) {
                                    AppLanguage.HINDI -> "अंतिम स्कोर"
                                    AppLanguage.GUJARATI -> "અંતિમ સ્કોર"
                                    AppLanguage.ENGLISH -> "Final Score"
                                },
                                accent = statusColor,
                                bg = statusBg,
                                modifier = Modifier.weight(1f)
                            )
                        }

                        // Section Breakdown for FULL COPA MOCK TEST (50 Lesson + 50 Practical)
                        if (quizType == MainQuizType.FULL_MOCK_TEST) {
                            Spacer(modifier = Modifier.height(12.dp))
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color(0xFFF8FAFC),
                                border = BorderStroke(1.dp, AppBorder),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 12.dp, vertical = 10.dp),
                                    horizontalArrangement = Arrangement.SpaceEvenly
                                ) {
                                    Text(
                                        text = when (currentLanguage) {
                                            AppLanguage.HINDI -> "लेसन: ${result.lessonCorrectCount}/${result.lessonTotalCount}"
                                            AppLanguage.GUJARATI -> "લેસન: ${result.lessonCorrectCount}/${result.lessonTotalCount}"
                                            AppLanguage.ENGLISH -> "Lesson: ${result.lessonCorrectCount}/${result.lessonTotalCount}"
                                        },
                                        style = MaterialTheme.typography.labelMedium.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = PrimaryBlue
                                        )
                                    )
                                    Text(text = "|", color = AppBorder)
                                    Text(
                                        text = when (currentLanguage) {
                                            AppLanguage.HINDI -> "प्रैक्टिकल: ${result.practicalCorrectCount}/${result.practicalTotalCount}"
                                            AppLanguage.GUJARATI -> "પ્રેક્ટિકલ: ${result.practicalCorrectCount}/${result.practicalTotalCount}"
                                            AppLanguage.ENGLISH -> "Practical: ${result.practicalCorrectCount}/${result.practicalTotalCount}"
                                        },
                                        style = MaterialTheme.typography.labelMedium.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF059669)
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 2. Question-Wise Review Header + Filter Chips
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFEFF6FF)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.MenuBook,
                                contentDescription = null,
                                tint = PrimaryBlue,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = when (currentLanguage) {
                                AppLanguage.HINDI -> "प्रश्न-वार समीक्षा (${filteredReviewItems.size})"
                                AppLanguage.GUJARATI -> "પ્રશ્ન-વાર સમીક્ષા (${filteredReviewItems.size})"
                                AppLanguage.ENGLISH -> "Question-wise Review (${filteredReviewItems.size})"
                            },
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = DarkBlue,
                                fontSize = 16.sp
                            )
                        )
                    }

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(ReviewFilter.entries) { filter ->
                            val isSelected = selectedFilter == filter
                            val label = when (filter) {
                                ReviewFilter.ALL -> when (currentLanguage) {
                                    AppLanguage.HINDI -> "सभी (${record.totalQuestions})"
                                    AppLanguage.GUJARATI -> "બધા (${record.totalQuestions})"
                                    AppLanguage.ENGLISH -> "All (${record.totalQuestions})"
                                }
                                ReviewFilter.CORRECT -> when (currentLanguage) {
                                    AppLanguage.HINDI -> "सही (${record.correctAnswers})"
                                    AppLanguage.GUJARATI -> "સાચા (${record.correctAnswers})"
                                    AppLanguage.ENGLISH -> "Correct (${record.correctAnswers})"
                                }
                                ReviewFilter.WRONG -> when (currentLanguage) {
                                    AppLanguage.HINDI -> "गलत (${record.wrongAnswers})"
                                    AppLanguage.GUJARATI -> "ખોટા (${record.wrongAnswers})"
                                    AppLanguage.ENGLISH -> "Wrong (${record.wrongAnswers})"
                                }
                                ReviewFilter.UNATTEMPTED -> when (currentLanguage) {
                                    AppLanguage.HINDI -> "अनुत्तरित (${record.unattemptedQuestions})"
                                    AppLanguage.GUJARATI -> "બાકી (${record.unattemptedQuestions})"
                                    AppLanguage.ENGLISH -> "Unattempted (${record.unattemptedQuestions})"
                                }
                            }
                            Surface(
                                shape = RoundedCornerShape(20.dp),
                                color = if (isSelected) PrimaryBlue else Color.White,
                                border = BorderStroke(1.dp, if (isSelected) PrimaryBlue else AppBorder),
                                modifier = Modifier
                                    .clickable { selectedFilter = filter }
                                    .testTag("review_filter_${filter.name.lowercase()}")
                            ) {
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = if (isSelected) Color.White else PrimaryText
                                    ),
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                                )
                            }
                        }
                    }
                }
            }

            // 3. Question-Wise Review Cards
            if (showReviewSection) {
                itemsIndexed(filteredReviewItems) { _, (originalIndex, question) ->
                    MainQuizReviewCard(
                        questionNumber = originalIndex + 1,
                        question = question,
                        selectedOptionIndex = result.selectedAnswers[originalIndex],
                        currentLanguage = currentLanguage
                    )
                }
            }
        }
    }
}

@Composable
private fun ResultMetricTile(
    value: String,
    label: String,
    accent: Color,
    bg: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = bg,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.2f)),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = accent,
                    fontSize = 16.sp
                ),
                maxLines = 1
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(
                    color = SecondaryText,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium
                ),
                maxLines = 1
            )
        }
    }
}

@Composable
private fun MainQuizReviewCard(
    questionNumber: Int,
    question: MainQuizQuestion,
    selectedOptionIndex: Int?,
    currentLanguage: AppLanguage
) {
    val isCorrect = selectedOptionIndex != null && selectedOptionIndex == question.correctOptionIndex
    val isUnattempted = selectedOptionIndex == null
    val cardBorder = when {
        isCorrect -> Color(0xFF86EFAC)
        isUnattempted -> Color(0xFFFDE68A)
        else -> Color(0xFFFCA5A5)
    }
    val badgeBg = when {
        isCorrect -> Color(0xFFECFDF5)
        isUnattempted -> Color(0xFFFFFBEB)
        else -> Color(0xFFFEF2F2)
    }
    val badgeColor = when {
        isCorrect -> Color(0xFF059669)
        isUnattempted -> Color(0xFFB45309)
        else -> Color(0xFFDC2626)
    }

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, cardBorder, RoundedCornerShape(16.dp))
            .testTag("main_quiz_review_card_$questionNumber")
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Q$questionNumber",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = DarkBlue
                        )
                    )
                    val isLesson = question.source == MainQuizSource.LESSON
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = if (isLesson) Color(0xFFEFF6FF) else Color(0xFFECFDF5)
                    ) {
                        Text(
                            text = if (isLesson) {
                                when (currentLanguage) {
                                    AppLanguage.HINDI -> "लेसन • अ.${question.chapterNumber}"
                                    AppLanguage.GUJARATI -> "લેસન • પ્ર.${question.chapterNumber}"
                                    AppLanguage.ENGLISH -> "Lesson • Ch ${question.chapterNumber}"
                                }
                            } else {
                                when (currentLanguage) {
                                    AppLanguage.HINDI -> "प्रैक्टिकल • अ.${question.chapterNumber}"
                                    AppLanguage.GUJARATI -> "પ્રેક્ટિકલ • પ્ર.${question.chapterNumber}"
                                    AppLanguage.ENGLISH -> "Practical • Ch ${question.chapterNumber}"
                                }
                            },
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 10.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (isLesson) PrimaryBlue else Color(0xFF059669)
                            ),
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = badgeBg
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = when {
                                isCorrect -> Icons.Default.Check
                                isUnattempted -> Icons.Default.Info
                                else -> Icons.Default.Close
                            },
                            contentDescription = null,
                            tint = badgeColor,
                            modifier = Modifier.size(13.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = when {
                                isCorrect -> when (currentLanguage) {
                                    AppLanguage.HINDI -> "सही"
                                    AppLanguage.GUJARATI -> "સાચો"
                                    AppLanguage.ENGLISH -> "Correct"
                                }
                                isUnattempted -> when (currentLanguage) {
                                    AppLanguage.HINDI -> "अनुत्तरित"
                                    AppLanguage.GUJARATI -> "બાકી"
                                    AppLanguage.ENGLISH -> "Unattempted"
                                }
                                else -> when (currentLanguage) {
                                    AppLanguage.HINDI -> "गलत"
                                    AppLanguage.GUJARATI -> "ખોટો"
                                    AppLanguage.ENGLISH -> "Wrong"
                                }
                            },
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = badgeColor,
                                fontSize = 11.sp
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = question.questionText.get(currentLanguage),
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = PrimaryText,
                    lineHeight = 21.sp
                )
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Student's Selected Answer
            val selectedText = if (selectedOptionIndex != null && selectedOptionIndex in question.options.indices) {
                "${('A' + selectedOptionIndex)}. ${question.options[selectedOptionIndex].get(currentLanguage)}"
            } else {
                when (currentLanguage) {
                    AppLanguage.HINDI -> "कोई उत्तर नहीं चुना गया"
                    AppLanguage.GUJARATI -> "કોઈ જવાબ પસંદ કર્યો નથી"
                    AppLanguage.ENGLISH -> "Not Attempted"
                }
            }

            Surface(
                shape = RoundedCornerShape(10.dp),
                color = badgeBg,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = when (currentLanguage) {
                        AppLanguage.HINDI -> "आपका उत्तर: $selectedText"
                        AppLanguage.GUJARATI -> "તમારો જવાબ: $selectedText"
                        AppLanguage.ENGLISH -> "Your Answer: $selectedText"
                    },
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontWeight = FontWeight.SemiBold,
                        color = badgeColor
                    ),
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                )
            }

            if (!isCorrect && question.correctOptionIndex in question.options.indices) {
                Spacer(modifier = Modifier.height(6.dp))
                val correctText = "${('A' + question.correctOptionIndex)}. ${question.options[question.correctOptionIndex].get(currentLanguage)}"
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Color(0xFFECFDF5),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = when (currentLanguage) {
                            AppLanguage.HINDI -> "सही उत्तर: $correctText"
                            AppLanguage.GUJARATI -> "સાચો જવાબ: $correctText"
                            AppLanguage.ENGLISH -> "Correct Answer: $correctText"
                        },
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF059669)
                        ),
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                    )
                }
            }

            val explanationText = question.explanation.get(currentLanguage)
            if (explanationText.isNotBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Color(0xFFF8FAFC),
                    border = BorderStroke(1.dp, AppBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            tint = PrimaryBlue,
                            modifier = Modifier
                                .size(16.dp)
                                .padding(top = 2.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = explanationText,
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = DarkBlue,
                                lineHeight = 18.sp
                            )
                        )
                    }
                }
            }
        }
    }
}
