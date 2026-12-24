package com.encore.nvql4prep.data

import android.content.Context

data class LearningProgress(
    val answeredQuestions: Int = 0,
    val correctAnswers: Int = 0,
    val completedSessions: Int = 0,
    val uniqueQuestionsAttempted: Int = 0
)

class ProgressStorage(context: Context) {

    private val preferences = context.applicationContext
        .getSharedPreferences("learning_progress", Context.MODE_PRIVATE)

    fun getProgress(): LearningProgress {

        val attemptedQuestions = preferences
            .getStringSet("attempted_questions", emptySet())
            .orEmpty()

        return LearningProgress(
            answeredQuestions = preferences.getInt("answered_questions", 0),
            correctAnswers = preferences.getInt("correct_answers", 0),
            completedSessions = preferences.getInt("completed_sessions", 0),
            uniqueQuestionsAttempted = attemptedQuestions.size
        )
    }

    fun recordAnswer(
        questionId: Int,
        isCorrect: Boolean,
        poolId: String = QuestionPools.FIRST_POOL_ID
    ) {

        val questionKey = "${poolId}_$questionId"

        val attemptedQuestions = preferences
            .getStringSet("attempted_questions", emptySet())
            .orEmpty()
            .toMutableSet()

        attemptedQuestions.add(questionKey)

        preferences.edit()
            .putInt(
                "answered_questions",
                preferences.getInt("answered_questions", 0) + 1
            )
            .putInt(
                "correct_answers",
                preferences.getInt("correct_answers", 0) +
                        if (isCorrect) 1 else 0
            )
            .putStringSet("attempted_questions", attemptedQuestions)
            .apply()
    }

    fun recordCompletedSession(sessionId: Int) {

        val completedSessions = preferences
            .getStringSet("completed_session_ids", emptySet())
            .orEmpty()
            .toMutableSet()

        val sessionKey = sessionId.toString()

        if (sessionKey !in completedSessions) {

            completedSessions.add(sessionKey)

            preferences.edit()
                .putStringSet("completed_session_ids", completedSessions)
                .putInt("completed_sessions", completedSessions.size)
                .apply()
        }
    }
}
