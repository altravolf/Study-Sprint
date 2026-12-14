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
    QUANT("Quant", "Zero-latency algorithmic math drills"),
    REASONING("Reasoning", "Instant spatial & letter reflexes"),
    ENGLISH("English", "High-yield SSC PYQ trap banks"),
    GA("General Awareness", "Active matching & chronology"),
    FLASHCARDS("Flashcards", "Rapid-fire 3D recall decks")
}

enum class DrillId(
    val title: String,
    val subtitle: String,
    val subject: Subject,
    val badge: String
) {
    CALC_CORE(
        title = "Calculation Core",
        subtitle = "Squares 1–40, Cubes 1–25, Tables 12–29, Triplets",
        subject = Subject.QUANT,
        badge = "ALGO"
    ),
    FRACTION_PERCENT(
        title = "Fraction ↔ % Sprint",
        subtitle = "SSC fractions & successive % changes",
        subject = Subject.QUANT,
        badge = "ALGO"
    ),
    ALGEBRA_TRIG(
        title = "Algebra & Trig Reflexes",
        subtitle = "x ± 1/x identities & standard trig table",
        subject = Subject.QUANT,
        badge = "ALGO"
    ),
    DIVISIBILITY_BLITZ(
        title = "Divisibility Blitz",
        subtitle = "5–7 digit YES/NO checks for 7, 8, 9, 11, 72, 88",
        subject = Subject.QUANT,
        badge = "Y / N"
    ),
    ALPHABET_RANK(
        title = "Alphabet Rank & Opposites",
        subtitle = "Forward, Reverse, Opposite Pairs & Mixed",
        subject = Subject.REASONING,
        badge = "ALGO"
    ),
    OPEN_DICE(
        title = "Open Dice / Cube Net",
        subtitle = "8 SSC unfolded 2D nets — tap the opposite face",
        subject = Subject.REASONING,
        badge = "VISUAL"
    ),
    SPELLING_TRAP(
        title = "Spelling Trap Blitz",
        subtitle = "50 classic SSC CGL/CHSL repeat traps",
        subject = Subject.ENGLISH,
        badge = "PYQ"
    ),
    PREPOSITION_CLOZE(
        title = "Preposition & Phrasal Cloze",
        subtitle = "50 fixed prepositions & phrasal verb fills",
        subject = Subject.ENGLISH,
        badge = "PYQ"
    ),
    VOICE_NARRATION(
        title = "Voice & Narration Shift",
        subtitle = "45 verb/tense conversion elimination drills",
        subject = Subject.ENGLISH,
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
        title = "High-Yield Flip Deck",
        subtitle = "Idioms, OWS, Vocab, Static GK + JSON Import",
        subject = Subject.FLASHCARDS,
        badge = "3D FLIP"
    )
}

enum class SpeedTimer(val label: String, val seconds: Int?) {
    THREE_SEC("3s", 3),
    FIVE_SEC("5s", 5),
    OFF("Off", null)
}

data class DrillQuestion(
    val id: String,
    val prompt: String,
    val highlightText: String? = null,
    val subLabel: String? = null,
    val options: List<String> = emptyList(),
    val correctAnswer: String,
    val explanation: String,
    val isMonoPrompt: Boolean = false,
    val isBinary: Boolean = false,
    val supportsKeypad: Boolean = false,
    val aiTopicKey: String = prompt,
    val aiPromptPayload: String = "$prompt -> $correctAnswer ($explanation)"
)

data class MissedItem(
    val prompt: String,
    val userAnswer: String,
    val correctAnswer: String,
    val explanation: String,
    val aiKey: String,
    val aiPayload: String
)
