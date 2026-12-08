package com.example.lesson.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.lesson.data.LessonRepository
import com.example.lesson.model.AppLanguage
import com.example.lesson.model.LocalizedText
import com.example.ui.components.UnifiedModernResultScreen
import com.example.ui.components.UnifiedQuestionReviewData

@Composable
fun TestResultScreen(
    result: TestSubmissionResult,
    currentLanguage: AppLanguage,
    onLanguageChange: (AppLanguage) -> Unit,
    onContinueToNextChapter: () -> Unit,
    onStudyChapterAgain: () -> Unit,
    onRetakeTest: () -> Unit,
    onBackToChapters: () -> Unit,
    modifier: Modifier = Modifier
) {
    val chapter = LessonRepository.getChapterById(result.chapterId)
    val chapterTitle = chapter?.title ?: LocalizedText(
        "Chapter ${result.chapterId}",
        "अध्याय ${result.chapterId}",
        "પ્રકરણ ${result.chapterId}"
    )

    val categoryName = LocalizedText(
        "Lesson • Chapter ${result.chapterId} Test",
        "लेसन • अध्याय ${result.chapterId} टेस्ट",
        "લેશન • પ્રકરણ ${result.chapterId} ટેસ્ટ"
    )

    val displayQuestions = if (result.questions.isNotEmpty()) result.questions else (chapter?.getActiveQuestions() ?: emptyList())

    val questionReviewList = displayQuestions.mapIndexed { index, q ->
        UnifiedQuestionReviewData(
            questionNumber = index + 1,
            questionText = q.questionText,
            selectedOptionIndex = result.selectedAnswers[index],
            correctOptionIndex = q.correctOptionIndex,
            options = q.options,
            explanation = q.explanation
        )
    }

    val hasNextChapter = result.chapterId < 16

    UnifiedModernResultScreen(
        title = chapterTitle,
        categoryName = categoryName,
        totalQuestions = result.totalQuestions,
        score = result.score,
        incorrectCount = result.incorrectCount,
        percentage = result.percentage,
        passed = result.passed,
        passingCriteriaPercent = 80,
        passingRequiredCount = ((result.totalQuestions * 80) + 99) / 100,
        questions = questionReviewList,
        currentLanguage = currentLanguage,
        onLanguageChange = onLanguageChange,
        onStudyAgain = onStudyChapterAgain,
        onRetakeTest = onRetakeTest,
        onBack = onBackToChapters,
        onContinueNext = if (result.passed && hasNextChapter) onContinueToNextChapter else null,
        modifier = modifier
    )
}
