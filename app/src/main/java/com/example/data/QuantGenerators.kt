package com.example.data

import java.util.Locale
import kotlin.math.abs
import kotlin.random.Random

enum class CalcPoolType(val label: String) {
    SQUARES("Squares 13–40"),
    CUBES("Cubes 6–25"),
    TABLES("Tables 13–25"),
    TRIPLETS("Triplets")
}

enum class TableMaxRange(val maxTable: Int, val chipLabel: String) {
    UP_TO_25(25, "Max 25"),
    UP_TO_30(30, "Expand → 30"),
    UP_TO_40(40, "Expand → 40")
}

enum class AlgebraTrigMode(val label: String) {
    MIXED("Mixed"),
    ALGEBRA("Algebra"),
    TRIG("Trig")
}

object QuantGenerators {

    // High-yield SSC Pythagorean triplets (skips trivial 3-4-5 standalone unless scaled)
    private val baseTriplets = listOf(
        Triple(5, 12, 13),
        Triple(7, 24, 25),
        Triple(8, 15, 17),
        Triple(9, 40, 41),
        Triple(11, 60, 61),
        Triple(12, 35, 37),
        Triple(20, 21, 29),
        Triple(13, 84, 85),
        Triple(16, 63, 65),
        Triple(28, 45, 53)
    )

    private val allTriplets: List<Triple<Int, Int, Int>> = buildList {
        // Scaled 3-4-5 multiples commonly seen in CGL geometry/mensuration
        for (m in listOf(3, 4, 5, 6, 7, 8, 9, 12, 15)) {
            add(Triple(3 * m, 4 * m, 5 * m))
        }
        baseTriplets.forEach { (a, b, c) ->
            add(Triple(a, b, c))
            val maxMult = when {
                c <= 17 -> 4
                c <= 29 -> 3
                else -> 2
            }
            for (m in 2..maxMult) {
                add(Triple(a * m, b * m, c * m))
            }
        }
    }

    fun generateCalcCore(
        enabledPools: Set<CalcPoolType>,
        tablesMax: Int = 25
    ): DrillQuestion {
        val active = if (enabledPools.isEmpty()) setOf(CalcPoolType.SQUARES) else enabledPools
        val chosen = active.random()
        return when (chosen) {
            CalcPoolType.SQUARES -> {
                // Exam-grade range: 13..40 (skips trivial 1..12)
                val n = Random.nextInt(13, 41)
                val ans = n * n
                val options = numericDistractors(ans, spread = 40, lastDigitHint = true)
                val shortcut = when {
                    n % 10 == 5 -> {
                        val t = n / 10
                        "Ends in 5: ${t}×${t + 1} = ${t * (t + 1)}, attach 25 → $ans"
                    }
                    n in 26..40 -> {
                        val d = 50 - n
                        "Base 50 trick: (25 − $d) | ${d}² → ${25 - d} | ${d * d} = $ans"
                    }
                    else -> {
                        val a = (n / 10) * 10
                        val b = n % 10
                        "(a+b)² = ${a}² + 2(${a})($b) + ${b}² = ${a * a} + ${2 * a * b} + ${b * b} = $ans"
                    }
                }
                DrillQuestion(
                    id = "sq_$n",
                    prompt = "$n² = ?",
                    subLabel = "SQUARE (13–40)",
                    examTag = "CALC CORE",
                    options = options,
                    correctAnswer = ans.toString(),
                    shortcut = shortcut,
                    solutionSteps = "Step 1: Recall $n² directly or split $n = ${(n / 10) * 10} + ${n % 10}.\nStep 2: $n × $n = $ans (Unit digit check: (${n % 10})² ends in ${(n * n) % 10}).",
                    isMonoPrompt = true,
                    supportsKeypad = true,
                    aiTopicKey = "quant_sq_$n",
                    aiPromptPayload = "Quick Hinglish mental trick for $n squared = $ans for SSC CGL"
                )
            }
            CalcPoolType.CUBES -> {
                // Exam-grade range: 6..25 (skips trivial 1..5)
                val n = Random.nextInt(6, 26)
                val ans = n * n * n
                val options = numericDistractors(ans, spread = maxOf(25, ans / 10), lastDigitHint = true)
                DrillQuestion(
                    id = "cb_$n",
                    prompt = "$n³ = ?",
                    subLabel = "CUBE (6–25)",
                    examTag = "CI & MENSURATION",
                    options = options,
                    correctAnswer = ans.toString(),
                    shortcut = "$n² = ${n * n}; multiply by $n → $ans (ends in ${ans % 10})",
                    solutionSteps = "Step 1: $n² = ${n * n}.\nStep 2: ${n * n} × $n = ${n * n * (n / 10) * 10} + ${n * n * (n % 10)} = $ans.\nTip: Cubes 6–25 appear directly in 3-year Compound Interest & Volume ratios.",
                    isMonoPrompt = true,
                    supportsKeypad = true,
                    aiTopicKey = "quant_cb_$n",
                    aiPromptPayload = "Quick Hinglish memory hook for $n cubed = $ans for SSC CGL CI questions"
                )
            }
            CalcPoolType.TABLES -> {
                // Default tables up to 25 (13..25 × 3..9), expandable up to 30 or 40
                val upper = tablesMax.coerceIn(13, 40)
                val a = Random.nextInt(13, upper + 1)
                val b = Random.nextInt(3, 10)
                val ans = a * b
                val options = numericDistractors(ans, spread = a, lastDigitHint = false)
                val tens = (a / 10) * 10
                val ones = a % 10
                DrillQuestion(
                    id = "tb_${a}x$b",
                    prompt = "$a × $b = ?",
                    subLabel = "TABLE (13–$upper)",
                    examTag = "DI SPEED",
                    options = options,
                    correctAnswer = ans.toString(),
                    shortcut = "Split ($tens + $ones) × $b = ${tens * b} + ${ones * b} = $ans",
                    solutionSteps = "Step 1: Multiply tens part: $tens × $b = ${tens * b}.\nStep 2: Multiply ones part: $ones × $b = ${ones * b}.\nStep 3: Add them: ${tens * b} + ${ones * b} = $ans.",
                    isMonoPrompt = true,
                    supportsKeypad = true,
                    aiTopicKey = "quant_tb_${a}x$b",
                    aiPromptPayload = "Fast mental math split for $a × $b = $ans"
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
                val options = numericDistractors(ans, spread = maxOf(5, ans / 5), lastDigitHint = false)
                val g = gcd(gcd(a, b), c)
                val baseStr = if (g > 1) "${g}×(${a / g}, ${b / g}, ${c / g})" else "Primitive triplet ($a, $b, $c)"
                DrillQuestion(
                    id = "trip_${a}_${b}_${c}_$hideIndex",
                    prompt = prompt,
                    subLabel = "PYTHAGOREAN TRIPLET",
                    examTag = "TRIG & GEOMETRY",
                    options = options,
                    correctAnswer = ans.toString(),
                    shortcut = "$baseStr → missing side = $ans",
                    solutionSteps = "Step 1: Divide by common factor (GCD = $g) to spot base triplet (${a / g}, ${b / g}, ${c / g}).\nStep 2: Verify: ${a}² + ${b}² = ${a * a} + ${b * b} = ${c * c} = ${c}².",
                    isMonoPrompt = true,
                    supportsKeypad = true,
                    aiTopicKey = "quant_trip_${a / g}_${b / g}_${c / g}",
                    aiPromptPayload = "SSC Pythagorean triplet ($a, $b, $c) quick recall trick"
                )
            }
        }
    }

    private data class FracPct(val fraction: String, val percent: String, val tip: String)

    // Strictly high-yield SSC fractions (skips trivial 1/2, 1/4, 1/5, 1/10, 1/20)
    private val sscFractions = listOf(
        FracPct("1/6", "16.67%", "Half of 1/3 (33.33% ÷ 2 = 16⅔%)"),
        FracPct("1/7", "14.28%", "Double-digit 7 table: 14.28% (14 2/7%)"),
        FracPct("1/8", "12.5%", "Half of 25% = 12.5%"),
        FracPct("1/9", "11.11%", "1/9 repeats 11.11%; 1/11 repeats 9.09% (swap!)"),
        FracPct("1/11", "9.09%", "1/11 = 9.09% (multiples of 9.09%)"),
        FracPct("1/12", "8.33%", "Half of 1/6 (16.67% ÷ 2 = 8⅓%)"),
        FracPct("1/13", "7.69%", "100/13 = 7 9/13% ≈ 7.69%"),
        FracPct("1/14", "7.14%", "Half of 1/7 (14.28% ÷ 2 = 7.14%)"),
        FracPct("1/15", "6.67%", "1/3 of 20% = 6⅔%"),
        FracPct("1/16", "6.25%", "Half of 1/8 (12.5% ÷ 2 = 6.25%)"),
        FracPct("1/17", "5.88%", "100/17 = 5 15/17% ≈ 5.88%"),
        FracPct("1/18", "5.55%", "Half of 1/9 (11.11% ÷ 2 = 5.55%)"),
        FracPct("1/19", "5.26%", "100/19 = 5 5/19% ≈ 5.26%"),
        FracPct("2/7", "28.57%", "2 × 14.28% = 28.57%"),
        FracPct("3/7", "42.85%", "3 × 14.28% = 42.85%"),
        FracPct("4/7", "57.14%", "4 × 14.28% = 57.14% (or 100% − 3/7)"),
        FracPct("3/8", "37.5%", "3 × 12.5% = 37.5% — super frequent in P&L"),
        FracPct("5/8", "62.5%", "5 × 12.5% = 62.5%"),
        FracPct("7/8", "87.5%", "100% − 12.5% = 87.5%"),
        FracPct("5/12", "41.67%", "5 × 8.33% = 41.67%"),
        FracPct("7/12", "58.33%", "7 × 8.33% = 58.33%"),
        FracPct("5/6", "83.33%", "100% − 16.67% = 83⅓%"),
        FracPct("4/9", "44.44%", "4 × 11.11% = 44.44%"),
        FracPct("5/9", "55.55%", "5 × 11.11% = 55.55%"),
        FracPct("7/9", "77.78%", "7 × 11.11% = 77.78%"),
        FracPct("3/11", "27.27%", "3 × 9.09% = 27.27%"),
        FracPct("5/11", "45.45%", "5 × 9.09% = 45.45%"),
        FracPct("5/16", "31.25%", "5 × 6.25% = 31.25%"),
        FracPct("7/16", "43.75%", "7 × 6.25% = 43.75% (50% − 6.25%)")
    )

    private val successiveRates = listOf(8, 10, 12, 15, 20, 25, 30, 35, 40)

    fun generateFractionPercent(includeSuccessive: Boolean): DrillQuestion {
        val doSuccessive = includeSuccessive && Random.nextInt(100) < 42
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
                net + 4.0,
                net - 4.0,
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
                prompt = "Net change:  $aStr  then  $bStr",
                subLabel = "SUCCESSIVE % / DISCOUNT",
                examTag = "CGL TIER-1",
                options = distractors.shuffled(),
                correctAnswer = formattedAns,
                shortcut = "a + b + (ab/100) = ${a + b} + (${(a * b) / 100.0}) = $formattedAns",
                solutionSteps = "Step 1: Add linearly: $a + ($b) = ${a + b}.\nStep 2: Cross term: ($a × $b) / 100 = ${(a * b) / 100.0}.\nStep 3: Combine: ${a + b} + (${(a * b) / 100.0}) = $formattedAns.",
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
                examTag = "RATIO METHOD",
                options = (distractors.map { it.percent } + item.percent).shuffled(),
                correctAnswer = item.percent,
                shortcut = item.tip,
                solutionSteps = "Step 1: Recall base unit fraction or multiply ${item.fraction} × 100.\nStep 2: ${item.fraction} = ${item.percent}. Used directly in Ratio Method for Profit/Loss & CI.",
                isMonoPrompt = true,
                aiTopicKey = "quant_frac_${item.fraction}",
                aiPromptPayload = "Quick SSC recall trick for fraction ${item.fraction} = ${item.percent}"
            )
        } else {
            DrillQuestion(
                id = "p2f_${item.percent}",
                prompt = "${item.percent}  =  ?",
                subLabel = "PERCENT → FRACTION",
                examTag = "RATIO METHOD",
                options = (distractors.map { it.fraction } + item.fraction).shuffled(),
                correctAnswer = item.fraction,
                shortcut = item.tip,
                solutionSteps = "Step 1: Match decimal tail (.14/.28/.57 → /7; .11 → /9; .09 → /11; .33/.67 → /6 or /12; .5/.25 → /8 or /16).\nStep 2: ${item.percent} = ${item.fraction}.",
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

    private data class TrigEntry(val prompt: String, val value: String, val shortcut: String, val steps: String, val tag: String)

    private val trigBank = listOf(
        TrigEntry("sin 30°", "1/2", "sin 30° = cos 60° = 1/2", "Standard table: sin(0°,30°,45°,60°,90°) = √(0,1,2,3,4)/2 → √1/2 = 1/2.", "TRIG TABLE"),
        TrigEntry("sin 45°", "1/√2", "sin 45° = cos 45° = 1/√2", "Isosceles right triangle (1, 1, √2) → opposite/hypotenuse = 1/√2.", "TRIG TABLE"),
        TrigEntry("sin 60°", "√3/2", "sin 60° = cos 30° = √3/2", "Standard table: √3/2. Remember 30-60-90 triangle sides are 1 : √3 : 2.", "TRIG TABLE"),
        TrigEntry("cos 30°", "√3/2", "cos 30° = sin 60° = √3/2", "Complementary pair: cos θ = sin(90° − θ) → sin 60° = √3/2.", "TRIG TABLE"),
        TrigEntry("tan 30°", "1/√3", "tan 30° = cot 60° = 1/√3", "tan 30° = sin 30° / cos 30° = (1/2) / (√3/2) = 1/√3.", "TRIG TABLE"),
        TrigEntry("tan 60°", "√3", "tan 60° = cot 30° = √3", "tan 60° = sin 60° / cos 60° = (√3/2) / (1/2) = √3.", "TRIG TABLE"),
        TrigEntry("sec 30°", "2/√3", "sec 30° = 1 / cos 30° = 2/√3", "Flip cos 30° (√3/2) → 2/√3. Also equals csc 60°.", "TRIG TABLE"),
        TrigEntry("sec 45°", "√2", "sec 45° = csc 45° = √2", "Flip cos 45° (1/√2) → √2.", "TRIG TABLE"),
        TrigEntry("sec 60°", "2", "sec 60° = 1 / cos 60° = 2", "cos 60° = 1/2, reciprocal = 2.", "TRIG TABLE"),
        TrigEntry("csc 30°", "2", "csc 30° = 1 / sin 30° = 2", "sin 30° = 1/2, reciprocal = 2.", "TRIG TABLE"),
        TrigEntry("csc 60°", "2/√3", "csc 60° = 1 / sin 60° = 2/√3", "sin 60° = √3/2, reciprocal = 2/√3.", "TRIG TABLE"),
        TrigEntry("sin²27° + sin²63° = ?", "1", "sin²A + sin²B = 1 whenever A + B = 90°", "Step 1: 27° + 63° = 90°, so sin 63° = cos 27°.\nStep 2: sin²27° + cos²27° = 1.", "CGL T1 '23"),
        TrigEntry("tan 15° · tan 75° = ?", "1", "tan A · tan B = 1 whenever A + B = 90°", "Step 1: 15° + 75° = 90° → tan 75° = cot 15°.\nStep 2: tan 15° × cot 15° = 1.", "CGL T1 '22"),
        TrigEntry("sec²θ − tan²θ = ?", "1", "Core identity: sec²θ − tan²θ = 1 → (sec−tan) = 1/(sec+tan)", "Used in 90% of CGL Trig questions where sec θ + tan θ = k.", "CGL T2 '23"),
        TrigEntry("If sec θ + tan θ = 4, find sec θ − tan θ", "1/4", "Reciprocal pair: (sec θ − tan θ) = 1 / (sec θ + tan θ)", "Step 1: sec²θ − tan²θ = 1.\nStep 2: (sec θ + tan θ)(sec θ − tan θ) = 1 → 1/4.", "CGL T1 '24"),
        TrigEntry("Max value of 3 sin θ + 4 cos θ", "5", "Max of a·sin θ + b·cos θ is √(a² + b²)", "Step 1: Identify triplet (3, 4, 5).\nStep 2: √(3² + 4²) = √25 = 5.", "CGL T2 '22"),
        TrigEntry("Min value of 9 tan²θ + 4 cot²θ", "12", "Min of a·tan²θ + b·cot²θ is 2√(ab)", "Step 1: Apply AM ≥ GM → 2√(9 × 4).\nStep 2: 2 × 6 = 12.", "CGL T2 '23"),
        TrigEntry("If sin θ + csc θ = 2, find sin⁹θ + csc⁹θ", "2", "x + 1/x = 2 ⟹ x = 1 always, so ANY power sum = 2!", "Step 1: sin θ = 1 (θ = 90°).\nStep 2: 1⁹ + 1⁹ = 2.", "CGL T1 '23")
    )

    private val trigDistractorPool = listOf("0", "1", "2", "1/2", "√3/2", "1/√2", "1/√3", "√3", "√2", "2/√3", "1/4", "5", "7", "12", "13")

    fun generateAlgebraTrig(mode: AlgebraTrigMode): DrillQuestion {
        val doTrig = when (mode) {
            AlgebraTrigMode.TRIG -> true
            AlgebraTrigMode.ALGEBRA -> false
            AlgebraTrigMode.MIXED -> Random.nextBoolean()
        }
        if (doTrig) {
            val item = trigBank.random()
            val distractors = trigDistractorPool.filter { it != item.value }.shuffled().take(3)
            return DrillQuestion(
                id = "trig_${item.prompt.hashCode()}",
                prompt = item.prompt,
                subLabel = "TRIGONOMETRY",
                examTag = item.tag,
                options = (distractors + item.value).shuffled(),
                correctAnswer = item.value,
                shortcut = item.shortcut,
                solutionSteps = item.steps,
                isMonoPrompt = true,
                aiTopicKey = "trig_${item.prompt.take(24)}",
                aiPromptPayload = "SSC Trig shortcut for '${item.prompt}' = ${item.value} (${item.shortcut})"
            )
        }

        // Authentic SSC CGL Algebra identities (including power 4 & a³+b³+c³)
        val pattern = Random.nextInt(6)
        return when (pattern) {
            0 -> {
                val k = Random.nextInt(3, 14)
                val ans = k * k - 2
                val opts = setOf(ans, k * k + 2, k * k - 4, k * k).map { it.toString() }.toMutableSet()
                fillNumericSet(opts, ans)
                DrillQuestion(
                    id = "alg_p2_$k",
                    prompt = "If  x + 1/x = $k\nFind  x² + 1/x²",
                    subLabel = "ALGEBRA IDENTITY",
                    examTag = "CGL T1 REPEAT",
                    options = opts.shuffled(),
                    correctAnswer = ans.toString(),
                    shortcut = "Plus → Plus square: k² − 2 = ${k * k} − 2 = $ans",
                    solutionSteps = "Step 1: Square both sides: (x + 1/x)² = x² + 1/x² + 2 = $k².\nStep 2: Subtract 2: x² + 1/x² = ${k * k} − 2 = $ans.",
                    isMonoPrompt = true,
                    aiTopicKey = "alg_p2_$k",
                    aiPromptPayload = "SSC Algebra rule: if x + 1/x = $k then x² + 1/x² = k² - 2 = $ans"
                )
            }
            1 -> {
                val k = Random.nextInt(3, 14)
                val ans = k * k + 2
                val opts = setOf(ans, k * k - 2, k * k + 4, k * k).map { it.toString() }.toMutableSet()
                fillNumericSet(opts, ans)
                DrillQuestion(
                    id = "alg_m2_$k",
                    prompt = "If  x − 1/x = $k\nFind  x² + 1/x²",
                    subLabel = "ALGEBRA IDENTITY",
                    examTag = "CGL T1 REPEAT",
                    options = opts.shuffled(),
                    correctAnswer = ans.toString(),
                    shortcut = "Minus → Plus square: k² + 2 = ${k * k} + 2 = $ans",
                    solutionSteps = "Step 1: Square both sides: (x − 1/x)² = x² + 1/x² − 2 = $k².\nStep 2: Add 2: x² + 1/x² = ${k * k} + 2 = $ans.",
                    isMonoPrompt = true,
                    aiTopicKey = "alg_m2_$k",
                    aiPromptPayload = "SSC Algebra rule: if x - 1/x = $k then x² + 1/x² = k² + 2 = $ans"
                )
            }
            2 -> {
                val k = Random.nextInt(3, 10)
                val ans = k * k * k - 3 * k
                val opts = setOf(ans, k * k * k + 3 * k, k * k * k - 2 * k, k * k - 3).map { it.toString() }.toMutableSet()
                fillNumericSet(opts, ans)
                DrillQuestion(
                    id = "alg_p3_$k",
                    prompt = "If  x + 1/x = $k\nFind  x³ + 1/x³",
                    subLabel = "ALGEBRA CUBE",
                    examTag = "CGL T2 '23",
                    options = opts.shuffled(),
                    correctAnswer = ans.toString(),
                    shortcut = "Cube shortcut: k³ − 3k = ${k * k * k} − ${3 * k} = $ans",
                    solutionSteps = "Step 1: Cube (x + 1/x)³ = x³ + 1/x³ + 3(x + 1/x).\nStep 2: Substitute k = $k → $k³ − 3($k) = ${k * k * k} − ${3 * k} = $ans.",
                    isMonoPrompt = true,
                    aiTopicKey = "alg_p3_$k",
                    aiPromptPayload = "SSC Algebra rule: if x + 1/x = $k then x³ + 1/x³ = k³ - 3k = $ans"
                )
            }
            3 -> {
                val k = Random.nextInt(3, 10)
                val ans = k * k * k + 3 * k
                val opts = setOf(ans, k * k * k - 3 * k, k * k * k + 2 * k, k * k + 3).map { it.toString() }.toMutableSet()
                fillNumericSet(opts, ans)
                DrillQuestion(
                    id = "alg_m3_$k",
                    prompt = "If  x − 1/x = $k\nFind  x³ − 1/x³",
                    subLabel = "ALGEBRA CUBE",
                    examTag = "CGL T2 '22",
                    options = opts.shuffled(),
                    correctAnswer = ans.toString(),
                    shortcut = "Minus cube shortcut: k³ + 3k = ${k * k * k} + ${3 * k} = $ans",
                    solutionSteps = "Step 1: Cube (x − 1/x)³ = x³ − 1/x³ − 3(x − 1/x).\nStep 2: Move −3k across → $k³ + 3($k) = ${k * k * k} + ${3 * k} = $ans.",
                    isMonoPrompt = true,
                    aiTopicKey = "alg_m3_$k",
                    aiPromptPayload = "SSC Algebra rule: if x - 1/x = $k then x³ - 1/x³ = k³ + 3k = $ans"
                )
            }
            4 -> {
                val k = Random.nextInt(3, 6)
                val p2 = k * k - 2
                val ans = p2 * p2 - 2
                val opts = setOf(ans, p2 * p2 + 2, p2 * p2 - 4, k * k * k * k - 4).map { it.toString() }.toMutableSet()
                fillNumericSet(opts, ans)
                DrillQuestion(
                    id = "alg_p4_$k",
                    prompt = "If  x + 1/x = $k\nFind  x⁴ + 1/x⁴",
                    subLabel = "POWER-4 JUMP",
                    examTag = "CGL T2 '23",
                    options = opts.shuffled(),
                    correctAnswer = ans.toString(),
                    shortcut = "Apply (k²−2) TWICE: $k → $p2 → ${p2}²−2 = $ans",
                    solutionSteps = "Step 1: x² + 1/x² = $k² − 2 = $p2.\nStep 2: Square again: x⁴ + 1/x⁴ = ${p2}² − 2 = ${p2 * p2} − 2 = $ans.",
                    isMonoPrompt = true,
                    aiTopicKey = "alg_p4_$k",
                    aiPromptPayload = "SSC Algebra double-square jump from x+1/x=$k to x⁴+1/x⁴=$ans"
                )
            }
            else -> {
                val a = Random.nextInt(2, 7)
                val b = Random.nextInt(2, 6)
                val c = -(a + b)
                val ans = 3 * a * b * c
                val opts = setOf(ans, -ans, 0, a * b * c).map { it.toString() }.toMutableSet()
                fillNumericSet(opts, ans)
                DrillQuestion(
                    id = "alg_abc_${a}_${b}",
                    prompt = "If a=$a, b=$b, c=$c\nFind  a³ + b³ + c³",
                    subLabel = "ZERO-SUM IDENTITY",
                    examTag = "CGL T1 '24",
                    options = opts.shuffled(),
                    correctAnswer = ans.toString(),
                    shortcut = "Since a + b + c = 0 ⟹ a³ + b³ + c³ = 3abc = $ans",
                    solutionSteps = "Step 1: Check sum first: $a + $b + ($c) = 0.\nStep 2: Identity says a³ + b³ + c³ = 3abc = 3($a)($b)($c) = $ans.",
                    isMonoPrompt = true,
                    aiTopicKey = "alg_abc_zero_sum",
                    aiPromptPayload = "SSC Algebra shortcut: when a+b+c=0 then a³+b³+c³ = 3abc"
                )
            }
        }
    }

    private val targetDivisors = listOf(7, 8, 9, 11, 72, 88, 99)

    fun generateDivisibility(): DrillQuestion {
        val divisor = targetDivisors.random()
        val digits = Random.nextInt(5, 8)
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
            val delta = when (divisor) {
                72 -> listOf(8L, 9L, 16L, 18L, 2L, 3L).random()
                88 -> listOf(8L, 11L, 16L, 22L, 2L, 4L).random()
                99 -> listOf(9L, 11L, 18L, 22L, 3L).random()
                else -> Random.nextLong(1, divisor.toLong())
            }
            num += delta
            if (num % divisor == 0L) num += 1L
        }

        val isDivisible = (num % divisor == 0L)
        val (shortcut, steps) = buildDivisibilityDetails(num, divisor, isDivisible)
        val formattedNum = formatSpacedNumber(num)

        return DrillQuestion(
            id = "div_${num}_$divisor",
            prompt = "$formattedNum\n÷  $divisor ?",
            subLabel = "DIVISIBILITY CHECK",
            examTag = "CGL NUMBER SYSTEM",
            options = listOf("YES", "NO"),
            correctAnswer = if (isDivisible) "YES" else "NO",
            shortcut = shortcut,
            solutionSteps = steps,
            isMonoPrompt = true,
            isBinary = true,
            aiTopicKey = "div_rule_$divisor",
            aiPromptPayload = "Fastest exam-hall divisibility rule trick for $divisor (example: $num)"
        )
    }

    private fun buildDivisibilityDetails(num: Long, divisor: Int, isDiv: Boolean): Pair<String, String> {
        val s = num.toString()
        val digitSum = s.sumOf { it - '0' }
        val last3 = (num % 1000).toInt()
        var odd = 0
        var even = 0
        s.forEachIndexed { i, c ->
            val d = c - '0'
            if (i % 2 == 0) odd += d else even += d
        }
        val altDiff = abs(odd - even)

        return when (divisor) {
            8 -> {
                val sc = "Check ONLY last 3 digits ($last3) ÷ 8 → rem ${last3 % 8}"
                val st = "Step 1: Take last 3 digits = $last3.\nStep 2: $last3 ÷ 8 leaves remainder ${last3 % 8} → ${if (isDiv) "Divisible ✓" else "Not divisible ✗"}."
                sc to st
            }
            9 -> {
                val sc = "Cast out 9s: Digit sum = $digitSum → rem ${digitSum % 9}"
                val st = "Step 1: Sum of all digits = $digitSum.\nStep 2: $digitSum ÷ 9 gives remainder ${digitSum % 9} → ${if (isDiv) "Divisible ✓" else "Not divisible ✗"}."
                sc to st
            }
            11 -> {
                val sc = "|Odd($odd) − Even($even)| = $altDiff → ${if (isDiv) "Multiple of 11 ✓" else "Not 0 or 11× ✗"}"
                val st = "Step 1: Odd-position sum = $odd, Even-position sum = $even.\nStep 2: Difference = $altDiff. Remainder ÷ 11 is ${altDiff % 11}."
                sc to st
            }
            72 -> {
                val ok8 = last3 % 8 == 0
                val ok9 = digitSum % 9 == 0
                val sc = "Split 72 = 8 × 9 → ÷8 ${if (ok8) "✓" else "✗"}, ÷9 ${if (ok9) "✓" else "✗"}"
                val st = "Step 1 (÷8): Last 3 digits $last3 → rem ${last3 % 8} (${if (ok8) "PASS" else "FAIL"}).\nStep 2 (÷9): Digit sum $digitSum → rem ${digitSum % 9} (${if (ok9) "PASS" else "FAIL"}).\nBoth must pass for 72."
                sc to st
            }
            88 -> {
                val ok8 = last3 % 8 == 0
                val ok11 = altDiff % 11 == 0
                val sc = "Split 88 = 8 × 11 → ÷8 ${if (ok8) "✓" else "✗"}, ÷11 ${if (ok11) "✓" else "✗"}"
                val st = "Step 1 (÷8): Last 3 digits $last3 → rem ${last3 % 8} (${if (ok8) "PASS" else "FAIL"}).\nStep 2 (÷11): |$odd − $even| = $altDiff → rem ${altDiff % 11} (${if (ok11) "PASS" else "FAIL"})."
                sc to st
            }
            99 -> {
                val ok9 = digitSum % 9 == 0
                val ok11 = altDiff % 11 == 0
                val sc = "Split 99 = 9 × 11 → ÷9 ${if (ok9) "✓" else "✗"}, ÷11 ${if (ok11) "✓" else "✗"}"
                val st = "Step 1 (÷9): Digit sum $digitSum → rem ${digitSum % 9} (${if (ok9) "PASS" else "FAIL"}).\nStep 2 (÷11): Alt diff $altDiff → rem ${altDiff % 11} (${if (ok11) "PASS" else "FAIL"})."
                sc to st
            }
            7 -> {
                val last3Block = (num % 1000).toInt()
                val restBlock = (num / 1000).toInt()
                val diff = abs(restBlock - last3Block)
                val sc = "3-digit block diff: |$restBlock − $last3Block| = $diff → rem ${diff % 7}"
                val st = "Step 1: Split into 3-digit blocks from right: $restBlock and $last3Block.\nStep 2: Difference = $diff. $diff ÷ 7 leaves remainder ${diff % 7} → ${if (isDiv) "Divisible ✓" else "Not divisible ✗"}."
                sc to st
            }
            else -> "$num % $divisor = ${num % divisor}" to "$num % $divisor = ${num % divisor}"
        }
    }

    private fun formatSpacedNumber(num: Long): String {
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

    private fun gcd(a: Int, b: Int): Int = if (b == 0) a else gcd(b, a % b)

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
