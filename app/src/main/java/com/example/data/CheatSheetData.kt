package com.example.data

data class CheatSheetRow(
    val key: String,
    val value: String
)

data class CheatSheetSection(
    val heading: String,
    val rows: List<CheatSheetRow>
)

data class CheatSheet(
    val title: String,
    val subtitle: String,
    val subject: Subject,
    val sections: List<CheatSheetSection>
)

object CheatSheetData {

    fun forDrill(drillId: DrillId): CheatSheet = when (drillId) {
        DrillId.QUANT_PYQ -> quantPyqSheet
        DrillId.CALC_CORE -> calcCoreSheet
        DrillId.FRACTION_PERCENT -> fractionSheet
        DrillId.ALGEBRA_TRIG -> algebraTrigSheet
        DrillId.DIVISIBILITY_BLITZ -> divisibilitySheet
        DrillId.REASONING_PYQ -> reasoningPyqSheet
        DrillId.ALPHABET_RANK -> alphabetSheet
        DrillId.OPEN_DICE -> openDiceSheet
        DrillId.ERROR_SPOTTING -> errorSpottingSheet
        DrillId.PREPOSITION_CLOZE -> prepositionSheet
        DrillId.VOICE_NARRATION -> voiceNarrationSheet
        DrillId.SPELLING_TRAP -> spellingSheet
        DrillId.GA_PYQ -> gaPyqSheet
        DrillId.MATCH_PAIR_BOARD -> gaMatchSheet
        DrillId.HISTORY_CHRONOLOGY -> historyTimelineSheet
        DrillId.FLASHCARD_DECK -> gaPyqSheet
    }

    fun allSheetsBySubject(subject: Subject): List<CheatSheet> = when (subject) {
        Subject.QUANT -> listOf(quantPyqSheet, calcCoreSheet, fractionSheet, algebraTrigSheet, divisibilitySheet)
        Subject.REASONING -> listOf(reasoningPyqSheet, alphabetSheet, openDiceSheet)
        Subject.ENGLISH -> listOf(errorSpottingSheet, prepositionSheet, voiceNarrationSheet, spellingSheet)
        Subject.GA -> listOf(gaPyqSheet, gaMatchSheet, historyTimelineSheet)
        Subject.FLASHCARDS -> listOf(errorSpottingSheet, gaMatchSheet, historyTimelineSheet)
    }

    private val quantPyqSheet = CheatSheet(
        title = "CGL Arithmetic & Geometry Shortcuts",
        subtitle = "High-frequency exam-hall formulas that save 30s+ per question",
        subject = Subject.QUANT,
        sections = listOf(
            CheatSheetSection(
                "PROFIT, LOSS & CI–SI",
                listOf(
                    CheatSheetRow("CP : MP Golden Ratio", "(100 − D%) : (100 + P%)"),
                    CheatSheetRow("Dishonest Weight", "Profit % = (Error / Weight Given) × 100"),
                    CheatSheetRow("Same SP (+x%, −x%)", "ALWAYS (x² / 100)% LOSS"),
                    CheatSheetRow("Buy A, Get B Free", "Discount % = B / (A + B) × 100"),
                    CheatSheetRow("2-Year CI − SI", "P × (R / 100)²"),
                    CheatSheetRow("3-Year CI − SI", "P(R/100)² × (3 + R/100)  [At 10% = 3.1%]")
                )
            ),
            CheatSheetSection(
                "TIME, WORK & SPEED",
                listOf(
                    CheatSheetRow("Equal Dist Avg Speed", "2xy / (x + y)  [Never (x+y)/2!]"),
                    CheatSheetRow("km/h ↔ m/s", "× 5/18 (to m/s)  |  × 18/5 (to km/h)"),
                    CheatSheetRow("Boat & Stream", "Boat = (D+U)/2  |  Stream = (D−U)/2"),
                    CheatSheetRow("Mixture Replacement", "Final Pure = Initial × (1 − x/V)ⁿ")
                )
            ),
            CheatSheetSection(
                "GEOMETRY & MENSURATION",
                listOf(
                    CheatSheetRow("Incentre ∠BIC", "90° + ∠A/2 (Internal) | 90° − ∠A/2 (Ext)"),
                    CheatSheetRow("Right △ Inradius", "r = (P + B − H)/2  |  Circumradius R = H/2"),
                    CheatSheetRow("Direct Common Tangent", "Touching circles: 2√(R·r)"),
                    CheatSheetRow("Tangent–Secant", "PT² = PA × PB  (AB = PB − PA)"),
                    CheatSheetRow("Cone : Hemi : Cyl", "Volume Ratio = 1 : 2 : 3 (same r, h=r)"),
                    CheatSheetRow("Regular Polygon Sides", "n = 360° / Exterior Angle")
                )
            )
        )
    )

    private val calcCoreSheet = CheatSheet(
        title = "Squares, Cubes & Triplets Reference",
        subtitle = "Memorize these cold for DI, CI, and Trigonometry",
        subject = Subject.QUANT,
        sections = listOf(
            CheatSheetSection(
                "SQUARES (13–30)",
                listOf(
                    CheatSheetRow("13² – 18²", "169,  196,  225,  256,  289,  324"),
                    CheatSheetRow("19² – 24²", "361,  400,  441,  484,  529,  576"),
                    CheatSheetRow("25² – 30²", "625,  676,  729,  784,  841,  900"),
                    CheatSheetRow("31² – 35²", "961, 1024, 1089, 1156, 1225"),
                    CheatSheetRow("36² – 40²", "1296, 1369, 1444, 1521, 1600")
                )
            ),
            CheatSheetSection(
                "CUBES (6–20)",
                listOf(
                    CheatSheetRow("6³ – 10³", "216,  343,  512,  729,  1000"),
                    CheatSheetRow("11³ – 15³", "1331, 1728, 2197, 2744, 3375"),
                    CheatSheetRow("16³ – 20³", "4096, 4913, 5832, 6859, 8000"),
                    CheatSheetRow("21³ – 25³", "9261, 10648, 12167, 13824, 15625")
                )
            ),
            CheatSheetSection(
                "TABLES ANCHORS (13–25)",
                listOf(
                    CheatSheetRow("13× · 14× · 16×", "13×7=91, 13×8=104 | 14×6=84, 14×7=98 | 16×7=112"),
                    CheatSheetRow("17× · 18× · 19×", "17×6=102, 17×8=136 | 18×7=126 | 19×7=133, 19×8=152"),
                    CheatSheetRow("21× · 23× · 24×", "21×8=168 | 23×6=138, 23×7=161 | 24×6=144, 24×7=168"),
                    CheatSheetRow("25× Split Rule", "25 × n = (100 × n) / 4  (Expand >25 in drill filters)")
                )
            ),
            CheatSheetSection(
                "TOP SSC PYTHAGOREAN TRIPLETS",
                listOf(
                    CheatSheetRow("Must-Know Primitives", "(3,4,5) · (5,12,13) · (7,24,25) · (8,15,17)"),
                    CheatSheetRow("Tier-2 Favorites", "(9,40,41) · (11,60,61) · (12,35,37) · (20,21,29)"),
                    CheatSheetRow("Advanced", "(13,84,85) · (16,63,65) · (28,45,53)")
                )
            )
        )
    )

    private val fractionSheet = CheatSheet(
        title = "Fraction ↔ Percentage Table",
        subtitle = "Core Ratio Method conversions for Profit/Loss, CI & DI",
        subject = Subject.QUANT,
        sections = listOf(
            CheatSheetSection(
                "UNIT FRACTIONS (1/6 – 1/19)",
                listOf(
                    CheatSheetRow("1/6  |  1/12", "16.67% (16⅔%)   |   8.33% (8⅓%)"),
                    CheatSheetRow("1/7  |  1/14", "14.28% (14 2/7%) |   7.14%"),
                    CheatSheetRow("1/8  |  1/16", "12.5%            |   6.25%"),
                    CheatSheetRow("1/9  |  1/11", "11.11% (11 1/9%) |   9.09% (9 1/11%)"),
                    CheatSheetRow("1/13 |  1/15", "7.69%            |   6.67%"),
                    CheatSheetRow("1/17 | 1/18 | 1/19", "5.88%   |   5.55%   |   5.26%")
                )
            ),
            CheatSheetSection(
                "DERIVED SSC FAVORITES",
                listOf(
                    CheatSheetRow("Eighths", "3/8 = 37.5%  ·  5/8 = 62.5%  ·  7/8 = 87.5%"),
                    CheatSheetRow("Sevenths", "2/7 = 28.57% · 3/7 = 42.85% · 4/7 = 57.14%"),
                    CheatSheetRow("Ninths / Sixths", "4/9 = 44.44% · 5/9 = 55.55% · 5/6 = 83.33%"),
                    CheatSheetRow("Successive % Formula", "Net % = a + b + (a × b) / 100")
                )
            )
        )
    )

    private val algebraTrigSheet = CheatSheet(
        title = "Algebra & Trig Identity Sheet",
        subtitle = "Instant mental jumps for x ± 1/x & Trig values",
        subject = Subject.QUANT,
        sections = listOf(
            CheatSheetSection(
                "ALGEBRA x ± 1/x LADDER",
                listOf(
                    CheatSheetRow("x + 1/x = k → x² + 1/x²", "k² − 2"),
                    CheatSheetRow("x − 1/x = k → x² + 1/x²", "k² + 2"),
                    CheatSheetRow("x + 1/x = k → x³ + 1/x³", "k³ − 3k"),
                    CheatSheetRow("x − 1/x = k → x³ − 1/x³", "k³ + 3k"),
                    CheatSheetRow("x + 1/x = 2 (or −2)", "x = 1 (or −1) always!"),
                    CheatSheetRow("If a + b + c = 0", "a³ + b³ + c³ = 3abc")
                )
            ),
            CheatSheetSection(
                "TRIGONOMETRY SHORTCUTS",
                listOf(
                    CheatSheetRow("sin(0,30,45,60,90°)", "0,  1/2,  1/√2,  √3/2,  1  (cos reverses!)"),
                    CheatSheetRow("tan(0,30,45,60,90°)", "0,  1/√3,  1,  √3,  ∞"),
                    CheatSheetRow("A + B = 90°", "sin²A + sin²B = 1  |  tanA·tanB = 1"),
                    CheatSheetRow("sec θ + tan θ = k", "sec θ − tan θ = 1/k"),
                    CheatSheetRow("Max of a·sin + b·cos", "√(a² + b²)  |  Min of a·tan² + b·cot² = 2√(ab)")
                )
            )
        )
    )

    private val divisibilitySheet = CheatSheet(
        title = "Divisibility Rules (7 to 99)",
        subtitle = "Coprime factor splitting for SSC Number System",
        subject = Subject.QUANT,
        sections = listOf(
            CheatSheetSection(
                "CORE DIVISORS",
                listOf(
                    CheatSheetRow("÷ 8", "Last 3 digits ÷ 8 (if 3rd-last digit is even, just last 2!)"),
                    CheatSheetRow("÷ 9", "Sum of digits ÷ 9 (cast out 9s fast)"),
                    CheatSheetRow("÷ 11", "|(Sum of Odd pos) − (Sum of Even pos)| = 0 or 11×"),
                    CheatSheetRow("÷ 7", "Split into 3-digit blocks from right; |Left − Right| ÷ 7")
                )
            ),
            CheatSheetSection(
                "COMPOSITE SSC FAVORITES",
                listOf(
                    CheatSheetRow("÷ 72", "Must pass BOTH ÷ 8 (last 3 digits) AND ÷ 9 (digit sum)"),
                    CheatSheetRow("÷ 88", "Must pass BOTH ÷ 8 (last 3 digits) AND ÷ 11 (alt diff)"),
                    CheatSheetRow("÷ 99", "Must pass BOTH ÷ 9 (digit sum) AND ÷ 11 (alt diff)")
                )
            )
        )
    )

    private val reasoningPyqSheet = CheatSheet(
        title = "Reasoning Pattern Decoder",
        subtitle = "Fastest 4-step checklist for Series, Coding & Clocks",
        subject = Subject.REASONING,
        sections = listOf(
            CheatSheetSection(
                "NUMBER SERIES CHECKLIST",
                listOf(
                    CheatSheetRow("Slow growth", "Check 1st Difference → then 2nd Difference"),
                    CheatSheetRow("Fast jump", "Check ×2±k, ×3±k, or Squares/Cubes (n²±n, n³±1, n³−n²)"),
                    CheatSheetRow("Drop then rise (8,4,4,6)", "Classic ×0.5, ×1, ×1.5, ×2, ×2.5 pattern!"),
                    CheatSheetRow("Prime Trap", "Watch for 2,3,5,7,11,13,17,19 (9 & 15 are composite!)")
                )
            ),
            CheatSheetSection(
                "CLOCKS, CALENDARS & RANKING",
                listOf(
                    CheatSheetRow("Clock Angle", "|30H − 5.5M|  (Reflex = 360° − Acute)"),
                    CheatSheetRow("Mirror Time", "11:60 − Given Time  (or 23:60 for 12:xx)"),
                    CheatSheetRow("Row Total", "Total = Left + Right − 1"),
                    CheatSheetRow("Leap Year Odd Days", "Normal year = +1 day | Crossing Feb 29 = +2 days")
                )
            )
        )
    )

    private val alphabetSheet = CheatSheet(
        title = "EJOTY & Opposite Pairs",
        subtitle = "Instant letter ranks without counting on fingers",
        subject = Subject.REASONING,
        sections = listOf(
            CheatSheetSection(
                "ANCHOR POINTS",
                listOf(
                    CheatSheetRow("EJOTY (5×)", "E=5 · J=10 · O=15 · T=20 · Y=25"),
                    CheatSheetRow("CFILORUX (3×)", "C=3 · F=6 · I=9 · L=12 · O=15 · R=18 · U=21 · X=24"),
                    CheatSheetRow("Reverse Rank", "27 − Forward Rank  (equals Opposite letter's forward rank!)")
                )
            ),
            CheatSheetSection(
                "ALL 13 OPPOSITE PAIRS (SUM = 27)",
                listOf(
                    CheatSheetRow("A–Z · B–Y · C–X · D–W", "A-to-Z · BYe · CruX · DeW"),
                    CheatSheetRow("E–V · F–U · G–T · H–S", "EVening · FUll · G.T. Road · High School"),
                    CheatSheetRow("I–R · J–Q · K–P · L–O · M–N", "Indian Railways · Jungle Queen · KanPur · LOve · MaN")
                )
            )
        )
    )

    private val openDiceSheet = CheatSheet(
        title = "Open Dice Folding Rules",
        subtitle = "Spot opposite faces on any unfolded 2D cube net in 2 seconds",
        subject = Subject.REASONING,
        sections = listOf(
            CheatSheetSection(
                "3 UNIVERSAL NET RULES",
                listOf(
                    CheatSheetRow("1. Alternate Rule", "In any straight row/column of 3+ squares, skip 1 cell → Opposite!"),
                    CheatSheetRow("2. Flap Rule (1-4-1)", "In a 1-4-1 net, the two single flaps on opposite sides are ALWAYS opposite."),
                    CheatSheetRow("3. Z-Rule (Stairs)", "For 2-2-2 or 2-3-1 nets, trace a 'Z' shape — its two end squares are ALWAYS opposite!")
                )
            ),
            CheatSheetSection(
                "EXAM ELIMINATION TIP",
                listOf(
                    CheatSheetRow("Adjacent ≠ Opposite", "Two opposite faces can NEVER share an edge or corner in a folded 3D dice view.")
                )
            )
        )
    )

    private val errorSpottingSheet = CheatSheet(
        title = "Top 15 SSC CGL Grammar Rules",
        subtitle = "90% of Tier-1 & Tier-2 Error Spotting comes from these exact traps",
        subject = Subject.ENGLISH,
        sections = listOf(
            CheatSheetSection(
                "CONJUNCTION & INVERSION TRAPS",
                listOf(
                    CheatSheetRow("Hardly / Scarcely", "Takes WHEN + Inversion (Hardly had he... when)"),
                    CheatSheetRow("No sooner", "Takes THAN + Inversion (No sooner did he... than)"),
                    CheatSheetRow("Lest", "Takes SHOULD + NO 'not' (lest you should fail)"),
                    CheatSheetRow("Unless / Until", "Never add 'not' inside their clause"),
                    CheatSheetRow("Both ... and", "Never pair 'both' with 'as well as'")
                )
            ),
            CheatSheetSection(
                "SUBJECT-VERB & CONDITIONALS",
                listOf(
                    CheatSheetRow("Along with / As well as", "Verb matches the FIRST subject"),
                    CheatSheetRow("Neither...nor / Either...or", "Verb matches the NEAREST subject"),
                    CheatSheetRow("One of the / Each of", "+ PLURAL Noun + SINGULAR Verb"),
                    CheatSheetRow("The number vs A number", "'The number of' = Singular | 'A number of' = Plural"),
                    CheatSheetRow("Type-3 Conditional", "If + had + V3, would have + V3 (NEVER 'would have' in If!)"),
                    CheatSheetRow("It is high time", "Always followed by Simple Past (V2)")
                )
            ),
            CheatSheetSection(
                "GERUNDS & PREPOSITIONS",
                listOf(
                    CheatSheetRow("Always + V-ing", "Look forward to, With a view to, Be used to, Accustomed to"),
                    CheatSheetRow("Always + TO (not than)", "Prefer, Senior, Junior, Superior, Inferior, Elder"),
                    CheatSheetRow("NO Preposition (Active)", "Despite, Comprise, Discuss, Describe, Order, Emphasize")
                )
            )
        )
    )

    private val prepositionSheet = CheatSheet(
        title = "High-Yield Fixed Prepositions",
        subtitle = "Classic SSC confusable pairs & phrasal verbs",
        subject = Subject.ENGLISH,
        sections = listOf(
            CheatSheetSection(
                "CONFUSABLE PAIRS",
                listOf(
                    CheatSheetRow("Die OF vs Die FROM", "Disease (of malaria)  |  External cause (from overwork)"),
                    CheatSheetRow("Deal IN vs Deal WITH", "Trade goods (in silk)  |  Handle people/issues (with)"),
                    CheatSheetRow("Part WITH vs Part FROM", "A thing (with house)  |  A person (from friend)"),
                    CheatSheetRow("Charged WITH vs Accused OF", "Charged WITH crime  |  Accused OF crime"),
                    CheatSheetRow("Cope WITH (not up with)", "Congratulate ON (not for)  |  Abstain / Refrain FROM")
                )
            ),
            CheatSheetSection(
                "TOP PHRASAL VERBS",
                listOf(
                    CheatSheetRow("Call OFF", "Cancel  |  Put OFF = Postpone  |  Put OUT = Extinguish"),
                    CheatSheetRow("Put UP with", "Tolerate  |  Give IN = Surrender  |  Give WAY = Collapse"),
                    CheatSheetRow("Look INTO / DOWN upon", "Investigate  |  Despise  |  Take AFTER = Resemble")
                )
            )
        )
    )

    private val voiceNarrationSheet = CheatSheet(
        title = "Voice & Narration Shift Matrix",
        subtitle = "Eliminate 3 wrong options in 5 seconds by checking ONLY the verb",
        subject = Subject.ENGLISH,
        sections = listOf(
            CheatSheetSection(
                "ACTIVE → PASSIVE (NO TENSE CHANGE!)",
                listOf(
                    CheatSheetRow("V1 / V5 →", "is / am / are + V3"),
                    CheatSheetRow("V2 →", "was / were + V3"),
                    CheatSheetRow("is/was + V-ing →", "is/was + BEING + V3"),
                    CheatSheetRow("has/have/had + V3 →", "has/have/had + BEEN + V3"),
                    CheatSheetRow("Modal + V1 →", "Modal + BE + V3"),
                    CheatSheetRow("No 'by' Traps", "Known TO · Surprised AT · Filled WITH · Married TO")
                )
            ),
            CheatSheetSection(
                "DIRECT → INDIRECT (BACKSHIFT 1 TENSE)",
                listOf(
                    CheatSheetRow("V1 → V2 → had + V3", "Present → Past → Past Perfect"),
                    CheatSheetRow("is/am/are → was/were", "was/were + V-ing → had been + V-ing"),
                    CheatSheetRow("Modals", "will→would · can→could · may→might · must→had to"),
                    CheatSheetRow("NO Backshift When", "Universal truth OR Reporting verb is Present ('says')")
                )
            )
        )
    )

    private val spellingSheet = CheatSheet(
        title = "Most Repeated SSC Spelling Traps",
        subtitle = "Double-letter & vowel-order checkpoints",
        subject = Subject.ENGLISH,
        sections = listOf(
            CheatSheetSection(
                "DOUBLE-LETTER CLASSICS",
                listOf(
                    CheatSheetRow("Double + Double", "AcCoMMoDation · MiLLeNNium · EmbaRRaSSment · OccuRRence"),
                    CheatSheetRow("Triple Double", "CoMMiTTee (2 m, 2 t, 2 e)"),
                    CheatSheetRow("Single + Double Trap", "VaCuuM (1c, 2u) · DiLeMMa (1l, 2m) · ExaGGeRate (2g, 1r)")
                )
            ),
            CheatSheetSection(
                "VOWEL & SUFFIX TRAPS",
                listOf(
                    CheatSheetRow("-ence vs -ance", "MaintENance · PerseverANce · SuperintenDEnt · OccurrENce"),
                    CheatSheetRow("Silent / Weird", "Bu-reau-cracy · Lie-u-ten-ant · Sacr-I-legious · Mis-chiev-ous"),
                    CheatSheetRow("Pronunciation Trap", "Pro-NUN-ciation (NO 'o'!) · Sep-A-RAT-e · Ce-me-te-ry (3 e's)")
                )
            )
        )
    )

    private val gaPyqSheet = CheatSheet(
        title = "High-Yield GA Quick Revision",
        subtitle = "Most repeated Polity, Science, History & Econ anchors",
        subject = Subject.GA,
        sections = listOf(
            CheatSheetSection(
                "MUST-KNOW AMENDMENTS & ARTICLES",
                listOf(
                    CheatSheetRow("42nd (1976) / 44th (1978)", "42nd: S-S-I + 10 Duties | 44th: Property→300A, Art 20&21 locked"),
                    CheatSheetRow("52nd / 61st / 73rd / 86th", "52nd: 10th Sch | 61st: 18yr vote | 73rd: Panchayat | 86th: RTE 21A"),
                    CheatSheetRow("101st / 103rd / 106th", "101st: GST | 103rd: 10% EWS | 106th: 33% Women's Reservation")
                )
            ),
            CheatSheetSection(
                "SCIENCE FORMULAS & ALLOYS",
                listOf(
                    CheatSheetRow("Sodas & Plaster", "Baking NaHCO₃ · Washing Na₂CO₃·10H₂O · PoP CaSO₄·½H₂O"),
                    CheatSheetRow("Alloys", "Brass = Cu+Zn · Bronze = Cu+Sn · Solder = Pb+Sn"),
                    CheatSheetRow("Acids", "Ant = Methanoic · Vinegar = Acetic · Tomato = Oxalic · Curd = Lactic")
                )
            ),
            CheatSheetSection(
                "ECONOMICS & CENSUS 2011",
                listOf(
                    CheatSheetRow("FYP Models", "1st: Harrod-Domar (Agri) | 2nd: Mahalanobis (Heavy Industry)"),
                    CheatSheetRow("Census 2011", "Lit 74.04% (KL/BR) · Sex Ratio 943 (KL/HR) · Density 382 (BR/AR)")
                )
            )
        )
    )

    private val gaMatchSheet = CheatSheet(
        title = "Articles, Dances, Rivers & Vitamins",
        subtitle = "Scan key pairs before running the 5×5 board",
        subject = Subject.GA,
        sections = listOf(
            CheatSheetSection(
                "KEY ARTICLES",
                listOf(
                    CheatSheetRow("14 / 17 / 21A / 32", "Equality · Untouchability · RTE (6–14) · Writs"),
                    CheatSheetRow("40 / 44 / 51A / 76", "Panchayat · UCC · Duties · Attorney General"),
                    CheatSheetRow("108 / 110 / 123 / 148", "Joint Sitting · Money Bill · Ordinance · CAG"),
                    CheatSheetRow("226 / 280 / 324 / 368", "HC Writs · Finance Comm · ECI · Amendment")
                )
            ),
            CheatSheetSection(
                "VITAMINS & DEFICIENCIES",
                listOf(
                    CheatSheetRow("A / B1 / B3 / B12", "Night Blindness · Beriberi · Pellagra (3Ds) · Pernicious Anemia"),
                    CheatSheetRow("C / D / E / K", "Scurvy · Rickets/Osteomalacia · Infertility · No Clotting"),
                    CheatSheetRow("Fat vs Water Soluble", "Fat: A, D, E, K  |  Water: B-complex & C")
                )
            )
        )
    )

    private val historyTimelineSheet = CheatSheet(
        title = "Modern History Timeline (1857–1947)",
        subtitle = "Anchor milestones for Chronology Sorter & History PYQs",
        subject = Subject.GA,
        sections = listOf(
            CheatSheetSection(
                "1857 – 1919 (PRE-GANDHIAN TO ROWLATT)",
                listOf(
                    CheatSheetRow("1857 · 1885", "Revolt of 1857  ·  INC Founded (A.O. Hume)"),
                    CheatSheetRow("1905 · 1906 · 1907", "Bengal Partition · Muslim League · Surat Split"),
                    CheatSheetRow("1909 · 1911 · 1915", "Morley-Minto · Capital→Delhi · Gandhi Returns (Jan 9)"),
                    CheatSheetRow("1916 · 1917 · 1918 · 1919", "Lucknow Pact · Champaran · Kheda · Rowlatt & Jallianwala")
                )
            ),
            CheatSheetSection(
                "1920 – 1947 (MASS MOVEMENTS TO FREEDOM)",
                listOf(
                    CheatSheetRow("1920 · 1922 · 1923 · 1924", "Non-Cooperation · Chauri Chaura · Swaraj Party · Belgaum"),
                    CheatSheetRow("1925 · 1928 · 1929", "Kakori · Simon Commission · Lahore (Purna Swaraj)"),
                    CheatSheetRow("1930 · 1931 · 1932 · 1935", "Dandi March · Gandhi-Irwin · Poona Pact · GoI Act 1935"),
                    CheatSheetRow("1940 · 1942 · 1945 · 1946 · 1947", "Aug Offer · Cripps & Quit India · Wavell · Cabinet Mission · Mountbatten")
                )
            )
        )
    )
}
