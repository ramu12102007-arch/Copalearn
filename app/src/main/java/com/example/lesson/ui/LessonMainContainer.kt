package com.example.lesson.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lesson.data.LessonRepository
import com.example.ui.components.CopaNavSection

@Composable
fun LessonMainContainer(
    onExitLessonSection: () -> Unit,
    onNavigateSection: (CopaNavSection) -> Unit = {},
    initialChapterTestId: Int? = null,
    modifier: Modifier = Modifier,
    viewModel: LessonViewModel = viewModel()
) {
    val screenState by viewModel.screenState.collectAsStateWithLifecycle()
    val currentLanguage by viewModel.currentLanguage.collectAsStateWithLifecycle()
    val completedTopics by viewModel.completedTopics.collectAsStateWithLifecycle()
    val testAttempts by viewModel.allTestAttempts.collectAsStateWithLifecycle()
    val unlockedChapters by viewModel.unlockedChapters.collectAsStateWithLifecycle()
    val isTestingMode by viewModel.isTestingMode.collectAsStateWithLifecycle()
    val userTestAnswers by viewModel.userTestAnswers.collectAsStateWithLifecycle()
    val activeQuizQuestions by viewModel.activeQuizQuestions.collectAsStateWithLifecycle()

    LaunchedEffect(initialChapterTestId) {
        if (initialChapterTestId != null) {
            viewModel.startChapterTest(initialChapterTestId)
        }
    }

    // Android back handler
    BackHandler {
        val handled = viewModel.handleBackPress()
        if (!handled) {
            onExitLessonSection()
        }
    }

    AnimatedContent(
        targetState = screenState,
        transitionSpec = { fadeIn() togetherWith fadeOut() },
        label = "LessonScreenTransition",
        modifier = modifier.fillMaxSize()
    ) { state ->
        when (state) {
            is LessonScreenState.ChapterList -> {
                ChapterListScreen(
                    chapters = viewModel.chapters,
                    currentLanguage = currentLanguage,
                    completedTopics = completedTopics,
                    testAttempts = testAttempts,
                    unlockedChapters = unlockedChapters,
                    isTestingMode = isTestingMode,
                    onLanguageChange = { viewModel.setLanguage(it) },
                    onChapterClick = { chapterId ->
                        viewModel.openChapter(chapterId)
                    },
                    onStartTestClick = { chapterId ->
                        viewModel.startChapterTest(chapterId)
                    },
                    onBackClick = onExitLessonSection,
                    onNavigateSection = onNavigateSection
                )
            }

            is LessonScreenState.ChapterOverview -> {
                val chapter = LessonRepository.getChapterById(state.chapterId)
                if (chapter != null) {
                    val latestAttempt = testAttempts.filter { it.chapterId == state.chapterId }.maxByOrNull { it.timestamp }
                    ChapterOverviewScreen(
                        chapter = chapter,
                        currentLanguage = currentLanguage,
                        completedTopics = completedTopics,
                        latestTestAttempt = latestAttempt,
                        onLanguageChange = { viewModel.setLanguage(it) },
                        onTopicClick = { topicIndex ->
                            viewModel.openTopic(state.chapterId, topicIndex)
                        },
                        onStartTest = {
                            viewModel.startChapterTest(state.chapterId)
                        },
                        onBackClick = {
                            viewModel.returnToChapterList()
                        }
                    )
                }
            }

            is LessonScreenState.TopicDetail -> {
                val chapter = LessonRepository.getChapterById(state.chapterId)
                if (chapter != null) {
                    TopicDetailScreen(
                        chapter = chapter,
                        topicIndex = state.topicIndex,
                        currentLanguage = currentLanguage,
                        completedTopics = completedTopics,
                        onLanguageChange = { viewModel.setLanguage(it) },
                        onTopicSelect = { newIdx ->
                            viewModel.openTopic(state.chapterId, newIdx)
                        },
                        onPrevTopic = {
                            viewModel.prevTopic(state.chapterId, state.topicIndex)
                        },
                        onNextTopic = {
                            viewModel.nextTopic(state.chapterId, state.topicIndex)
                        },
                        onToggleTopicCompleted = { topicId, isCompleted ->
                            viewModel.toggleTopicCompleted(state.chapterId, topicId, isCompleted)
                        },
                        onStartTest = {
                            viewModel.startChapterTest(state.chapterId)
                        },
                        onBackClick = {
                            viewModel.returnToChapterOverview(state.chapterId)
                        }
                    )
                }
            }

            is LessonScreenState.ChapterTest -> {
                val chapter = LessonRepository.getChapterById(state.chapterId)
                if (chapter != null) {
                    ChapterTestScreen(
                        chapter = chapter,
                        questionIndex = state.questionIndex,
                        questions = activeQuizQuestions,
                        userAnswers = userTestAnswers,
                        currentLanguage = currentLanguage,
                        onLanguageChange = { viewModel.setLanguage(it) },
                        onSelectAnswer = { qIndex, optIndex ->
                            viewModel.selectTestAnswer(qIndex, optIndex)
                        },
                        onPrevQuestion = {
                            viewModel.prevQuestion(state.chapterId, state.questionIndex)
                        },
                        onNextQuestion = {
                            viewModel.nextQuestion(state.chapterId, state.questionIndex)
                        },
                        onQuestionIndexSelect = { qIdx ->
                            viewModel.goToQuestion(state.chapterId, qIdx)
                        },
                        onSubmitTest = {
                            viewModel.submitTest(state.chapterId)
                        },
                        onExitTest = {
                            viewModel.returnToChapterList()
                        }
                    )
                }
            }

            is LessonScreenState.TestResult -> {
                TestResultScreen(
                    result = state.result,
                    currentLanguage = currentLanguage,
                    onLanguageChange = { viewModel.setLanguage(it) },
                    onContinueToNextChapter = {
                        viewModel.continueToNextChapter(state.result.chapterId)
                    },
                    onStudyChapterAgain = {
                        viewModel.openChapter(state.result.chapterId)
                    },
                    onRetakeTest = {
                        viewModel.retakeTest(state.result.chapterId)
                    },
                    onBackToChapters = {
                        viewModel.returnToChapterList()
                    }
                )
            }
        }
    }
}
