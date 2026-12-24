package com.encore.nvql4prep.data

import android.content.Context

class QuizController(context: Context) {

    private val repository = QuizRepository()
    private val storage = SessionStorage(context)
    private val progressStorage = ProgressStorage(context)

    fun startSession(
        isExamMode: Boolean,
        questionCount: Int,
        poolIds: List<String>
    ): QuizSession {
        val validPoolIds = poolIds.distinct().filter { selectedId ->
            repository.getAllPools().any { it.id == selectedId }
        }.ifEmpty {
            listOf(QuestionPools.FIRST_POOL_ID)
        }

        val questions = repository.getRandomQuestionsFromPools(
            count = questionCount,
            poolIds = validPoolIds
        )

        val session = QuizSession(
            sessionId = System.currentTimeMillis().toInt(),
            isExamMode = isExamMode,
            questionKeys = questions.map { it.key },
            poolIds = validPoolIds,
            optionOrdersByKey = questions.associate { question ->
                question.key to question.options.shuffled()
            }
        )

        storage.saveSession(session)
        return session
    }

    fun resumeSession(): QuizSession? = storage.loadSession()

    fun getCurrentQuestion(session: QuizSession): Question? {
        val questionKey = session.questionKeys
            .getOrNull(session.currentQuestionIndex)
            ?: return null
        return repository.getQuestionByKey(questionKey)
    }

    fun getOptionsForQuestion(
        session: QuizSession,
        questionKey: String
    ): List<String> {
        return session.optionOrdersByKey[questionKey]
            ?: repository.getQuestionByKey(questionKey)?.options
            ?: emptyList()
    }

    fun recordAnswer(
        session: QuizSession,
        answer: String
    ): QuizSession {
        if (session.isFinished) return session

        val question = getCurrentQuestion(session) ?: return session
        if (answer !in question.options) return session
        if (session.selectedAnswersByKey.containsKey(question.key)) return session

        val updatedAnswers = session.selectedAnswersByKey.toMutableMap()
        updatedAnswers[question.key] = answer

        progressStorage.recordAnswer(
            questionId = question.id,
            isCorrect = answer == question.correctAnswer,
            poolId = question.poolId
        )

        return session.copy(
            selectedAnswersByKey = updatedAnswers
        ).also(storage::saveSession)
    }

    fun moveToNextQuestion(session: QuizSession): QuizSession {
        if (session.isFinished) return session

        val question = getCurrentQuestion(session) ?: return session
        if (!session.selectedAnswersByKey.containsKey(question.key)) return session

        val updatedSession = if (
            session.currentQuestionIndex == session.questionKeys.lastIndex
        ) {
            completeSession(session)
        } else {
            session.copy(
                currentQuestionIndex = session.currentQuestionIndex + 1
            )
        }

        storage.saveSession(updatedSession)
        return updatedSession
    }

    // Exam users may finish early. Unanswered questions remain unanswered.
    fun finishExam(session: QuizSession): QuizSession {
        if (!session.isExamMode || session.isFinished) return session
        val finished = completeSession(session)
        storage.saveSession(finished)
        return finished
    }

    private fun completeSession(session: QuizSession): QuizSession {
        progressStorage.recordCompletedSession(session.sessionId)
        return session.copy(isFinished = true)
    }

    fun getQuestionByKey(key: String): Question? =
        repository.getQuestionByKey(key)

    fun clearSession() {
        storage.clearSession()
    }

    fun calculateResults(session: QuizSession): QuizResult {
        var correctCount = 0
        val incorrectKeys = mutableListOf<String>()

        session.questionKeys.forEach { key ->
            val question = repository.getQuestionByKey(key)
            val selectedAnswer = session.selectedAnswersByKey[key]

            if (question != null && selectedAnswer != null) {
                if (selectedAnswer == question.correctAnswer) {
                    correctCount++
                } else {
                    incorrectKeys.add(key)
                }
            }
        }

        val answeredCount = session.selectedAnswersByKey.size
        val totalCount = session.questionKeys.size

        // Unanswered questions receive no marks in an early-ended exam.
        val percentage = if (totalCount > 0) {
            (correctCount * 100) / totalCount
        } else {
            0
        }

        return QuizResult(
            totalQuestions = totalCount,
            answeredQuestions = answeredCount,
            correctAnswers = correctCount,
            incorrectAnswers = incorrectKeys.size,
            percentage = percentage,
            incorrectQuestionKeys = incorrectKeys
        )
    }
}
