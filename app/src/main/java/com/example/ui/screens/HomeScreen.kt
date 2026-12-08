package com.example.ui.screens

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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.Help
import androidx.compose.material.icons.filled.Laptop
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lesson.model.AppLanguage
import com.example.model.CopaOption
import com.example.model.copaOptionsList
import com.example.ui.theme.AppBackground
import com.example.ui.theme.AppBorder
import com.example.ui.theme.DarkBlue
import com.example.ui.theme.PrimaryBlue
import com.example.ui.theme.PrimaryText
import com.example.ui.theme.SecondaryBlue

@Composable
fun HomeScreen(
    currentLanguage: AppLanguage,
    onSettingsClick: () -> Unit,
    onOptionSelected: (CopaOption) -> Unit,
    modifier: Modifier = Modifier
) {
    val statusBarPadding = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(AppBackground)
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 32.dp)
        ) {
            // Header Top Bar with Curved Gradient Background
            item {
                HomeHeaderSection(
                    statusBarPadding = statusBarPadding,
                    onSettingsClick = onSettingsClick
                )
            }

            // Welcome Section
            item {
                Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)) {
                    HomeWelcomeBanner(language = currentLanguage)
                }
            }

            // 2x2 Grid for Lessons, Practical, Videos, Quiz
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Row 1: Lessons & Practical
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        val lessonOption = copaOptionsList.firstOrNull { it.id == "lesson" }
                        val practicalOption = copaOptionsList.firstOrNull { it.id == "practical" }

                        if (lessonOption != null) {
                            Box(modifier = Modifier.weight(1f)) {
                                ModernOptionCard(
                                    option = lessonOption,
                                    language = currentLanguage,
                                    cardBgColors = listOf(Color(0xFFEBF3FF), Color(0xFFFFFFFF), Color(0xFFDCEBFF)),
                                    circleColor = Color(0xFF0072F5),
                                    accentColor = Color(0xFF0756D9),
                                    cardIcon = Icons.AutoMirrored.Filled.MenuBook,
                                    watermarkIcon = Icons.AutoMirrored.Filled.MenuBook,
                                    onClick = { onOptionSelected(lessonOption) }
                                )
                            }
                        }

                        if (practicalOption != null) {
                            Box(modifier = Modifier.weight(1f)) {
                                ModernOptionCard(
                                    option = practicalOption,
                                    language = currentLanguage,
                                    cardBgColors = listOf(Color(0xFFEAFAF1), Color(0xFFFFFFFF), Color(0xFFD4F5E2)),
                                    circleColor = Color(0xFF10B981),
                                    accentColor = Color(0xFF059669),
                                    cardIcon = Icons.Default.Laptop,
                                    watermarkIcon = Icons.Default.Computer,
                                    onClick = { onOptionSelected(practicalOption) }
                                )
                            }
                        }
                    }

                    // Row 2: Videos & Quiz
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        val videosOption = copaOptionsList.firstOrNull { it.id == "videos" }
                        val quizOption = copaOptionsList.firstOrNull { it.id == "quiz" }

                        if (videosOption != null) {
                            Box(modifier = Modifier.weight(1f)) {
                                ModernOptionCard(
                                    option = videosOption,
                                    language = currentLanguage,
                                    cardBgColors = listOf(Color(0xFFFFF3E0), Color(0xFFFFFFFF), Color(0xFFFFE0B2)),
                                    circleColor = Color(0xFFFF5722),
                                    accentColor = Color(0xFFE65100),
                                    cardIcon = Icons.Default.PlayArrow,
                                    watermarkIcon = Icons.Default.PlayArrow,
                                    onClick = { onOptionSelected(videosOption) }
                                )
                            }
                        }

                        if (quizOption != null) {
                            Box(modifier = Modifier.weight(1f)) {
                                ModernOptionCard(
                                    option = quizOption,
                                    language = currentLanguage,
                                    cardBgColors = listOf(Color(0xFFF3E8FF), Color(0xFFFFFFFF), Color(0xFFE9D5FF)),
                                    circleColor = Color(0xFF8B5CF6),
                                    accentColor = Color(0xFF7C3AED),
                                    cardIcon = Icons.Default.Help,
                                    watermarkIcon = Icons.Default.Help,
                                    onClick = { onOptionSelected(quizOption) }
                                )
                            }
                        }
                    }

                    // Row 3: Full Width Progress Card
                    val progressOption = copaOptionsList.firstOrNull { it.id == "progress" }
                    if (progressOption != null) {
                        ModernWideProgressCard(
                            option = progressOption,
                            language = currentLanguage,
                            onClick = { onOptionSelected(progressOption) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun HomeHeaderSection(
    statusBarPadding: androidx.compose.ui.unit.Dp,
    onSettingsClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(130.dp + statusBarPadding)
    ) {
        // Gradient background with wave bottom
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height

            val gradientBrush = Brush.verticalGradient(
                colors = listOf(DarkBlue, PrimaryBlue, SecondaryBlue.copy(alpha = 0.9f))
            )

            val path = Path().apply {
                moveTo(0f, 0f)
                lineTo(width, 0f)
                lineTo(width, height - 28f)
                cubicTo(
                    width * 0.75f, height,
                    width * 0.35f, height - 36f,
                    0f, height - 12f
                )
                close()
            }
            drawPath(path = path, brush = gradientBrush)
        }

        // Top bar content
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = statusBarPadding + 10.dp, start = 16.dp, end = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Settings button on left
            IconButton(
                onClick = onSettingsClick,
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.18f))
                    .testTag("home_settings_button")
            ) {
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = "Settings",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Divider vertical line
            Box(
                modifier = Modifier
                    .height(30.dp)
                    .width(1.dp)
                    .background(Color.White.copy(alpha = 0.3f))
            )

            Spacer(modifier = Modifier.width(14.dp))

            // App Logo Icon: Blue Circle with Graduation Cap atop Monitor
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(CircleShape)
                    .background(Color.White)
                    .border(2.dp, Color(0xFF60A5FA), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Computer,
                    contentDescription = "COPA Logo",
                    tint = PrimaryBlue,
                    modifier = Modifier.size(26.dp)
                )
                // Graduation cap floating badge
                Icon(
                    imageVector = Icons.Default.School,
                    contentDescription = null,
                    tint = DarkBlue,
                    modifier = Modifier
                        .size(16.dp)
                        .align(Alignment.TopEnd)
                        .offset(x = 2.dp, y = (-2).dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Title: COPA LEARN (Yellow LEARN, White COPA)
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "COPA ",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 0.5.sp
                        ),
                        color = Color.White
                    )
                    Text(
                        text = "LEARN",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 0.5.sp
                        ),
                        color = Color(0xFFFFD600) // Vivid Yellow
                    )
                }

                Text(
                    text = "Computer Operator & Programming Assistant",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium
                    ),
                    color = Color.White.copy(alpha = 0.9f)
                )
            }
        }
    }
}

@Composable
private fun HomeWelcomeBanner(language: AppLanguage) {
    val titleText = when (language) {
        AppLanguage.HINDI -> "COPA प्रशिक्षण में आपका स्वागत है"
        AppLanguage.GUJARATI -> "COPA તાલીમમાં તમારું સ્વાગત છે"
        AppLanguage.ENGLISH -> "Welcome to COPA Training"
    }

    val subtitleText = when (language) {
        AppLanguage.HINDI -> "मॉड्यूल शुरू करने के लिए नीचे दिए गए किसी भी अनुभाग का चयन करें।"
        AppLanguage.GUJARATI -> "મોડ્યુલ શરૂ કરવા નીચેના કોઈપણ વિભાગને પસંદ કરો."
        AppLanguage.ENGLISH -> "Select any section below to start exploring modules."
    }

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = Color(0xFFF0F6FF),
        border = androidx.compose.foundation.BorderStroke(1.5.dp, AppBorder),
        shadowElevation = 2.dp,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("home_welcome_banner")
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Megaphone Icon container
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.radialGradient(
                            listOf(Color(0xFF3B82F6), Color(0xFF1D4ED8))
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Campaign,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            // Thin vertical separator line
            Box(
                modifier = Modifier
                    .height(38.dp)
                    .width(1.5.dp)
                    .background(Color(0xFFC3D9FF))
            )

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = titleText,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    color = PrimaryText
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitleText,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Normal
                    ),
                    color = Color(0xFF475569)
                )
            }
        }
    }
}

@Composable
private fun ModernOptionCard(
    option: CopaOption,
    language: AppLanguage,
    cardBgColors: List<Color>,
    circleColor: Color,
    accentColor: Color,
    cardIcon: ImageVector,
    watermarkIcon: ImageVector,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .testTag(option.testTag)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = ripple(bounded = true, color = accentColor.copy(alpha = 0.2f)),
                onClick = onClick
            )
            .border(
                width = 1.5.dp,
                color = accentColor.copy(alpha = 0.25f),
                shape = RoundedCornerShape(24.dp)
            )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(cardBgColors))
        ) {
            // Decorative background watermark icon
            Icon(
                imageVector = watermarkIcon,
                contentDescription = null,
                tint = accentColor.copy(alpha = 0.08f),
                modifier = Modifier
                    .size(90.dp)
                    .align(Alignment.TopEnd)
                    .offset(x = 10.dp, y = (-8).dp)
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp, vertical = 14.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Circular icon in center-top
                Box(
                    modifier = Modifier
                        .size(68.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.radialGradient(
                                colors = listOf(circleColor.copy(alpha = 0.9f), circleColor)
                            )
                        )
                        .shadow(4.dp, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = cardIcon,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(34.dp)
                    )
                }

                // Title label
                Text(
                    text = option.title.get(language),
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Black
                    ),
                    color = PrimaryText,
                    textAlign = TextAlign.Center,
                    maxLines = 2
                )

                // Circular forward arrow button at bottom center
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(accentColor)
                        .shadow(2.dp, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Open ${option.title.get(language)}",
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun ModernWideProgressCard(
    option: CopaOption,
    language: AppLanguage,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(115.dp)
            .testTag(option.testTag)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = ripple(bounded = true, color = Color(0xFF0D9488).copy(alpha = 0.2f)),
                onClick = onClick
            )
            .border(
                width = 1.5.dp,
                color = Color(0xFF10B981).copy(alpha = 0.35f),
                shape = RoundedCornerShape(24.dp)
            )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        listOf(Color(0xFFE6F9F0), Color(0xFFFFFFFF), Color(0xFFD1FAE5))
                    )
                )
        ) {
            // Watermark icon on the right
            Icon(
                imageVector = Icons.Default.BarChart,
                contentDescription = null,
                tint = Color(0xFF10B981).copy(alpha = 0.1f),
                modifier = Modifier
                    .size(100.dp)
                    .align(Alignment.CenterEnd)
                    .offset(x = 10.dp)
            )

            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Circular Green Icon with Rising Bar Chart
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.radialGradient(
                                    listOf(Color(0xFF34D399), Color(0xFF059669))
                                )
                            )
                            .shadow(4.dp, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.BarChart,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(34.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(18.dp))

                    Column {
                        Text(
                            text = option.title.get(language),
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Black
                            ),
                            color = PrimaryText
                        )
                        Text(
                            text = option.description.get(language),
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium
                            ),
                            color = Color(0xFF047857)
                        )
                    }
                }

                // Circular Forward Arrow Button
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF059669))
                        .shadow(2.dp, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Open Progress",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}
