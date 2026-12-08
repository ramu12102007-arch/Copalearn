package com.example.lesson.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.lesson.data.LessonRepository
import com.example.lesson.db.LessonDatabase
import com.example.lesson.db.LessonProgressRepository
import com.example.lesson.db.TestAttemptEntity
import com.example.lesson.model.AppLanguage
import com.example.lesson.model.Chapter
import com.example.lesson.model.Question
import com.example.lesson.model.withBalancedOptionDistribution
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class TestSubmissionResult(
    val chapterId: Int,
    val score: Int,
    val totalQuestions: Int = 15,
    val incorrectCount: Int,
    val percentage: Float,
    val passed: Boolean,
    val selectedAnswers: Map<Int, Int>, // question index -> option index
    val questions: List<Question> = emptyList(),
    val attemptTimestamp: Long = System.currentTimeMillis()
)

sealed interface LessonScreenState {
    data object ChapterList : LessonScreenState
    data class ChapterOverview(val chapterId: Int) : LessonScreenState
    data class TopicDetail(val chapterId: Int, val topicIndex: Int) : LessonScreenState
    data class ChapterTest(val chapterId: Int, val questionIndex: Int) : LessonScreenState
    data class TestResult(val result: TestSubmissionResult) : LessonScreenState
}

class LessonViewModel(application: Application) : AndroidViewModel(application) {

    private val languagePreferences = com.example.data.LanguagePreferences.getInstance(application)

    val repository: LessonProgressRepository by lazy {
        val db = LessonDatabase.getInstance(application)
        LessonProgressRepository(db.lessonDao(), languagePreferences)
    }

    val chapters: List<Chapter> = LessonRepository.getAllChapters()

    val currentLanguage: StateFlow<AppLanguage> = repository.selectedLanguage
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = AppLanguage.ENGLISH
        )

    val completedTopics: StateFlow<List<com.example.lesson.db.TopicProgressEntity>> =
        repository.allCompletedTopics.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val allTestAttempts: StateFlow<List<TestAttemptEntity>> =
        repository.allTestAttempts.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val unlockedChapters: StateFlow<Set<Int>> =
        repository.unlockedChapterIds.stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = setOf(1)
        )

    private val _isTestingMode = MutableStateFlow(false)
    val isTestingMode: StateFlow<Boolean> = _isTestingMode.asStateFlow()

    init {
        viewModelScope.launch {
            repository.isTestingMode.collect {
                _isTestingMode.value = it
            }
        }
    }

    private val _screenState = MutableStateFlow<LessonScreenState>(LessonScreenState.ChapterList)
    val screenState: StateFlow<LessonScreenState> = _screenState.asStateFlow()

    // Active test questions (15 or 20 questions randomly chosen via cycle logic)
    private val _activeQuizQuestions = MutableStateFlow<List<Question>>(emptyList())
    val activeQuizQuestions: StateFlow<List<Question>> = _activeQuizQuestions.asStateFlow()

    // Active test answering state
    private val _userTestAnswers = MutableStateFlow<Map<Int, Int>>(emptyMap())
    val userTestAnswers: StateFlow<Map<Int, Int>> = _userTestAnswers.asStateFlow()

    init {
        // Unlock all chapters so students can access any chapter directly
        viewModelScope.launch {
            (1..16).forEach { id ->
                repository.unlockChapter(id)
            }
        }
    }

    fun isChapterUnlocked(chapterId: Int): Boolean {
        // All chapters are directly open and accessible
        return true
    }

    fun isQuizUnlocked(chapterId: Int): Boolean {
        // Students can attempt quizzes from any available chapter directly
        return true
    }

    fun toggleTestingMode(enabled: Boolean) {
        _isTestingMode.value = enabled
        viewModelScope.launch {
            repository.saveTestingMode(enabled)
        }
    }

    fun setLanguage(language: AppLanguage) {
        viewModelScope.launch {
            repository.saveSelectedLanguage(language)
        }
    }

    fun openChapter(chapterId: Int) {
        if (!isChapterUnlocked(chapterId)) {
            return
        }
        _screenState.value = LessonScreenState.ChapterOverview(chapterId)
    }

    fun returnToChapterOverview(chapterId: Int) {
        _screenState.value = LessonScreenState.ChapterOverview(chapterId)
    }

    fun toggleTopicCompleted(chapterId: Int, topicId: String, currentCompleted: Boolean) {
        viewModelScope.launch {
            if (currentCompleted) {
                repository.unmarkTopicCompleted(chapterId, topicId)
            } else {
                repository.markTopicCompleted(chapterId, topicId)
            }
        }
    }

    fun openTopic(chapterId: Int, topicIndex: Int) {
        if (!isChapterUnlocked(chapterId)) {
            return
        }
        val chapter = LessonRepository.getChapterById(chapterId) ?: return
        if (topicIndex in chapter.topics.indices) {
            _screenState.value = LessonScreenState.TopicDetail(chapterId, topicIndex)
            val topic = chapter.topics[topicIndex]
            viewModelScope.launch {
                repository.markTopicCompleted(chapterId, topic.id)
            }
        }
    }

    fun nextTopic(chapterId: Int, currentIndex: Int) {
        val chapter = LessonRepository.getChapterById(chapterId) ?: return
        if (currentIndex < chapter.topics.size - 1) {
            openTopic(chapterId, currentIndex + 1)
        }
    }

    fun prevTopic(chapterId: Int, currentIndex: Int) {
        if (currentIndex > 0) {
            openTopic(chapterId, currentIndex - 1)
        }
    }

    fun startChapterTest(chapterId: Int, preselectedQuestions: List<Question>? = null) {
        val chapter = LessonRepository.getChapterById(chapterId) ?: return
        if (preselectedQuestions != null) {
            _activeQuizQuestions.value = preselectedQuestions
            _userTestAnswers.value = emptyMap()
            _screenState.value = LessonScreenState.ChapterTest(chapterId, questionIndex = 0)
            return
        }
        viewModelScope.launch {
            val questionsCount = if (chapterId == 1) 15 else 20
            val selected = repository.selectQuestionsForQuiz(chapterId, chapter.questionBank, questionsCount)
            val baseQuestions = if (selected.isNotEmpty()) selected else chapter.getActiveQuestions()
            _activeQuizQuestions.value = baseQuestions.withBalancedOptionDistribution()
            _userTestAnswers.value = emptyMap()
            _screenState.value = LessonScreenState.ChapterTest(chapterId, questionIndex = 0)
        }
    }

    fun selectTestAnswer(questionIndex: Int, optionIndex: Int) {
        // Prevent changing an already submitted answer and prevent counting the same question more than once
        if (_userTestAnswers.value.containsKey(questionIndex)) {
            return
        }
        _userTestAnswers.value = _userTestAnswers.value + (questionIndex to optionIndex)
    }

    fun goToQuestion(chapterId: Int, targetIndex: Int) {
        val total = _activeQuizQuestions.value.size.coerceAtLeast(1)
        if (targetIndex in 0 until total) {
            _screenState.value = LessonScreenState.ChapterTest(chapterId, targetIndex)
        }
    }

    fun nextQuestion(chapterId: Int, currentIndex: Int) {
        val total = _activeQuizQuestions.value.size.coerceAtLeast(1)
        if (currentIndex < total - 1) {
            _screenState.value = LessonScreenState.ChapterTest(chapterId, currentIndex + 1)
        }
    }

    fun prevQuestion(chapterId: Int, currentIndex: Int) {
        if (currentIndex > 0) {
            _screenState.value = LessonScreenState.ChapterTest(chapterId, currentIndex - 1)
        }
    }

    fun submitTest(chapterId: Int) {
        val chapter = LessonRepository.getChapterById(chapterId) ?: return
        val questions = _activeQuizQuestions.value.ifEmpty { chapter.getActiveQuestions() }
        val totalQuestions = questions.size.coerceAtLeast(1)
        val answers = _userTestAnswers.value
        var score = 0
        questions.forEachIndexed { index, question ->
            val chosen = answers[index]
            if (chosen != null && chosen == question.correctOptionIndex) {
                score++
            }
        }

        val percentage = (score.toFloat() / totalQuestions.toFloat()) * 100f
        // Mandatory Passing Rule: at least 80% (12/15 for Chapter 1, 16/20 for Chapter 2)
        val passingScore = kotlin.math.ceil(totalQuestions * 0.80f).toInt()
        val passed = score >= passingScore
        val incorrectCount = (totalQuestions - score).coerceAtLeast(0)

        val result = TestSubmissionResult(
            chapterId = chapterId,
            score = score,
            totalQuestions = totalQuestions,
            incorrectCount = incorrectCount,
            percentage = percentage,
            passed = passed,
            selectedAnswers = answers,
            questions = questions
        )

        viewModelScope.launch {
            repository.saveTestAttempt(
                chapterId = chapterId,
                score = score,
                totalQuestions = totalQuestions,
                percentage = percentage,
                passed = passed
            )
        }

        _screenState.value = LessonScreenState.TestResult(result)
    }

    fun continueToNextChapter(currentChapterId: Int) {
        val nextChapterId = currentChapterId + 1
        if (LessonRepository.getChapterById(nextChapterId) != null) {
            openChapter(nextChapterId)
        } else {
            returnToChapterList()
        }
    }

    fun retakeTest(chapterId: Int) {
        startChapterTest(chapterId)
    }

    fun returnToChapterList() {
        _screenState.value = LessonScreenState.ChapterList
    }

    fun handleBackPress(): Boolean {
        return when (val state = _screenState.value) {
            is LessonScreenState.ChapterList -> false // Let parent handle (exit to Home)
            is LessonScreenState.ChapterOverview -> {
                _screenState.value = LessonScreenState.ChapterList
                true
            }
            is LessonScreenState.TopicDetail -> {
                _screenState.value = LessonScreenState.ChapterOverview(state.chapterId)
                true
            }
            is LessonScreenState.ChapterTest -> {
                _screenState.value = LessonScreenState.ChapterOverview(state.chapterId)
                true
            }
            is LessonScreenState.TestResult -> {
                _screenState.value = LessonScreenState.ChapterOverview(state.result.chapterId)
                true
            }
        }
    }
}
