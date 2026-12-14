package com.example.data

import java.util.Locale
import kotlin.math.abs
import kotlin.random.Random

enum class CalcPoolType(val label: String) {
    SQUARES("Squares 1–40"),
    CUBES("Cubes 1–25"),
    TABLES("Tables 12–29"),
    TRIPLETS("Triplets")
}

enum class AlgebraTrigMode(val label: String) {
    MIXED("Mixed"),
    ALGEBRA("Algebra"),
    TRIG("Trig")
}

object QuantGenerators {

    // Standard SSC Pythagorean triplets (a, b, c) and common exam multiples
    private val baseTriplets = listOf(
        Triple(3, 4, 5),
        Triple(5, 12, 13),
        Triple(7, 24, 25),
        Triple(8, 15, 17),
        Triple(9, 40, 41),
        Triple(11, 60, 61),
        Triple(12, 35, 37),
        Triple(20, 21, 29),
        Triple(13, 84, 85),
        Triple(16, 63, 65)
    )

    private val allTriplets: List<Triple<Int, Int, Int>> = buildList {
        baseTriplets.forEach { (a, b, c) ->
            add(Triple(a, b, c))
            val maxMult = when {
                c <= 5 -> 5
                c <= 17 -> 3
                c <= 29 -> 2
                else -> 1
            }
            for (m in 2..maxMult) {
                add(Triple(a * m, b * m, c * m))
            }
        }
    }

    fun generateCalcCore(enabledPools: Set<CalcPoolType>): DrillQuestion {
        val active = if (enabledPools.isEmpty()) setOf(CalcPoolType.SQUARES) else enabledPools
        val chosen = active.random()
        return when (chosen) {
            CalcPoolType.SQUARES -> {
                val n = Random.nextInt(1, 41)
                val ans = n * n
                val options = numericDistractors(ans, spread = if (n < 15) 12 else 40, lastDigitHint = true)
                DrillQuestion(
                    id = "sq_$n",
                    prompt = "$n² = ?",
                    subLabel = "SQUARE (1–40)",
                    options = options,
                    correctAnswer = ans.toString(),
                    explanation = "$n × $n = $ans",
                    isMonoPrompt = true,
                    supportsKeypad = true,
                    aiTopicKey = "quant_sq_$n",
                    aiPromptPayload = "Quick trick to remember or compute $n squared = $ans for SSC CGL"
                )
            }
            CalcPoolType.CUBES -> {
                val n = Random.nextInt(1, 26)
                val ans = n * n * n
                val options = numericDistractors(ans, spread = maxOf(15, ans / 12), lastDigitHint = true)
                DrillQuestion(
                    id = "cb_$n",
                    prompt = "$n³ = ?",
                    subLabel = "CUBE (1–25)",
                    options = options,
                    correctAnswer = ans.toString(),
                    explanation = "$n × $n × $n = $ans",
                    isMonoPrompt = true,
                    supportsKeypad = true,
                    aiTopicKey = "quant_cb_$n",
                    aiPromptPayload = "Quick memory hook for $n cubed = $ans for SSC CGL"
                )
            }
            CalcPoolType.TABLES -> {
                val a = Random.nextInt(12, 30)
                val b = Random.nextInt(2, 10)
                val ans = a * b
                val options = numericDistractors(ans, spread = a, lastDigitHint = false)
                DrillQuestion(
                    id = "tb_${a}x$b",
                    prompt = "$a × $b = ?",
                    subLabel = "TABLE (12–29)",
                    options = options,
                    correctAnswer = ans.toString(),
                    explanation = "$a × $b = ${(a / 10) * 10 * b} + ${(a % 10) * b} = $ans",
                    isMonoPrompt = true,
                    supportsKeypad = true,
                    aiTopicKey = "quant_tb_${a}x$b",
                    aiPromptPayload = "Mental math shortcut for $a × $b = $ans"
                )
            }
            CalcPoolType.TRIPLETS -> {
                val (a, b, c) = allTriplets.random()
                val hideIndex = Random.nextInt(3)
                val (prompt, ans) = when (hideIndex) {
                    0 -> "?, $b, $c" to a
                    1 -> "$a, ?, $c" to b
                    else -> "$a, $b, ?" to c
                }
                val options = numericDistractors(ans, spread = maxOf(4, ans / 5), lastDigitHint = false)
                DrillQuestion(
                    id = "trip_${a}_${b}_${c}_$hideIndex",
                    prompt = prompt,
                    subLabel = "PYTHAGOREAN TRIPLET",
                    options = options,
                    correctAnswer = ans.toString(),
                    explanation = "$a² + $b² = ${a * a} + ${b * b} = ${c * c} = $c²",
                    isMonoPrompt = true,
                    supportsKeypad = true,
                    aiTopicKey = "quant_trip_${a}_${b}_${c}",
                    aiPromptPayload = "SSC Pythagorean triplet ($a, $b, $c) quick recall trick"
                )
            }
        }
    }

    private data class FracPct(val fraction: String, val percent: String)

    private val sscFractions = listOf(
        FracPct("1/2", "50%"),
        FracPct("1/3", "33.33%"),
        FracPct("1/4", "25%"),
        FracPct("1/5", "20%"),
        FracPct("1/6", "16.67%"),
        FracPct("1/7", "14.28%"),
        FracPct("1/8", "12.5%"),
        FracPct("1/9", "11.11%"),
        FracPct("1/10", "10%"),
        FracPct("1/11", "9.09%"),
        FracPct("1/12", "8.33%"),
        FracPct("1/13", "7.69%"),
        FracPct("1/14", "7.14%"),
        FracPct("1/15", "6.67%"),
        FracPct("1/16", "6.25%"),
        FracPct("1/17", "5.88%"),
        FracPct("1/18", "5.55%"),
        FracPct("1/19", "5.26%"),
        FracPct("1/20", "5%"),
        FracPct("2/3", "66.67%"),
        FracPct("3/4", "75%"),
        FracPct("3/8", "37.5%"),
        FracPct("5/8", "62.5%"),
        FracPct("7/8", "87.5%"),
        FracPct("2/7", "28.57%"),
        FracPct("3/7", "42.85%"),
        FracPct("4/7", "57.14%"),
        FracPct("5/12", "41.67%"),
        FracPct("7/12", "58.33%"),
        FracPct("5/6", "83.33%"),
        FracPct("4/9", "44.44%"),
        FracPct("5/9", "55.55%"),
        FracPct("7/9", "77.78%"),
        FracPct("3/11", "27.27%"),
        FracPct("5/11", "45.45%")
    )

    private val successiveRates = listOf(5, 10, 12, 15, 20, 25, 30, 40, 50)

    fun generateFractionPercent(includeSuccessive: Boolean): DrillQuestion {
        val doSuccessive = includeSuccessive && Random.nextInt(100) < 40
        if (doSuccessive) {
            val aMag = successiveRates.random()
            val bMag = successiveRates.random()
            val aSign = if (Random.nextBoolean()) 1 else -1
            val bSign = if (Random.nextBoolean()) 1 else -1
            val a = aMag * aSign
            val b = bMag * bSign
            val net = a + b + (a * b) / 100.0
            val formattedAns = formatSignedPercent(net)
            val aStr = if (a >= 0) "+$a%" else "$a%"
            val bStr = if (b >= 0) "+$b%" else "$b%"

            val distractors = mutableSetOf(formattedAns)
            val candidateOffsets = listOf(
                (a + b).toDouble(),
                net + 2.0,
                net - 2.0,
                net + 5.0,
                net - 5.0,
                -net,
                a + b - (a * b) / 100.0
            ).shuffled()
            for (cand in candidateOffsets) {
                if (distractors.size >= 4) break
                distractors.add(formatSignedPercent(cand))
            }
            var step = 1.0
            while (distractors.size < 4) {
                distractors.add(formatSignedPercent(net + step))
                step += 1.0
            }

            return DrillQuestion(
                id = "succ_${a}_${b}",
                prompt = "$aStr  then  $bStr",
                subLabel = "SUCCESSIVE % CHANGE",
                options = distractors.shuffled(),
                correctAnswer = formattedAns,
                explanation = "a + b + (ab/100) = $a + ($b) + (${a * b}/100) = $formattedAns",
                isMonoPrompt = true,
                aiTopicKey = "quant_succ_${a}_${b}",
                aiPromptPayload = "Successive percentage change $aStr then $bStr = $formattedAns SSC shortcut"
            )
        }

        val item = sscFractions.random()
        val askPercent = Random.nextBoolean()
        val distractors = sscFractions.filter { it != item }.shuffled().take(3)
        return if (askPercent) {
            DrillQuestion(
                id = "f2p_${item.fraction}",
                prompt = "${item.fraction}  =  ? %",
                subLabel = "FRACTION → PERCENT",
                options = (distractors.map { it.percent } + item.percent).shuffled(),
                correctAnswer = item.percent,
                explanation = "${item.fraction} × 100 = ${item.percent}",
                isMonoPrompt = true,
                aiTopicKey = "quant_frac_${item.fraction}",
                aiPromptPayload = "Quick SSC recall trick for fraction ${item.fraction} = ${item.percent}"
            )
        } else {
            DrillQuestion(
                id = "p2f_${item.percent}",
                prompt = "${item.percent}  =  ?",
                subLabel = "PERCENT → FRACTION",
                options = (distractors.map { it.fraction } + item.fraction).shuffled(),
                correctAnswer = item.fraction,
                explanation = "${item.percent} = ${item.fraction}",
                isMonoPrompt = true,
                aiTopicKey = "quant_frac_${item.fraction}",
                aiPromptPayload = "Quick SSC recall trick for ${item.percent} = ${item.fraction}"
            )
        }
    }

    private fun formatSignedPercent(value: Double): String {
        val rounded = Math.round(value * 100.0) / 100.0
        val sign = when {
            rounded > 0.0 -> "+"
            rounded < 0.0 -> "-"
            else -> ""
        }
        val mag = abs(rounded)
        val numStr = if (mag == mag.toLong().toDouble()) {
            mag.toLong().toString()
        } else {
            String.format(Locale.US, "%.2f", mag).trimEnd('0').trimEnd('.')
        }
        return "$sign$numStr%"
    }

    private data class TrigEntry(val fn: String, val angle: String, val value: String)

    private val trigTable = listOf(
        TrigEntry("sin", "0°", "0"),
        TrigEntry("sin", "30°", "1/2"),
        TrigEntry("sin", "45°", "1/√2"),
        TrigEntry("sin", "60°", "√3/2"),
        TrigEntry("sin", "90°", "1"),

        TrigEntry("cos", "0°", "1"),
        TrigEntry("cos", "30°", "√3/2"),
        TrigEntry("cos", "45°", "1/√2"),
        TrigEntry("cos", "60°", "1/2"),
        TrigEntry("cos", "90°", "0"),

        TrigEntry("tan", "0°", "0"),
        TrigEntry("tan", "30°", "1/√3"),
        TrigEntry("tan", "45°", "1"),
        TrigEntry("tan", "60°", "√3"),
        TrigEntry("tan", "90°", "∞"),

        TrigEntry("cot", "0°", "∞"),
        TrigEntry("cot", "30°", "√3"),
        TrigEntry("cot", "45°", "1"),
        TrigEntry("cot", "60°", "1/√3"),
        TrigEntry("cot", "90°", "0"),

        TrigEntry("sec", "0°", "1"),
        TrigEntry("sec", "30°", "2/√3"),
        TrigEntry("sec", "45°", "√2"),
        TrigEntry("sec", "60°", "2"),
        TrigEntry("sec", "90°", "∞"),

        TrigEntry("csc", "0°", "∞"),
        TrigEntry("csc", "30°", "2"),
        TrigEntry("csc", "45°", "√2"),
        TrigEntry("csc", "60°", "2/√3"),
        TrigEntry("csc", "90°", "1")
    )

    private val trigDistinctValues = listOf("0", "1", "1/2", "√3/2", "1/√2", "1/√3", "√3", "2", "√2", "2/√3", "∞")

    fun generateAlgebraTrig(mode: AlgebraTrigMode): DrillQuestion {
        val doTrig = when (mode) {
            AlgebraTrigMode.TRIG -> true
            AlgebraTrigMode.ALGEBRA -> false
            AlgebraTrigMode.MIXED -> Random.nextBoolean()
        }
        if (doTrig) {
            val item = trigTable.random()
            val distractors = trigDistinctValues.filter { it != item.value }.shuffled().take(3)
            return DrillQuestion(
                id = "trig_${item.fn}_${item.angle}",
                prompt = "${item.fn} ${item.angle}  =  ?",
                subLabel = "TRIGONOMETRY VALUE",
                options = (distractors + item.value).shuffled(),
                correctAnswer = item.value,
                explanation = "${item.fn} ${item.angle} = ${item.value}",
                isMonoPrompt = true,
                aiTopicKey = "trig_${item.fn}_${item.angle}",
                aiPromptPayload = "Quick finger/table trick to remember ${item.fn} ${item.angle} = ${item.value}"
            )
        }

        // Algebra standard SSC patterns
        val pattern = Random.nextInt(4)
        return when (pattern) {
            0 -> {
                val k = Random.nextInt(2, 13)
                val ans = k * k - 2
                val opts = setOf(ans, k * k + 2, k * k - 4, k * k).map { it.toString() }.toMutableSet()
                fillNumericSet(opts, ans)
                DrillQuestion(
                    id = "alg_p2_$k",
                    prompt = "x + 1/x = $k\nFind  x² + 1/x²",
                    subLabel = "ALGEBRA IDENTITY",
                    options = opts.shuffled(),
                    correctAnswer = ans.toString(),
                    explanation = "k² − 2 = ${k * k} − 2 = $ans",
                    isMonoPrompt = true,
                    aiTopicKey = "alg_p2_$k",
                    aiPromptPayload = "SSC Algebra rule: if x + 1/x = $k then x² + 1/x² = k² - 2 = $ans"
                )
            }
            1 -> {
                val k = Random.nextInt(2, 13)
                val ans = k * k + 2
                val opts = setOf(ans, k * k - 2, k * k + 4, k * k).map { it.toString() }.toMutableSet()
                fillNumericSet(opts, ans)
                DrillQuestion(
                    id = "alg_m2_$k",
                    prompt = "x − 1/x = $k\nFind  x² + 1/x²",
                    subLabel = "ALGEBRA IDENTITY",
                    options = opts.shuffled(),
                    correctAnswer = ans.toString(),
                    explanation = "k² + 2 = ${k * k} + 2 = $ans",
                    isMonoPrompt = true,
                    aiTopicKey = "alg_m2_$k",
                    aiPromptPayload = "SSC Algebra rule: if x - 1/x = $k then x² + 1/x² = k² + 2 = $ans"
                )
            }
            2 -> {
                val k = Random.nextInt(2, 10)
                val ans = k * k * k - 3 * k
                val opts = setOf(ans, k * k * k + 3 * k, k * k * k - 2 * k, k * k - 3).map { it.toString() }.toMutableSet()
                fillNumericSet(opts, ans)
                DrillQuestion(
                    id = "alg_p3_$k",
                    prompt = "x + 1/x = $k\nFind  x³ + 1/x³",
                    subLabel = "ALGEBRA IDENTITY",
                    options = opts.shuffled(),
                    correctAnswer = ans.toString(),
                    explanation = "k³ − 3k = ${k * k * k} − ${3 * k} = $ans",
                    isMonoPrompt = true,
                    aiTopicKey = "alg_p3_$k",
                    aiPromptPayload = "SSC Algebra rule: if x + 1/x = $k then x³ + 1/x³ = k³ - 3k = $ans"
                )
            }
            else -> {
                val k = Random.nextInt(2, 10)
                val ans = k * k * k + 3 * k
                val opts = setOf(ans, k * k * k - 3 * k, k * k * k + 2 * k, k * k + 3).map { it.toString() }.toMutableSet()
                fillNumericSet(opts, ans)
                DrillQuestion(
                    id = "alg_m3_$k",
                    prompt = "x − 1/x = $k\nFind  x³ − 1/x³",
                    subLabel = "ALGEBRA IDENTITY",
                    options = opts.shuffled(),
                    correctAnswer = ans.toString(),
                    explanation = "k³ + 3k = ${k * k * k} + ${3 * k} = $ans",
                    isMonoPrompt = true,
                    aiTopicKey = "alg_m3_$k",
                    aiPromptPayload = "SSC Algebra rule: if x - 1/x = $k then x³ - 1/x³ = k³ + 3k = $ans"
                )
            }
        }
    }

    private val targetDivisors = listOf(7, 8, 9, 11, 72, 88)

    fun generateDivisibility(): DrillQuestion {
        val divisor = targetDivisors.random()
        val digits = Random.nextInt(5, 8) // 5 to 7 digits
        val minVal = when (digits) {
            5 -> 10_000L
            6 -> 100_000L
            else -> 1_000_000L
        }
        val maxVal = minVal * 10 - 1
        val shouldBeDivisible = Random.nextBoolean()

        val raw = Random.nextLong(minVal, maxVal)
        var num = raw - (raw % divisor)
        if (num < minVal) num += divisor

        if (!shouldBeDivisible) {
            // Craft tricky non-divisible numbers (e.g. divisible by one coprime factor of 72/88, or small offset)
            val delta = when (divisor) {
                72 -> listOf(8L, 9L, 16L, 18L, 2L, 3L).random()
                88 -> listOf(8L, 11L, 16L, 22L, 2L, 4L).random()
                else -> Random.nextLong(1, divisor.toLong())
            }
            num += delta
            if (num % divisor == 0L) num += 1L
        }

        val isDivisible = (num % divisor == 0L)
        val explanation = buildDivisibilityExplanation(num, divisor, isDivisible)
        val formattedNum = formatIndianOrPlainNumber(num)

        return DrillQuestion(
            id = "div_${num}_$divisor",
            prompt = "$formattedNum\n÷  $divisor ?",
            subLabel = "DIVISIBILITY CHECK",
            options = listOf("YES", "NO"),
            correctAnswer = if (isDivisible) "YES" else "NO",
            explanation = explanation,
            isMonoPrompt = true,
            isBinary = true,
            aiTopicKey = "div_rule_$divisor",
            aiPromptPayload = "Fastest exam-hall divisibility rule trick for $divisor (example: $num)"
        )
    }

    private fun buildDivisibilityExplanation(num: Long, divisor: Int, isDiv: Boolean): String {
        val s = num.toString()
        val digitSum = s.sumOf { it - '0' }
        val last3 = (num % 1000).toInt()
        val altDiff = run {
            var odd = 0
            var even = 0
            s.forEachIndexed { i, c ->
                val d = c - '0'
                if (i % 2 == 0) odd += d else even += d
            }
            abs(odd - even)
        }
        return when (divisor) {
            8 -> "Last 3 digits ($last3) ÷ 8 → rem ${last3 % 8} (${if (isDiv) "Divisible" else "Not divisible"})"
            9 -> "Digit sum = $digitSum → ${digitSum % 9} rem (${if (isDiv) "Multiple of 9" else "Not multiple of 9"})"
            11 -> "|Odd − Even sum| = $altDiff → ${if (isDiv) "Multiple of 11 ✓" else "Not 0 or 11× ✗"}"
            72 -> {
                val ok8 = last3 % 8 == 0
                val ok9 = digitSum % 9 == 0
                "72 = 8×9 → Last 3 ($last3)÷8 ${if (ok8) "✓" else "✗"}, Sum ($digitSum)÷9 ${if (ok9) "✓" else "✗"}"
            }
            88 -> {
                val ok8 = last3 % 8 == 0
                val ok11 = altDiff % 11 == 0
                "88 = 8×11 → Last 3 ($last3)÷8 ${if (ok8) "✓" else "✗"}, Alt diff ($altDiff)÷11 ${if (ok11) "✓" else "✗"}"
            }
            7 -> {
                val last3Block = (num % 1000).toInt()
                val restBlock = (num / 1000).toInt()
                val diff = abs(restBlock - last3Block)
                "3-digit split |$restBlock − $last3Block| = $diff → rem ${diff % 7} (${if (isDiv) "÷7 ✓" else "÷7 ✗"})"
            }
            else -> "$num % $divisor = ${num % divisor}"
        }
    }

    private fun formatIndianOrPlainNumber(num: Long): String {
        val s = num.toString()
        val sb = StringBuilder()
        var count = 0
        for (i in s.length - 1 downTo 0) {
            sb.append(s[i])
            count++
            if (count % 3 == 0 && i > 0) sb.append(' ')
        }
        return sb.reverse().toString()
    }

    private fun numericDistractors(answer: Int, spread: Int, lastDigitHint: Boolean): List<String> {
        val set = mutableSetOf(answer)
        var attempts = 0
        while (set.size < 4 && attempts < 60) {
            attempts++
            val delta = if (lastDigitHint && attempts < 20) {
                listOf(-20, -10, 10, 20, -30, 30, -100, 100).random()
            } else {
                Random.nextInt(-spread, spread + 1)
            }
            val cand = answer + delta
            if (cand > 0 && cand != answer) set.add(cand)
        }
        var fallback = 1
        while (set.size < 4) {
            set.add(answer + fallback++)
        }
        return set.map { it.toString() }.shuffled()
    }

    private fun fillNumericSet(opts: MutableSet<String>, ans: Int) {
        var delta = 1
        while (opts.size < 4) {
            opts.add((ans + delta).toString())
            delta = if (delta > 0) -delta else -delta + 1
        }
    }
}
