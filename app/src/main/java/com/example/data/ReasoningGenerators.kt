package com.example.data

import kotlin.random.Random

enum class AlphabetMode(val label: String) {
    MIXED("Mixed"),
    FORWARD("Forward"),
    REVERSE("Reverse"),
    OPPOSITE("Opposite")
}

object ReasoningGenerators {

    private val oppositeMnemonics = mapOf(
        'A' to "A–Z (A to Z)",
        'B' to "B–Y (BYe)",
        'C' to "C–X (CruX / SiX)",
        'D' to "D–W (DeW / Door-Window)",
        'E' to "E–V (EVening)",
        'F' to "F–U (FUll / For U)",
        'G' to "G–T (G.T. Road)",
        'H' to "H–S (High School)",
        'I' to "I–R (Indian Railways)",
        'J' to "J–Q (Jungle Queen)",
        'K' to "K–P (KanPur / PK)",
        'L' to "L–O (LOve)",
        'M' to "M–N (MaN)"
    )

    private fun mnemonicFor(letter: Char): String {
        val opp = ('Z' - (letter - 'A'))
        val first = minOf(letter, opp)
        return oppositeMnemonics[first] ?: "$letter ↔ $opp (Sum = 27)"
    }

    fun generateAlphabetQuestion(mode: AlphabetMode): DrillQuestion {
        val actualMode = if (mode == AlphabetMode.MIXED) {
            listOf(AlphabetMode.FORWARD, AlphabetMode.REVERSE, AlphabetMode.OPPOSITE).random()
        } else mode

        val idx = Random.nextInt(26) // 0..25
        val letter = ('A' + idx)
        val forwardRank = idx + 1
        val reverseRank = 27 - forwardRank
        val oppositeLetter = ('A' + (25 - idx))

        return when (actualMode) {
            AlphabetMode.FORWARD -> {
                val options = rankDistractors(forwardRank)
                DrillQuestion(
                    id = "alpha_fwd_$letter",
                    prompt = "$letter  →  ?",
                    subLabel = "FORWARD RANK (A=1)",
                    options = options,
                    correctAnswer = forwardRank.toString(),
                    explanation = "$letter is #$forwardRank in A–Z (EJOTY anchor: E=5, J=10, O=15, T=20, Y=25)",
                    isMonoPrompt = true,
                    supportsKeypad = true,
                    aiTopicKey = "alpha_fwd_$letter",
                    aiPromptPayload = "Quick Hinglish memory hook to instantly recall alphabet rank $letter = $forwardRank"
                )
            }
            AlphabetMode.REVERSE -> {
                val options = rankDistractors(reverseRank)
                DrillQuestion(
                    id = "alpha_rev_$letter",
                    prompt = "$letter  →  ?",
                    subLabel = "REVERSE RANK (Z=1)",
                    options = options,
                    correctAnswer = reverseRank.toString(),
                    explanation = "27 − $forwardRank ($letter) = $reverseRank",
                    isMonoPrompt = true,
                    supportsKeypad = true,
                    aiTopicKey = "alpha_rev_$letter",
                    aiPromptPayload = "Quick Hinglish trick for reverse rank of $letter = $reverseRank (27 - $forwardRank)"
                )
            }
            AlphabetMode.OPPOSITE, AlphabetMode.MIXED -> {
                val distractors = mutableSetOf(oppositeLetter)
                while (distractors.size < 4) {
                    val offset = listOf(-3, -2, -1, 1, 2, 3, 4).random()
                    val cIdx = (25 - idx + offset).coerceIn(0, 25)
                    val cand = 'A' + cIdx
                    if (cand != letter) distractors.add(cand)
                }
                DrillQuestion(
                    id = "alpha_opp_$letter",
                    prompt = "$letter  ↔  ?",
                    subLabel = "OPPOSITE PAIR",
                    options = distractors.map { it.toString() }.shuffled(),
                    correctAnswer = oppositeLetter.toString(),
                    explanation = "${mnemonicFor(letter)} ($forwardRank + $reverseRank = 27)",
                    isMonoPrompt = true,
                    supportsKeypad = false,
                    aiTopicKey = "alpha_opp_$letter",
                    aiPromptPayload = "Hinglish mnemonic for opposite alphabet pair $letter ↔ $oppositeLetter"
                )
            }
        }
    }

    private fun rankDistractors(ans: Int): List<String> {
        val set = mutableSetOf(ans)
        val candidates = listOf(ans - 1, ans + 1, ans - 2, ans + 2, 27 - ans, ans - 3, ans + 3)
            .filter { it in 1..26 && it != ans }
            .shuffled()
        for (c in candidates) {
            if (set.size >= 4) break
            set.add(c)
        }
        while (set.size < 4) {
            set.add(Random.nextInt(1, 27))
        }
        return set.map { it.toString() }.shuffled()
    }
}
