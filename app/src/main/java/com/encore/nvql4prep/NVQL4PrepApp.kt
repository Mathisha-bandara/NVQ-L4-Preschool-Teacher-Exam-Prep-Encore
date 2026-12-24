package com.encore.nvql4prep

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.encore.nvql4prep.data.*

@Composable
fun NVQL4PrepApp() {
    val context = LocalContext.current

    val controller = remember {
        QuizController(context)
    }

    val questionCounts = remember {
        QuestionBank.questions.groupingBy { it.poolId }.eachCount()
    }

    var currentScreen by remember { mutableStateOf("home") }
    var isInitializing by remember { mutableStateOf(true) }
    var currentSession by remember { mutableStateOf<QuizSession?>(null) }
    var currentResult by remember { mutableStateOf<QuizResult?>(null) }
    var reviewQuestions by remember { mutableStateOf<List<Question>>(emptyList()) }
    var selectedExamMode by remember { mutableStateOf(false) }
    var showResumeDialog by remember { mutableStateOf(false) }
    var selectedPdfPoolId by remember {
        mutableStateOf(QuestionPools.FIRST_POOL_ID)
    }

    LaunchedEffect(Unit) {
        val savedSession = controller.resumeSession()

        if (savedSession != null) {
            currentSession = savedSession
            if (savedSession.isFinished) {
                currentResult = controller.calculateResults(savedSession)
                currentScreen = "results"
            } else {
                showResumeDialog = true
            }
        }

        isInitializing = false
    }

    if (isInitializing) {
        SplashScreen()
    } else {
        when (currentScreen) {
            "home" -> {
                HomeScreen(
                    onPracticeClick = {
                        selectedExamMode = false
                        currentScreen = "setup"
                    },
                    onExamClick = {
                        selectedExamMode = true
                        currentScreen = "setup"
                    }
                )
            }

            "setup" -> {
                SessionSetupScreen(
                    isExamMode = selectedExamMode,
                    questionCounts = questionCounts,
                    onStartSession = { questionCount, poolIds ->
                        currentSession = controller.startSession(
                            isExamMode = selectedExamMode,
                            questionCount = questionCount,
                            poolIds = poolIds
                        )
                        currentResult = null
                        reviewQuestions = emptyList()
                        currentScreen = "quiz"
                    },
                    onViewPdf = { poolId ->
                        selectedPdfPoolId = poolId
                        currentScreen = "pdf"
                    },
                    onBack = {
                        currentScreen = "home"
                    }
                )
            }

            "pdf" -> {
                val selectedPool = QuestionPools.all.find {
                    it.id == selectedPdfPoolId
                }
                PdfViewerScreen(
                    pdfAssetPath = selectedPool?.pdfAssetPath,
                    onBack = { currentScreen = "setup" }
                )
            }

            "quiz" -> {
                val session = currentSession

                if (session != null) {
                    val question = controller.getCurrentQuestion(session)

                    if (question != null) {
                        QuizScreen(
                            question = question,
                            options = controller.getOptionsForQuestion(
                                session,
                                question.key
                            ),
                            questionNumber = session.currentQuestionIndex + 1,
                            totalQuestions = session.questionKeys.size,
                            isExamMode = session.isExamMode,
                            initialSelectedAnswer =
                                session.selectedAnswersByKey[question.key],
                            onAnswerSelected = { answer ->
                                currentSession = controller.recordAnswer(
                                    session,
                                    answer
                                )
                            },
                            onNextQuestion = {
                                val updatedSession = controller.moveToNextQuestion(
                                    currentSession ?: session
                                )
                                currentSession = updatedSession

                                if (updatedSession.isFinished) {
                                    currentResult =
                                        controller.calculateResults(updatedSession)
                                    currentScreen = "results"
                                }
                            },
                            onEndExam = {
                                val updatedSession = controller.finishExam(
                                    currentSession ?: session
                                )
                                currentSession = updatedSession
                                currentResult =
                                    controller.calculateResults(updatedSession)
                                currentScreen = "results"
                            }
                        )
                    }
                }
            }

            "results" -> {
                val result = currentResult

                if (result != null) {
                    ResultScreen(
                        result = result,
                        onReviewIncorrect = {
                            val session = currentSession
                            if (session != null) {
                                reviewQuestions = result.incorrectQuestionKeys
                                    .mapNotNull(controller::getQuestionByKey)
                                currentScreen = "review"
                            }
                        },
                        onReturnHome = {
                            controller.clearSession()
                            currentSession = null
                            currentResult = null
                            reviewQuestions = emptyList()
                            currentScreen = "home"
                        }
                    )
                }
            }

            "review" -> {
                val session = currentSession

                if (session != null) {
                    ReviewScreen(
                        incorrectQuestions = reviewQuestions,
                        selectedAnswers = session.selectedAnswersByKey,
                        optionOrders = session.optionOrdersByKey,
                        onReturnHome = {
                            controller.clearSession()
                            currentSession = null
                            currentResult = null
                            reviewQuestions = emptyList()
                            currentScreen = "home"
                        }
                    )
                }
            }
        }
    }

    if (showResumeDialog) {
        AlertDialog(
            onDismissRequest = {},
            title = { Text("නැවත ආරම්භ කරන්නද?") },
            text = {
                Text("ඔබට කලින් නතර කළ ප්‍රශ්න සැසියක් තිබේ. එය දිගටම කරගෙන යාමට අවශ්‍යද?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showResumeDialog = false
                        currentScreen = "quiz"
                    }
                ) {
                    Text("දිගටම කරගෙන යන්න")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        controller.clearSession()
                        currentSession = null
                        showResumeDialog = false
                    }
                ) {
                    Text("නව සැසියක් ආරම්භ කරන්න")
                }
            }
        )
    }
}
