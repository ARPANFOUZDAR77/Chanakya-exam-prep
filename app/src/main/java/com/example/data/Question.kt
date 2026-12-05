package com.example.data

import kotlin.random.Random

data class Question(
    val id: Int,
    val text: String,
    val options: List<String>,
    val answerIndex: Int,
    val explanation: String = "",
    val difficulty: String = "Medium"
) {
    /**
     * Returns a copy of this Question with its answer options shuffled in a non-patterned,
     * unpredictable order while keeping answerIndex accurately mapped to the correct answer.
     */
    fun withRandomizedOptions(seedSalt: Long = System.nanoTime()): Question {
        if (options.size <= 1 || answerIndex !in options.indices) return this
        if (options.size == 4) {
            val (shuffled, newCorrectIdx) = com.example.questions.MegaQuestionBank50K.permuteOptionsNonPatterned(
                questionId = id,
                saltHash = text.hashCode() xor seedSalt.toInt(),
                rawOptions = options,
                rawCorrectIndex = answerIndex
            )
            return copy(options = shuffled, answerIndex = newCorrectIdx)
        }
        val correctText = options[answerIndex]
        val rng = Random(seedSalt xor (id.toLong() * 0x5DEECE66DL))
        val shuffled = options.shuffled(rng)
        val newCorrectIdx = shuffled.indexOf(correctText).coerceAtLeast(0)
        return copy(
            options = shuffled,
            answerIndex = newCorrectIdx
        )
    }
}
