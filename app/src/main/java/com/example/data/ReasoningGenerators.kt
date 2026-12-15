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

    private fun nearestEjotyAnchor(rank: Int): String {
        val anchors = listOf('E' to 5, 'J' to 10, 'O' to 15, 'T' to 20, 'Y' to 25)
        val best = anchors.minBy { kotlin.math.abs(it.second - rank) }
        val diff = rank - best.second
        return when {
            diff == 0 -> "${best.first} is direct EJOTY anchor = $rank"
            diff > 0 -> "EJOTY anchor ${best.first}(${best.second}) + $diff = $rank"
            else -> "EJOTY anchor ${best.first}(${best.second}) − ${-diff} = $rank"
        }
    }

    fun generateAlphabetQuestion(mode: AlphabetMode): DrillQuestion {
        val actualMode = if (mode == AlphabetMode.MIXED) {
            listOf(AlphabetMode.FORWARD, AlphabetMode.REVERSE, AlphabetMode.OPPOSITE).random()
        } else mode

        // Skip overly trivial A, B, C, Z on forward/reverse to keep drill exam-sharp
        val idx = if (actualMode == AlphabetMode.OPPOSITE) Random.nextInt(26) else Random.nextInt(3, 25)
        val letter = ('A' + idx)
        val forwardRank = idx + 1
        val reverseRank = 27 - forwardRank
        val oppositeLetter = ('A' + (25 - idx))

        return when (actualMode) {
            AlphabetMode.FORWARD -> {
                val options = rankDistractors(forwardRank)
                val anchor = nearestEjotyAnchor(forwardRank)
                DrillQuestion(
                    id = "alpha_fwd_$letter",
                    prompt = "$letter  →  ?",
                    subLabel = "FORWARD RANK (A=1)",
                    examTag = "CODING SPEED",
                    options = options,
                    correctAnswer = forwardRank.toString(),
                    shortcut = anchor,
                    solutionSteps = "Step 1: Use EJOTY anchors (E=5, J=10, O=15, T=20, Y=25).\nStep 2: $anchor.\nBonus: Opposite pair is ${mnemonicFor(letter)}.",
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
                    examTag = "CODING SPEED",
                    options = options,
                    correctAnswer = reverseRank.toString(),
                    shortcut = "27 − Forward($forwardRank) = $reverseRank (same as $oppositeLetter's forward rank!)",
                    solutionSteps = "Step 1: Forward rank of $letter = $forwardRank.\nStep 2: Reverse rank = 27 − $forwardRank = $reverseRank.\nTip: Opposite letter is $oppositeLetter (${mnemonicFor(letter)}), whose forward rank is $reverseRank.",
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
                    examTag = "CODING SPEED",
                    options = distractors.map { it.toString() }.shuffled(),
                    correctAnswer = oppositeLetter.toString(),
                    shortcut = mnemonicFor(letter),
                    solutionSteps = "Step 1: Opposite pairs always sum to 27.\nStep 2: $letter($forwardRank) + $oppositeLetter($reverseRank) = 27 → Hook: ${mnemonicFor(letter)}.",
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
