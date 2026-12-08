package com.example.quiz.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lesson.model.AppLanguage
import com.example.quiz.model.MainQuizAttemptRecord
import com.example.quiz.model.formatQuizDuration
import com.example.ui.theme.AppBorder
import com.example.ui.theme.DarkBlue
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.PrimaryText
import com.example.ui.theme.SecondaryText
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun FullMockTestHistoryEmptyCard(
    currentLanguage: AppLanguage,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, AppBorder, RoundedCornerShape(16.dp))
            .testTag("full_mock_history_empty_card")
    ) {
        Column(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFEFF6FF)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.WorkspacePremium,
                    contentDescription = null,
                    tint = PrimaryBlue,
                    modifier = Modifier.size(26.dp)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = when (currentLanguage) {
                    AppLanguage.HINDI -> "अभी तक कोई फुल कोपा मॉक टेस्ट प्रयास नहीं किया गया है।"
                    AppLanguage.GUJARATI -> "હજુ સુધી કોઈ ફુલ કોપા મોક ટેસ્ટ પ્રયાસ કરવામાં આવ્યો નથી."
                    AppLanguage.ENGLISH -> "No Full COPA Mock Test attempts yet."
                },
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = PrimaryText,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = when (currentLanguage) {
                    AppLanguage.HINDI -> "क्विज़ अनुभाग में फुल कोपा मॉक टेस्ट पूरा करने पर आपका टेस्ट इतिहास यहाँ दिखाई देगा।"
                    AppLanguage.GUJARATI -> "ક્વિઝ વિભાગમાં ફુલ કોપા મોક ટેસ્ટ પૂર્ણ કર્યા પછી તમારો ટેસ્ટ ઇતિહાસ અહીં દેખાશે."
                    AppLanguage.ENGLISH -> "Complete a Full COPA Mock Test in the Quiz section to view your test history here."
                },
                style = MaterialTheme.typography.bodySmall,
                color = SecondaryText,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun FullMockTestHistoryCard(
    attemptNumber: Int,
    attempt: MainQuizAttemptRecord,
    currentLanguage: AppLanguage,
    modifier: Modifier = Modifier
) {
    val isPassed = attempt.passed
    val statusColor = if (isPassed) Color(0xFF059669) else Color(0xFFDC2626)
    val statusBg = if (isPassed) Color(0xFFECFDF5) else Color(0xFFFEF2F2)
    val borderColor = if (isPassed) Color(0xFF86EFAC) else Color(0xFFFECACA)

    val dateFormat = remember { SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.US) }
    val formattedDate = remember(attempt.timestamp) { dateFormat.format(Date(attempt.timestamp)) }
    val formattedPercentage = remember(attempt.percentage) {
        if (attempt.percentage % 1f == 0f) {
            "${attempt.percentage.toInt()}%"
        } else {
            String.format(Locale.US, "%.1f%%", attempt.percentage)
        }
    }
    val passingMarksText = "${attempt.passingMarks}/${attempt.totalQuestions}"
    val finalScoreText = "${attempt.correctAnswers}/${attempt.totalQuestions}"
    val statusLabel = if (isPassed) "PASS" else "FAIL"

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = modifier
            .fillMaxWidth()
            .shadow(elevation = 2.dp, shape = RoundedCornerShape(18.dp))
            .border(width = 1.dp, color = borderColor, shape = RoundedCornerShape(18.dp))
            .testTag("full_mock_history_card_$attemptNumber")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Header: Icon, Title, Attempt #, Date & Time, PASS/FAIL Badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(statusBg),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (isPassed) Icons.Default.CheckCircle else Icons.Default.Close,
                        contentDescription = statusLabel,
                        tint = statusColor,
                        modifier = Modifier.size(22.dp)
                    )
                }

                Spacer(modifier = Modifier.width(10.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = when (currentLanguage) {
                            AppLanguage.HINDI -> "फुल कोपा मॉक टेस्ट #$attemptNumber"
                            AppLanguage.GUJARATI -> "ફુલ કોપા મોક ટેસ્ટ #$attemptNumber"
                            AppLanguage.ENGLISH -> "Full COPA Mock Test #$attemptNumber"
                        },
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = DarkBlue,
                            fontSize = 14.sp
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = formattedDate,
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = SecondaryText,
                            fontSize = 11.sp
                        )
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = statusBg,
                    border = BorderStroke(1.dp, borderColor)
                ) {
                    Text(
                        text = statusLabel,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = statusColor,
                            fontSize = 11.sp
                        ),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            // Highlight Strip: Final Score, Percentage, Passing Marks, Time Taken
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFFF8FAFC),
                border = BorderStroke(1.dp, AppBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "अंतिम स्कोर"
                                    AppLanguage.GUJARATI -> "અંતિમ સ્કોર"
                                    AppLanguage.ENGLISH -> "Final Score"
                                },
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = SecondaryText,
                                    fontSize = 10.5.sp
                                )
                            )
                            Text(
                                text = "$finalScoreText ($formattedPercentage)",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    color = statusColor,
                                    fontSize = 16.sp
                                )
                            )
                        }

                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "पासिंग मार्क्स"
                                    AppLanguage.GUJARATI -> "પાસિંગ માર્ક્સ"
                                    AppLanguage.ENGLISH -> "Passing Marks"
                                },
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = SecondaryText,
                                    fontSize = 10.5.sp
                                )
                            )
                            Text(
                                text = "$passingMarksText (60%)",
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = PrimaryBlue,
                                    fontSize = 13.sp
                                )
                            )
                        }
                    }

                    if (attempt.timeTakenSeconds > 0L) {
                        HorizontalDivider(color = AppBorder)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Schedule,
                                contentDescription = null,
                                tint = PrimaryBlue,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = when (currentLanguage) {
                                    AppLanguage.HINDI -> "लिया गया समय: ${formatQuizDuration(attempt.timeTakenSeconds)}"
                                    AppLanguage.GUJARATI -> "લીધેલ સમય: ${formatQuizDuration(attempt.timeTakenSeconds)}"
                                    AppLanguage.ENGLISH -> "Time Taken: ${formatQuizDuration(attempt.timeTakenSeconds)}"
                                },
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.SemiBold,
                                    color = PrimaryText,
                                    fontSize = 11.5.sp
                                )
                            )
                        }
                    }
                }
            }

            // Detailed Question Breakdown: Total, Attempted, Correct, Wrong, Unattempted
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                HistoryStatChip(
                    modifier = Modifier.weight(1f),
                    label = when (currentLanguage) {
                        AppLanguage.HINDI -> "कुल"
                        AppLanguage.GUJARATI -> "કુલ"
                        AppLanguage.ENGLISH -> "Total"
                    },
                    value = "${attempt.totalQuestions}",
                    valueColor = DarkBlue,
                    bgColor = Color(0xFFEFF6FF)
                )
                HistoryStatChip(
                    modifier = Modifier.weight(1f),
                    label = when (currentLanguage) {
                        AppLanguage.HINDI -> "प्रयास"
                        AppLanguage.GUJARATI -> "પ્રયાસ"
                        AppLanguage.ENGLISH -> "Attempted"
                    },
                    value = "${attempt.attemptedQuestions}",
                    valueColor = PrimaryBlue,
                    bgColor = Color(0xFFF0F9FF)
                )
                HistoryStatChip(
                    modifier = Modifier.weight(1f),
                    label = when (currentLanguage) {
                        AppLanguage.HINDI -> "सही"
                        AppLanguage.GUJARATI -> "સાચા"
                        AppLanguage.ENGLISH -> "Correct"
                    },
                    value = "${attempt.correctAnswers}",
                    valueColor = Color(0xFF059669),
                    bgColor = Color(0xFFECFDF5)
                )
                HistoryStatChip(
                    modifier = Modifier.weight(1f),
                    label = when (currentLanguage) {
                        AppLanguage.HINDI -> "गलत"
                        AppLanguage.GUJARATI -> "ખોટા"
                        AppLanguage.ENGLISH -> "Wrong"
                    },
                    value = "${attempt.wrongAnswers}",
                    valueColor = Color(0xFFDC2626),
                    bgColor = Color(0xFFFEF2F2)
                )
                HistoryStatChip(
                    modifier = Modifier.weight(1f),
                    label = when (currentLanguage) {
                        AppLanguage.HINDI -> "शेष"
                        AppLanguage.GUJARATI -> "બાકી"
                        AppLanguage.ENGLISH -> "Unatt."
                    },
                    value = "${attempt.unattemptedQuestions}",
                    valueColor = Color(0xFFB45309),
                    bgColor = Color(0xFFFFFBEB)
                )
            }
        }
    }
}

@Composable
private fun HistoryStatChip(
    label: String,
    value: String,
    valueColor: Color,
    bgColor: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(bgColor)
            .border(1.dp, valueColor.copy(alpha = 0.16f), RoundedCornerShape(10.dp))
            .padding(vertical = 6.dp, horizontal = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.labelLarge.copy(
                fontWeight = FontWeight.ExtraBold,
                fontSize = 13.sp,
                color = valueColor
            ),
            maxLines = 1
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontSize = 9.5.sp,
                fontWeight = FontWeight.Medium,
                color = SecondaryText
            ),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center
        )
    }
}
