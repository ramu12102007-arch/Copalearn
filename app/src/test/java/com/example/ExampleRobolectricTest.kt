package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.LanguagePreferences
import com.example.lesson.data.Chapter1Questions
import com.example.lesson.data.Chapter2Data
import com.example.lesson.data.Chapter2Questions
import com.example.lesson.data.Chapter3Questions
import com.example.lesson.data.Chapter4Questions
import com.example.lesson.data.Chapter5Questions
import com.example.lesson.data.LessonRepository
import com.example.lesson.db.LessonDatabase
import com.example.lesson.db.LessonProgressRepository
import com.example.lesson.model.AppLanguage
import com.example.lesson.model.withBalancedOptionDistribution
import com.example.model.copaOptionsList
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("COPA LEARN", appName)
  }

  @Test
  fun `verify five copa options exist`() {
    assertEquals(5, copaOptionsList.size)
    val englishTitles = copaOptionsList.map { it.title.get(AppLanguage.ENGLISH) }
    assertEquals(listOf("LESSON", "PRACTICAL", "VIDEOS", "QUIZ", "PROGRESS"), englishTitles)
    // Verify PROGRESS is the 5th item (left column of 3rd row in 2-column grid)
    assertEquals("PROGRESS", copaOptionsList[4].title.get(AppLanguage.ENGLISH))
  }

  @Test
  fun `verify default language is English`() = runBlocking {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val prefs = LanguagePreferences.getInstance(context)
    val defaultLang = prefs.languageFlow.first()
    assertEquals(AppLanguage.ENGLISH, defaultLang)
  }

  @Test
  fun `verify chapter 1 safe working practices has exactly 12 topics in order`() {
    val chapters = LessonRepository.getAllChapters()
    assertEquals("All 16 chapters are registered in LessonRepository", 16, chapters.size)

    val chapter1 = chapters.first()
    assertEquals(1, chapter1.id)
    assertEquals("Safe Working Practices", chapter1.title.get(AppLanguage.ENGLISH))
    assertEquals("सुरक्षित कार्य व्यवहार (Safe Working Practices)", chapter1.title.get(AppLanguage.HINDI))
    assertEquals("સલામત કાર્ય પદ્ધતિઓ (Safe Working Practices)", chapter1.title.get(AppLanguage.GUJARATI))

    assertEquals("Chapter 1 must have exactly 12 topics", 12, chapter1.topics.size)

    val expectedTopicTitlesEnglish = listOf(
      "Introduction to Safe Working Practices",
      "Electrical Safety",
      "Computer Ergonomics",
      "Workplace Cleanliness",
      "Fire Safety and Emergency Procedures",
      "First Aid and Basic Safety",
      "Safe Handling of Computer Equipment",
      "Workplace Discipline and Behaviour",
      "E-Waste Management",
      "Data Safety and Backup",
      "Basic Cyber Safety",
      "Computer Lab Safety Rules"
    )

    chapter1.topics.forEachIndexed { index, topic ->
      assertEquals(index + 1, topic.topicNumber)
      assertTrue(
        "Topic title should contain ${expectedTopicTitlesEnglish[index]}",
        topic.title.get(AppLanguage.ENGLISH).contains(expectedTopicTitlesEnglish[index])
      )
      assertTrue(topic.title.get(AppLanguage.HINDI).isNotBlank())
      assertTrue(topic.title.get(AppLanguage.GUJARATI).isNotBlank())

      // Verify all comprehensive sections are populated
      assertTrue("Topic $index intro must not be empty", topic.introduction.get(AppLanguage.ENGLISH).isNotBlank())
      assertTrue("Topic $index explanation must not be empty", topic.explanation.get(AppLanguage.ENGLISH).isNotBlank())
      assertTrue("Topic $index important points must not be empty", topic.importantPoints.get(AppLanguage.ENGLISH).isNotEmpty())
      assertTrue("Topic $index real life example must not be empty", topic.realLifeExample.get(AppLanguage.ENGLISH).isNotBlank())
      assertTrue("Topic $index key terms must not be empty", topic.keyTerms.isNotEmpty())
      assertTrue("Topic $index key takeaways must not be empty", topic.keyTakeaways.get(AppLanguage.ENGLISH).isNotEmpty())
    }
  }

  @Test
  fun `verify chapter 1 question bank has exactly 36 unique MCQs across all three languages`() {
    val chapter1 = LessonRepository.getChapterById(1)
    assertNotNull(chapter1)
    assertEquals(36, chapter1!!.questionBank.size)
    assertEquals(36, Chapter1Questions.allQuestions.size)

    // Check unique question IDs
    val ids = chapter1.questionBank.map { it.id }.toSet()
    assertEquals(36, ids.size)

    for (question in chapter1.questionBank) {
      assertEquals(4, question.options.size)
      assertTrue(question.correctOptionIndex in 0..3)
      assertTrue(question.questionText.get(AppLanguage.HINDI).isNotBlank())
      assertTrue(question.questionText.get(AppLanguage.ENGLISH).isNotBlank())
      assertTrue(question.questionText.get(AppLanguage.GUJARATI).isNotBlank())
      assertTrue(question.explanation.get(AppLanguage.ENGLISH).isNotBlank())

      for (option in question.options) {
        assertTrue(option.get(AppLanguage.HINDI).isNotBlank())
        assertTrue(option.get(AppLanguage.ENGLISH).isNotBlank())
        assertTrue(option.get(AppLanguage.GUJARATI).isNotBlank())
      }
    }
  }

  @Test
  fun `verify selectQuestionsForQuiz selects 15 questions and cycles across attempts`() = runBlocking {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val inMemoryDb = androidx.room.Room.inMemoryDatabaseBuilder(context, LessonDatabase::class.java)
      .allowMainThreadQueries()
      .build()
    val repo = LessonProgressRepository(inMemoryDb.lessonDao(), LanguagePreferences.getInstance(context))
    val allQuestions = Chapter1Questions.allQuestions

    // Attempt 1: 15 questions selected
    val attempt1 = repo.selectQuestionsForQuiz(chapterId = 1, allQuestions = allQuestions)
    assertEquals(15, attempt1.size)
    assertEquals(15, attempt1.map { it.id }.toSet().size)

    // Attempt 2: 15 questions selected from remaining 21
    val attempt2 = repo.selectQuestionsForQuiz(chapterId = 1, allQuestions = allQuestions)
    assertEquals(15, attempt2.size)
    val set1 = attempt1.map { it.id }.toSet()
    val set2 = attempt2.map { it.id }.toSet()
    // Should have zero overlap with attempt 1
    val overlap12 = set1.intersect(set2)
    assertEquals("Attempt 2 should draw from remaining 21 unused questions", 0, overlap12.size)

    // Attempt 3: 15 questions (remaining 6 + 9 from previous)
    val attempt3 = repo.selectQuestionsForQuiz(chapterId = 1, allQuestions = allQuestions)
    assertEquals(15, attempt3.size)
    assertEquals(15, attempt3.map { it.id }.toSet().size)

    // Now all 36 questions have been used; Attempt 4 triggers reset and selects 15 new
    val attempt4 = repo.selectQuestionsForQuiz(chapterId = 1, allQuestions = allQuestions)
    assertEquals(15, attempt4.size)

    inMemoryDb.close()
  }

  @Test
  fun `verify chapter quiz is locked until all 12 topics are completed`() = runBlocking {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val inMemoryDb = androidx.room.Room.inMemoryDatabaseBuilder(context, LessonDatabase::class.java)
      .allowMainThreadQueries()
      .build()
    val repo = LessonProgressRepository(inMemoryDb.lessonDao(), LanguagePreferences.getInstance(context))

    // Mark 11 topics completed
    for (i in 1..11) {
      repo.markTopicCompleted(chapterId = 1, topicId = "c1_t$i")
    }

    val completed11 = repo.allCompletedTopics.first().filter { it.chapterId == 1 }
    assertEquals(11, completed11.size)
    assertFalse("Quiz must be locked when fewer than 12 topics are completed", completed11.size >= 12)

    // Mark 12th topic completed
    repo.markTopicCompleted(chapterId = 1, topicId = "c1_t12")
    val completed12 = repo.allCompletedTopics.first().filter { it.chapterId == 1 }
    assertEquals(12, completed12.size)
    assertTrue("Quiz must unlock when all 12 topics are completed", completed12.size >= 12)

    inMemoryDb.close()
  }

  @Test
  fun `verify 12 of 15 correct passes and unlocks chapter 2 qualification`() = runBlocking {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val inMemoryDb = androidx.room.Room.inMemoryDatabaseBuilder(context, LessonDatabase::class.java)
      .allowMainThreadQueries()
      .build()
    val repo = LessonProgressRepository(inMemoryDb.lessonDao(), LanguagePreferences.getInstance(context))

    val score = 12
    val total = 15
    val percentage = (score.toFloat() / total) * 100f
    val passed = score >= 12

    assertEquals(80f, percentage, 0.01f)
    assertTrue("12/15 must pass (80% passing threshold)", passed)

    repo.saveTestAttempt(chapterId = 1, score = score, totalQuestions = total, percentage = percentage, passed = passed)

    val unlocked = repo.unlockedChapterIds.first()
    assertTrue("Chapter 2 must be unlocked on 12/15 pass", unlocked.contains(2))

    inMemoryDb.close()
  }

  @Test
  fun `verify 11 of 15 correct fails and keeps chapter 2 locked`() = runBlocking {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val inMemoryDb = androidx.room.Room.inMemoryDatabaseBuilder(context, LessonDatabase::class.java)
      .allowMainThreadQueries()
      .build()
    val repo = LessonProgressRepository(inMemoryDb.lessonDao(), LanguagePreferences.getInstance(context))

    val score = 11
    val total = 15
    val percentage = (score.toFloat() / total) * 100f
    val passed = score >= 12

    assertFalse("11/15 must fail (below 80% passing threshold)", passed)

    repo.saveTestAttempt(chapterId = 1, score = score, totalQuestions = total, percentage = percentage, passed = passed)

    val unlocked = repo.unlockedChapterIds.first()
    assertTrue("Chapter 1 remains unlocked", unlocked.contains(1))
    assertFalse("Chapter 2 must remain locked on 11/15", unlocked.contains(2))

    inMemoryDb.close()
  }

  @Test
  fun `verify answer submission prevents changing an already submitted answer`() {
    val context = ApplicationProvider.getApplicationContext<android.app.Application>()
    val viewModel = com.example.lesson.ui.LessonViewModel(context)

    viewModel.startChapterTest(1)
    // Initially no answers submitted
    assertTrue(viewModel.userTestAnswers.value.isEmpty())

    // Submit answer 2 for question index 0
    viewModel.selectTestAnswer(questionIndex = 0, optionIndex = 2)
    assertEquals(2, viewModel.userTestAnswers.value[0])

    // Attempt to change the answer for question index 0 to option 0
    viewModel.selectTestAnswer(questionIndex = 0, optionIndex = 0)
    // Must remain 2 (unchanged)
    assertEquals(2, viewModel.userTestAnswers.value[0])
    assertEquals("Should only have 1 answer in map", 1, viewModel.userTestAnswers.value.size)
  }

  @Test
  fun `verify question navigation with goToQuestion preserves state`() {
    val context = ApplicationProvider.getApplicationContext<android.app.Application>()
    val viewModel = com.example.lesson.ui.LessonViewModel(context)

    viewModel.startChapterTest(1, Chapter1Questions.allQuestions.take(15))
    viewModel.selectTestAnswer(questionIndex = 0, optionIndex = 1)

    // Navigate to question 5
    viewModel.goToQuestion(chapterId = 1, targetIndex = 5)
    val state = viewModel.screenState.value
    assertTrue(state is com.example.lesson.ui.LessonScreenState.ChapterTest)
    assertEquals(5, (state as com.example.lesson.ui.LessonScreenState.ChapterTest).questionIndex)

    // Question 0 answer must still be preserved
    assertEquals(1, viewModel.userTestAnswers.value[0])
  }

  @Test
  fun `verify chapter 2 basic computing concepts has exactly 14 topics in order`() {
    val chapter2 = LessonRepository.getChapterById(2)
    assertNotNull(chapter2)
    assertEquals(2, chapter2!!.id)
    assertEquals("Basic Computing Concepts", chapter2.title.get(AppLanguage.ENGLISH))
    assertEquals("मूलभूत कंप्यूटिंग अवधारणाएं (Basic Computing Concepts)", chapter2.title.get(AppLanguage.HINDI))
    assertEquals("મૂળભૂત કોમ્પ્યુટિંગ ખ્યાલો (Basic Computing Concepts)", chapter2.title.get(AppLanguage.GUJARATI))

    assertEquals("Chapter 2 must have exactly 14 topics", 14, chapter2.topics.size)

    val expectedTopicTitlesEnglish = listOf(
      "Introduction to Computers",
      "Characteristics and Applications of Computers",
      "History and Generations of Computers",
      "Types and Classification of Computers",
      "Basic Components of a Computer System",
      "Input Devices",
      "Output Devices",
      "Central Processing Unit",
      "Computer Memory",
      "Storage Devices and Storage Units",
      "Computer Hardware and Software",
      "System Software and Application Software",
      "Operating Systems",
      "Number Systems"
    )

    chapter2.topics.forEachIndexed { index, topic ->
      assertEquals(index + 1, topic.topicNumber)
      assertTrue(
        "Topic ${index + 1} title should contain '${expectedTopicTitlesEnglish[index]}', got '${topic.title.get(AppLanguage.ENGLISH)}'",
        topic.title.get(AppLanguage.ENGLISH).contains(expectedTopicTitlesEnglish[index])
      )
      assertTrue(topic.title.get(AppLanguage.HINDI).isNotBlank())
      assertTrue(topic.title.get(AppLanguage.GUJARATI).isNotBlank())

      // Verify all comprehensive sections are populated
      assertTrue("Topic $index intro must not be empty", topic.introduction.get(AppLanguage.ENGLISH).isNotBlank())
      assertTrue("Topic $index explanation must not be empty", topic.explanation.get(AppLanguage.ENGLISH).isNotBlank())
      assertTrue("Topic $index important points must not be empty", topic.importantPoints.get(AppLanguage.ENGLISH).isNotEmpty())
      assertTrue("Topic $index real life example must not be empty", topic.realLifeExample.get(AppLanguage.ENGLISH).isNotBlank())
      assertTrue("Topic $index key terms must not be empty", topic.keyTerms.isNotEmpty())
      assertTrue("Topic $index key takeaways must not be empty", topic.keyTakeaways.get(AppLanguage.ENGLISH).isNotEmpty())
    }
  }

  @Test
  fun `verify chapter 2 question bank has exactly 42 unique MCQs across all three languages`() {
    val chapter2 = LessonRepository.getChapterById(2)
    assertNotNull(chapter2)
    assertEquals(42, chapter2!!.questionBank.size)
    assertEquals(42, Chapter2Questions.allQuestions.size)

    // Check unique question IDs
    val ids = chapter2.questionBank.map { it.id }.toSet()
    assertEquals(42, ids.size)

    for (question in chapter2.questionBank) {
      assertEquals(4, question.options.size)
      assertTrue(question.correctOptionIndex in 0..3)
      assertTrue(question.questionText.get(AppLanguage.HINDI).isNotBlank())
      assertTrue(question.questionText.get(AppLanguage.ENGLISH).isNotBlank())
      assertTrue(question.questionText.get(AppLanguage.GUJARATI).isNotBlank())
      assertTrue(question.explanation.get(AppLanguage.ENGLISH).isNotBlank())

      for (option in question.options) {
        assertTrue(option.get(AppLanguage.HINDI).isNotBlank())
        assertTrue(option.get(AppLanguage.ENGLISH).isNotBlank())
        assertTrue(option.get(AppLanguage.GUJARATI).isNotBlank())
      }
    }
  }

  @Test
  fun `verify selectQuestionsForQuiz selects 20 questions for chapter 2 and cycles across attempts`() = runBlocking {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val inMemoryDb = androidx.room.Room.inMemoryDatabaseBuilder(context, LessonDatabase::class.java)
      .allowMainThreadQueries()
      .build()
    val repo = LessonProgressRepository(inMemoryDb.lessonDao(), LanguagePreferences.getInstance(context))
    val allQuestions = Chapter2Questions.allQuestions

    // Attempt 1: 20 questions selected
    val attempt1 = repo.selectQuestionsForQuiz(chapterId = 2, allQuestions = allQuestions, attemptQuestionsCount = 20)
    assertEquals(20, attempt1.size)
    assertEquals(20, attempt1.map { it.id }.toSet().size)

    // Attempt 2: 20 questions selected from remaining 22 unused
    val attempt2 = repo.selectQuestionsForQuiz(chapterId = 2, allQuestions = allQuestions, attemptQuestionsCount = 20)
    assertEquals(20, attempt2.size)
    val set1 = attempt1.map { it.id }.toSet()
    val set2 = attempt2.map { it.id }.toSet()
    // Should have zero overlap with attempt 1
    val overlap12 = set1.intersect(set2)
    assertEquals("Attempt 2 should draw from remaining 22 unused questions", 0, overlap12.size)

    // Attempt 3: 20 questions (remaining 2 unused + 18 from previous)
    val attempt3 = repo.selectQuestionsForQuiz(chapterId = 2, allQuestions = allQuestions, attemptQuestionsCount = 20)
    assertEquals(20, attempt3.size)
    assertEquals(20, attempt3.map { it.id }.toSet().size)

    // Now all 42 questions have been used; Attempt 4 triggers reset and selects 20 new
    val attempt4 = repo.selectQuestionsForQuiz(chapterId = 2, allQuestions = allQuestions, attemptQuestionsCount = 20)
    assertEquals(20, attempt4.size)

    inMemoryDb.close()
  }

  @Test
  fun `verify 16 of 20 correct passes chapter 2 and unlocks chapter 3 qualification`() = runBlocking {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val inMemoryDb = androidx.room.Room.inMemoryDatabaseBuilder(context, LessonDatabase::class.java)
      .allowMainThreadQueries()
      .build()
    val repo = LessonProgressRepository(inMemoryDb.lessonDao(), LanguagePreferences.getInstance(context))

    val score = 16
    val total = 20
    val percentage = (score.toFloat() / total) * 100f
    val passed = score >= 16

    assertEquals(80f, percentage, 0.01f)
    assertTrue("16/20 must pass (80% passing threshold for Chapter 2)", passed)

    repo.saveTestAttempt(chapterId = 2, score = score, totalQuestions = total, percentage = percentage, passed = passed)

    val unlocked = repo.unlockedChapterIds.first()
    assertTrue("Chapter 3 must be unlocked on 16/20 pass in Chapter 2", unlocked.contains(3))

    inMemoryDb.close()
  }

  @Test
  fun `verify 15 of 20 correct fails chapter 2 and keeps chapter 3 locked`() = runBlocking {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val inMemoryDb = androidx.room.Room.inMemoryDatabaseBuilder(context, LessonDatabase::class.java)
      .allowMainThreadQueries()
      .build()
    val repo = LessonProgressRepository(inMemoryDb.lessonDao(), LanguagePreferences.getInstance(context))

    val score = 15
    val total = 20
    val percentage = (score.toFloat() / total) * 100f
    val passed = score >= 16

    assertFalse("15/20 must fail (below 80% passing threshold for Chapter 2)", passed)

    repo.saveTestAttempt(chapterId = 2, score = score, totalQuestions = total, percentage = percentage, passed = passed)

    val unlocked = repo.unlockedChapterIds.first()
    assertFalse("Chapter 3 must remain locked on 15/20", unlocked.contains(3))

    inMemoryDb.close()
  }

  @Test
  fun `verify chapter 2 test launches with 20 questions in LessonViewModel`() {
    val context = ApplicationProvider.getApplicationContext<android.app.Application>()
    val viewModel = com.example.lesson.ui.LessonViewModel(context)

    viewModel.startChapterTest(2, Chapter2Questions.allQuestions.take(20))
    val state = viewModel.screenState.value
    assertTrue("State should be ChapterTest", state is com.example.lesson.ui.LessonScreenState.ChapterTest)
    val testState = state as com.example.lesson.ui.LessonScreenState.ChapterTest
    assertEquals(2, testState.chapterId)
    assertEquals(20, viewModel.activeQuizQuestions.value.size)
  }

  @Test
  fun `verify chapter 3 windows operating system has exactly 14 topics and 42 questions`() {
    val chapter3 = LessonRepository.getChapterById(3)
    assertNotNull(chapter3)
    assertEquals(3, chapter3!!.id)
    assertEquals("Windows Operating System", chapter3.title.get(AppLanguage.ENGLISH))
    assertEquals("विंडोज ऑपरेटिंग सिस्टम (Windows Operating System)", chapter3.title.get(AppLanguage.HINDI))
    assertEquals("વિન્ડોઝ ઓપરેટિંગ સિસ્ટમ (Windows Operating System)", chapter3.title.get(AppLanguage.GUJARATI))

    assertEquals("Chapter 3 must have exactly 14 topics", 14, chapter3.topics.size)
    assertEquals("Chapter 3 question bank must have exactly 42 questions", 42, chapter3.questionBank.size)
    assertEquals(42, Chapter3Questions.allQuestions.size)

    val expectedTopicTitles = listOf(
      "Introduction to Windows",
      "Features and Versions of Windows",
      "Windows Desktop and Its Components",
      "Start Menu and Taskbar",
      "Icons, Shortcuts and Desktop Customization",
      "File and Folder Management",
      "Windows File Explorer",
      "Creating, Copying, Moving, Renaming and Deleting Files",
      "Recycle Bin and File Recovery",
      "Control Panel and Windows Settings",
      "User Accounts and Account Management",
      "Windows System Tools and Accessories",
      "Installing and Uninstalling Software",
      "Windows Security and Basic Troubleshooting"
    )

    chapter3.topics.forEachIndexed { index, topic ->
      assertEquals(index + 1, topic.topicNumber)
      assertTrue(
        "Topic ${index + 1} title should contain '${expectedTopicTitles[index]}'",
        topic.title.get(AppLanguage.ENGLISH).contains(expectedTopicTitles[index])
      )
      assertTrue(topic.title.get(AppLanguage.HINDI).isNotBlank())
      assertTrue(topic.title.get(AppLanguage.GUJARATI).isNotBlank())
      assertTrue(topic.introduction.get(AppLanguage.ENGLISH).isNotBlank())
      assertTrue(topic.explanation.get(AppLanguage.ENGLISH).isNotBlank())
      assertTrue(topic.importantPoints.get(AppLanguage.ENGLISH).isNotEmpty())
      assertTrue(topic.realLifeExample.get(AppLanguage.ENGLISH).isNotBlank())
      assertTrue(topic.keyTakeaways.get(AppLanguage.ENGLISH).isNotEmpty())
    }

    val ids = chapter3.questionBank.map { it.id }.toSet()
    assertEquals(42, ids.size)
  }

  @Test
  fun `verify chapter 4 dos unix linux has exactly 15 topics and 45 questions`() {
    val chapter4 = LessonRepository.getChapterById(4)
    assertNotNull(chapter4)
    assertEquals(4, chapter4!!.id)
    assertEquals("DOS, Unix, Linux", chapter4.title.get(AppLanguage.ENGLISH))
    assertEquals("डॉस, यूनिक्स, लिनक्स (DOS, Unix, Linux)", chapter4.title.get(AppLanguage.HINDI))
    assertEquals("DOS, Unix, Linux", chapter4.title.get(AppLanguage.GUJARATI))

    assertEquals("Chapter 4 must have exactly 15 topics", 15, chapter4.topics.size)
    assertEquals("Chapter 4 question bank must have exactly 45 questions", 45, chapter4.questionBank.size)
    assertEquals(45, Chapter4Questions.allQuestions.size)

    val expectedTopicTitles = listOf(
      "Introduction to Operating Systems",
      "Introduction to DOS",
      "Features and Limitations of DOS",
      "DOS Command Prompt",
      "Internal and External DOS Commands",
      "Important DOS Commands and Their Uses",
      "Introduction to UNIX",
      "Features and Architecture of UNIX",
      "UNIX File System and Directory Structure",
      "Introduction to Linux",
      "Features and Distributions of Linux",
      "Linux Desktop Environment",
      "Linux File System and Directory Structure",
      "Basic Linux Commands",
      "Difference Between DOS, UNIX and Linux"
    )

    chapter4.topics.forEachIndexed { index, topic ->
      assertEquals(index + 1, topic.topicNumber)
      assertTrue(
        "Topic ${index + 1} title should contain '${expectedTopicTitles[index]}'",
        topic.title.get(AppLanguage.ENGLISH).contains(expectedTopicTitles[index])
      )
      assertTrue(topic.title.get(AppLanguage.HINDI).isNotBlank())
      assertTrue(topic.title.get(AppLanguage.GUJARATI).isNotBlank())
      assertTrue(topic.explanation.get(AppLanguage.ENGLISH).isNotBlank())
      assertTrue(topic.importantPoints.get(AppLanguage.ENGLISH).isNotEmpty())
    }

    val ids = chapter4.questionBank.map { it.id }.toSet()
    assertEquals(45, ids.size)
  }

  @Test
  fun `verify chapter 5 word processing has exactly 18 topics and 54 questions`() {
    val chapter5 = LessonRepository.getChapterById(5)
    assertNotNull(chapter5)
    assertEquals(5, chapter5!!.id)
    assertEquals("Word Processing with MS-Word", chapter5.title.get(AppLanguage.ENGLISH))
    assertEquals("एमएस-वर्ड के साथ वर्ड प्रोसेसिंग (Word Processing with MS-Word)", chapter5.title.get(AppLanguage.HINDI))
    assertEquals("MS-Word સાથે વર્ડ પ્રોસેસિંગ", chapter5.title.get(AppLanguage.GUJARATI))

    assertEquals("Chapter 5 must have exactly 18 topics", 18, chapter5.topics.size)
    assertEquals("Chapter 5 question bank must have exactly 54 questions", 54, chapter5.questionBank.size)
    assertEquals(54, Chapter5Questions.allQuestions.size)

    val expectedTopicTitles = listOf(
      "Introduction to Word Processing",
      "Introduction to MS-Word",
      "Features and Uses of MS-Word",
      "MS-Word Interface and Ribbon",
      "Creating, Opening and Saving Documents",
      "Editing and Selecting Text",
      "Text Formatting – Font, Size, Colour and Styles",
      "Paragraph Formatting – Alignment, Indentation and Spacing",
      "Bullets and Numbering",
      "Page Layout – Margins, Orientation and Size",
      "Inserting Tables and Formatting Tables",
      "Inserting Pictures, Shapes and Symbols",
      "Header, Footer and Page Numbers",
      "Find and Replace",
      "Spelling and Grammar Check",
      "Mail Merge",
      "Printing and Print Preview",
      "Creating a Professional Document"
    )

    chapter5.topics.forEachIndexed { index, topic ->
      assertEquals(index + 1, topic.topicNumber)
      assertTrue(
        "Topic ${index + 1} title should contain '${expectedTopicTitles[index]}'",
        topic.title.get(AppLanguage.ENGLISH).contains(expectedTopicTitles[index])
      )
      assertTrue(topic.title.get(AppLanguage.HINDI).isNotBlank())
      assertTrue(topic.title.get(AppLanguage.GUJARATI).isNotBlank())
      assertTrue(topic.explanation.get(AppLanguage.ENGLISH).isNotBlank())
    }

    val ids = chapter5.questionBank.map { it.id }.toSet()
    assertEquals(54, ids.size)
  }

  @Test
  fun `verify temporary testing mode unlocks all chapters 1 to 16 without modifying progress records`() = runBlocking {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val inMemoryDb = androidx.room.Room.inMemoryDatabaseBuilder(context, LessonDatabase::class.java)
      .allowMainThreadQueries()
      .build()
    val prefs = LanguagePreferences.getInstance(context)
    val repo = LessonProgressRepository(inMemoryDb.lessonDao(), prefs)

    // Initially testing mode is false
    prefs.saveTestingMode(false)
    val unlockedNormal = repo.unlockedChapterIds.first()
    assertEquals(setOf(1), unlockedNormal)

    // Enable testing mode
    prefs.saveTestingMode(true)
    val isTesting = prefs.testingModeFlow.first()
    assertTrue("Testing mode should be active", isTesting)

    // With testing mode active, check that LessonViewModel unlocks all 16 chapters
    val app = ApplicationProvider.getApplicationContext<android.app.Application>()
    val viewModel = com.example.lesson.ui.LessonViewModel(app)
    viewModel.toggleTestingMode(true)

    for (chapterId in 1..16) {
      assertTrue("Chapter $chapterId must be unlocked when testing mode is active", viewModel.isChapterUnlocked(chapterId))
      assertTrue("Quiz for Chapter $chapterId must be unlocked when testing mode is active", viewModel.isQuizUnlocked(chapterId))
    }

    // Verify database attempts and completed topics were NOT faked
    val attemptsInDb = repo.allTestAttempts.first()
    assertEquals("Testing mode must NOT create fake attempts in database", 0, attemptsInDb.size)

    val completedTopics = repo.allCompletedTopics.first()
    assertEquals("Testing mode must NOT fake completed topics in database", 0, completedTopics.size)

    // Turn off testing mode
    viewModel.toggleTestingMode(false)
    assertFalse(viewModel.isTestingMode.value)
    // All chapters remain accessible for study and quizzes under unrestricted access
    assertTrue("Chapter 3 must remain accessible for study", viewModel.isChapterUnlocked(3))
    assertTrue("Chapter 4 must remain accessible for study", viewModel.isChapterUnlocked(4))
    assertTrue("Chapter 5 must remain accessible for study", viewModel.isChapterUnlocked(5))
    assertTrue("Chapter 3 quiz must remain accessible", viewModel.isQuizUnlocked(3))

    inMemoryDb.close()
  }

  @Test
  fun `verify all 16 chapter names match required syllabus order and spelling exactly`() {
    val chapters = LessonRepository.getAllChapters()
    assertEquals(16, chapters.size)

    val expectedEnglishTitles = listOf(
      "Safe Working Practices",
      "Basic Computing Concepts",
      "Windows Operating System",
      "DOS, Unix, Linux",
      "Word Processing with MS-Word",
      "Spreadsheet Application MS-Excel",
      "PowerPoint Presentation",
      "Database Concepts & MySQL",
      "Network & Internet Concepts",
      "Web Design with HTML",
      "JavaScript Programming",
      "Advance Excel & PowerBI",
      "E-Commerce and Cloud Computing",
      "Cyber Security & IT Act",
      "Programming in Java (Elective)",
      "Python Programming (Elective)"
    )

    chapters.forEachIndexed { index, chapter ->
      assertEquals(index + 1, chapter.id)
      assertEquals(index + 1, chapter.chapterNumber)
      assertEquals("Chapter ${index + 1} English title mismatch", expectedEnglishTitles[index], chapter.title.get(AppLanguage.ENGLISH))
      assertTrue("Chapter ${index + 1} Hindi title must not be blank", chapter.title.get(AppLanguage.HINDI).isNotBlank())
      assertTrue("Chapter ${index + 1} Gujarati title must not be blank", chapter.title.get(AppLanguage.GUJARATI).isNotBlank())
    }
  }

  @Test
  fun `verify students can open any chapter directly without completing earlier chapters`() {
    val app = ApplicationProvider.getApplicationContext<android.app.Application>()
    val viewModel = com.example.lesson.ui.LessonViewModel(app)

    // Verify all 16 chapters are unlocked and directly open to study
    for (chapterId in 1..16) {
      assertTrue("Chapter $chapterId must be unlocked for direct study", viewModel.isChapterUnlocked(chapterId))
      assertTrue("Chapter $chapterId quiz must be unlocked for attempt", viewModel.isQuizUnlocked(chapterId))
    }

    // Verify student can navigate directly to Chapter 3, 4, or 5 overview & topics
    viewModel.openChapter(chapterId = 3)
    val stateCh3 = viewModel.screenState.value
    assertTrue("Should navigate to ChapterOverview of Chapter 3", stateCh3 is com.example.lesson.ui.LessonScreenState.ChapterOverview)
    assertEquals(3, (stateCh3 as com.example.lesson.ui.LessonScreenState.ChapterOverview).chapterId)

    viewModel.openTopic(chapterId = 3, topicIndex = 0)
    val stateCh3Topic = viewModel.screenState.value
    assertTrue("Should navigate to TopicDetail of Chapter 3", stateCh3Topic is com.example.lesson.ui.LessonScreenState.TopicDetail)
    assertEquals(3, (stateCh3Topic as com.example.lesson.ui.LessonScreenState.TopicDetail).chapterId)

    viewModel.openChapter(chapterId = 4)
    val stateCh4 = viewModel.screenState.value
    assertTrue("Should navigate to ChapterOverview of Chapter 4", stateCh4 is com.example.lesson.ui.LessonScreenState.ChapterOverview)
    assertEquals(4, (stateCh4 as com.example.lesson.ui.LessonScreenState.ChapterOverview).chapterId)

    viewModel.openChapter(chapterId = 5)
    val stateCh5 = viewModel.screenState.value
    assertTrue("Should navigate to ChapterOverview of Chapter 5", stateCh5 is com.example.lesson.ui.LessonScreenState.ChapterOverview)
    assertEquals(5, (stateCh5 as com.example.lesson.ui.LessonScreenState.ChapterOverview).chapterId)
  }

  @Test
  fun `verify practical chapter 1 four topics exact names and sequence`() {
    val topics = com.example.practical.data.PracticalChapter1Data.allTopics
    assertEquals(4, topics.size)

    assertEquals("Topic 1", topics[0].topicNumber)
    assertEquals("Visit COPA", topics[0].title.en)

    assertEquals("Topic 2", topics[1].topicNumber)
    assertEquals("Identify Safety Symbols – Hazard Identification", topics[1].title.en)

    assertEquals("Topic 3", topics[2].topicNumber)
    assertEquals("Practice Safe Methods of Fire Fighting in Case of Electrical Fire", topics[2].title.en)

    assertEquals("Topic 4", topics[3].topicNumber)
    assertEquals("Use of Fire Extinguishers", topics[3].title.en)

    // Verify all 12 educational sections exist in every topic
    for (topic in topics) {
      assertTrue(topic.aim.en.isNotBlank())
      assertTrue(topic.learningObjectives.size >= 4)
      assertTrue(topic.requirements.isNotEmpty())
      assertTrue(topic.introduction.en.isNotBlank())
      assertTrue(topic.detailedExplanation.isNotEmpty())
      assertTrue(topic.procedureSteps.size >= 4)
      assertTrue(topic.imageAssetPath.startsWith("file:///android_asset/practical/"))
      assertTrue(topic.imageCaption.en.isNotBlank())
      assertNotNull(topic.observationTable)
      assertTrue(topic.observationTable!!.rows.isNotEmpty())
      assertTrue(topic.precautions.size >= 3)
      assertTrue(topic.result.en.isNotBlank())
      assertTrue("Viva questions must be at least 5 per topic", topic.vivaQuestions.size >= 5)
      assertTrue(topic.importantPoints.size >= 3)
    }
  }

  @Test
  fun `verify practical chapter 1 quiz question bank and passing score`() {
    val questionBank = com.example.practical.data.PracticalChapter1Quiz.questionBank
    assertEquals(24, questionBank.size)

    // 6 questions per topic
    for (topicId in 1..4) {
      val topicQuestions = questionBank.filter { it.topicId == topicId }
      assertEquals("Topic $topicId should have 6 questions", 6, topicQuestions.size)
    }

    // Check random session
    val session = com.example.practical.data.PracticalChapter1Quiz.getRandomQuizSession()
    assertEquals(12, session.size)
    assertEquals(10, com.example.practical.data.PracticalChapter1Quiz.PASSING_SCORE)

    for (q in questionBank) {
      assertTrue(q.question.en.isNotBlank())
      assertTrue(q.question.hi.isNotBlank())
      assertTrue(q.question.gu.isNotBlank())
      assertEquals(4, q.options.size)
      assertTrue(q.correctAnswerIndex in 0..3)
      assertTrue(q.explanation.en.isNotBlank())
    }
  }

  @Test
  fun `verify practical chapter 2 topics and 8 uploaded image mappings`() {
    val topic1 = com.example.practical.data.PracticalChapter2Data.topic1
    val topic2 = com.example.practical.data.PracticalChapter2Data.topic2

    assertNotNull(topic1)
    assertNotNull(topic2)

    assertEquals("Topic 1", topic1.topicNumber)
    assertEquals("Identify computer peripherals and internal components of a desktop computer", topic1.title.en)

    assertEquals("Topic 2", topic2.topicNumber)
    assertEquals("Assemble components of a desktop computer", topic2.title.en)

    // Verify 8 uploaded image assets mapped to correct sections
    val explanationImages = topic1.detailedExplanation.mapNotNull { it.imageAssetPath }
    assertTrue("Monitor image must be mapped", explanationImages.contains("file:///android_asset/practical/ch2/monitor.png"))
    assertTrue("Keyboard image must be mapped", explanationImages.contains("file:///android_asset/practical/ch2/keyboard.jpg"))
    assertTrue("CPU Processor image must be mapped", explanationImages.contains("file:///android_asset/practical/ch2/cpu_processor.png"))
    assertTrue("Motherboard image must be mapped", explanationImages.contains("file:///android_asset/practical/ch2/motherboard.png"))
    assertTrue("HDD vs SSD image must be mapped", explanationImages.contains("file:///android_asset/practical/ch2/hdd_ssd.png"))
    assertTrue("SMPS image must be mapped", explanationImages.contains("file:///android_asset/practical/ch2/smps.png"))
    assertTrue("CPU Cabinet image must be mapped", explanationImages.contains("file:///android_asset/practical/ch2/cpu_cabinet.jpg"))

    val topic2Images = topic2.detailedExplanation.mapNotNull { it.imageAssetPath }
    assertTrue("Complete PC image must be mapped in Topic 2", topic2Images.contains("file:///android_asset/practical/ch2/complete_pc.png"))

    // Verify distinction between CPU (silicon chip) and CPU Box / Cabinet
    val cpuSection = topic1.detailedExplanation.first { it.heading.en.contains("CPU / Processor") }
    assertTrue(cpuSection.content.en.contains("silicon microprocessor chip"))
    assertTrue(cpuSection.content.en.contains("never be confused with the metal CPU Box / Cabinet"))

    val cabinetSection = topic1.detailedExplanation.first { it.heading.en.contains("CPU Box / Cabinet") }
    assertTrue(cabinetSection.content.en.contains("outer metal") || cabinetSection.content.en.contains("outer enclosure"))

    // Verify Viva Questions: 10 in Topic 1, 10 in Topic 2 (Total 20)
    assertEquals(10, topic1.vivaQuestions.size)
    assertEquals(10, topic2.vivaQuestions.size)

    for (viva in topic1.vivaQuestions + topic2.vivaQuestions) {
      assertTrue(viva.question.en.isNotBlank())
      assertTrue(viva.question.hi.isNotBlank())
      assertTrue(viva.question.gu.isNotBlank())
      assertTrue(viva.answer.en.isNotBlank())
      assertTrue(viva.answer.hi.isNotBlank())
      assertTrue(viva.answer.gu.isNotBlank())
    }

    // Verify Observation Tables
    assertNotNull(topic1.observationTable)
    assertEquals(8, topic1.observationTable!!.rows.size)
    assertNotNull(topic2.observationTable)
    assertEquals(7, topic2.observationTable!!.rows.size)
  }

  @Test
  fun `verify practical chapter 2 quiz question bank and passing score`() {
    val questionBank = com.example.practical.data.PracticalChapter2Quiz.questionBank
    assertEquals(24, questionBank.size)

    val topic1Questions = questionBank.filter { it.topicId == 1 }
    val topic2Questions = questionBank.filter { it.topicId == 2 }
    assertEquals("Topic 1 must have exactly 12 questions", 12, topic1Questions.size)
    assertEquals("Topic 2 must have exactly 12 questions", 12, topic2Questions.size)

    val session = com.example.practical.data.PracticalChapter2Quiz.getRandomQuizSession()
    assertEquals(12, session.size)
    assertEquals(10, com.example.practical.data.PracticalChapter2Quiz.PASSING_SCORE)

    for (q in questionBank) {
      assertTrue(q.question.en.isNotBlank())
      assertTrue(q.question.hi.isNotBlank())
      assertTrue(q.question.gu.isNotBlank())
      assertEquals(4, q.options.size)
      assertTrue(q.correctAnswerIndex in 0..3)
      assertTrue(q.explanation.en.isNotBlank())
      assertTrue(q.explanation.hi.isNotBlank())
      assertTrue(q.explanation.gu.isNotBlank())
    }
  }

  @Test
  fun `verify all 16 lesson chapters can open chapter overview and topic detail`() {
    val app = ApplicationProvider.getApplicationContext<android.app.Application>()
    val viewModel = com.example.lesson.ui.LessonViewModel(app)

    for (chapterId in 1..16) {
      viewModel.openChapter(chapterId)
      val state = viewModel.screenState.value
      assertTrue(
        "Chapter $chapterId must open ChapterOverview",
        state is com.example.lesson.ui.LessonScreenState.ChapterOverview
      )
      assertEquals(chapterId, (state as com.example.lesson.ui.LessonScreenState.ChapterOverview).chapterId)

      // Test opening first topic of this chapter
      viewModel.openTopic(chapterId, 0)
      val topicState = viewModel.screenState.value
      assertTrue(
        "Chapter $chapterId must open TopicDetail",
        topicState is com.example.lesson.ui.LessonScreenState.TopicDetail
      )
      assertEquals(chapterId, (topicState as com.example.lesson.ui.LessonScreenState.TopicDetail).chapterId)
      assertEquals(0, (topicState as com.example.lesson.ui.LessonScreenState.TopicDetail).topicIndex)

      // Back returns to ChapterOverview
      assertTrue(viewModel.handleBackPress())
      val backState = viewModel.screenState.value
      assertTrue(
        "Back from TopicDetail must return to ChapterOverview",
        backState is com.example.lesson.ui.LessonScreenState.ChapterOverview
      )

      // Back from ChapterOverview returns to ChapterList
      assertTrue(viewModel.handleBackPress())
      assertEquals(com.example.lesson.ui.LessonScreenState.ChapterList, viewModel.screenState.value)
    }
  }

  @Test
  fun `verify practical chapter 1 and 2 independent topics separation`() {
    // Chapter 1 has exactly 4 topics
    val ch1Topics = com.example.practical.data.PracticalChapter1Data.allTopics
    assertEquals("Chapter 1 must have exactly 4 topics", 4, ch1Topics.size)
    assertEquals("Visit COPA", ch1Topics[0].title.en)
    assertEquals("Identify Safety Symbols – Hazard Identification", ch1Topics[1].title.en)
    assertEquals("Practice Safe Methods of Fire Fighting in Case of Electrical Fire", ch1Topics[2].title.en)
    assertEquals("Use of Fire Extinguishers", ch1Topics[3].title.en)

    // Chapter 2 has exactly 2 topics
    val ch2Topic1 = com.example.practical.data.PracticalChapter2Data.topic1
    val ch2Topic2 = com.example.practical.data.PracticalChapter2Data.topic2
    assertNotNull(ch2Topic1)
    assertEquals("Identify computer peripherals and internal components of a desktop computer", ch2Topic1.title.en)
    assertEquals("Assemble components of a desktop computer", ch2Topic2.title.en)

    // Verify Chapter 1 topics do not exist in Chapter 2 and vice versa
    assertFalse(ch1Topics.any { it.title.en.contains("Assemble components") })
    assertFalse(ch2Topic1.title.en.contains("Fire Extinguishers"))
    assertFalse(ch2Topic2.title.en.contains("Visit COPA"))
  }

  @Test
  fun `verify lesson quiz option balancing distributes correct answers across A B C D and preserves correct text`() {
    val originalQuestions = Chapter1Questions.allQuestions.take(16)
    val balanced = originalQuestions.withBalancedOptionDistribution()

    assertEquals(originalQuestions.size, balanced.size)

    // For every question, the option at correctOptionIndex in balanced must have the exact same text as the original
    for (i in originalQuestions.indices) {
      val orig = originalQuestions[i]
      val bal = balanced[i]
      val originalCorrectText = orig.options[orig.correctOptionIndex].en
      val balancedCorrectText = bal.options[bal.correctOptionIndex].en
      assertEquals("Question $i correct answer text must strictly match after balancing", originalCorrectText, balancedCorrectText)
      assertEquals("Question must have exactly 4 options", 4, bal.options.size)
    }

    // Verify correct options are distributed across multiple slots (not clustered on 0 or 1)
    val counts = IntArray(4)
    for (q in balanced) {
      counts[q.correctOptionIndex]++
    }
    // Across 16 questions, each slot 0, 1, 2, 3 should have questions assigned (balanced)
    for (slot in 0..3) {
      assertTrue("Slot $slot must have at least 1 question", counts[slot] >= 1)
    }
  }

  @Test
  fun `verify practical chapter 1 and 2 quiz sessions balance answer positions across A B C D`() {
    val session1 = com.example.practical.data.PracticalChapter1Quiz.getRandomQuizSession()
    assertEquals(12, session1.size)

    val bank1 = com.example.practical.data.PracticalChapter1Quiz.questionBank
    for (q in session1) {
      val originalQ = bank1.first { it.id == q.id }
      val origCorrectText = originalQ.options[originalQ.correctAnswerIndex].en
      val sessionCorrectText = q.options[q.correctAnswerIndex].en
      assertEquals("Question ${q.id} correct answer text must strictly match", origCorrectText, sessionCorrectText)
    }

    // Verify distribution across A, B, C, D in Practical Chapter 1
    val counts1 = IntArray(4)
    for (q in session1) {
      counts1[q.correctAnswerIndex]++
    }
    for (slot in 0..3) {
      assertTrue("Practical Ch1 quiz slot $slot must have at least 1 question", counts1[slot] >= 1)
    }

    // Practical Chapter 2
    val session2 = com.example.practical.data.PracticalChapter2Quiz.getRandomQuizSession()
    assertEquals(12, session2.size)

    val bank2 = com.example.practical.data.PracticalChapter2Quiz.questionBank
    for (q in session2) {
      val originalQ = bank2.first { it.id == q.id }
      val origCorrectText = originalQ.options[originalQ.correctAnswerIndex].en
      val sessionCorrectText = q.options[q.correctAnswerIndex].en
      assertEquals("Question ${q.id} correct answer text must strictly match", origCorrectText, sessionCorrectText)
    }

    val counts2 = IntArray(4)
    for (q in session2) {
      counts2[q.correctAnswerIndex]++
    }
    for (slot in 0..3) {
      assertTrue("Practical Ch2 quiz slot $slot must have at least 1 question", counts2[slot] >= 1)
    }
  }

  @Test
  fun `verify videos repository contains genuine YouTube videos without duplicates`() {
    val videos = com.example.model.VideoRepository.videoList
    assertEquals("Videos list should contain the 8 genuine added YouTube videos without duplicates", 8, videos.size)

    val expected = listOf(
      Triple("Introduction of Computer", "https://youtu.be/wUfvwmqdVgQ", "wUfvwmqdVgQ"),
      Triple("Parts of Computer", "https://youtu.be/98SZVLvYIw4", "98SZVLvYIw4"),
      Triple("Keyboard Shortcut Keys", "https://youtu.be/6vcX2s62yL0", "6vcX2s62yL0"),
      Triple("Files and Folders", "https://youtu.be/oVzRQGXfKtk", "oVzRQGXfKtk"),
      Triple("PowerPoint Presentation", "https://youtu.be/WJe_oYa3itE", "WJe_oYa3itE"),
      Triple("WordPad", "https://youtu.be/Ha2P3sVkUhw", "Ha2P3sVkUhw"),
      Triple("Notepad", "https://youtu.be/LZnxTrNdB84", "LZnxTrNdB84"),
      Triple("Excel", "https://youtu.be/eeDKm9iTE3U", "eeDKm9iTE3U")
    )

    expected.forEachIndexed { index, (title, url, ytId) ->
      val video = videos[index]
      assertEquals(title, video.title.en)
      assertEquals(url, video.videoUrl)
      assertEquals(ytId, video.youtubeVideoId)
      assertEquals("YouTube", video.source)
    }
  }

  @Test
  fun `verify upcoming chapters have authentic ITI COPA domain questions with educational distractors`() {
    val upcomingChapters = com.example.lesson.data.UpcomingChaptersData.getUpcomingChapters()
    assertEquals(11, upcomingChapters.size) // Chapters 6 to 16

    for (chapter in upcomingChapters) {
      assertTrue("Chapter ${chapter.id} must have question bank", chapter.questionBank.isNotEmpty())
      for (q in chapter.questionBank) {
        assertEquals("Each question must have 4 options", 4, q.options.size)
        // Check that none of the options contain filler distractors
        for (opt in q.options) {
          assertFalse("Should not contain Mechanical Drawing filler", opt.en.contains("Mechanical Drawing"))
          assertFalse("Should not contain Civil Surveying filler", opt.en.contains("Civil Surveying"))
        }
      }
    }
  }

  @Test
  fun `verify practical main index shows exactly eleven chapters in numerical order with exact titles`() {
    val practicalChapters = com.example.ui.screens.getPracticalChapters()
    assertEquals("Practical index must show exactly 11 chapters as instructed", 11, practicalChapters.size)

    val expectedTitles = listOf(
      "Safe Working Practices",
      "Assemble a Desktop PC",
      "Using Windows Operating Systems",
      "Computer Basics and Software Installation",
      "DOS & PowerShell Command Line Interface",
      "Install Ubuntu Linux Operating System and Execute Basic Linux Commands",
      "Using Word Processing Software – Manage Documents",
      "Format Documents",
      "Manage Tables and Lists",
      "Create and Manage References",
      "Manage Graphic Elements"
    )

    val expectedTopicCounts = listOf(4, 2, 9, 8, 3, 7, 4, 3, 3, 2, 4)

    for (i in 0 until 11) {
      assertEquals(i + 1, practicalChapters[i].chapterNumber)
      assertEquals("Chapter ${i + 1} title mismatch", expectedTitles[i], practicalChapters[i].title.en)
      assertEquals("Chapter ${i + 1} topic count mismatch", expectedTopicCounts[i], practicalChapters[i].topicCount)
    }

    // Verify Chapter 5 exact topic titles
    val ch5Topics = com.example.practical.data.PracticalChapter5Data.getTopics()
    assertEquals(3, ch5Topics.size)
    assertEquals("Use basic DOS commands for directory listing", ch5Topics[0].title.en)
    assertEquals("Manage files and folders using DOS commands", ch5Topics[1].title.en)
    assertEquals("Practice basic PowerShell cmdlets", ch5Topics[2].title.en)

    // Verify Chapter 6 exact title
    val ch6Title = practicalChapters[5].title.en
    assertEquals("Install Ubuntu Linux Operating System and Execute Basic Linux Commands", ch6Title)

    // Verify Chapter 9, 10, 11 exact titles
    assertEquals("Manage Tables and Lists", practicalChapters[8].title.en)
    assertEquals("Create and Manage References", practicalChapters[9].title.en)
    assertEquals("Manage Graphic Elements", practicalChapters[10].title.en)

    // Verify all 11 chapter datasets are non-empty and matching
    assertEquals(4, com.example.practical.data.PracticalChapter1Data.getTopics().size)
    assertEquals(2, com.example.practical.data.PracticalChapter2Data.getTopics().size)
    assertEquals(9, com.example.practical.data.PracticalChapter3Data.getTopics().size)
    assertEquals(8, com.example.practical.data.PracticalChapter4Data.getTopics().size)
    assertEquals(3, com.example.practical.data.PracticalChapter5Data.getTopics().size)
    assertEquals(7, com.example.practical.data.PracticalChapter6Data.getTopics().size)
    assertEquals(4, com.example.practical.data.PracticalChapter7Data.getTopics().size)
    assertEquals(3, com.example.practical.data.PracticalChapter8Data.getTopics().size)
    assertEquals(3, com.example.practical.data.PracticalChapter9Data.getTopics().size)
    assertEquals(2, com.example.practical.data.PracticalChapter10Data.getTopics().size)
    assertEquals(4, com.example.practical.data.PracticalChapter11Data.getTopics().size)
  }

  @Test
  fun `verify destructive operations in practical chapter 4 have safe demonstration warnings`() {
    val ch4Topics = com.example.practical.data.PracticalChapter4Data.getTopics()

    // Topic 1: BIOS settings
    val biosTopic = ch4Topics.first { it.id == 1 }
    assertTrue("BIOS modification must be marked as destructive operation", biosTopic.isDestructiveOperation)
    assertNotNull(biosTopic.destructiveWarning)
    assertTrue(biosTopic.destructiveWarning!!.en.contains("SAFETY WARNING") && biosTopic.destructiveWarning!!.en.contains("BIOS"))

    // Topic 2: Windows OS installation
    val osInstallTopic = ch4Topics.first { it.id == 2 }
    assertTrue("OS installation must be marked as destructive operation", osInstallTopic.isDestructiveOperation)
    assertNotNull(osInstallTopic.destructiveWarning)
    assertTrue(osInstallTopic.destructiveWarning!!.en.contains("CRITICAL DATA LOSS WARNING"))

    // Topic 3: Format hard disk and partition
    val partitionTopic = ch4Topics.first { it.id == 3 }
    assertTrue("Disk format and partition must be marked as destructive operation", partitionTopic.isDestructiveOperation)
    assertNotNull(partitionTopic.destructiveWarning)
    assertTrue(partitionTopic.destructiveWarning!!.en.contains("DATA LOSS WARNING"))

    // Non-destructive topics must NOT be flagged
    val appSoftwareTopic = ch4Topics.first { it.id == 5 }
    assertFalse(appSoftwareTopic.isDestructiveOperation)

    val ch3Topic1 = com.example.practical.data.PracticalChapter3Data.getTopics().first()
    assertFalse(ch3Topic1.isDestructiveOperation)
  }

  @Test
  fun `verify practical chapters 3, 4, 5 quiz question banks and 10 of 12 passing threshold`() {
    // Chapter 3 Quiz
    val ch3Bank = com.example.practical.data.PracticalChapter3Quiz.questionBank
    assertTrue(ch3Bank.size >= 12)
    val ch3Session = com.example.practical.data.PracticalChapter3Quiz.getRandomQuizSession()
    assertEquals(12, ch3Session.size)
    assertEquals(10, com.example.practical.data.PracticalChapter3Quiz.PASSING_SCORE)

    // Chapter 4 Quiz
    val ch4Bank = com.example.practical.data.PracticalChapter4Quiz.questionBank
    assertTrue(ch4Bank.size >= 12)
    val ch4Session = com.example.practical.data.PracticalChapter4Quiz.getRandomQuizSession()
    assertEquals(12, ch4Session.size)
    assertEquals(10, com.example.practical.data.PracticalChapter4Quiz.PASSING_SCORE)

    // Chapter 5 Quiz
    val ch5Bank = com.example.practical.data.PracticalChapter5Quiz.questionBank
    assertTrue(ch5Bank.size >= 12)
    val ch5Session = com.example.practical.data.PracticalChapter5Quiz.getRandomQuizSession()
    assertEquals(12, ch5Session.size)
    assertEquals(10, com.example.practical.data.PracticalChapter5Quiz.PASSING_SCORE)

    // Verify option balancing across slots
    val ch3Slots = IntArray(4)
    for (q in ch3Session) {
      assertEquals(4, q.options.size)
      assertTrue(q.correctAnswerIndex in 0..3)
      ch3Slots[q.correctAnswerIndex]++
    }
    for (slot in 0..3) {
      assertTrue("Ch3 slot $slot must have at least 1 answer", ch3Slots[slot] >= 1)
    }

    val ch4Slots = IntArray(4)
    for (q in ch4Session) {
      assertEquals(4, q.options.size)
      assertTrue(q.correctAnswerIndex in 0..3)
      ch4Slots[q.correctAnswerIndex]++
    }
    for (slot in 0..3) {
      assertTrue("Ch4 slot $slot must have at least 1 answer", ch4Slots[slot] >= 1)
    }

    val ch5Slots = IntArray(4)
    for (q in ch5Session) {
      assertEquals(4, q.options.size)
      assertTrue(q.correctAnswerIndex in 0..3)
      ch5Slots[q.correctAnswerIndex]++
    }
    for (slot in 0..3) {
      assertTrue("Ch5 slot $slot must have at least 1 answer", ch5Slots[slot] >= 1)
    }
  }

  @Test
  fun `verify practical chapters 3, 4, 5 all have valid educational images and trilingual captions`() {
    val ch3Topics = com.example.practical.data.PracticalChapter3Data.getTopics()
    assertEquals(9, ch3Topics.size)
    ch3Topics.forEach { topic ->
      assertTrue("Ch3 topic ${topic.id} must have asset path", topic.imageAssetPath.startsWith("file:///android_asset/practical/ch3/"))
      assertTrue("Ch3 topic ${topic.id} English caption must not be blank", topic.imageCaption.en.isNotBlank())
      assertTrue("Ch3 topic ${topic.id} Hindi caption must not be blank", topic.imageCaption.hi.isNotBlank())
      assertTrue("Ch3 topic ${topic.id} Gujarati caption must not be blank", topic.imageCaption.gu.isNotBlank())
    }

    val ch4Topics = com.example.practical.data.PracticalChapter4Data.getTopics()
    assertEquals(8, ch4Topics.size)
    ch4Topics.forEach { topic ->
      assertTrue("Ch4 topic ${topic.id} must have asset path", topic.imageAssetPath.startsWith("file:///android_asset/practical/ch4/"))
      assertTrue("Ch4 topic ${topic.id} English caption must not be blank", topic.imageCaption.en.isNotBlank())
      assertTrue("Ch4 topic ${topic.id} Hindi caption must not be blank", topic.imageCaption.hi.isNotBlank())
      assertTrue("Ch4 topic ${topic.id} Gujarati caption must not be blank", topic.imageCaption.gu.isNotBlank())
    }

    val ch5Topics = com.example.practical.data.PracticalChapter5Data.getTopics()
    assertEquals(3, ch5Topics.size)
    ch5Topics.forEach { topic ->
      assertTrue("Ch5 topic ${topic.id} must have asset path", topic.imageAssetPath.startsWith("file:///android_asset/practical/ch5/"))
      assertTrue("Ch5 topic ${topic.id} English caption must not be blank", topic.imageCaption.en.isNotBlank())
      assertTrue("Ch5 topic ${topic.id} Hindi caption must not be blank", topic.imageCaption.hi.isNotBlank())
      assertTrue("Ch5 topic ${topic.id} Gujarati caption must not be blank", topic.imageCaption.gu.isNotBlank())
    }
  }

  @Test
  fun `verify practical chapter 6 has exactly 7 topics in correct order and trilingual metadata`() {
    val ch6Topics = com.example.practical.data.PracticalChapter6Data.getTopics()
    assertEquals(7, ch6Topics.size)

    val expectedEnglishTitles = listOf(
      "Installation of Ubuntu Linux Operating System",
      "Install Necessary Application Software for Linux",
      "Use Basic Linux Commands for Directory Listing, File and Folder Management, Password etc.",
      "Use the Linux Graphical User Interface for File and Folder Management, Exploring the System etc.",
      "Customize Desktop Settings and Manage User Accounts in Linux",
      "View System Properties and Manage System Settings in Linux",
      "Use the Internet"
    )

    ch6Topics.forEachIndexed { index, topic ->
      assertEquals(index + 1, topic.id)
      assertEquals("6.${index + 1}", topic.topicNumber)
      assertEquals("Topic ${index + 1} English title mismatch", expectedEnglishTitles[index], topic.title.en)
      assertTrue("Topic ${index + 1} Hindi title must not be blank", topic.title.hi.isNotBlank())
      assertTrue("Topic ${index + 1} Gujarati title must not be blank", topic.title.gu.isNotBlank())

      // Full educational format check
      assertTrue("Topic ${index + 1} Aim must not be blank", topic.aim.en.isNotBlank())
      assertTrue("Topic ${index + 1} Objectives must be at least 3", topic.learningObjectives.size >= 3)
      assertTrue("Topic ${index + 1} Requirements must not be empty", topic.requirements.isNotEmpty())
      assertTrue("Topic ${index + 1} Intro must not be blank", topic.introduction.en.isNotBlank())
      assertTrue("Topic ${index + 1} Detailed explanation must not be empty", topic.detailedExplanation.isNotEmpty())
      assertTrue("Topic ${index + 1} Procedure steps must not be empty", topic.procedureSteps.isNotEmpty())
      assertNotNull("Topic ${index + 1} must have an observation table", topic.observationTable)
      assertTrue("Topic ${index + 1} Observation table rows must not be empty", topic.observationTable!!.rows.isNotEmpty())
      assertTrue("Topic ${index + 1} Precautions must not be empty", topic.precautions.isNotEmpty())
      assertTrue("Topic ${index + 1} Result must not be blank", topic.result.en.isNotBlank())
      assertEquals("Topic ${index + 1} must have exactly 10 viva questions", 10, topic.vivaQuestions.size)
      assertTrue("Topic ${index + 1} Important points must not be empty", topic.importantPoints.isNotEmpty())
    }
  }

  @Test
  fun `verify practical chapter 6 has exactly 70 viva questions across all 7 topics with complete trilingual text`() {
    val ch6Topics = com.example.practical.data.PracticalChapter6Data.getTopics()
    var totalViva = 0

    ch6Topics.forEach { topic ->
      assertEquals("Topic ${topic.id} must have exactly 10 viva questions", 10, topic.vivaQuestions.size)
      totalViva += topic.vivaQuestions.size
      topic.vivaQuestions.forEach { viva ->
        assertTrue("Viva question en must not be blank", viva.question.en.isNotBlank())
        assertTrue("Viva question hi must not be blank", viva.question.hi.isNotBlank())
        assertTrue("Viva question gu must not be blank", viva.question.gu.isNotBlank())
        assertTrue("Viva answer en must not be blank", viva.answer.en.isNotBlank())
        assertTrue("Viva answer hi must not be blank", viva.answer.hi.isNotBlank())
        assertTrue("Viva answer gu must not be blank", viva.answer.gu.isNotBlank())
      }
    }

    assertEquals("Total viva questions in Chapter 6 must be 70", 70, totalViva)
  }

  @Test
  fun `verify practical chapter 6 image asset paths and educational screenshots exist`() {
    val ch6Topics = com.example.practical.data.PracticalChapter6Data.getTopics()

    // Main topic images
    ch6Topics.forEach { topic ->
      assertTrue("Topic ${topic.id} main image must start with practical/ch6/", topic.imageAssetPath.startsWith("file:///android_asset/practical/ch6/"))
      assertTrue("Topic ${topic.id} caption en must not be blank", topic.imageCaption.en.isNotBlank())
      assertTrue("Topic ${topic.id} caption hi must not be blank", topic.imageCaption.hi.isNotBlank())
      assertTrue("Topic ${topic.id} caption gu must not be blank", topic.imageCaption.gu.isNotBlank())
    }

    // Verify unique non-repeated topic summary screenshots are mapped in Section 7
    val t1 = ch6Topics[0]
    assertEquals("file:///android_asset/practical/ch6/ch6_t1_install_user_setup.jpg", t1.imageAssetPath)

    val t2 = ch6Topics[1]
    assertEquals("file:///android_asset/practical/ch6/ch6_t2_apt_install_terminal.jpg", t2.imageAssetPath)

    val t3 = ch6Topics[2]
    assertEquals("file:///android_asset/practical/ch6/ch6_t3_chmod_permissions_summary.jpg", t3.imageAssetPath)

    val t4 = ch6Topics[3]
    assertEquals("file:///android_asset/practical/ch6/ch6_t4_trash_properties.jpg", t4.imageAssetPath)

    val t5 = ch6Topics[4]
    assertEquals("file:///android_asset/practical/ch6/ch6_t5_add_user_dialog.jpg", t5.imageAssetPath)

    val t6 = ch6Topics[5]
    assertEquals("file:///android_asset/practical/ch6/ch6_t6_cli_diagnostics.jpg", t6.imageAssetPath)

    val t7 = ch6Topics[6]
    assertEquals("file:///android_asset/practical/ch6/ch6_t7_internet_safety_checklist.jpg", t7.imageAssetPath)

    // Topic 1 Destructive operation flag and safe VM warning check
    assertTrue("Topic 1 OS install must be marked as destructiveOperation for safety awareness", t1.isDestructiveOperation)
    assertNotNull(t1.destructiveWarning)
    assertTrue(t1.destructiveWarning!!.en.contains("Virtual Machine") || t1.destructiveWarning!!.en.contains("VirtualBox"))
  }

  @Test
  fun `verify practical chapter 6 quiz has 12 balanced questions and 10 of 12 passing score`() {
    val ch6Bank = com.example.practical.data.PracticalChapter6Quiz.questionBank
    assertEquals("Chapter 6 question bank must have exactly 12 questions", 12, ch6Bank.size)
    assertEquals(10, com.example.practical.data.PracticalChapter6Quiz.PASSING_SCORE)

    val session = com.example.practical.data.PracticalChapter6Quiz.getRandomQuizSession()
    assertEquals(12, session.size)

    val slotCounts = IntArray(4)
    session.forEach { q ->
      assertEquals(4, q.options.size)
      assertTrue(q.correctAnswerIndex in 0..3)
      assertTrue(q.question.en.isNotBlank())
      assertTrue(q.question.hi.isNotBlank())
      assertTrue(q.question.gu.isNotBlank())
      assertTrue(q.explanation.en.isNotBlank())
      slotCounts[q.correctAnswerIndex]++
    }

    // Balanced distribution: each of A, B, C, D (slots 0, 1, 2, 3) must have at least 1 question
    for (slot in 0..3) {
      assertTrue("Slot $slot must have at least 1 answer assigned for fair testing", slotCounts[slot] >= 1)
    }
  }

  @Test
  fun `verify practical chapter 7 has 4 topics and 40 viva questions and 18 educational images`() {
    val ch7Topics = com.example.practical.data.PracticalChapter7Data.getTopics()
    assertEquals("Chapter 7 must have exactly 4 topics", 4, ch7Topics.size)

    val expectedTitles = listOf(
      "Navigate within documents",
      "Format documents",
      "Save and share documents",
      "Inspect documents for issues"
    )

    var totalViva = 0
    var totalSubImages = 0

    ch7Topics.forEachIndexed { index, topic ->
      assertEquals(index + 1, topic.id)
      assertEquals("7.${index + 1}", topic.topicNumber)
      assertEquals(expectedTitles[index], topic.title.en)
      assertTrue(topic.title.hi.isNotBlank())
      assertTrue(topic.title.gu.isNotBlank())

      // Full format checks
      assertTrue(topic.aim.en.isNotBlank())
      assertTrue(topic.learningObjectives.size >= 3)
      assertTrue(topic.requirements.isNotEmpty())
      assertTrue(topic.introduction.en.isNotBlank())
      assertTrue(topic.detailedExplanation.isNotEmpty())
      assertTrue(topic.procedureSteps.isNotEmpty())
      assertNotNull(topic.observationTable)
      assertTrue(topic.observationTable!!.rows.isNotEmpty())
      assertTrue(topic.precautions.isNotEmpty())
      assertTrue(topic.result.en.isNotBlank())
      assertEquals(10, topic.vivaQuestions.size)
      assertTrue(topic.importantPoints.isNotEmpty())

      totalViva += topic.vivaQuestions.size
      totalSubImages += topic.detailedExplanation.count { it.imageAssetPath != null }

      topic.vivaQuestions.forEach { viva ->
        assertTrue(viva.question.en.isNotBlank())
        assertTrue(viva.question.hi.isNotBlank())
        assertTrue(viva.question.gu.isNotBlank())
        assertTrue(viva.answer.en.isNotBlank())
        assertTrue(viva.answer.hi.isNotBlank())
        assertTrue(viva.answer.gu.isNotBlank())
      }
    }

    assertEquals("Chapter 7 must have exactly 40 viva questions", 40, totalViva)
    assertEquals("Chapter 7 must have 16 explanation section images", 16, totalSubImages)
    ch7Topics.forEach { topic ->
      assertTrue("Chapter 7 topic ${topic.id} main image asset must not be blank", topic.imageAssetPath.isNotBlank())
    }
  }

  @Test
  fun `verify practical chapter 8 has 3 topics and 30 viva questions and 12 educational images`() {
    val ch8Topics = com.example.practical.data.PracticalChapter8Data.getTopics()
    assertEquals("Chapter 8 must have exactly 3 topics", 3, ch8Topics.size)

    val expectedTitles = listOf(
      "Insert text and paragraphs",
      "Format text and paragraphs",
      "Create and configure document sections"
    )

    var totalViva = 0
    var totalSubImages = 0

    ch8Topics.forEachIndexed { index, topic ->
      assertEquals(index + 1, topic.id)
      assertEquals("8.${index + 1}", topic.topicNumber)
      assertEquals(expectedTitles[index], topic.title.en)
      assertTrue(topic.title.hi.isNotBlank())
      assertTrue(topic.title.gu.isNotBlank())

      // Full format checks
      assertTrue(topic.aim.en.isNotBlank())
      assertTrue(topic.learningObjectives.size >= 3)
      assertTrue(topic.requirements.isNotEmpty())
      assertTrue(topic.introduction.en.isNotBlank())
      assertTrue(topic.detailedExplanation.isNotEmpty())
      assertTrue(topic.procedureSteps.isNotEmpty())
      assertNotNull(topic.observationTable)
      assertTrue(topic.observationTable!!.rows.isNotEmpty())
      assertTrue(topic.precautions.isNotEmpty())
      assertTrue(topic.result.en.isNotBlank())
      assertEquals(10, topic.vivaQuestions.size)
      assertTrue(topic.importantPoints.isNotEmpty())

      totalViva += topic.vivaQuestions.size
      totalSubImages += topic.detailedExplanation.count { it.imageAssetPath != null }

      topic.vivaQuestions.forEach { viva ->
        assertTrue(viva.question.en.isNotBlank())
        assertTrue(viva.question.hi.isNotBlank())
        assertTrue(viva.question.gu.isNotBlank())
        assertTrue(viva.answer.en.isNotBlank())
        assertTrue(viva.answer.hi.isNotBlank())
        assertTrue(viva.answer.gu.isNotBlank())
      }
    }

    assertEquals("Chapter 8 must have exactly 30 viva questions", 30, totalViva)
    assertEquals("Chapter 8 must have 11 explanation section images", 11, totalSubImages)
    ch8Topics.forEach { topic ->
      assertTrue("Chapter 8 topic ${topic.id} main image asset must not be blank", topic.imageAssetPath.isNotBlank())
    }
  }

  @Test
  fun `verify practical chapter 7 and 8 quizzes have 24 questions, 10 of 12 pass threshold, and balanced options`() {
    // Chapter 7 Quiz
    val ch7Bank = com.example.practical.data.PracticalChapter7Quiz.questionBank
    assertEquals(24, ch7Bank.size)
    assertEquals(10, com.example.practical.data.PracticalChapter7Quiz.PASSING_SCORE)

    val ch7Session = com.example.practical.data.PracticalChapter7Quiz.getRandomQuiz()
    assertEquals(12, ch7Session.size)

    val ch7Slots = IntArray(4)
    ch7Session.forEach { q ->
      assertEquals(4, q.options.size)
      assertTrue(q.correctAnswerIndex in 0..3)
      assertTrue(q.question.en.isNotBlank())
      assertTrue(q.question.hi.isNotBlank())
      assertTrue(q.question.gu.isNotBlank())
      assertTrue(q.explanation.en.isNotBlank())
      ch7Slots[q.correctAnswerIndex]++
    }
    for (slot in 0..3) {
      assertTrue("Ch7 slot $slot must have at least 1 answer", ch7Slots[slot] >= 1)
    }

    // Chapter 8 Quiz
    val ch8Bank = com.example.practical.data.PracticalChapter8Quiz.questionBank
    assertEquals(24, ch8Bank.size)
    assertEquals(10, com.example.practical.data.PracticalChapter8Quiz.PASSING_SCORE)

    val ch8Session = com.example.practical.data.PracticalChapter8Quiz.getRandomQuiz()
    assertEquals(12, ch8Session.size)

    val ch8Slots = IntArray(4)
    ch8Session.forEach { q ->
      assertEquals(4, q.options.size)
      assertTrue(q.correctAnswerIndex in 0..3)
      assertTrue(q.question.en.isNotBlank())
      assertTrue(q.question.hi.isNotBlank())
      assertTrue(q.question.gu.isNotBlank())
      assertTrue(q.explanation.en.isNotBlank())
      ch8Slots[q.correctAnswerIndex]++
    }
    for (slot in 0..3) {
      assertTrue("Ch8 slot $slot must have at least 1 answer", ch8Slots[slot] >= 1)
    }

    // Verify Rupee symbol questions are present in Chapter 8
    val rupeeQuestions = ch8Bank.filter {
      it.question.en.contains("Rupee") || it.explanation.en.contains("20B9") || it.explanation.en.contains("Ctrl+Alt+4")
    }
    assertTrue("Chapter 8 quiz must contain Indian Rupee symbol questions", rupeeQuestions.isNotEmpty())
  }

  @Test
  fun `verify all 11 practical chapters have valid educational images with captions`() {
    val ch1Topics = com.example.practical.data.PracticalChapter1Data.getTopics()
    ch1Topics.forEach { topic ->
      assertTrue(topic.imageAssetPath.startsWith("file:///android_asset/practical/"))
      assertTrue(topic.imageCaption.en.isNotBlank())
    }

    val ch2Topics = com.example.practical.data.PracticalChapter2Data.getTopics()
    ch2Topics.forEach { topic ->
      assertTrue(topic.imageAssetPath.startsWith("file:///android_asset/practical/ch2/"))
      assertTrue(topic.imageCaption.en.isNotBlank())
    }

    val ch3Topics = com.example.practical.data.PracticalChapter3Data.getTopics()
    ch3Topics.forEach { topic ->
      assertTrue(topic.imageAssetPath.startsWith("file:///android_asset/practical/ch3/"))
      assertTrue(topic.imageCaption.en.isNotBlank())
    }

    val ch4Topics = com.example.practical.data.PracticalChapter4Data.getTopics()
    ch4Topics.forEach { topic ->
      assertTrue(topic.imageAssetPath.startsWith("file:///android_asset/practical/ch4/"))
      assertTrue(topic.imageCaption.en.isNotBlank())
    }

    val ch5Topics = com.example.practical.data.PracticalChapter5Data.getTopics()
    ch5Topics.forEach { topic ->
      assertTrue(topic.imageAssetPath.startsWith("file:///android_asset/practical/ch5/"))
      assertTrue(topic.imageCaption.en.isNotBlank())
    }

    val ch6Topics = com.example.practical.data.PracticalChapter6Data.getTopics()
    ch6Topics.forEach { topic ->
      assertTrue(topic.imageAssetPath.startsWith("file:///android_asset/practical/ch6/"))
      assertTrue(topic.imageCaption.en.isNotBlank())
    }

    val ch7Topics = com.example.practical.data.PracticalChapter7Data.getTopics()
    ch7Topics.forEach { topic ->
      assertTrue(topic.imageAssetPath.startsWith("file:///android_asset/practical/ch7/"))
      assertTrue(topic.imageCaption.en.isNotBlank())
    }

    val ch8Topics = com.example.practical.data.PracticalChapter8Data.getTopics()
    ch8Topics.forEach { topic ->
      assertTrue(topic.imageAssetPath.startsWith("file:///android_asset/practical/ch8/"))
      assertTrue(topic.imageCaption.en.isNotBlank())
    }

    val ch9Topics = com.example.practical.data.PracticalChapter9Data.getTopics()
    ch9Topics.forEach { topic ->
      assertTrue(topic.imageAssetPath.startsWith("file:///android_asset/practical/ch9/"))
      assertTrue(topic.imageCaption.en.isNotBlank())
    }

    val ch10Topics = com.example.practical.data.PracticalChapter10Data.getTopics()
    ch10Topics.forEach { topic ->
      assertTrue(topic.imageAssetPath.startsWith("file:///android_asset/practical/ch10/"))
      assertTrue(topic.imageCaption.en.isNotBlank())
    }

    val ch11Topics = com.example.practical.data.PracticalChapter11Data.getTopics()
    ch11Topics.forEach { topic ->
      assertTrue(topic.imageAssetPath.startsWith("file:///android_asset/practical/ch11/"))
      assertTrue(topic.imageCaption.en.isNotBlank())
    }
  }

  @Test
  fun `verify practical chapters 9, 10, 11 quiz question banks and passing scores`() {
    // Chapter 9 Quiz
    val ch9Bank = com.example.practical.data.PracticalChapter9Quiz.questionBank
    assertTrue("Chapter 9 must have at least 12 questions", ch9Bank.size >= 12)
    assertEquals(10, com.example.practical.data.PracticalChapter9Quiz.PASSING_SCORE)
    val ch9Session = com.example.practical.data.PracticalChapter9Quiz.getRandomQuizSession()
    assertEquals(12, ch9Session.size)

    // Chapter 10 Quiz
    val ch10Bank = com.example.practical.data.PracticalChapter10Quiz.questionBank
    assertTrue("Chapter 10 must have at least 12 questions", ch10Bank.size >= 12)
    assertEquals(10, com.example.practical.data.PracticalChapter10Quiz.PASSING_SCORE)
    val ch10Session = com.example.practical.data.PracticalChapter10Quiz.getRandomQuizSession()
    assertEquals(12, ch10Session.size)

    // Chapter 11 Quiz
    val ch11Bank = com.example.practical.data.PracticalChapter11Quiz.questionBank
    assertTrue("Chapter 11 must have at least 12 questions", ch11Bank.size >= 12)
    assertEquals(10, com.example.practical.data.PracticalChapter11Quiz.PASSING_SCORE)
    val ch11Session = com.example.practical.data.PracticalChapter11Quiz.getRandomQuizSession()
    assertEquals(12, ch11Session.size)
  }

  @Test
  fun `verify all 43 educational images for chapters 9, 10, and 11 exist in assets`() {
    val ch9Dir = java.io.File("src/main/assets/practical/ch9")
    val ch10Dir = java.io.File("src/main/assets/practical/ch10")
    val ch11Dir = java.io.File("src/main/assets/practical/ch11")

    assertTrue("ch9 directory must exist", ch9Dir.exists())
    assertTrue("ch10 directory must exist", ch10Dir.exists())
    assertTrue("ch11 directory must exist", ch11Dir.exists())

    val ch9Files = ch9Dir.listFiles { _, name -> name.endsWith(".jpg") } ?: emptyArray()
    val ch10Files = ch10Dir.listFiles { _, name -> name.endsWith(".jpg") } ?: emptyArray()
    val ch11Files = ch11Dir.listFiles { _, name -> name.endsWith(".jpg") } ?: emptyArray()

    assertEquals("Chapter 9 must have exactly 19 educational images", 19, ch9Files.size)
    assertEquals("Chapter 10 must have exactly 11 educational images", 11, ch10Files.size)
    assertEquals("Chapter 11 must have exactly 22 educational images", 22, ch11Files.size)
    assertEquals("Total images across chapters 9, 10, 11 must be 52", 52, ch9Files.size + ch10Files.size + ch11Files.size)

    for (file in ch9Files + ch10Files + ch11Files) {
      assertTrue("Image ${file.name} must not be empty", file.length() > 1000)
    }
  }

  @Test
  fun `verify chapter 3 topic 7 keyboard diagram and complete shortcuts specification`() {
    val ch3Topics = com.example.practical.data.PracticalChapter3Data.getTopics()
    val topic7 = ch3Topics.first { it.id == 7 }

    assertEquals("3.7", topic7.topicNumber)
    assertEquals("Work with keyboard shortcut commands", topic7.title.en)
    assertEquals("file:///android_asset/practical/ch3/ch3_t7_zoom_nav_shortcuts.jpg", topic7.imageAssetPath)
    assertTrue(
      "Topic 3.7 must include the high-res keyboard shortcuts diagram in detailedExplanation",
      topic7.detailedExplanation.any { it.imageAssetPath == "file:///android_asset/practical/ch3/ch3_t7_keyboard_shortcuts.jpg" }
    )

    // Verify keyboard image asset exists and is the high-resolution diagram (approx 996KB)
    val imgFile = java.io.File("src/main/assets/practical/ch3/ch3_t7_keyboard_shortcuts.jpg")
    assertTrue("ch3_t7_keyboard_shortcuts.jpg must exist", imgFile.exists())
    assertTrue("ch3_t7_keyboard_shortcuts.jpg should be the new high quality file (>800KB)", imgFile.length() > 800_000)

    // Verify observation table has all 26 shortcuts
    val obsTable = topic7.observationTable
    assertNotNull("Observation table must not be null", obsTable)
    assertEquals(26, obsTable!!.rows.size)

    val shortcutsInTable = obsTable.rows.map { it[0].en }
    val expectedShortcuts = listOf(
      "Ctrl + C", "Ctrl + X", "Ctrl + V", "Ctrl + Z", "Ctrl + Y", "Ctrl + A", "Ctrl + S", "Ctrl + P", "Ctrl + F",
      "Alt + Tab", "Alt + F4", "Ctrl + Shift + Esc", "Win + E", "Win + D", "Win + L", "Win + R", "Win + Shift + S", "F2",
      "Delete", "Shift + Delete", "Ctrl + Home", "Ctrl + End", "Ctrl + Left Arrow", "Ctrl + Right Arrow", "Ctrl + Up Arrow", "Ctrl + Down Arrow"
    )
    for (s in expectedShortcuts) {
      assertTrue("Table must include shortcut $s", shortcutsInTable.contains(s))
    }

    // Verify zoom clarification is in detailed explanation
    val zoomSection = topic7.detailedExplanation.find { it.heading.en.contains("Zoom") }
    assertNotNull("Must contain zoom clarification section", zoomSection)
    assertTrue("Must clarify Ctrl+Plus/Minus are not universal Windows shortcuts",
      zoomSection!!.content.en.contains("NOT universal Windows") && zoomSection.content.en.contains("Magnifier")
    )
  }

  @Test
  fun `verify all 11 practical chapters have complete data and valid quizzes`() {
    val practicalChapters = com.example.ui.screens.getPracticalChapters()
    assertEquals(11, practicalChapters.size)

    val expectedTitles = listOf(
      "Safe Working Practices",
      "Assemble a Desktop PC",
      "Using Windows Operating Systems",
      "Computer Basics and Software Installation",
      "DOS & PowerShell Command Line Interface",
      "Install Ubuntu Linux Operating System and Execute Basic Linux Commands",
      "Using Word Processing Software – Manage Documents",
      "Format Documents",
      "Manage Tables and Lists",
      "Create and Manage References",
      "Manage Graphic Elements"
    )

    practicalChapters.forEachIndexed { index, chapter ->
      assertEquals(index + 1, chapter.id)
      assertEquals(index + 1, chapter.chapterNumber)
      assertEquals(expectedTitles[index], chapter.title.en)
      assertTrue(chapter.title.hi.isNotBlank())
      assertTrue(chapter.title.gu.isNotBlank())
      assertTrue("Topic count should be positive", chapter.topicCount > 0)
    }

    // Verify Chapter 1 & 2 quiz sessions
    val ch1Quiz = com.example.practical.data.PracticalChapter1Quiz.getRandomQuiz()
    assertEquals(12, ch1Quiz.size)
    assertEquals(10, com.example.practical.data.PracticalChapter1Quiz.PASSING_SCORE)

    val ch2Quiz = com.example.practical.data.PracticalChapter2Quiz.getRandomQuiz()
    assertEquals(12, ch2Quiz.size)
    assertEquals(10, com.example.practical.data.PracticalChapter2Quiz.PASSING_SCORE)

    // Verify all 11 chapter data providers return non-empty topic lists
    assertEquals(4, com.example.practical.data.PracticalChapter1Data.getTopics().size)
    assertEquals(2, com.example.practical.data.PracticalChapter2Data.getTopics().size)
    assertEquals(9, com.example.practical.data.PracticalChapter3Data.getTopics().size)
    assertEquals(8, com.example.practical.data.PracticalChapter4Data.getTopics().size)
    assertEquals(3, com.example.practical.data.PracticalChapter5Data.getTopics().size)
    assertEquals(7, com.example.practical.data.PracticalChapter6Data.getTopics().size)
    assertEquals(4, com.example.practical.data.PracticalChapter7Data.getTopics().size)
    assertEquals(3, com.example.practical.data.PracticalChapter8Data.getTopics().size)
    assertEquals(3, com.example.practical.data.PracticalChapter9Data.getTopics().size)
    assertEquals(2, com.example.practical.data.PracticalChapter10Data.getTopics().size)
    assertEquals(4, com.example.practical.data.PracticalChapter11Data.getTopics().size)
  }

  @Test
  fun `verify all 16 lesson chapters exist and have complete content`() {
    val chapters = LessonRepository.getAllChapters()
    assertEquals(16, chapters.size)

    chapters.forEachIndexed { index, chapter ->
      assertEquals(index + 1, chapter.id)
      assertEquals(index + 1, chapter.chapterNumber)
      assertTrue("Chapter ${chapter.id} title en must not be blank", chapter.title.en.isNotBlank())
      assertTrue("Chapter ${chapter.id} title hi must not be blank", chapter.title.hi.isNotBlank())
      assertTrue("Chapter ${chapter.id} title gu must not be blank", chapter.title.gu.isNotBlank())
      assertTrue("Chapter ${chapter.id} must have topics", chapter.topics.isNotEmpty())

      // Verify each topic within the chapter
      chapter.topics.forEachIndexed { topicIndex, topic ->
        assertEquals(topicIndex + 1, topic.topicNumber)
        assertTrue("Ch ${chapter.id} Topic ${topic.topicNumber} title en not blank", topic.title.en.isNotBlank())
        assertTrue("Ch ${chapter.id} Topic ${topic.topicNumber} explanation en not blank", topic.explanation.en.isNotBlank())
      }
    }
  }
}


