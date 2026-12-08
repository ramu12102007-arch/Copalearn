package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Refresh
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
import com.example.lesson.model.LocalizedText
import com.example.ui.theme.AppBackground
import com.example.ui.theme.AppBorder
import com.example.ui.theme.DarkBlue
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.PrimaryText
import com.example.ui.theme.SecondaryBlue
import com.example.ui.theme.SecondaryText

data class UnifiedQuestionReviewData(
    val questionNumber: Int,
    val questionText: LocalizedText,
    val selectedOptionIndex: Int?, // null if unanswered
    val correctOptionIndex: Int,
    val options: List<LocalizedText>,
    val explanation: LocalizedText
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UnifiedModernResultScreen(
    title: LocalizedText,
    categoryName: LocalizedText,
    totalQuestions: Int,
    score: Int,
    incorrectCount: Int,
    percentage: Float,
    passed: Boolean,
    passingCriteriaPercent: Int = 80,
    passingRequiredCount: Int = ((totalQuestions * passingCriteriaPercent) + 99) / 100,
    questions: List<UnifiedQuestionReviewData>,
    currentLanguage: AppLanguage,
    onLanguageChange: ((AppLanguage) -> Unit)? = null,
    onStudyAgain: () -> Unit,
    onRetakeTest: () -> Unit,
    onBack: () -> Unit,
    onContinueNext: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    var showLanguageMenu by remember { mutableStateOf(false) }

    val statusColor = if (passed) Color(0xFF059669) else Color(0xFFDC2626)
    val statusBg = if (passed) Color(0xFFECFDF5) else Color(0xFFFEF2F2)
    val statusBorder = if (passed) Color(0xFF86EFAC) else Color(0xFFFCA5A5)

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("unified_test_result_screen"),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = categoryName.get(currentLanguage),
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = Color.White.copy(alpha = 0.85f),
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 11.sp
                            )
                        )
                        Text(
                            text = when (currentLanguage) {
                                AppLanguage.HINDI -> "टेस्ट परिणाम (Test Result)"
                                AppLanguage.GUJARATI -> "ટેસ્ટ પરિણામ (Test Result)"
                                AppLanguage.ENGLISH -> "Test Result"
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
                        onClick = onBack,
                        modifier = Modifier.testTag("result_top_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                actions = {
                    if (onLanguageChange != null) {
                        Box {
                            FilledTonalButton(
                                onClick = { showLanguageMenu = true },
                                shape = RoundedCornerShape(20.dp),
                                colors = ButtonDefaults.filledTonalButtonColors(
                                    containerColor = Color.White.copy(alpha = 0.2f),
                                    contentColor = Color.White
                                ),
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                modifier = Modifier.padding(end = 8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Language,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp),
                                    tint = Color.White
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
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    if (passed && onContinueNext != null) {
                        Button(
                            onClick = onContinueNext,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF059669)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("result_continue_next_button")
                        ) {
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "अगला विषय / अध्याय जारी रखें"
                                    AppLanguage.GUJARATI -> "આગળનો વિષય / પ્રકરણ ચાલુ રાખો"
                                    AppLanguage.ENGLISH -> "Continue to Next"
                                },
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = onStudyAgain,
                            shape = RoundedCornerShape(12.dp),
                            border = androidx.compose.foundation.BorderStroke(1.5.dp, PrimaryBlue),
                            modifier = Modifier
                                .weight(1f)
                                .height(46.dp)
                                .testTag("result_study_again_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.MenuBook,
                                contentDescription = null,
                                tint = PrimaryBlue,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "दोबारा पढ़ें (Review)"
                                    AppLanguage.GUJARATI -> "ફરી વાંચો (Review)"
                                    AppLanguage.ENGLISH -> "Review / Study"
                                },
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlue,
                                fontSize = 13.sp
                            )
                        }

                        Button(
                            onClick = onRetakeTest,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (passed) PrimaryBlue else Color(0xFFDC2626)
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .height(46.dp)
                                .testTag("result_retake_button")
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
                                    AppLanguage.HINDI -> "पुनः टेस्ट दें"
                                    AppLanguage.GUJARATI -> "ફરી ટેસ્ટ આપો"
                                    AppLanguage.ENGLISH -> "Retake Test"
                                },
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                fontSize = 13.sp
                            )
                        }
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
                .testTag("unified_result_list"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Main Result Overview Card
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
                        // Status Circular Trophy / Warning Icon
                        Box(
                            modifier = Modifier
                                .size(76.dp)
                                .clip(CircleShape)
                                .background(statusBg)
                                .border(2.dp, statusBorder, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (passed) Icons.Default.EmojiEvents else Icons.Default.Warning,
                                contentDescription = null,
                                tint = statusColor,
                                modifier = Modifier.size(44.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Status Badge: PASSED / NEEDS PRACTICE
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = statusBg,
                            border = androidx.compose.foundation.BorderStroke(1.dp, statusBorder)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = if (passed) Icons.Default.CheckCircle else Icons.Default.Close,
                                    contentDescription = null,
                                    tint = statusColor,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (passed) {
                                        when (currentLanguage) {
                                            AppLanguage.HINDI -> "उत्तीर्ण (PASSED)"
                                            AppLanguage.GUJARATI -> "પાસ (PASSED)"
                                            AppLanguage.ENGLISH -> "PASSED"
                                        }
                                    } else {
                                        when (currentLanguage) {
                                            AppLanguage.HINDI -> "अधिक अभ्यास आवश्यक (NEEDS PRACTICE)"
                                            AppLanguage.GUJARATI -> "વધુ પ્રેક્ટિસ જરૂરી (NEEDS PRACTICE)"
                                            AppLanguage.ENGLISH -> "NEEDS PRACTICE"
                                        }
                                    },
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontWeight = FontWeight.Black,
                                        color = statusColor,
                                        fontSize = 13.sp
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Chapter / Topic Name
                        Text(
                            text = title.get(currentLanguage),
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = DarkBlue,
                                fontSize = 17.sp,
                                textAlign = TextAlign.Center
                            )
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        // Feedback message
                        Text(
                            text = if (passed) {
                                when (currentLanguage) {
                                    AppLanguage.HINDI -> "शानदार प्रदर्शन! आपने 80% या उससे अधिक अंक प्राप्त किए हैं।"
                                    AppLanguage.GUJARATI -> "ઉત્કૃષ્ટ પ્રદર્શન! તમે 80% કે તેથી વધુ ગુણ મેળવ્યા છે."
                                    AppLanguage.ENGLISH -> "Great job! You achieved 80% or higher."
                                }
                            } else {
                                when (currentLanguage) {
                                    AppLanguage.HINDI -> "उत्तीर्ण होने के लिए कम से कम $passingRequiredCount/$totalQuestions सही उत्तर आवश्यक हैं।"
                                    AppLanguage.GUJARATI -> "પાસ થવા માટે ઓછામાં ઓછા $passingRequiredCount/$totalQuestions સાચા જવાબો જરૂરી છે."
                                    AppLanguage.ENGLISH -> "You need at least $passingRequiredCount/$totalQuestions correct to pass."
                                }
                            },
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = SecondaryText,
                                textAlign = TextAlign.Center,
                                fontSize = 12.5.sp
                            )
                        )

                        Spacer(modifier = Modifier.height(18.dp))

                        // 4-Column Stat Box (Total, Correct, Incorrect, Percentage)
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = Color(0xFFF8FAFC),
                            border = androidx.compose.foundation.BorderStroke(1.dp, AppBorder),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 12.dp, horizontal = 8.dp),
                                horizontalArrangement = Arrangement.SpaceEvenly,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                MetricColumn(
                                    value = "$totalQuestions",
                                    label = when (currentLanguage) {
                                        AppLanguage.HINDI -> "कुल प्रश्न"
                                        AppLanguage.GUJARATI -> "કુલ પ્રશ્નો"
                                        AppLanguage.ENGLISH -> "Total Qs"
                                    },
                                    valueColor = DarkBlue
                                )
                                MetricDivider()
                                MetricColumn(
                                    value = "$score",
                                    label = when (currentLanguage) {
                                        AppLanguage.HINDI -> "सही उत्तर"
                                        AppLanguage.GUJARATI -> "સાચા ઉત્તર"
                                        AppLanguage.ENGLISH -> "Correct"
                                    },
                                    valueColor = Color(0xFF059669)
                                )
                                MetricDivider()
                                MetricColumn(
                                    value = "$incorrectCount",
                                    label = when (currentLanguage) {
                                        AppLanguage.HINDI -> "गलत उत्तर"
                                        AppLanguage.GUJARATI -> "ખોટા ઉત્તર"
                                        AppLanguage.ENGLISH -> "Incorrect"
                                    },
                                    valueColor = Color(0xFFDC2626)
                                )
                                MetricDivider()
                                MetricColumn(
                                    value = "${percentage.toInt()}%",
                                    label = when (currentLanguage) {
                                        AppLanguage.HINDI -> "प्रतिशत"
                                        AppLanguage.GUJARATI -> "ટકાવારી"
                                        AppLanguage.ENGLISH -> "Percentage"
                                    },
                                    valueColor = statusColor
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Passing Rule Pill
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Color(0xFFEFF6FF),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFBFDBFE))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Info,
                                    contentDescription = null,
                                    tint = PrimaryBlue,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = when (currentLanguage) {
                                        AppLanguage.HINDI -> "पासिंग नियम: $passingCriteriaPercent% (न्यूनतम $passingRequiredCount/$totalQuestions सही उत्तर)"
                                        AppLanguage.GUJARATI -> "પાસિંગ નિયમ: $passingCriteriaPercent% (ઓછામાં ઓછા $passingRequiredCount/$totalQuestions સાચા)"
                                        AppLanguage.ENGLISH -> "Passing Rule: $passingCriteriaPercent% (Min $passingRequiredCount/$totalQuestions correct)"
                                    },
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = DarkBlue,
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 11.sp
                                    )
                                )
                            }
                        }
                    }
                }
            }

            // Question Review Section Header
            item {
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
                            imageVector = Icons.Default.MenuBook,
                            contentDescription = null,
                            tint = PrimaryBlue,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = when (currentLanguage) {
                                AppLanguage.HINDI -> "विस्तृत उत्तर और व्याख्या समीक्षा"
                                AppLanguage.GUJARATI -> "વિગતવાર ઉત્તર અને સમજૂતી સમીક્ષા"
                                AppLanguage.ENGLISH -> "Detailed Answer & Explanation Review"
                            },
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = DarkBlue,
                                fontSize = 15.sp
                            )
                        )
                        Text(
                            text = when (currentLanguage) {
                                AppLanguage.HINDI -> "प्रत्येक प्रश्न का अपना चयनित उत्तर, सही उत्तर और व्याख्या देखें"
                                AppLanguage.GUJARATI -> "દરેક પ્રશ્ન માટે પસંદ કરેલ ઉત્તર, સાચો ઉત્તર અને સમજૂતી જુઓ"
                                AppLanguage.ENGLISH -> "Review your answer, correct answer, and explanation"
                            },
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = SecondaryText,
                                fontSize = 11.5.sp
                            )
                        )
                    }
                }
            }

            // Question Cards with User Answer, Correct Answer Highlighted, Check/Cross, and Explanation
            itemsIndexed(questions) { index, qData ->
                val isCorrect = qData.selectedOptionIndex == qData.correctOptionIndex
                val isAnswered = qData.selectedOptionIndex != null

                val itemBorder = if (isCorrect) Color(0xFF86EFAC) else Color(0xFFFCA5A5)

                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, itemBorder, RoundedCornerShape(16.dp))
                        .testTag("result_review_card_${index + 1}")
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        // Question Header with check / cross badge
                        Row(
                            verticalAlignment = Alignment.Top,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(28.dp)
                                    .clip(CircleShape)
                                    .background(if (isCorrect) Color(0xFF059669) else Color(0xFFDC2626)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (isCorrect) Icons.Default.Check else Icons.Default.Close,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Q${index + 1}. ${qData.questionText.get(currentLanguage)}",
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = PrimaryText,
                                        lineHeight = 20.sp,
                                        fontSize = 14.sp
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Selected Option Display
                        val selectedText = if (isAnswered && qData.selectedOptionIndex!! in qData.options.indices) {
                            qData.options[qData.selectedOptionIndex].get(currentLanguage)
                        } else {
                            when (currentLanguage) {
                                AppLanguage.HINDI -> "कोई उत्तर नहीं चुना गया"
                                AppLanguage.GUJARATI -> "કોઈ ઉત્તર પસંદ કર્યો નથી"
                                AppLanguage.ENGLISH -> "Not Answered"
                            }
                        }

                        val correctText = qData.options.getOrNull(qData.correctOptionIndex)?.get(currentLanguage) ?: ""

                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (isCorrect) Color(0xFFECFDF5) else Color(0xFFFEF2F2),
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (isCorrect) Color(0xFFA7F3D0) else Color(0xFFFECACA)
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = if (isCorrect) Icons.Default.CheckCircle else Icons.Default.Close,
                                        contentDescription = null,
                                        tint = if (isCorrect) Color(0xFF059669) else Color(0xFFDC2626),
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = when (currentLanguage) {
                                            AppLanguage.HINDI -> "आपका उत्तर: $selectedText"
                                            AppLanguage.GUJARATI -> "તમારો ઉત્તર: $selectedText"
                                            AppLanguage.ENGLISH -> "Your Answer: $selectedText"
                                        },
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            fontWeight = FontWeight.SemiBold,
                                            color = if (isCorrect) Color(0xFF059669) else Color(0xFFDC2626),
                                            fontSize = 12.5.sp
                                        )
                                    )
                                }

                                if (!isCorrect) {
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Default.CheckCircle,
                                            contentDescription = null,
                                            tint = Color(0xFF059669),
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = when (currentLanguage) {
                                                AppLanguage.HINDI -> "सही उत्तर: $correctText"
                                                AppLanguage.GUJARATI -> "સાચો ઉત્તર: $correctText"
                                                AppLanguage.ENGLISH -> "Correct Answer: $correctText"
                                            },
                                            style = MaterialTheme.typography.bodySmall.copy(
                                                fontWeight = FontWeight.Bold,
                                                color = Color(0xFF059669),
                                                fontSize = 12.5.sp
                                            )
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Explanation Container
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Color(0xFFF1F5F9),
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
                                        .size(15.dp)
                                        .padding(top = 1.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "${when (currentLanguage) {
                                        AppLanguage.HINDI -> "व्याख्या: "
                                        AppLanguage.GUJARATI -> "સમજૂતી: "
                                        AppLanguage.ENGLISH -> "Explanation: "
                                    }}${qData.explanation.get(currentLanguage)}",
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
}

@Composable
private fun MetricColumn(
    value: String,
    label: String,
    valueColor: Color
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Black,
                color = valueColor,
                fontSize = 18.sp
            )
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                color = SecondaryText,
                fontSize = 10.5.sp
            )
        )
    }
}

@Composable
private fun MetricDivider() {
    Box(
        modifier = Modifier
            .height(28.dp)
            .width(1.dp)
            .background(Color(0xFFE2E8F0))
    )
}
