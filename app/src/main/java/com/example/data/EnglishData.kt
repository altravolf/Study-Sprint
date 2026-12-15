package com.example.data

enum class SpellingMode(val label: String) {
    FIND_CORRECT("Find Correct"),
    FIND_MISSPELT("Find Mis-spelt")
}

data class SpellingItem(
    val correct: String,
    val wrong: List<String>,
    val note: String
)

data class ClozeItem(
    val sentence: String,
    val answer: String,
    val distractors: List<String>,
    val rule: String,
    val examTag: String = "CGL PYQ"
)

data class VoiceNarrationItem(
    val type: String,
    val sentenceBefore: String,
    val highlightedVerb: String,
    val sentenceAfter: String,
    val correctShift: String,
    val distractors: List<String>,
    val rule: String,
    val examTag: String = "CGL T2"
)

data class ErrorSpottingItem(
    val id: String,
    val ruleTopic: String,
    val examTag: String,
    val sentence: String,
    val highlightSegment: String,
    val options: List<String>,
    val correctAnswer: String,
    val shortcut: String,
    val solutionSteps: String
)

object EnglishData {

    // 40 authentic SSC CGL Tier-1 & Tier-2 Error Spotting / Sentence Improvement PYQs
    val errorSpottingBank: List<ErrorSpottingItem> = listOf(
        ErrorSpottingItem(
            "es1", "CORRELATIVE CONJUNCTION", "CGL T1 '23",
            "Scarcely had the train arrived at the station THAN the passengers rushed in.",
            "THAN",
            listOf("when", "then", "that", "No improvement"),
            "when",
            "Hardly / Scarcely ALWAYS pairs with WHEN (never 'than')",
            "Step 1: Spot 'Scarcely had' at the start of the sentence.\nStep 2: Correlative rule: Hardly/Scarcely ... WHEN; No sooner ... THAN.\nStep 3: Replace 'than' with 'when'."
        ),
        ErrorSpottingItem(
            "es2", "INVERSION RULE", "CGL T2 '23",
            "No sooner THE MINISTER ARRIVED than the protesters raised slogans.",
            "THE MINISTER ARRIVED",
            listOf("did the minister arrive", "had the minister arrive", "the minister had arrived", "No improvement"),
            "did the minister arrive",
            "No sooner + Auxiliary BEFORE Subject (did + V1 or had + V3)",
            "Step 1: Negative adverbs at the start ('No sooner', 'Hardly', 'Seldom') trigger inversion.\nStep 2: Use 'did + subject + V1' → 'did the minister arrive'."
        ),
        ErrorSpottingItem(
            "es3", "LEST ... SHOULD", "CGL T1 '22",
            "Walk carefully on the wet floor lest you MAY NOT fall.",
            "MAY NOT",
            listOf("should", "will not", "might", "No improvement"),
            "should",
            "Lest ALWAYS takes SHOULD and NEVER takes 'not' (lest is already negative!)",
            "Step 1: 'Lest' means 'for fear that... not'.\nStep 2: Remove 'not' and pair exclusively with modal 'should' → 'lest you should fall'."
        ),
        ErrorSpottingItem(
            "es4", "TYPE-3 CONDITIONAL", "CGL T2 '23",
            "If he WOULD HAVE WORKED harder, he would have cleared Tier-2.",
            "WOULD HAVE WORKED",
            listOf("had worked", "worked", "has worked", "No improvement"),
            "had worked",
            "NEVER put 'would have' inside the IF-clause! Pattern: If + had + V3, would have + V3",
            "Step 1: Main clause has 'would have cleared' (Type-3 past unreal conditional).\nStep 2: The If-clause must take Past Perfect: 'If he had worked'."
        ),
        ErrorSpottingItem(
            "es5", "SUBJECT-VERB AGREEMENT", "CGL T1 '24",
            "The captain, along with his eleven players, WERE felicitated by the board.",
            "WERE",
            listOf("was", "have been", "are", "No improvement"),
            "was",
            "With 'along with / as well as / together with', verb agrees with the FIRST subject!",
            "Step 1: Ignore the parenthetical phrase 'along with his eleven players'.\nStep 2: Main subject is singular 'The captain' → singular verb 'was'."
        ),
        ErrorSpottingItem(
            "es6", "EITHER...OR PROXIMITY", "CGL T1 '23",
            "Neither the manager nor the employees WAS willing to sign the memo.",
            "WAS",
            listOf("were", "has been", "is", "No improvement"),
            "were",
            "Neither...nor / Either...or → Verb agrees with the NEAREST subject ('employees')",
            "Step 1: Identify the subject closest to the verb: 'the employees' (plural).\nStep 2: Change singular 'was' to plural 'were'."
        ),
        ErrorSpottingItem(
            "es7", "ONE OF THE + PLURAL", "CGL T1 '23",
            "One of my close FRIEND has been selected as an Income Tax Inspector.",
            "FRIEND",
            listOf("friends", "friend's", "friendly", "No improvement"),
            "friends",
            "One of the + PLURAL Noun + SINGULAR Verb (always!)",
            "Step 1: 'One of' selects 1 item out of many, so the noun must be plural ('friends').\nStep 2: The verb remains singular ('has been') because the subject is 'One'."
        ),
        ErrorSpottingItem(
            "es8", "IT IS HIGH TIME", "CGL T2 '22",
            "It is high time that we START revising our mock test mistakes.",
            "START",
            listOf("started", "have started", "will start", "No improvement"),
            "started",
            "'It is high time / It is time' + Subject ALWAYS takes Simple Past (V2)!",
            "Step 1: Fixed SSC CGL rule: 'It is high time + Subject + V2'.\nStep 2: Replace 'start' with 'started'."
        ),
        ErrorSpottingItem(
            "es9", "UNCOUNTABLE NOUN TRAP", "CHSL '23",
            "The detective gathered several valuable INFORMATIONS about the racket.",
            "INFORMATIONS",
            listOf("pieces of information", "an information", "many informations", "No improvement"),
            "pieces of information",
            "Information, Advice, Furniture, Luggage, Scenery have NO plural '-s'",
            "Step 1: 'Information' is strictly uncountable in SSC grammar.\nStep 2: Use 'pieces of information' (or 'valuable information')."
        ),
        ErrorSpottingItem(
            "es10", "UNLESS + NO NOT", "CGL T1 '23",
            "Unless you DO NOT submit the fee, your admit card will not be issued.",
            "DO NOT submit",
            listOf("submit", "did not submit", "will submit", "No improvement"),
            "submit",
            "Unless / Until already mean 'if not' — NEVER add 'not' in their clause!",
            "Step 1: Double negative error: 'Unless you do not'.\nStep 2: Remove 'do not' → 'Unless you submit'."
        ),
        ErrorSpottingItem(
            "es11", "COMPARISON PARALLELISM", "CGL T2 '23",
            "The climate of Shimla is much cooler than DELHI.",
            "DELHI",
            listOf("that of Delhi", "those of Delhi", "Delhi's one", "No improvement"),
            "that of Delhi",
            "Compare apples to apples: Climate vs Climate → use 'that of' (singular) / 'those of' (plural)",
            "Step 1: The original compares 'climate' directly with the city 'Delhi'.\nStep 2: Since 'climate' is singular, use 'that of Delhi'."
        ),
        ErrorSpottingItem(
            "es12", "THE NUMBER VS A NUMBER", "CGL T1 '24",
            "The number of candidates appearing for SSC CGL HAVE increased sharply.",
            "HAVE",
            listOf("has", "were", "are", "No improvement"),
            "has",
            "'THE number of' = SINGULAR verb | 'A number of' = PLURAL verb",
            "Step 1: 'The number of' refers to one specific count → Singular verb 'has'.\nStep 2: Contrast: 'A number of candidates HAVE applied' (many)."
        ),
        ErrorSpottingItem(
            "es13", "SUPERFLUOUS REDUNDANCY", "CHSL '24",
            "Please RETURN BACK the library books before Friday evening.",
            "RETURN BACK",
            listOf("return", "return again", "give return", "No improvement"),
            "return",
            "Return = come/give BACK → 'return back' is a classic SSC redundancy trap!",
            "Step 1: Avoid tautologies: return back, revert back, repeat again, cousin brother, final conclusion.\nStep 2: Use simply 'return'."
        ),
        ErrorSpottingItem(
            "es14", "PREFER / SENIOR + TO", "CGL T1 '23",
            "My colleague prefers working late nights THAN waking up early.",
            "THAN",
            listOf("to", "over", "from", "No improvement"),
            "to",
            "Prefer, Senior, Junior, Superior, Inferior, Prior ALWAYS take TO (never 'than')",
            "Step 1: Latin comparatives & 'prefer' pair with preposition 'to'.\nStep 2: Replace 'than' with 'to' (both verbs stay gerunds: working ... to waking)."
        ),
        ErrorSpottingItem(
            "es15", "USED TO + GERUND", "CGL T2 '23",
            "After six months in Delhi, she is used to TRAVEL by the metro.",
            "TRAVEL",
            listOf("travelling", "travelled", "have travelled", "No improvement"),
            "travelling",
            "be/get + used to + V-ing (gerund) | Subject + used to + V1 (past habit)",
            "Step 1: Here 'is' precedes 'used to', so 'to' is a preposition taking a gerund.\nStep 2: Change 'travel' to 'travelling'."
        ),
        ErrorSpottingItem(
            "es16", "LOOK FORWARD TO + V-ING", "CGL T1 '23",
            "We look forward to MEET the newly appointed commissioner tomorrow.",
            "MEET",
            listOf("meeting", "met", "have met", "No improvement"),
            "meeting",
            "Look forward to / With a view to / Addicted to / Accustomed to ALWAYS take V-ing!",
            "Step 1: In these fixed phrases, 'to' is a preposition, not an infinitive marker.\nStep 2: Follow it with gerund 'meeting'."
        ),
        ErrorSpottingItem(
            "es17", "MANY A + SINGULAR", "CGL T2 '22",
            "Many a student HAVE failed to read the negative-marking notice.",
            "HAVE",
            listOf("has", "were", "are", "No improvement"),
            "has",
            "'Many a' + SINGULAR Noun + SINGULAR Verb (always!)",
            "Step 1: Though plural in meaning, 'many a' is grammatically singular.\nStep 2: Use singular verb 'has'."
        ),
        ErrorSpottingItem(
            "es18", "SINCE VS FOR", "CHSL '23",
            "He has been preparing for civil services SINCE five years.",
            "SINCE",
            listOf("for", "from", "during", "No improvement"),
            "for",
            "FOR = duration (5 years, 2 hours) | SINCE = starting point (2021, Monday)",
            "Step 1: 'five years' is a period/duration of time, not a calendar starting point.\nStep 2: Replace 'since' with 'for'."
        ),
        ErrorSpottingItem(
            "es19", "SUBJUNCTIVE WISH", "CGL T1 '23",
            "I wish I WAS the Chief Election Commissioner for a day.",
            "WAS",
            listOf("were", "am", "have been", "No improvement"),
            "were",
            "Unreal wishes ('I wish', 'If only', 'as if') ALWAYS use WERE for all subjects!",
            "Step 1: Hypothetical / contrary-to-fact wish requires subjunctive 'were'.\nStep 2: Replace 'was' with 'were'."
        ),
        ErrorSpottingItem(
            "es20", "DOUBLE COMPARATIVE", "CPO '23",
            "This mock test is MORE EASIER than the one we took yesterday.",
            "MORE EASIER",
            listOf("easier", "much more easier", "most easy", "No improvement"),
            "easier",
            "Never stack 'more' + '-er' comparative together!",
            "Step 1: 'Easier' is already in comparative degree.\nStep 2: Remove 'more' → simply 'easier' (or 'much easier')."
        ),
        ErrorSpottingItem(
            "es21", "EACH / EVERY + SINGULAR", "CGL T1 '23",
            "Each of the shortlisted candidates WERE given a separate roll number.",
            "WERE",
            listOf("was", "have been", "are", "No improvement"),
            "was",
            "Each / Everyone / Either / Neither of + Plural Noun + SINGULAR Verb!",
            "Step 1: Subject is 'Each' (singular), not 'candidates'.\nStep 2: Use singular verb 'was'."
        ),
        ErrorSpottingItem(
            "es22", "PRONOUN AFTER PREPOSITION", "CGL T2 '23",
            "Between you and I, the cut-off this year will cross 150.",
            "you and I",
            listOf("you and me", "I and you", "myself and you", "No improvement"),
            "you and me",
            "Prepositions ('between', 'except', 'let', 'like') ALWAYS take OBJECTIVE case (me, him, her, us)!",
            "Step 1: 'Between' is a preposition → requires object pronoun.\nStep 2: Change 'I' to 'me' → 'Between you and me'."
        ),
        ErrorSpottingItem(
            "es23", "FEW VS A FEW", "CGL T1 '24",
            "The lecture was cancelled because A FEW students attended, practically none.",
            "A FEW",
            listOf("few", "the few", "little", "No improvement"),
            "few",
            "FEW = almost none (negative) | A FEW = some (positive) | THE FEW = all that exist",
            "Step 1: Context says 'cancelled... practically none' → negative sense.\nStep 2: Use bare 'few' (not 'a few')."
        ),
        ErrorSpottingItem(
            "es24", "BOTH ... AND", "CHSL '23",
            "She is both intelligent AS WELL AS hardworking.",
            "AS WELL AS",
            listOf("and", "along with", "also", "No improvement"),
            "and",
            "Correlative pair: BOTH ALWAYS pairs with AND (never 'as well as')",
            "Step 1: Spot 'both' before 'intelligent'.\nStep 2: Replace 'as well as' with 'and'."
        ),
        ErrorSpottingItem(
            "es25", "WHO VS WHOM", "CGL T2 '23",
            "The officer WHOM we thought was transferred is still in charge.",
            "WHOM",
            listOf("who", "which", "whose", "No improvement"),
            "who",
            "Skip parenthetical 'we thought': '___ was transferred' needs a SUBJECT → WHO!",
            "Step 1: Mentally drop 'we thought'.\nStep 2: Test 'he/him': 'HE was transferred' → Subject pronoun 'who'."
        ),
        ErrorSpottingItem(
            "es26", "DESPITE (NO 'OF')", "CGL T1 '23",
            "DESPITE OF heavy rain, the candidates reached the exam centre on time.",
            "DESPITE OF",
            listOf("Despite", "In spite", "Although of", "No improvement"),
            "Despite",
            "DESPITE = IN SPITE OF → NEVER write 'despite of'!",
            "Step 1: 'Despite' never takes 'of'.\nStep 2: Use either 'Despite heavy rain' or 'In spite of heavy rain'."
        ),
        ErrorSpottingItem(
            "es27", "COMPRISE (NO 'OF' ACTIVE)", "CGL T2 '22",
            "The Tier-1 question paper COMPRISES OF four equal sections.",
            "COMPRISES OF",
            listOf("comprises", "consists", "is comprising of", "No improvement"),
            "comprises",
            "Active voice: COMPRISE = CONSIST OF (never 'comprise of'!)",
            "Step 1: In active voice, 'comprise' takes a direct object without 'of'.\nStep 2: Use 'comprises four equal sections' (or 'consists of')."
        ),
        ErrorSpottingItem(
            "es28", "PAST TIME ADVERB TRAP", "CGL T1 '23",
            "I HAVE VISITED the Ajanta Caves with my family last winter.",
            "HAVE VISITED",
            listOf("visited", "had visited", "was visiting", "No improvement"),
            "visited",
            "Specific past marker ('yesterday', 'ago', 'last winter', 'in 2020') → Simple Past (V2) ONLY!",
            "Step 1: 'last winter' pins a finished past time.\nStep 2: Present Perfect ('have visited') is illegal here → use Simple Past 'visited'."
        ),
        ErrorSpottingItem(
            "es29", "BEFORE/AFTER PAST PERFECT", "CGL T1 '23",
            "The train LEFT the platform before we reached the station.",
            "LEFT",
            listOf("had left", "has left", "was leaving", "No improvement"),
            "had left",
            "Two past actions: Earlier action = HAD + V3 | Later action = Simple Past (V2)",
            "Step 1: Train leaving happened FIRST; our reaching happened SECOND.\nStep 2: First action takes Past Perfect → 'had left'."
        ),
        ErrorSpottingItem(
            "es30", "DISCUSS / ORDER (NO PREP)", "CHSL '24",
            "The panel will DISCUSS ABOUT the new exam pattern tomorrow.",
            "DISCUSS ABOUT",
            listOf("discuss", "discuss on", "discuss over", "No improvement"),
            "discuss",
            "Transitive verbs (discuss, describe, order, enter, emphasize, resemble) take NO preposition!",
            "Step 1: 'Discuss' means 'talk about' — adding 'about' is redundant.\nStep 2: Use 'discuss the new exam pattern'."
        ),
        ErrorSpottingItem(
            "es31", "LAY VS LIE", "CGL T2 '23",
            "After the marathon, he LAID down on the grass to rest.",
            "LAID",
            listOf("lay", "lied", "lain", "No improvement"),
            "lay",
            "Lie (recline) → LAY (V2) → Lain (V3) | Lay (put object) → Laid → Laid",
            "Step 1: There is no object here — he reclined himself.\nStep 2: Past tense (V2) of 'lie' (rest) is 'lay'."
        ),
        ErrorSpottingItem(
            "es32", "ONE'S POSSESSIVE", "CGL T1 '23",
            "One must always keep HIS promises under all circumstances.",
            "HIS",
            listOf("one's", "their", "her", "No improvement"),
            "one's",
            "Subject 'One' ALWAYS pairs with possessive ONE'S (never 'his/her/their')!",
            "Step 1: Pronoun agreement with indefinite 'One'.\nStep 2: Replace 'his' with 'one's'."
        ),
        ErrorSpottingItem(
            "es33", "NOT ONLY ... BUT ALSO", "CGL T2 '23",
            "He not only lost his wallet BUT ALSO HIS WATCH WAS STOLEN.",
            "BUT ALSO HIS WATCH WAS STOLEN",
            listOf("but also his watch", "and also his watch", "but his watch too", "No improvement"),
            "but also his watch",
            "Parallelism rule: 'not only' + Noun/Verb must match 'but also' + same form!",
            "Step 1: 'lost [his wallet]' pairs cleanly with '[his watch]'.\nStep 2: Fix passive shift → 'He lost not only his wallet but also his watch'."
        ),
        ErrorSpottingItem(
            "es34", "SINGULAR PLURAL-LOOKING NOUNS", "CHSL '23",
            "Mathematics ARE my strongest scoring section in Tier-2.",
            "ARE",
            listOf("is", "were", "have been", "No improvement"),
            "is",
            "Subjects/Games/Diseases ending in -s (Mathematics, Politics, News, Billiards, Measles) take SINGULAR verb!",
            "Step 1: 'Mathematics' as an academic subject is singular.\nStep 2: Replace 'are' with 'is'."
        ),
        ErrorSpottingItem(
            "es35", "CATTLE / POLICE = PLURAL", "CGL T1 '24",
            "The cattle IS grazing peacefully in the lush meadow.",
            "IS",
            listOf("are", "was", "has been", "No improvement"),
            "are",
            "Cattle, Police, Poultry, Gentry, Peasantry, Clergy are ALWAYS PLURAL (no -s needed)!",
            "Step 1: 'Cattle' is inherently plural.\nStep 2: Change 'is' to 'are'."
        ),
        ErrorSpottingItem(
            "es36", "HAD BETTER + BARE V1", "CGL T2 '23",
            "You had better TO REVISE your geometry formulas tonight.",
            "TO REVISE",
            listOf("revise", "revising", "revised", "No improvement"),
            "revise",
            "'Had better / Would rather' ALWAYS takes a BARE infinitive (V1 without 'to')!",
            "Step 1: Drop 'to' after 'had better'.\nStep 2: Correct form: 'You had better revise'."
        ),
        ErrorSpottingItem(
            "es37", "ELDER VS OLDER", "CPO '23",
            "My sister is two years ELDER THAN me.",
            "ELDER THAN",
            listOf("older than", "elder from", "more elder than", "No improvement"),
            "older than",
            "ELDER takes TO (family only) | OLDER takes THAN (anyone/anything)!",
            "Step 1: Never write 'elder than'.\nStep 2: Use either 'older than me' or 'elder to me'."
        ),
        ErrorSpottingItem(
            "es38", "SUPPOSE + IF REDUNDANCY", "CGL T1 '23",
            "SUPPOSING IF the server crashes during the test, what will we do?",
            "SUPPOSING IF",
            listOf("Supposing", "Suppose if", "If supposing", "No improvement"),
            "Supposing",
            "NEVER use 'Supposing' and 'if' together — pick ONE!",
            "Step 1: Both 'supposing' and 'if' express condition.\nStep 2: Drop 'if' → 'Supposing the server crashes...'."
        ),
        ErrorSpottingItem(
            "es39", "WHOSE / WHICH OBJECT", "CGL T1 '22",
            "This is the same laptop WHICH I recommended to you last week.",
            "WHICH",
            listOf("that", "who", "what", "No improvement"),
            "that",
            "'The same / All / Only / Superlatives' ALWAYS prefer relative pronoun THAT!",
            "Step 1: Spot 'the same' before 'laptop'.\nStep 2: Replace 'which' with 'that'."
        ),
        ErrorSpottingItem(
            "es40", "DETERMINER + HUNDRED", "CGL T1 '23",
            "The charity distributed FIVE THOUSANDS blankets during the winter drive.",
            "FIVE THOUSANDS",
            listOf("five thousand", "five thousands of", "fifth thousand", "No improvement"),
            "five thousand",
            "Number + Dozen/Hundred/Thousand/Million stays SINGULAR (5 thousand, NOT 5 thousands)!",
            "Step 1: When preceded by a definite number ('five'), unit nouns never take '-s'.\nStep 2: Use 'five thousand blankets' (Contrast: 'thousands of blankets' with no number)."
        )
    )

    // 50 authentic SSC CGL / CHSL / CPO repeat PYQ spelling traps
    val spellingBank: List<SpellingItem> = listOf(
        SpellingItem("Bureaucracy", listOf("Bureacracy", "Beaurocracy", "Burocracy"), "Bureau + cracy (u-e-a-u)"),
        SpellingItem("Maintenance", listOf("Maintainance", "Maintainence", "Maintenence"), "MaintENance — 'ten', not 'tain'"),
        SpellingItem("Questionnaire", listOf("Questionaire", "Questionnare", "Questioneire"), "Double 'n', ends in '-aire'"),
        SpellingItem("Millennium", listOf("Millenium", "Milennium", "Milenium"), "Double 'l' AND double 'n'"),
        SpellingItem("Accommodation", listOf("Accomodation", "Acommodation", "Acomodation"), "Double 'c' AND double 'm'"),
        SpellingItem("Mischievous", listOf("Mischievious", "Mischeivous", "Mischevious"), "No extra 'i' before '-ous' (3 syllables)"),
        SpellingItem("Surveillance", listOf("Surveilance", "Survelliance", "Surveillence"), "Sur + veil + lance ('ei', double 'l', '-ance')"),
        SpellingItem("Lieutenant", listOf("Leutenant", "Liutenant", "Leutinant"), "Lie + u + ten + ant"),
        SpellingItem("Hemorrhage", listOf("Haemorage", "Hemorhage", "Hemorrage"), "Double 'r' + silent 'h' (rr-h)"),
        SpellingItem("Vacuum", listOf("Vaccum", "Vacume", "Vaccuum"), "Single 'c', double 'u'"),
        SpellingItem("Superintendent", listOf("Superintendant", "Suprintendent", "Superintendend"), "Ends in '-dent', not '-dant'"),
        SpellingItem("Committee", listOf("Comittee", "Commitee", "Committe"), "Double 'm', double 't', double 'e'"),
        SpellingItem("Embarrassment", listOf("Embarassment", "Embarrasment", "Embarasment"), "Double 'r' AND double 's'"),
        SpellingItem("Occurrence", listOf("Occurence", "Ocurrence", "Occurrance"), "Double 'c', double 'r', '-ence'"),
        SpellingItem("Separate", listOf("Seperate", "Separete", "Seprate"), "There is 'a rat' in sep-A-RAT-e"),
        SpellingItem("Guarantee", listOf("Garantee", "Guarentee", "Gaurantee"), "G-U-A-R-A-N-T-E-E ('ua' + double 'e')"),
        SpellingItem("Privilege", listOf("Priviledge", "Privilige", "Privelege"), "No 'd', ends in '-lege'"),
        SpellingItem("Rhythm", listOf("Rythm", "Rhythym", "Rhythem"), "R-H-Y-T-H-M (two 'h's, no standard vowel)"),
        SpellingItem("Perseverance", listOf("Perseverence", "Perserverance", "Persevarance"), "Per + severe (drop e) + ance"),
        SpellingItem("Conscientious", listOf("Conscientous", "Consientious", "Conscentious"), "Con + science + tious"),
        SpellingItem("Diarrhoea", listOf("Diarhoea", "Diarrhia", "Diarroea"), "Double 'r' + 'hoea' (British SSC standard)"),
        SpellingItem("Entrepreneur", listOf("Enterpreneur", "Entreprenuer", "Entrapreneur"), "Entre + pre + neur"),
        SpellingItem("Fluorescent", listOf("Flourescent", "Fluoroscent", "Fluroscent"), "Fluor + escent ('uo', 'sc')"),
        SpellingItem("Hierarchy", listOf("Heirarchy", "Hierarcy", "Hierachy"), "H-I-E-R-A-R-C-H-Y ('ie', not 'ei')"),
        SpellingItem("Inoculate", listOf("Innoculate", "Inocculate", "Innocullate"), "Single 'n', single 'c'"),
        SpellingItem("Liaison", listOf("Liason", "Liaision", "Leaison"), "L-I-A-I-S-O-N (two 'i's)"),
        SpellingItem("Maneuver", listOf("Manuever", "Manuver", "Maneuvre"), "M-A-N-E-U-V-E-R ('eu')"),
        SpellingItem("Nausea", listOf("Nausia", "Nousea", "Naussea"), "Nau + sea"),
        SpellingItem("Onomatopoeia", listOf("Onomatopeia", "Onomatopia", "Onomatopoiea"), "Ono-mato-poeia ('oeia')"),
        SpellingItem("Parliament", listOf("Parliment", "Parliamant", "Parlament"), "Par-LIA-ment (silent 'a')"),
        SpellingItem("Pronunciation", listOf("Pronounciation", "Pronuncation", "Pronuncietion"), "No 'o' after 'n' — pro-NUN-ciation"),
        SpellingItem("Quarantine", listOf("Quarentine", "Quarrantine", "Quarantene"), "Quar + an + tine"),
        SpellingItem("Renaissance", listOf("Renaisance", "Rennaissance", "Renaissence"), "Single 'n', 'ai', double 's', '-ance'"),
        SpellingItem("Sacrilegious", listOf("Sacreligious", "Sacrilegous", "Sacreligous"), "Sacr-I-legious (not 'religious'!)"),
        SpellingItem("Threshold", listOf("Threshhold", "Thresold", "Thereshold"), "Only ONE 'h' in the middle"),
        SpellingItem("Unanimous", listOf("Unanimus", "Unanamous", "Unannimous"), "Un + anim + ous"),
        SpellingItem("Vengeance", listOf("Vengence", "Vengeanse", "Vengiance"), "Veng + E + ance"),
        SpellingItem("Acquaintance", listOf("Aquaintance", "Acquaintence", "Acquantance"), "Ac + quaint + ance"),
        SpellingItem("Amateur", listOf("Amatuer", "Ameteur", "Amature"), "Ama + teur ('eur' at end)"),
        SpellingItem("Camouflage", listOf("Camoflage", "Camouflague", "Cammouflage"), "Cam + ou + flage"),
        SpellingItem("Cemetery", listOf("Cemetary", "Cemetry", "Semetery"), "Three 'e's, NO 'a'"),
        SpellingItem("Colloquial", listOf("Coloquial", "Colloqual", "Colloqiual"), "Double 'l' + 'quial'"),
        SpellingItem("Dilemma", listOf("Dilema", "Dillemma", "Dillema"), "Single 'l', double 'm'"),
        SpellingItem("Exaggerate", listOf("Exagerate", "Exagerrate", "Exaggeratte"), "Double 'g', single 'r'"),
        SpellingItem("Fahrenheit", listOf("Farenheit", "Fahrenhiet", "Fahrinheit"), "Fahr-en-heit ('h' after a, 'ei')"),
        SpellingItem("Grievance", listOf("Greivance", "Grievence", "Grevance"), "'ie' + '-ance'"),
        SpellingItem("Hypocrisy", listOf("Hypocricy", "Hipocrisy", "Hypocracy"), "Hypo + crisy ('-sy', not '-cy')"),
        SpellingItem("Ignorance", listOf("Ignorence", "Ignoranse", "Ignourance"), "Ends in '-ance'"),
        SpellingItem("Jewelry", listOf("Jewelery", "Jewellry", "Jwellery"), "Jewel + ry (US) / Jewellery (UK)"),
        SpellingItem("Kaleidoscope", listOf("Kaliedoscope", "Kaledioscope", "Kaleidascope"), "Ka-LEI-do-scope ('ei')")
    )

    // 50 authentic SSC PYQ Fixed Preposition & Phrasal Verb Cloze items
    val clozeBank: List<ClozeItem> = listOf(
        ClozeItem("He is accustomed ___ cold weather.", "to", listOf("with", "for", "of"), "Accustomed TO = used to something.", "CGL T1 '23"),
        ClozeItem("The workers' strike was called ___ due to negotiations.", "off", listOf("out", "in", "up"), "Call OFF = cancel an event.", "CGL T1 '24"),
        ClozeItem("I cannot put ___ with such rude behaviour.", "up", listOf("out", "off", "down"), "Put UP with = tolerate / endure.", "CHSL '23"),
        ClozeItem("Every citizen must abide ___ the constitution.", "by", listOf("with", "to", "in"), "Abide BY = obey or follow a rule.", "CGL T1 '22"),
        ClozeItem("The doctor advised him to abstain ___ alcohol.", "from", listOf("of", "off", "against"), "Abstain FROM = refrain / stay away from.", "CGL T2 '23"),
        ClozeItem("The court acquitted him ___ all charges.", "of", listOf("from", "with", "off"), "Acquit OF = declare not guilty of a crime.", "CGL T1 '23"),
        ClozeItem("She is adept ___ solving complex puzzles.", "at", listOf("for", "with", "on"), "Adept AT (or in) = highly skilled at.", "CHSL '24"),
        ClozeItem("Please adhere strictly ___ the safety guidelines.", "to", listOf("with", "by", "on"), "Adhere TO = stick firmly to rules.", "CPO '23"),
        ClozeItem("He is allergic ___ dust and pollen.", "to", listOf("from", "with", "of"), "Allergic TO = sensitive to.", "CGL T1 '23"),
        ClozeItem("The committee is amenable ___ constructive criticism.", "to", listOf("for", "with", "at"), "Amenable TO = willing to accept/respond.", "CGL T2 '22"),
        ClozeItem("Please bear ___ me while I check the records.", "with", listOf("for", "to", "by"), "Bear WITH = be patient with someone.", "CHSL '23"),
        ClozeItem("Thieves broke ___ the locked warehouse last night.", "into", listOf("in", "out", "through"), "Break INTO = enter forcibly to steal.", "CGL T1 '23"),
        ClozeItem("The new policy brought ___ major economic reforms.", "about", listOf("up", "out", "in"), "Bring ABOUT = cause to happen.", "CGL T2 '23"),
        ClozeItem("Soldiers are trained to carry ___ orders swiftly.", "out", listOf("on", "off", "over"), "Carry OUT = execute a plan or order.", "CGL T1 '22"),
        ClozeItem("All firms must comply ___ environmental norms.", "with", listOf("to", "by", "for"), "Comply WITH = act according to rules.", "CGL T1 '24"),
        ClozeItem("We congratulated her ___ her brilliant selection.", "on", listOf("for", "at", "with"), "Congratulate ON (never 'for' in SSC!).", "CGL T1 '23"),
        ClozeItem("It was hard to cope ___ the sudden workload.", "with", listOf("up with", "by", "from"), "Cope WITH (never 'cope up with'!).", "CGL T2 '23"),
        ClozeItem("His family deals ___ wholesale textiles.", "in", listOf("with", "at", "of"), "Deal IN = trade in goods; Deal WITH = handle people/issues.", "CGL T1 '23"),
        ClozeItem("His argument was completely devoid ___ logic.", "of", listOf("from", "with", "in"), "Devoid OF = completely lacking.", "CGL T2 '22"),
        ClozeItem("The patient died ___ malaria last week.", "of", listOf("from", "with", "by"), "Die OF a disease; Die FROM an external cause/overwork.", "CGL T1 '24"),
        ClozeItem("We can dispense ___ these outdated procedures.", "with", listOf("of", "from", "off"), "Dispense WITH = do without / get rid of.", "CPO '23"),
        ClozeItem("Only graduates are eligible ___ this post.", "for", listOf("to", "of", "with"), "Eligible FOR = qualified for a role/prize.", "CHSL '23"),
        ClozeItem("She is endowed ___ extraordinary musical talent.", "with", listOf("by", "of", "in"), "Endowed WITH = naturally gifted with.", "CGL T1 '23"),
        ClozeItem("We have savings to fall ___ on during emergencies.", "back", listOf("out", "through", "down"), "Fall BACK on = rely on as a backup.", "CGL T2 '23"),
        ClozeItem("It took months to get rid ___ the old clutter.", "of", listOf("from", "off", "with"), "Get rid OF = free oneself from.", "CHSL '24"),
        ClozeItem("After hours of pressure, he finally gave ___.", "in", listOf("up", "off", "away"), "Give IN = surrender/yield; Give UP = quit trying.", "CGL T1 '23"),
        ClozeItem("A true leader never looks ___ upon the poor.", "down", listOf("out", "up", "over"), "Look DOWN upon = regard with contempt.", "CGL T1 '22"),
        ClozeItem("Vaccines make the body immune ___ infection.", "to", listOf("from", "against", "of"), "Immune TO = protected against.", "CGL T1 '23"),
        ClozeItem("She insisted ___ paying for the entire dinner.", "on", listOf("for", "to", "in"), "Insist ON + gerund/noun.", "CGL T2 '23"),
        ClozeItem("Never be jealous ___ your colleague's success.", "of", listOf("with", "from", "at"), "Jealous OF = envious of.", "CHSL '23"),
        ClozeItem("Walk faster to keep ___ with the rest of the group.", "up", listOf("on", "in", "out"), "Keep UP with = move at the same pace.", "CPO '23"),
        ClozeItem("He worked overtime to make ___ for the lost day.", "up", listOf("out", "over", "off"), "Make UP for = compensate for.", "CGL T1 '24"),
        ClozeItem("He was oblivious ___ the danger ahead.", "of", listOf("from", "with", "at"), "Oblivious OF (or to) = unaware of.", "CGL T2 '22"),
        ClozeItem("It was painful to part ___ his ancestral house.", "with", listOf("from", "of", "off"), "Part WITH a thing; Part FROM a person.", "CGL T1 '23"),
        ClozeItem("I prefer hot tea ___ iced coffee.", "to", listOf("than", "over", "from"), "Prefer X TO Y (never 'than'!).", "CGL T1 '23"),
        ClozeItem("Passengers are requested to refrain ___ smoking.", "from", listOf("of", "to", "against"), "Refrain FROM = stop oneself from doing.", "CHSL '23"),
        ClozeItem("You can always rely ___ his punctual nature.", "on", listOf("in", "at", "with"), "Rely ON = depend on.", "CGL T1 '22"),
        ClozeItem("We have run ___ of printer paper.", "out", listOf("off", "down", "over"), "Run OUT of = exhaust supply.", "CHSL '24"),
        ClozeItem("The trekkers set ___ at dawn for the summit.", "off", listOf("in", "up", "by"), "Set OFF = begin a journey.", "CGL T1 '23"),
        ClozeItem("The board turned ___ his proposal politely.", "down", listOf("off", "out", "away"), "Turn DOWN = reject an offer/proposal.", "CGL T2 '23"),
        ClozeItem("Vitamin C helps ward ___ seasonal colds.", "off", listOf("out", "away", "down"), "Ward OFF = keep away / prevent.", "CGL T1 '23"),
        ClozeItem("The garrison refused to yield ___ the invaders.", "to", listOf("before", "against", "with"), "Yield TO = surrender to.", "CPO '23"),
        ClozeItem("The fire brigade quickly put ___ the blaze.", "out", listOf("off", "down", "away"), "Put OUT = extinguish fire; Put OFF = postpone.", "CGL T1 '24"),
        ClozeItem("A sudden storm broke ___ in the coastal town.", "out", listOf("in", "up", "off"), "Break OUT = start suddenly (war, fire, epidemic).", "CGL T1 '23"),
        ClozeItem("She takes ___ her grandmother in appearance.", "after", listOf("over", "up", "to"), "Take AFTER = resemble a parent/ancestor.", "CHSL '23"),
        ClozeItem("He is senior ___ me by three years.", "to", listOf("than", "from", "over"), "Senior / Junior / Superior / Inferior ALWAYS take TO.", "CGL T1 '23"),
        ClozeItem("The bridge gave ___ under the weight of the flood.", "way", listOf("in", "out", "off"), "Give WAY = collapse under pressure.", "CGL T2 '22"),
        ClozeItem("He was charged ___ embezzlement of public funds.", "with", listOf("of", "for", "by"), "Charged WITH a crime; Accused OF a crime.", "CGL T1 '23"),
        ClozeItem("The detective looked ___ the mysterious disappearance.", "into", listOf("after", "at", "for"), "Look INTO = investigate.", "CHSL '24"),
        ClozeItem("Hard work is indispensable ___ achieving top rank.", "to", listOf("with", "of", "at"), "Indispensable TO = absolutely essential for.", "CGL T2 '23")
    )

    // 45 authentic SSC Voice & Narration Verb-Shift Elimination Drills
    val voiceNarrationBank: List<VoiceNarrationItem> = listOf(
        VoiceNarrationItem("ACTIVE → PASSIVE", "She ", "has written", " a brilliant essay.", "has been written", listOf("was written", "had been written", "is being written"), "Present Perfect: has/have + V3 → has/have + been + V3"),
        VoiceNarrationItem("ACTIVE → PASSIVE", "The chef ", "is preparing", " the royal banquet.", "is being prepared", listOf("is prepared", "was being prepared", "has been prepared"), "Present Continuous: is/are + V-ing → is/are + being + V3"),
        VoiceNarrationItem("ACTIVE → PASSIVE", "Columbus ", "discovered", " the Americas in 1492.", "were discovered", listOf("had been discovered", "are discovered", "were being discovered"), "Simple Past: V2 → was/were + V3"),
        VoiceNarrationItem("ACTIVE → PASSIVE", "They ", "were painting", " the heritage hall.", "was being painted", listOf("was painted", "had been painted", "is being painted"), "Past Continuous: was/were + V-ing → was/were + being + V3"),
        VoiceNarrationItem("ACTIVE → PASSIVE", "The team ", "had completed", " the audit before noon.", "had been completed", listOf("was completed", "has been completed", "would be completed"), "Past Perfect: had + V3 → had + been + V3"),
        VoiceNarrationItem("ACTIVE → PASSIVE", "He ", "writes", " weekly columns for the press.", "are written", listOf("were written", "are being written", "have been written"), "Simple Present: V1/V5 → is/am/are + V3"),
        VoiceNarrationItem("ACTIVE → PASSIVE", "The board ", "will announce", " the results tomorrow.", "will be announced", listOf("would be announced", "will have been announced", "is announced"), "Simple Future: will + V1 → will + be + V3"),
        VoiceNarrationItem("ACTIVE → PASSIVE", "She ", "will have finished", " the thesis by May.", "will have been finished", listOf("will be finished", "would have been finished", "has been finished"), "Future Perfect: will have + V3 → will have + been + V3"),
        VoiceNarrationItem("ACTIVE → PASSIVE", "Citizens ", "must obey", " traffic regulations.", "must be obeyed", listOf("must have obeyed", "must being obeyed", "had to be obeyed"), "Modal: modal + V1 → modal + be + V3"),
        VoiceNarrationItem("ACTIVE → PASSIVE", "You ", "should have informed", " the manager.", "should have been informed", listOf("should be informed", "would have been informed", "had been informed"), "Modal Perfect: modal + have + V3 → modal + have been + V3"),
        VoiceNarrationItem("ACTIVE → PASSIVE", "", "Who composed", " this famous symphony?", "By whom was ... composed", listOf("Who was ... composed", "By whom had ... been composed", "By whom is ... composed"), "Who + V2 → By whom + was/were + obj + V3"),
        VoiceNarrationItem("ACTIVE → PASSIVE", "", "Open", " the main gate immediately.", "Let ... be opened", listOf("Let ... opened", "You are opening", "Let ... being opened"), "Imperative order: Let + object + be + V3"),
        VoiceNarrationItem("ACTIVE → PASSIVE", "Did he ", "break", " the antique vase?", "Was ... broken", listOf("Had ... been broken", "Is ... broken", "Were ... broken"), "Did + V1 → Was/Were + obj + V3"),
        VoiceNarrationItem("ACTIVE → PASSIVE", "The police ", "are investigating", " the cyber fraud.", "is being investigated", listOf("was being investigated", "is investigated", "has been investigated"), "Present Continuous: is/are + V-ing → is + being + V3"),
        VoiceNarrationItem("ACTIVE → PASSIVE", "Nobody ", "can solve", " this riddle easily.", "cannot be solved", listOf("could not be solved", "cannot been solved", "is not solved"), "Nobody + can + V1 → cannot + be + V3"),
        VoiceNarrationItem("ACTIVE → PASSIVE", "I ", "have to submit", " the report today.", "has to be submitted", listOf("had to be submitted", "is being submitted", "has been submitted"), "Infinitive: have/has to + V1 → has/have to + be + V3"),
        VoiceNarrationItem("ACTIVE → PASSIVE", "The judge ", "found", " the suspect guilty.", "was found", listOf("is found", "had been found", "was being found"), "Simple Past: V2 → was/were + V3"),
        VoiceNarrationItem("ACTIVE → PASSIVE", "Someone ", "has stolen", " my wallet on the metro.", "has been stolen", listOf("was stolen", "had been stolen", "is stolen"), "Present Perfect: has + V3 → has been + V3"),
        VoiceNarrationItem("ACTIVE → PASSIVE", "We ", "expect", " good news soon.", "is expected", listOf("was expected", "is being expected", "has been expected"), "Simple Present: V1 → is/are + V3"),
        VoiceNarrationItem("ACTIVE → PASSIVE", "He ", "knew", " the secretary well.", "was known to", listOf("was known by", "is known to", "had been known by"), "SSC Trap: 'know' takes preposition TO (not 'by') in passive!"),
        VoiceNarrationItem("ACTIVE → PASSIVE", "The news ", "surprised", " everyone at the office.", "were surprised at", listOf("were surprised by", "are surprised at", "had been surprised by"), "SSC Trap: 'surprised' takes AT (not 'by') in passive!"),
        VoiceNarrationItem("ACTIVE → PASSIVE", "Smoke ", "filled", " the entire corridor.", "was filled with", listOf("was filled by", "is filled with", "was being filled by"), "SSC Trap: 'filled' takes WITH (not 'by') in passive!"),
        VoiceNarrationItem("DIRECT → INDIRECT", "He said, \"I ", "am working", " late tonight.\"", "was working", listOf("had been working", "is working", "would be working"), "Present Cont → Past Cont (am/is working → was working)"),
        VoiceNarrationItem("DIRECT → INDIRECT", "She said, \"I ", "have finished", " my project.\"", "had finished", listOf("has finished", "finished", "would finish"), "Present Perfect → Past Perfect (have + V3 → had + V3)"),
        VoiceNarrationItem("DIRECT → INDIRECT", "Rohan said, \"I ", "bought", " a watch yesterday.\"", "had bought", listOf("bought", "has bought", "was buying"), "Simple Past → Past Perfect (V2 → had + V3)"),
        VoiceNarrationItem("DIRECT → INDIRECT", "She said, \"I ", "will call", " you tomorrow.\"", "would call", listOf("will call", "should call", "could call"), "Future modal shift: will → would"),
        VoiceNarrationItem("DIRECT → INDIRECT", "He said, \"I ", "can lift", " this crate.\"", "could lift", listOf("can lift", "would lift", "might lift"), "Modal shift: can → could"),
        VoiceNarrationItem("DIRECT → INDIRECT", "She said, \"I ", "write", " poems every night.\"", "wrote", listOf("had written", "writes", "was writing"), "Simple Present → Simple Past (V1 → V2)"),
        VoiceNarrationItem("DIRECT → INDIRECT", "He said, \"I ", "was reading", " when it rained.\"", "had been reading", listOf("was reading", "has been reading", "read"), "Past Continuous → Past Perfect Continuous (was V-ing → had been V-ing)"),
        VoiceNarrationItem("DIRECT → INDIRECT", "Teacher said, \"The Earth ", "revolves", " round the Sun.\"", "revolves", listOf("revolved", "had revolved", "was revolving"), "Universal truth: tense NEVER changes!"),
        VoiceNarrationItem("DIRECT → INDIRECT", "He asked, \"", "Do you know", " the route?\"", "if I knew", listOf("that I knew", "if I know", "if I had known"), "Yes/No Simple Present question → if/whether + V2"),
        VoiceNarrationItem("DIRECT → INDIRECT", "She asked, \"", "Did you lock", " the office?\"", "if I had locked", listOf("if I locked", "that I had locked", "whether I lock"), "Yes/No Simple Past question → if/whether + had + V3"),
        VoiceNarrationItem("DIRECT → INDIRECT", "He said, \"I ", "have been waiting", " since morning.\"", "had been waiting", listOf("was waiting", "has been waiting", "waited"), "Present Perfect Cont → Past Perfect Cont"),
        VoiceNarrationItem("DIRECT → INDIRECT", "She said, \"I ", "may attend", " the seminar.\"", "might attend", listOf("may attend", "would attend", "could attend"), "Modal shift: may → might"),
        VoiceNarrationItem("DIRECT → INDIRECT", "He said, \"I ", "had already left", " by nine.\"", "had already left", listOf("already left", "has already left", "would leave"), "Past Perfect stays Past Perfect (no further backshift)."),
        VoiceNarrationItem("DIRECT → INDIRECT", "She says, \"I ", "am preparing", " for CGL.\"", "is preparing", listOf("was preparing", "had been preparing", "prepared"), "Reporting verb in Present ('says'): NO tense backshift!"),
        VoiceNarrationItem("DIRECT → INDIRECT", "He asked me, \"Where ", "are you going", "?\"", "where I was going", listOf("where was I going", "that where I was going", "where I am going"), "Wh-question → assertive order (Subject before Verb: where I was going)."),
        VoiceNarrationItem("DIRECT → INDIRECT", "The officer said, \"", "Stand", " in a straight line.\"", "ordered ... to stand", listOf("said ... stand", "ordered ... standing", "asked ... stood"), "Imperative command → ordered/commanded + to + V1"),
        VoiceNarrationItem("DIRECT → INDIRECT", "He said, \"", "Don't touch", " the live wire.\"", "warned ... not to touch", listOf("warned ... to not touch", "said ... didn't touch", "forbade ... not to touch"), "Negative imperative → warned/advised + NOT TO + V1"),
        VoiceNarrationItem("DIRECT → INDIRECT", "She said, \"", "Let us go", " for a walk.\"", "suggested that they should go", listOf("ordered to go", "suggested that they went", "told to let them go"), "'Let us' proposal → suggested/proposed + that + they/we + should + V1"),
        VoiceNarrationItem("DIRECT → INDIRECT", "He said, \"I ", "must finish", " this today.\"", "had to finish", listOf("must finished", "would finish", "has to finish"), "Necessity 'must' shifts to 'had to' in reported past speech."),
        VoiceNarrationItem("ACTIVE → PASSIVE", "They ", "made him", " captain of the squad.", "was made", listOf("is made", "had been made", "was being made"), "Simple Past: made → was made"),
        VoiceNarrationItem("ACTIVE → PASSIVE", "People ", "speak", " Hindi across North India.", "is spoken", listOf("was spoken", "is being spoken", "has been spoken"), "Simple Present: speak → is spoken (unimportant agent 'people' omitted)"),
        VoiceNarrationItem("ACTIVE → PASSIVE", "We ", "are going to launch", " the portal.", "is going to be launched", listOf("was going to be launched", "will be launching", "is being launched"), "'going to + V1' → 'going to + be + V3'"),
        VoiceNarrationItem("DIRECT → INDIRECT", "He exclaimed, \"What a shot ", "it is", "!\"", "that it was a great shot", listOf("what a shot it was", "that it is a great shot", "if it was a great shot"), "Exclamatory 'What a...!' → exclaimed that + assertive past ('was').")
    )

    fun generateErrorSpottingQuestion(): DrillQuestion {
        val item = errorSpottingBank.random()
        return DrillQuestion(
            id = "es_${item.id}_${System.nanoTime()}",
            prompt = item.sentence,
            highlightText = item.highlightSegment,
            subLabel = item.ruleTopic,
            examTag = item.examTag,
            options = item.options.shuffled(),
            correctAnswer = item.correctAnswer,
            shortcut = item.shortcut,
            solutionSteps = item.solutionSteps,
            aiTopicKey = "es_${item.id}",
            aiPromptPayload = "SSC CGL Grammar rule Hinglish hook: '${item.sentence}' -> replace '${item.highlightSegment}' with '${item.correctAnswer}' (${item.shortcut})"
        )
    }

    fun generateSpellingQuestion(mode: SpellingMode): DrillQuestion {
        return if (mode == SpellingMode.FIND_CORRECT) {
            val item = spellingBank.random()
            val options = (item.wrong.take(3) + item.correct).shuffled()
            DrillQuestion(
                id = "spell_c_${item.correct}_${System.nanoTime()}",
                prompt = "Pick the CORRECT spelling",
                subLabel = "SPELLING TRAP • CORRECT",
                examTag = "SSC REPEAT",
                options = options,
                correctAnswer = item.correct,
                shortcut = "${item.correct} → ${item.note}",
                solutionSteps = "Correct: ${item.correct}.\nTrap to watch: ${item.note}.\nCommon wrong decoys: ${item.wrong.joinToString(", ")}.",
                aiTopicKey = "spell_${item.correct}",
                aiPromptPayload = "Hinglish spelling mnemonic for SSC trap word '${item.correct}' (${item.note})"
            )
        } else {
            val target = spellingBank.random()
            val wrongWord = target.wrong.random()
            val correctOthers = spellingBank.filter { it.correct != target.correct }.shuffled().take(3).map { it.correct }
            val options = (correctOthers + wrongWord).shuffled()
            DrillQuestion(
                id = "spell_w_${target.correct}_${System.nanoTime()}",
                prompt = "Spot the MIS-SPELT word",
                subLabel = "SPELLING TRAP • ERROR",
                examTag = "SSC REPEAT",
                options = options,
                correctAnswer = wrongWord,
                shortcut = "'$wrongWord' is wrong → Correct is ${target.correct} (${target.note})",
                solutionSteps = "Mis-spelt word: $wrongWord.\nCorrect spelling: ${target.correct}.\nMemory hook: ${target.note}.",
                aiTopicKey = "spell_${target.correct}",
                aiPromptPayload = "Hinglish spelling mnemonic for SSC trap word '${target.correct}' vs wrong '$wrongWord'"
            )
        }
    }

    fun generateClozeQuestion(): DrillQuestion {
        val item = clozeBank.random()
        return DrillQuestion(
            id = "cloze_${item.sentence.hashCode()}_${System.nanoTime()}",
            prompt = item.sentence,
            subLabel = "FIXED PREPOSITION / PHRASAL VERB",
            examTag = item.examTag,
            options = (item.distractors + item.answer).shuffled(),
            correctAnswer = item.answer,
            shortcut = item.rule,
            solutionSteps = "Completed sentence: ${item.sentence.replace("___", item.answer.uppercase())}\nGrammar Rule: ${item.rule}",
            aiTopicKey = "cloze_${item.answer}_${item.sentence.take(24)}",
            aiPromptPayload = "Hinglish memory trick for SSC English rule: '${item.sentence}' -> '${item.answer}' (${item.rule})"
        )
    }

    fun generateVoiceNarrationQuestion(): DrillQuestion {
        val item = voiceNarrationBank.random()
        return DrillQuestion(
            id = "vn_${item.sentenceBefore.hashCode()}_${System.nanoTime()}",
            prompt = "${item.sentenceBefore}${item.highlightedVerb}${item.sentenceAfter}",
            highlightText = item.highlightedVerb,
            subLabel = item.type,
            examTag = item.examTag,
            options = (item.distractors + item.correctShift).shuffled(),
            correctAnswer = item.correctShift,
            shortcut = item.rule,
            solutionSteps = "Step 1: Isolate the core verb phrase '${item.highlightedVerb}'.\nStep 2: Apply ${item.type} conversion: ${item.rule}.\nStep 3: Eliminate options missing '${item.correctShift}' in under 5 seconds.",
            aiTopicKey = "vn_${item.highlightedVerb}_${item.correctShift}",
            aiPromptPayload = "SSC Voice/Narration quick elimination rule: '${item.highlightedVerb}' -> '${item.correctShift}' (${item.rule})"
        )
    }
}
