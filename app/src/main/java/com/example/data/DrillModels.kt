package com.example.data

enum class NavSection(val label: String, val shortLabel: String) {
    HOME("Home", "Home"),
    QUANT("Quant", "Quant"),
    REASONING("Reasoning", "Reason"),
    ENGLISH("English", "English"),
    GA("GA", "GA"),
    FLASHCARDS("Flashcards", "Cards")
}

enum class Subject(val label: String, val tagline: String) {
    QUANT("Quant", "CGL Arithmetic, Geometry & exam-grade math"),
    REASONING("Reasoning", "Series, Coding, Analogy & spatial logic"),
    ENGLISH("English", "Tier-1 & Tier-2 grammar traps & PYQs"),
    GA("General Awareness", "Polity, History, Science & active recall"),
    FLASHCARDS("Flashcards", "Spaced 3D flip decks & quick-skim lists")
}

enum class DrillId(
    val title: String,
    val subtitle: String,
    val subject: Subject,
    val badge: String
) {
    QUANT_PYQ(
        title = "CGL Arithmetic & Geometry PYQs",
        subtitle = "Profit/Loss, T&W, TSD, CI–SI, Ratio & Circle theorems",
        subject = Subject.QUANT,
        badge = "PYQ"
    ),
    CALC_CORE(
        title = "Calculation Core (Exam Grade)",
        subtitle = "Squares 13–40, Cubes 6–25, Tables 13–25 (expandable), Triplets",
        subject = Subject.QUANT,
        badge = "MATH"
    ),
    FRACTION_PERCENT(
        title = "Fraction ↔ % & Successive",
        subtitle = "High-yield SSC fractions (1/7..1/19) & successive traps",
        subject = Subject.QUANT,
        badge = "MATH"
    ),
    ALGEBRA_TRIG(
        title = "Algebra & Trig Identities",
        subtitle = "x ± 1/x powers, a³+b³+c³, Trig table & complements",
        subject = Subject.QUANT,
        badge = "FORM"
    ),
    DIVISIBILITY_BLITZ(
        title = "Divisibility Rules (7–99)",
        subtitle = "5–7 digit checks for 7, 8, 9, 11, 72, 88, 99",
        subject = Subject.QUANT,
        badge = "Y / N"
    ),
    REASONING_PYQ(
        title = "Series, Coding & Analogy PYQs",
        subtitle = "Number Series, Coding-Decoding, Analogy & Odd-One-Out",
        subject = Subject.REASONING,
        badge = "PYQ"
    ),
    ALPHABET_RANK(
        title = "Alphabet Rank & Opposites",
        subtitle = "EJOTY forward, reverse ranks & opposite pairs",
        subject = Subject.REASONING,
        badge = "DRILL"
    ),
    OPEN_DICE(
        title = "Open Dice / Cube Net",
        subtitle = "8 SSC unfolded 2D nets — tap the opposite face",
        subject = Subject.REASONING,
        badge = "VISUAL"
    ),
    ERROR_SPOTTING(
        title = "Error Spotting & Grammar PYQs",
        subtitle = "40 CGL Tier-1/2 traps: Inversion, Conditionals, SVA",
        subject = Subject.ENGLISH,
        badge = "PYQ"
    ),
    PREPOSITION_CLOZE(
        title = "Preposition & Phrasal Cloze",
        subtitle = "50 fixed prepositions & phrasal verb exam traps",
        subject = Subject.ENGLISH,
        badge = "PYQ"
    ),
    VOICE_NARRATION(
        title = "Voice & Narration Verb-Shift",
        subtitle = "45 tense-shift elimination drills for Tier-2 speed",
        subject = Subject.ENGLISH,
        badge = "PYQ"
    ),
    SPELLING_TRAP(
        title = "Spelling Trap Blitz",
        subtitle = "50 classic SSC CGL/CHSL repeat spelling traps",
        subject = Subject.ENGLISH,
        badge = "PYQ"
    ),
    GA_PYQ(
        title = "SSC GA PYQ Rapid-Fire",
        subtitle = "50 repeated Polity, History, Science & Econ PYQs",
        subject = Subject.GA,
        badge = "PYQ"
    ),
    MATCH_PAIR_BOARD(
        title = "5×5 Match-Pair Board",
        subtitle = "Articles, Folk Dances, Rivers, Vitamins (120 pairs)",
        subject = Subject.GA,
        badge = "5×5"
    ),
    HISTORY_CHRONOLOGY(
        title = "Modern History Sorter",
        subtitle = "35 events (1857–1947) in earliest-to-latest order",
        subject = Subject.GA,
        badge = "ORDER"
    ),
    FLASHCARD_DECK(
        title = "Smart 3D Flip Deck",
        subtitle = "Idioms, OWS, Vocab, Static GK + Spaced Mastery",
        subject = Subject.FLASHCARDS,
        badge = "3D FLIP"
    )
}

/**
 * Calm pacing by default: OFF runs a non-punishing upward stopwatch.
 * Optional relaxed countdowns match real SSC Tier-1 / Tier-2 pace.
 */
enum class SpeedTimer(val label: String, val seconds: Int?) {
    OFF("Off", null),
    FIFTEEN_SEC("15s", 15),
    THIRTY_SEC("30s", 30),
    SIXTY_SEC("60s", 60)
}

data class DrillQuestion(
    val id: String,
    val prompt: String,
    val highlightText: String? = null,
    val subLabel: String? = null,
    val examTag: String? = null,
    val options: List<String> = emptyList(),
    val correctAnswer: String,
    val shortcut: String,
    val solutionSteps: String,
    val isMonoPrompt: Boolean = false,
    val isBinary: Boolean = false,
    val supportsKeypad: Boolean = false,
    val aiTopicKey: String = prompt,
    val aiPromptPayload: String = "$prompt -> $correctAnswer ($shortcut)"
)

data class MissedItem(
    val prompt: String,
    val examTag: String? = null,
    val userAnswer: String,
    val correctAnswer: String,
    val shortcut: String,
    val solutionSteps: String,
    val aiKey: String,
    val aiPayload: String
)
