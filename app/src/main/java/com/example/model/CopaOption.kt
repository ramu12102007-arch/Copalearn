package com.example.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.lesson.model.LocalizedText
import com.example.ui.theme.LessonColor
import com.example.ui.theme.PracticalColor
import com.example.ui.theme.ProgressColor
import com.example.ui.theme.QuizColor
import com.example.ui.theme.VideosColor

data class CopaOption(
    val id: String,
    val title: LocalizedText,
    val description: LocalizedText,
    val icon: ImageVector,
    val accentColor: Color,
    val testTag: String
)

val copaOptionsList = listOf(
    CopaOption(
        id = "lesson",
        title = LocalizedText(
            en = "LESSON",
            hi = "लेसन (LESSON)",
            gu = "લેસન (LESSON)"
        ),
        description = LocalizedText(
            en = "Open Book & Study Notes",
            hi = "अध्याय अध्ययन और थ्योरी नोट्स",
            gu = "પ્રકરણ અભ્યાસ અને થીયરી નોટ્સ"
        ),
        icon = Icons.AutoMirrored.Filled.MenuBook,
        accentColor = LessonColor,
        testTag = "option_lesson"
    ),
    CopaOption(
        id = "practical",
        title = LocalizedText(
            en = "PRACTICAL",
            hi = "प्रैक्टिकल (PRACTICAL)",
            gu = "પ્રેક્ટિકલ (PRACTICAL)"
        ),
        description = LocalizedText(
            en = "Computer & Lab Tasks",
            hi = "कंप्यूटर और लैब कार्य",
            gu = "કોમ્પ્યુટર અને લેબ કાર્યો"
        ),
        icon = Icons.Default.Computer,
        accentColor = PracticalColor,
        testTag = "option_practical"
    ),
    CopaOption(
        id = "videos",
        title = LocalizedText(
            en = "VIDEOS",
            hi = "वीडियोज़ (VIDEOS)",
            gu = "વીડિયો (VIDEOS)"
        ),
        description = LocalizedText(
            en = "Video Lectures & Tutorials",
            hi = "वीडियो लेक्चर्स और ट्यूटोरियल्स",
            gu = "વિડીયો લેક્ચર્સ અને ટ્યુટોરિયલ્સ"
        ),
        icon = Icons.Default.PlayCircle,
        accentColor = VideosColor,
        testTag = "option_videos"
    ),
    CopaOption(
        id = "quiz",
        title = LocalizedText(
            en = "QUIZ",
            hi = "क्विज़ (QUIZ)",
            gu = "ક્વિઝ (QUIZ)"
        ),
        description = LocalizedText(
            en = "Brain Test & Practice MCQs",
            hi = "दिमागी टेस्ट और अभ्यास प्रश्न",
            gu = "બ્રેઈન ટેસ્ટ અને પ્રેક્ટિસ પ્રશ્નો"
        ),
        icon = Icons.Default.Psychology,
        accentColor = QuizColor,
        testTag = "option_quiz"
    ),
    CopaOption(
        id = "progress",
        title = LocalizedText(
            en = "PROGRESS",
            hi = "प्रगति (PROGRESS)",
            gu = "પ્રગતિ (PROGRESS)"
        ),
        description = LocalizedText(
            en = "Performance & Growth Chart",
            hi = "प्रदर्शन और प्रगति चार्ट",
            gu = "પરફોર્મન્સ અને પ્રગતિ ચાર્ટ"
        ),
        icon = Icons.Default.BarChart,
        accentColor = ProgressColor,
        testTag = "option_progress"
    )
)
