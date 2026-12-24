package com.encore.nvql4prep.data

data class QuizSession(
    val sessionId: Int = 0,
    val isExamMode: Boolean,
    // Composite keys keep questions from different pools separate.
    val questionKeys: List<String>,
    val poolIds: List<String>,
    val optionOrdersByKey: Map<String, List<String>> = emptyMap(),
    val currentQuestionIndex: Int = 0,
    val selectedAnswersByKey: Map<String, String> = emptyMap(),
    val isFinished: Boolean = false
)
