package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Help
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lesson.model.AppLanguage
import com.example.ui.theme.AppBorder
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.SecondaryText

enum class CopaNavSection(val id: String) {
    LESSONS("lesson"),
    PRACTICAL("practical"),
    VIDEOS("videos"),
    QUIZ("quiz"),
    PROGRESS("progress")
}

data class CopaNavItem(
    val section: CopaNavSection,
    val icon: ImageVector,
    val labelEn: String,
    val labelHi: String,
    val labelGu: String,
    val testTag: String
)

val copaNavItems = listOf(
    CopaNavItem(
        section = CopaNavSection.LESSONS,
        icon = Icons.AutoMirrored.Filled.MenuBook,
        labelEn = "Lessons",
        labelHi = "लेसन",
        labelGu = "લેશન",
        testTag = "nav_item_lessons"
    ),
    CopaNavItem(
        section = CopaNavSection.PRACTICAL,
        icon = Icons.Default.Build,
        labelEn = "Practical",
        labelHi = "प्रैक्टिकल",
        labelGu = "પ્રેક્ટિકલ",
        testTag = "nav_item_practical"
    ),
    CopaNavItem(
        section = CopaNavSection.VIDEOS,
        icon = Icons.Default.PlayCircle,
        labelEn = "Videos",
        labelHi = "वीडियो",
        labelGu = "વીડિયો",
        testTag = "nav_item_videos"
    ),
    CopaNavItem(
        section = CopaNavSection.QUIZ,
        icon = Icons.Default.Help,
        labelEn = "Quiz",
        labelHi = "क्विज",
        labelGu = "ક્વિઝ",
        testTag = "nav_item_quiz"
    ),
    CopaNavItem(
        section = CopaNavSection.PROGRESS,
        icon = Icons.Default.BarChart,
        labelEn = "Progress",
        labelHi = "प्रगति",
        labelGu = "પ્રગતિ",
        testTag = "nav_item_progress"
    )
)

@Composable
fun CopaBottomNavigationBar(
    currentSection: CopaNavSection,
    currentLanguage: AppLanguage,
    onSectionSelected: (CopaNavSection) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(elevation = 8.dp)
            .border(width = 1.dp, color = AppBorder),
        color = Color.White
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .windowInsetsPadding(WindowInsets.navigationBars)
                .height(64.dp)
                .padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            copaNavItems.forEach { item ->
                val isSelected = item.section == currentSection
                val label = when (currentLanguage) {
                    AppLanguage.HINDI -> item.labelHi
                    AppLanguage.GUJARATI -> item.labelGu
                    AppLanguage.ENGLISH -> item.labelEn
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = ripple(bounded = true, color = PrimaryBlue.copy(alpha = 0.2f)),
                            onClick = { onSectionSelected(item.section) }
                        )
                        .testTag(item.testTag)
                        .padding(vertical = 6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (isSelected) PrimaryBlue.copy(alpha = 0.12f) else Color.Transparent)
                                .padding(horizontal = 14.dp, vertical = 4.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = label,
                                tint = if (isSelected) PrimaryBlue else SecondaryText,
                                modifier = Modifier.size(24.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(2.dp))

                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 11.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                            ),
                            color = if (isSelected) PrimaryBlue else SecondaryText
                        )
                    }
                }
            }
        }
    }
}
