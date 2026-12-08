package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.LanguagePreferences
import com.example.lesson.model.AppLanguage
import com.example.lesson.ui.LessonMainContainer
import com.example.model.CopaOption
import com.example.ui.components.CopaNavSection
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.PracticalScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.VideosScreen
import com.example.ui.theme.CopaLearnTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CopaLearnTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CopaLearnApp()
                }
            }
        }
    }
}

sealed interface AppDestination {
    data object Home : AppDestination
    data object Settings : AppDestination
    data class Lessons(val initialChapterQuizId: Int? = null) : AppDestination
    data object Practical : AppDestination
    data object Videos : AppDestination
    data object Quiz : AppDestination
    data object Progress : AppDestination
}

@Composable
fun CopaLearnApp() {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val languagePreferences = remember { LanguagePreferences.getInstance(context) }
    val currentLanguage by languagePreferences.languageFlow.collectAsStateWithLifecycle(
        initialValue = AppLanguage.ENGLISH
    )
    val isTestingMode by languagePreferences.testingModeFlow.collectAsStateWithLifecycle(
        initialValue = false
    )

    var currentDestination by remember { mutableStateOf<AppDestination>(AppDestination.Home) }

    fun navigateToSection(section: CopaNavSection) {
        currentDestination = when (section) {
            CopaNavSection.LESSONS -> AppDestination.Lessons()
            CopaNavSection.PRACTICAL -> AppDestination.Practical
            CopaNavSection.VIDEOS -> AppDestination.Videos
            CopaNavSection.QUIZ -> AppDestination.Quiz
            CopaNavSection.PROGRESS -> AppDestination.Progress
        }
    }

    AnimatedContent(
        targetState = currentDestination,
        transitionSpec = {
            fadeIn() togetherWith fadeOut()
        },
        label = "AppScreenTransition"
    ) { destination ->
        when (destination) {
            is AppDestination.Home -> {
                HomeScreen(
                    currentLanguage = currentLanguage,
                    onSettingsClick = {
                        currentDestination = AppDestination.Settings
                    },
                    onOptionSelected = { optionChosen ->
                        when (optionChosen.id) {
                            "lesson" -> currentDestination = AppDestination.Lessons()
                            "practical" -> currentDestination = AppDestination.Practical
                            "videos" -> currentDestination = AppDestination.Videos
                            "quiz" -> currentDestination = AppDestination.Quiz
                            "progress" -> currentDestination = AppDestination.Progress
                            else -> currentDestination = AppDestination.Lessons()
                        }
                    }
                )
            }

            is AppDestination.Settings -> {
                SettingsScreen(
                    currentLanguage = currentLanguage,
                    isTestingMode = isTestingMode,
                    onToggleTestingMode = { enabled ->
                        coroutineScope.launch {
                            languagePreferences.saveTestingMode(enabled)
                        }
                    },
                    onSaveLanguage = { newLanguage ->
                        coroutineScope.launch {
                            languagePreferences.saveLanguage(newLanguage)
                            currentDestination = AppDestination.Home
                        }
                    },
                    onBackClick = {
                        currentDestination = AppDestination.Home
                    }
                )
            }

            is AppDestination.Lessons -> {
                LessonMainContainer(
                    onExitLessonSection = {
                        currentDestination = AppDestination.Home
                    },
                    onNavigateSection = { section ->
                        navigateToSection(section)
                    },
                    initialChapterTestId = destination.initialChapterQuizId
                )
            }

            is AppDestination.Practical -> {
                PracticalScreen(
                    currentLanguage = currentLanguage,
                    onBackClick = {
                        currentDestination = AppDestination.Home
                    },
                    onNavigateSection = { section ->
                        navigateToSection(section)
                    }
                )
            }

            is AppDestination.Videos -> {
                VideosScreen(
                    currentLanguage = currentLanguage,
                    onBackClick = {
                        currentDestination = AppDestination.Home
                    },
                    onNavigateSection = { section ->
                        navigateToSection(section)
                    }
                )
            }

            is AppDestination.Quiz -> {
                QuizScreen(
                    currentLanguage = currentLanguage,
                    onBackClick = {
                        currentDestination = AppDestination.Home
                    },
                    onNavigateSection = { section ->
                        navigateToSection(section)
                    },
                    onStartQuiz = { chapterId ->
                        currentDestination = AppDestination.Lessons(initialChapterQuizId = chapterId)
                    }
                )
            }

            is AppDestination.Progress -> {
                ProgressScreen(
                    currentLanguage = currentLanguage,
                    onBackClick = {
                        currentDestination = AppDestination.Home
                    },
                    onOpenLessonSection = {
                        currentDestination = AppDestination.Lessons()
                    },
                    onNavigateSection = { section ->
                        navigateToSection(section)
                    }
                )
            }
        }
    }
}
