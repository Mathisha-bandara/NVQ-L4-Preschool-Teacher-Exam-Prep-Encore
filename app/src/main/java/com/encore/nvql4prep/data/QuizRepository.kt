package com.encore.nvql4prep.data

class QuizRepository {

    fun getAllPools(): List<QuestionPool> = QuestionPools.all

    fun getPoolById(poolId: String): QuestionPool? =
        QuestionPools.all.find { it.id == poolId }

    fun getAllQuestions(): List<Question> = QuestionBank.questions

    fun getQuestionsForPool(poolId: String): List<Question> =
        QuestionBank.questions.filter { it.poolId == poolId }

    fun getQuestionsForPools(poolIds: List<String>): List<Question> =
        QuestionBank.questions.filter { it.poolId in poolIds }

    fun getQuestionByKey(key: String): Question? =
        QuestionBank.questions.find { it.key == key }

    fun getRandomQuestionsFromPools(
        count: Int,
        poolIds: List<String>
    ): List<Question> {
        val availableQuestions = getQuestionsForPools(poolIds.distinct())
        return availableQuestions
            .shuffled()
            .take(count.coerceIn(0, availableQuestions.size))
    }
}
