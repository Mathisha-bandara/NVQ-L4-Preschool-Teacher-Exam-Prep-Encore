package com.encore.nvql4prep.data

data class QuizAnswer(
    val questionId: Int,
    val selectedAnswer: String,
    val isCorrect: Boolean
)