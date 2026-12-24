package com.encore.nvql4prep.data

data class QuizResult(
    val totalQuestions: Int,
    val answeredQuestions: Int,
    val correctAnswers: Int,
    val incorrectAnswers: Int,
    val percentage: Int,
    val incorrectQuestionKeys: List<String>
)
