package com.encore.nvql4prep.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

class SessionStorage(context: Context) {

    private val preferences = context.applicationContext
        .getSharedPreferences("quiz_session", Context.MODE_PRIVATE)

    fun saveSession(session: QuizSession) {
        val questionKeysJson = JSONArray().apply {
            session.questionKeys.forEach { put(it) }
        }

        val poolIdsJson = JSONArray().apply {
            session.poolIds.forEach { put(it) }
        }

        val optionOrdersJson = JSONObject().apply {
            session.optionOrdersByKey.forEach { (key, options) ->
                put(key, JSONArray().apply {
                    options.forEach { put(it) }
                })
            }
        }

        val answersJson = JSONObject().apply {
            session.selectedAnswersByKey.forEach { (key, answer) ->
                put(key, answer)
            }
        }

        val json = JSONObject().apply {
            put("sessionId", session.sessionId)
            put("isExamMode", session.isExamMode)
            put("questionKeys", questionKeysJson)
            put("poolIds", poolIdsJson)
            put("optionOrdersByKey", optionOrdersJson)
            put("currentQuestionIndex", session.currentQuestionIndex)
            put("selectedAnswersByKey", answersJson)
            put("isFinished", session.isFinished)
            put("formatVersion", 2)
        }

        preferences.edit()
            .putString("saved_session", json.toString())
            .apply()
    }

    fun loadSession(): QuizSession? {
        val savedData = preferences.getString("saved_session", null)
            ?: return null

        return try {
            val json = JSONObject(savedData)

            // New format: composite question keys.
            val savedQuestionKeys = json.optJSONArray("questionKeys")
            val questionKeys = mutableListOf<String>()
            val poolIds = mutableSetOf<String>()

            if (savedQuestionKeys != null) {
                for (i in 0 until savedQuestionKeys.length()) {
                    val key = savedQuestionKeys.getString(i)
                    questionKeys.add(key)
                    poolIds.add(key.substringBefore("::"))
                }

                val savedPools = json.optJSONArray("poolIds")
                if (savedPools != null) {
                    for (i in 0 until savedPools.length()) {
                        poolIds.add(savedPools.getString(i))
                    }
                }
            } else {
                // Backward compatibility: migrate the previous single-pool format.
                val legacyPoolId = json.optString(
                    "poolId",
                    QuestionPools.FIRST_POOL_ID
                )
                val legacyIds = json.getJSONArray("questionIds")

                for (i in 0 until legacyIds.length()) {
                    questionKeys.add("$legacyPoolId::${legacyIds.getInt(i)}")
                }
                poolIds.add(legacyPoolId)
            }

            val optionOrders = mutableMapOf<String, List<String>>()
            val newOrdersJson = json.optJSONObject("optionOrdersByKey")
            if (newOrdersJson != null) {
                val keys = newOrdersJson.keys()
                while (keys.hasNext()) {
                    val key = keys.next()
                    val optionsJson = newOrdersJson.getJSONArray(key)
                    val options = mutableListOf<String>()
                    for (i in 0 until optionsJson.length()) {
                        options.add(optionsJson.getString(i))
                    }
                    optionOrders[key] = options
                }
            } else {
                // Migrate option orders keyed only by numeric question ID.
                val legacyPoolId = json.optString(
                    "poolId",
                    QuestionPools.FIRST_POOL_ID
                )
                val legacyOrders = json.optJSONObject("optionOrders") ?: JSONObject()
                val keys = legacyOrders.keys()
                while (keys.hasNext()) {
                    val oldId = keys.next()
                    val optionsJson = legacyOrders.getJSONArray(oldId)
                    val options = mutableListOf<String>()
                    for (i in 0 until optionsJson.length()) {
                        options.add(optionsJson.getString(i))
                    }
                    optionOrders["$legacyPoolId::$oldId"] = options
                }
            }

            val answers = mutableMapOf<String, String>()
            val newAnswersJson = json.optJSONObject("selectedAnswersByKey")
            if (newAnswersJson != null) {
                val keys = newAnswersJson.keys()
                while (keys.hasNext()) {
                    val key = keys.next()
                    answers[key] = newAnswersJson.getString(key)
                }
            } else {
                // Migrate answers keyed only by numeric question ID.
                val legacyPoolId = json.optString(
                    "poolId",
                    QuestionPools.FIRST_POOL_ID
                )
                val legacyAnswers = json.optJSONObject("selectedAnswers") ?: JSONObject()
                val keys = legacyAnswers.keys()
                while (keys.hasNext()) {
                    val oldId = keys.next()
                    answers["$legacyPoolId::$oldId"] =
                        legacyAnswers.getString(oldId)
                }
            }

            QuizSession(
                sessionId = json.optInt("sessionId", 0),
                isExamMode = json.optBoolean("isExamMode", false),
                questionKeys = questionKeys,
                poolIds = poolIds.toList(),
                optionOrdersByKey = optionOrders,
                currentQuestionIndex = json.optInt("currentQuestionIndex", 0)
                    .coerceIn(0, (questionKeys.size - 1).coerceAtLeast(0)),
                selectedAnswersByKey = answers,
                isFinished = json.optBoolean("isFinished", false)
            )
        } catch (e: Exception) {
            null
        }
    }

    fun clearSession() {
        preferences.edit()
            .remove("saved_session")
            .apply()
    }
}
