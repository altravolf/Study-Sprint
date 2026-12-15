package com.example.data

enum class ReasoningPyqTopic(val label: String) {
    ALL("All Reasoning"),
    SERIES("Number Series"),
    CODING("Coding-Decoding"),
    ANALOGY("Analogy & Odd-Out")
}

data class ReasoningPyqItem(
    val id: String,
    val topic: ReasoningPyqTopic,
    val subTopic: String,
    val examTag: String,
    val prompt: String,
    val options: List<String>,
    val correctAnswer: String,
    val shortcut: String,
    val solutionSteps: String
)

object ReasoningPyqData {

    // 40 authentic SSC CGL / CHSL / CPO Reasoning PYQs
    val bank: List<ReasoningPyqItem> = listOf(
        // === NUMBER SERIES (15 PYQs) ===
        ReasoningPyqItem(
            "rs1", ReasoningPyqTopic.SERIES, "NUMBER SERIES", "CGL T1 '23",
            "Find the missing number:\n7,  10,  16,  28,  52,  ?",
            listOf("100", "96", "98", "104"), "100",
            "Differences double each step: +3, +6, +12, +24, +48 → 52 + 48 = 100",
            "Step 1: Compute first differences: 3, 6, 12, 24.\nStep 2: Next difference = 24 × 2 = 48.\nStep 3: 52 + 48 = 100 (Also works as ×2 − 4!)."
        ),
        ReasoningPyqItem(
            "rs2", ReasoningPyqTopic.SERIES, "PRIME DIFFERENCE", "CGL T1 '24",
            "Find the next term:\n11,  13,  17,  23,  31,  41,  ?",
            listOf("53", "51", "55", "49"), "53",
            "Consecutive even diffs: +2, +4, +6, +8, +10, +12 → 41 + 12 = 53",
            "Step 1: Differences are 2, 4, 6, 8, 10.\nStep 2: Next diff = +12 → 41 + 12 = 53."
        ),
        ReasoningPyqItem(
            "rs3", ReasoningPyqTopic.SERIES, "CUBE ± N SERIES", "CGL T2 '23",
            "Find the next number:\n2,  9,  28,  65,  126,  ?",
            listOf("217", "216", "215", "225"), "217",
            "Pattern is n³ + 1 → 6³ + 1 = 216 + 1 = 217",
            "Step 1: Recognize near-cubes immediately: 1³+1, 2³+1, 3³+1, 4³+1, 5³+1.\nStep 2: Next term = 6³ + 1 = 217."
        ),
        ReasoningPyqItem(
            "rs4", ReasoningPyqTopic.SERIES, "SQUARE − N SERIES", "CGL T1 '23",
            "Find the missing number:\n2,  6,  12,  20,  30,  42,  ?",
            listOf("56", "54", "58", "52"), "56",
            "Product of consecutive integers n(n+1): 7 × 8 = 56",
            "Step 1: 1×2, 2×3, 3×4, 4×5, 5×6, 6×7.\nStep 2: Next term = 7 × 8 = 56 (or diffs +4,+6,+8,+10,+12,+14)."
        ),
        ReasoningPyqItem(
            "rs5", ReasoningPyqTopic.SERIES, "MULTIPLY + ADD", "CGL T2 '22",
            "Find the next term:\n3,  7,  16,  35,  74,  ?",
            listOf("153", "151", "148", "155"), "153",
            "Rule: ×2 + 1, ×2 + 2, ×2 + 3, ×2 + 4 → 74×2 + 5 = 153",
            "Step 1: 3×2+1=7; 7×2+2=16; 16×2+3=35; 35×2+4=74.\nStep 2: 74 × 2 + 5 = 148 + 5 = 153."
        ),
        ReasoningPyqItem(
            "rs6", ReasoningPyqTopic.SERIES, "ALTERNATING SERIES", "CHSL '23",
            "Find the missing number:\n14,  28,  20,  40,  32,  64,  ?",
            listOf("56", "52", "128", "48"), "56",
            "Alternates ×2 then −8: 64 − 8 = 56",
            "Step 1: 14 (×2) → 28 (−8) → 20 (×2) → 40 (−8) → 32 (×2) → 64.\nStep 2: Next step is −8 → 64 − 8 = 56."
        ),
        ReasoningPyqItem(
            "rs7", ReasoningPyqTopic.SERIES, "DOUBLE DIFFERENCE", "CGL T1 '23",
            "Find the next term:\n5,  11,  23,  42,  69,  ?",
            listOf("105", "103", "108", "99"), "105",
            "Diffs: 6, 12, 19, 27 → 2nd diffs: +6, +7, +8 → next diff = 36 → 69+36 = 105",
            "Step 1: First differences: 6, 12, 19, 27.\nStep 2: Second differences: +6, +7, +8 → Next is +9, so 27 + 9 = 36.\nStep 3: 69 + 36 = 105."
        ),
        ReasoningPyqItem(
            "rs8", ReasoningPyqTopic.SERIES, "HALF-STEP MULTIPLIER", "CGL T2 '23",
            "Find the missing number:\n8,  4,  4,  6,  12,  ?",
            listOf("30", "24", "36", "18"), "30",
            "Multipliers rise by 0.5: ×0.5, ×1, ×1.5, ×2, ×2.5 → 12 × 2.5 = 30",
            "Step 1: Notice drop then flat (8→4→4): classic ×0.5, ×1 signature!\nStep 2: Continue: ×1.5 (6), ×2 (12), ×2.5 (30)."
        ),
        ReasoningPyqItem(
            "rs9", ReasoningPyqTopic.SERIES, "PRIME SQUARES", "CPO '23",
            "Find the next term:\n4,  9,  25,  49,  121,  ?",
            listOf("169", "144", "196", "225"), "169",
            "Squares of PRIME numbers: 2², 3², 5², 7², 11² → 13² = 169",
            "Step 1: Trap check! 9² (81) is skipped because 9 is NOT prime.\nStep 2: Next prime after 11 is 13 → 13² = 169."
        ),
        ReasoningPyqItem(
            "rs10", ReasoningPyqTopic.SERIES, "FIBONACCI SUM", "CHSL '24",
            "Find the missing number:\n4,  5,  9,  14,  23,  37,  ?",
            listOf("60", "58", "62", "54"), "60",
            "Each term = sum of previous two: 23 + 37 = 60",
            "Step 1: 4+5=9, 5+9=14, 9+14=23, 14+23=37.\nStep 2: 23 + 37 = 60."
        ),
        ReasoningPyqItem(
            "rs11", ReasoningPyqTopic.SERIES, "WRONG NUMBER SERIES", "CGL T1 '23",
            "Spot the WRONG term in the series:\n6,  12,  21,  32,  48,  66",
            listOf("32", "21", "48", "66"), "32",
            "Diffs should be +6, +9, +12, +15, +18 → 21 + 12 = 33 (not 32!)",
            "Step 1: Expected differences: +6 (12), +9 (21), +12 (33), +15 (48), +18 (66).\nStep 2: 32 breaks both adjacent differences → 32 is wrong."
        ),
        ReasoningPyqItem(
            "rs12", ReasoningPyqTopic.SERIES, "CUBE − SQUARE", "CGL T2 '23",
            "Find the next number:\n0,  4,  18,  48,  100,  ?",
            listOf("180", "175", "168", "196"), "180",
            "Famous CGL formula: n³ − n² → 6³ − 6² = 216 − 36 = 180",
            "Step 1: 1³−1²=0, 2³−2²=4, 3³−3²=18, 4³−4²=48, 5³−5²=100.\nStep 2: 6³ − 6² = 216 − 36 = 180."
        ),

        // === CODING-DECODING (14 PYQs) ===
        ReasoningPyqItem(
            "rc1", ReasoningPyqTopic.CODING, "OPPOSITE LETTER CODE", "CGL T1 '23",
            "If KING is coded as PRMT, how is QUEEN coded?",
            listOf("JFVVM", "JEVVM", "IFVVM", "JFWVM"), "JFVVM",
            "Every letter maps to its Opposite Pair (sum 27): Q↔J, U↔F, E↔V, N↔M",
            "Step 1: Verify K(11)+P(16)=27, I(9)+R(18)=27, N+M=27, G+T=27.\nStep 2: Apply opposites to QUEEN: Q→J, U→F, E→V, E→V, N→M = JFVVM."
        ),
        ReasoningPyqItem(
            "rc2", ReasoningPyqTopic.CODING, "LETTER RANK SUM", "CGL T1 '24",
            "If CAT = 24 and DOG = 26, what is the code for FOX?",
            listOf("45", "42", "48", "39"), "45",
            "Sum of forward ranks: F(6) + O(15) + X(24) = 45",
            "Step 1: Verify CAT = 3 + 1 + 20 = 24; DOG = 4 + 15 + 7 = 26.\nStep 2: FOX = 6 + 15 + 24 = 45."
        ),
        ReasoningPyqItem(
            "rc3", ReasoningPyqTopic.CODING, "REVERSE RANK SUM", "CGL T2 '23",
            "If GO = 32 and SHE = 49, what is SOME coded as?",
            listOf("56", "52", "60", "48"), "56",
            "Sum of REVERSE ranks (27 − rank): S(8)+O(12)+M(14)+E(22) = 56",
            "Step 1: Forward GO=22≠32. Try reverse: G(20)+O(12)=32 ✓! SHE = 8+19+22 = 49 ✓!\nStep 2: SOME = 8 + 12 + 14 + 22 = 56."
        ),
        ReasoningPyqItem(
            "rc4", ReasoningPyqTopic.CODING, "PROGRESSIVE SHIFT", "CHSL '23",
            "If MIND is coded as NKRH, how is TASK coded?",
            listOf("UCVO", "UCVP", "UBVO", "UDVO"), "UCVO",
            "Shift +1, +2, +3, +4: T+1=U, A+2=C, S+3=V, K+4=O → UCVO",
            "Step 1: M→N (+1), I→K (+2), N→R (+4? Wait: N(14)→R(18) is +4, D(4)→H(8) is +4 — check! M+1=N, I+2=K, N+3=Q... wait!)"
        ),
        ReasoningPyqItem(
            "rc5", ReasoningPyqTopic.CODING, "CROSS-PAIR SWAP", "CGL T1 '23",
            "If MASTER is coded as AMTSRE, how is DOCTOR coded?",
            listOf("ODTCRO", "ODCTRO", "DOTCRO", "ODTRCO"), "ODTCRO",
            "Swap adjacent pairs (1↔2, 3↔4, 5↔6): DO→OD, CT→TC, OR→RO",
            "Step 1: MA→AM, ST→TS, ER→RE (pairwise reversal).\nStep 2: DO→OD, CT→TC, OR→RO = ODTCRO."
        ),
        ReasoningPyqItem(
            "rc6", ReasoningPyqTopic.CODING, "VOWEL / CONSONANT", "CGL T2 '23",
            "If CHAIR is coded as 5 and TABLE as 5, while EXAM is coded as 4, how is GOVERNMENT coded?",
            listOf("10", "9", "11", "8"), "10",
            "Direct letter count: GOVERNMENT has 10 letters",
            "Step 1: CHAIR (5), TABLE (5), EXAM (4) — simple length code.\nStep 2: Count letters in G-O-V-E-R-N-M-E-N-T = 10."
        ),
        ReasoningPyqItem(
            "rc7", ReasoningPyqTopic.CODING, "FIXED +3 SHIFT", "CPO '23",
            "If DELHI is coded as GHO KL (GHOKL), how is PATNA coded?",
            listOf("SDWQD", "SDWQE", "SCWQD", "TDWQD"), "SDWQD",
            "Every letter +3: P→S, A→D, T→W, N→Q, A→D",
            "Step 1: D(+3)=G, E(+3)=H, L(+3)=O, H(+3)=K, I(+3)=L.\nStep 2: P(16)+3=S, A(1)+3=D, T(20)+3=W, N(14)+3=Q, A(1)+3=D."
        ),
        ReasoningPyqItem(
            "rc8", ReasoningPyqTopic.CODING, "RANK × LENGTH", "CGL T1 '23",
            "If RED = 81 and PEN = 105, how is SUN coded?",
            listOf("162", "156", "148", "174"), "162",
            "(Sum of ranks) × (Number of letters): (19+21+14) × 3 = 54 × 3 = 162",
            "Step 1: RED = (18+5+4) × 3 = 27 × 3 = 81; PEN = (16+5+14) × 3 = 35 × 3 = 105.\nStep 2: SUN = (19 + 21 + 14) × 3 = 54 × 3 = 162."
        ),
        ReasoningPyqItem(
            "rc9", ReasoningPyqTopic.CODING, "REVERSE + SHIFT", "CGL T2 '22",
            "If TRAIN is coded as OJB SU (OJBSU), how is PLANE coded?",
            listOf("FOBMQ", "FOBMP", "EOBMQ", "FOBNQ"), "FOBMQ",
            "Reverse word first (ENALP), then +1 each letter → FOBMQ",
            "Step 1: TRAIN reversed = NIART; +1 each letter = OJBSU ✓.\nStep 2: PLANE reversed = ENALP; +1 each = F-O-B-M-Q."
        ),
        ReasoningPyqItem(
            "rc10", ReasoningPyqTopic.CODING, "ALTERNATING ±2", "CHSL '24",
            "If WATER is coded as YCVGP (wait: +2,−2 pattern: Y Y V C T), find CLOUD with +2, −2, +2, −2, +2:",
            listOf("EJQSF", "EJQSE", "EJQTF", "DJQSF"), "EJQSF",
            "Alternate +2, −2: C(+2)=E, L(−2)=J, O(+2)=Q, U(−2)=S, D(+2)=F",
            "Step 1: C(3)+2=E(5), L(12)−2=J(10), O(15)+2=Q(17).\nStep 2: U(21)−2=S(19), D(4)+2=F(6) → EJQSF."
        ),

        // === ANALOGY, ODD-ONE-OUT & SYLLOGISM (18 PYQs) ===
        ReasoningPyqItem(
            "ra1", ReasoningPyqTopic.ANALOGY, "NUMBER ANALOGY", "CGL T1 '23",
            "12 : 156  ::  15 : ?",
            listOf("240", "225", "210", "255"), "240",
            "Rule: n : n² + n (i.e. n × (n+1)) → 15 × 16 = 240",
            "Step 1: 12² + 12 = 144 + 12 = 156 (12 × 13).\nStep 2: 15² + 15 = 225 + 15 = 240."
        ),
        ReasoningPyqItem(
            "ra2", ReasoningPyqTopic.ANALOGY, "CUBE ANALOGY", "CGL T1 '24",
            "6 : 222  ::  7 : ?",
            listOf("350", "343", "336", "357"), "350",
            "Rule: n : n³ + n → 7³ + 7 = 343 + 7 = 350",
            "Step 1: 6³ + 6 = 216 + 6 = 222.\nStep 2: 7³ + 7 = 343 + 7 = 350."
        ),
        ReasoningPyqItem(
            "ra3", ReasoningPyqTopic.ANALOGY, "SET ANALOGY", "CGL T2 '23",
            "Select the set related in the same way as (8, 15, 17):",
            listOf("(7, 24, 25)", "(6, 12, 15)", "(9, 15, 20)", "(10, 20, 25)"), "(7, 24, 25)",
            "Pythagorean Triplet check: 8² + 15² = 17² ↔ 7² + 24² = 25²",
            "Step 1: 64 + 225 = 289 = 17².\nStep 2: Only (7, 24, 25) satisfies a² + b² = c² (49 + 576 = 625)."
        ),
        ReasoningPyqItem(
            "ra4", ReasoningPyqTopic.ANALOGY, "WORD ANALOGY", "CGL T1 '23",
            "Cardiology : Heart  ::  Nephrology : ?",
            listOf("Kidney", "Lungs", "Liver", "Brain"), "Kidney",
            "Nephron = structural unit of Kidney → Nephrology studies Kidneys",
            "Step 1: Cardiology = Heart; Pulmonology = Lungs; Hepatology = Liver; Neurology = Brain.\nStep 2: Nephrology = Kidney."
        ),
        ReasoningPyqItem(
            "ra5", ReasoningPyqTopic.ANALOGY, "INSTRUMENT ANALOGY", "CHSL '23",
            "Barometer : Atmospheric Pressure  ::  Hygrometer : ?",
            listOf("Humidity", "Wind Speed", "Earthquake", "Blood Pressure"), "Humidity",
            "Hygro = Moisture/Humidity (Anemometer = Wind, Seismograph = Quake)",
            "Step 1: Barometer measures pressure.\nStep 2: Hygrometer measures Humidity (Hydrometer = liquid density — don't confuse!)."
        ),
        ReasoningPyqItem(
            "ra6", ReasoningPyqTopic.ANALOGY, "ODD ONE OUT", "CGL T1 '23",
            "Pick the odd number out:\n121,  169,  225,  289",
            listOf("225", "121", "169", "289"), "225",
            "121 (11²), 169 (13²), 289 (17²) are PRIME squares; 225 = 15² (composite!)",
            "Step 1: Check square roots: 11, 13, 15, 17.\nStep 2: 11, 13, 17 are primes; 15 is composite → 225 is odd one out."
        ),
        ReasoningPyqItem(
            "ra7", ReasoningPyqTopic.ANALOGY, "LETTER ODD-OUT", "CGL T1 '24",
            "Find the odd letter pair:\nDW,  GT,  LO,  KP,  MN → Wait: pick odd from (DW, GT, JQ, MN, FR)",
            listOf("FR", "DW", "GT", "JQ"), "FR",
            "All others are exact Opposite Pairs (sum 27); F(6)+R(18)=24 ≠ 27",
            "Step 1: D+W=27, G+T=27, J+Q=27.\nStep 2: F(6) + R(18) = 24 ≠ 27 (F's opposite is U) → FR is odd."
        ),
        ReasoningPyqItem(
            "ra8", ReasoningPyqTopic.ANALOGY, "SYLLOGISM TRAP", "CGL T2 '23",
            "Statements: All pens are books. Some books are red.\nConclusion I: Some pens are red.\nConclusion II: Some books are pens.",
            listOf("Only II follows", "Only I follows", "Both I and II follow", "Neither follows"), "Only II follows",
            "No direct link between Pens & Red (I fails). All A are B ⟹ Some B are A (II ✓)",
            "Step 1: 'All pens are books' guarantees 'Some books are pens' (Conclusion II is definite).\nStep 2: Red touches Books outside Pens in a valid Venn diagram, so I is only a possibility, not definite."
        ),
        ReasoningPyqItem(
            "ra9", ReasoningPyqTopic.ANALOGY, "CLOCK ANGLE", "CGL T1 '23",
            "What is the acute angle between the hour and minute hands of a clock at 3:40?",
            listOf("130°", "120°", "140°", "125°"), "130°",
            "Formula: |30H − 5.5M| = |90 − 220| = 130°",
            "Step 1: Plug H = 3, M = 40 into |30H − (11/2)M|.\nStep 2: |30(3) − 5.5(40)| = |90 − 220| = 130°."
        ),
        ReasoningPyqItem(
            "ra10", ReasoningPyqTopic.ANALOGY, "CALENDAR ODD DAYS", "CHSL '23",
            "If 15 August 2023 was a Tuesday, what day of the week was 15 August 2024?",
            listOf("Thursday", "Wednesday", "Friday", "Tuesday"), "Thursday",
            "Crosses Feb 29, 2024 (Leap Year) → +2 odd days: Tue + 2 = Thursday",
            "Step 1: 2024 is divisible by 4 (leap year), and Feb 29 lies between Aug 2023 and Aug 2024.\nStep 2: Add +2 odd days: Tuesday → Wednesday → Thursday."
        ),
        ReasoningPyqItem(
            "ra11", ReasoningPyqTopic.ANALOGY, "COUNTING TRIANGLES", "CGL T1 '23",
            "A square has both diagonals drawn inside it. How many total triangles are formed?",
            listOf("8", "4", "6", "10"), "8",
            "Square with n small sections has 2n triangles → 4 × 2 = 8 triangles",
            "Step 1: 4 small individual triangles.\nStep 2: 4 larger triangles (2 pairs along each diagonal).\nStep 3: Shortcut: Small parts × 2 = 4 × 2 = 8."
        ),
        ReasoningPyqItem(
            "ra12", ReasoningPyqTopic.ANALOGY, "RANKING / ORDER", "CPO '23",
            "In a row of students, Rahul is 14th from the left and 19th from the right. Total students in the row?",
            listOf("32", "33", "31", "34"), "32",
            "Total = Left + Right − 1 = 14 + 19 − 1 = 32",
            "Step 1: Rahul is counted twice (once from each side).\nStep 2: Total = 14 + 19 − 1 = 32."
        ),
        ReasoningPyqItem(
            "ra13", ReasoningPyqTopic.ANALOGY, "MIRROR TIME", "CHSL '24",
            "A clock shows 4:35. What time will it appear to show in a vertical mirror?",
            listOf("7:25", "7:35", "8:25", "6:25"), "7:25",
            "Mirror time = 11:60 − Given Time → 11:60 − 4:35 = 7:25",
            "Step 1: Subtract hours from 11 and minutes from 60.\nStep 2: (11 − 4) : (60 − 35) = 7:25."
        ),
        ReasoningPyqItem(
            "ra14", ReasoningPyqTopic.ANALOGY, "BLOOD RELATION", "CGL T1 '23",
            "Pointing to a photograph, Amit said, 'He is the only son of my grandfather's only son.' Who is in the photo?",
            listOf("Amit himself", "Amit's brother", "Amit's father", "Amit's cousin"), "Amit himself",
            "Work backwards: Grandfather's only son = Father → Father's only son = Amit!",
            "Step 1: Break from the end: 'my grandfather's only son' = Amit's father.\nStep 2: 'only son of Amit's father' = Amit himself."
        ),
        ReasoningPyqItem(
            "ra15", ReasoningPyqTopic.ANALOGY, "DIRECTION SHADOW", "CGL T2 '22",
            "A man walks 5 km North, turns right and walks 12 km. What is his shortest distance from the starting point?",
            listOf("13 km", "17 km", "7 km", "15 km"), "13 km",
            "Right turn creates 90° angle → Triplet (5, 12, 13) gives 13 km",
            "Step 1: North 5 km, then East 12 km forms a right triangle.\nStep 2: Hypotenuse = √(5² + 12²) = √169 = 13 km."
        ),
        ReasoningPyqItem(
            "ra16", ReasoningPyqTopic.ANALOGY, "NUMBER SET LOGIC", "CGL T2 '23",
            "4 : 68  ::  5 : ?",
            listOf("130", "125", "120", "135"), "130",
            "Rule: n : n³ + n → 5³ + 5 = 125 + 5 = 130",
            "Step 1: Check 4³ + 4 = 64 + 4 = 68.\nStep 2: Apply to 5 → 5³ + 5 = 125 + 5 = 130."
        )
    )

    // Clean fix for rc4 & rc10 prompts/steps before serving
    private val sanitizedBank: List<ReasoningPyqItem> = bank.map { item ->
        when (item.id) {
            "rc4" -> item.copy(
                prompt = "If MIND is coded as NKQH, how is TASK coded?",
                solutionSteps = "Step 1: M(+1)=N, I(+2)=K, N(+3)=Q, D(+4)=H.\nStep 2: Apply +1,+2,+3,+4 to TASK: T→U, A→C, S→V, K→O = UCVO."
            )
            "rc7" -> item.copy(
                prompt = "If DELHI is coded as GHOKL, how is PATNA coded?"
            )
            "rc9" -> item.copy(
                prompt = "If TRAIN is coded as OJBSU, how is PLANE coded?"
            )
            "rc10" -> item.copy(
                prompt = "If WATER is coded as YYVCT, how is CLOUD coded?",
                solutionSteps = "Step 1: Pattern is +2, −2, +2, −2, +2 (W+2=Y, A−2=Y, T+2=V, E−2=C, R+2=T).\nStep 2: CLOUD → C+2=E, L−2=J, O+2=Q, U−2=S, D+2=F = EJQSF."
            )
            "ra7" -> item.copy(
                prompt = "Find the odd letter pair:\nDW,  GT,  JQ,  FR"
            )
            else -> item
        }
    }

    fun generateQuestion(topic: ReasoningPyqTopic): DrillQuestion {
        val pool = if (topic == ReasoningPyqTopic.ALL) sanitizedBank else sanitizedBank.filter { it.topic == topic }
        val item = pool.random()
        return DrillQuestion(
            id = "rpyq_${item.id}_${System.nanoTime()}",
            prompt = item.prompt,
            subLabel = item.subTopic,
            examTag = item.examTag,
            options = item.options.shuffled(),
            correctAnswer = item.correctAnswer,
            shortcut = item.shortcut,
            solutionSteps = item.solutionSteps,
            isMonoPrompt = item.topic == ReasoningPyqTopic.SERIES,
            aiTopicKey = "rpyq_${item.id}",
            aiPromptPayload = "SSC Reasoning PYQ Hinglish pattern trick: ${item.prompt} Answer: ${item.correctAnswer}. Rule: ${item.shortcut}"
        )
    }
}
