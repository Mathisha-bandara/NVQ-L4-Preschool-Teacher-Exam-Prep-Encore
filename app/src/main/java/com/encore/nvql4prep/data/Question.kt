package com.encore.nvql4prep.data

data class Question(
    val id: Int,
    val questionText: String,
    val options: List<String>,
    val correctAnswer: String,
    val sourcePage: Int,
    val poolId: String = QuestionPools.FIRST_POOL_ID
) {
    val key: String
        get() = "$poolId::$id"
}