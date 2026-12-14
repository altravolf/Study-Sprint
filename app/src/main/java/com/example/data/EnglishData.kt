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
    val rule: String
)

data class VoiceNarrationItem(
    val type: String, // "ACTIVE → PASSIVE" or "DIRECT → INDIRECT"
    val sentenceBefore: String,
    val highlightedVerb: String,
    val sentenceAfter: String,
    val correctShift: String,
    val distractors: List<String>,
    val rule: String
)

object EnglishData {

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
        ClozeItem("He is accustomed ___ cold weather.", "to", listOf("with", "for", "of"), "Accustomed TO = used to something."),
        ClozeItem("The workers' strike was called ___ due to negotiations.", "off", listOf("out", "in", "up"), "Call OFF = cancel an event."),
        ClozeItem("I cannot put ___ with such rude behaviour.", "up", listOf("out", "off", "down"), "Put UP with = tolerate / endure."),
        ClozeItem("Every citizen must abide ___ the constitution.", "by", listOf("with", "to", "in"), "Abide BY = obey or follow a rule."),
        ClozeItem("The doctor advised him to abstain ___ alcohol.", "from", listOf("of", "off", "against"), "Abstain FROM = refrain / stay away from."),
        ClozeItem("The court acquitted him ___ all charges.", "of", listOf("from", "with", "off"), "Acquit OF = declare not guilty of a crime."),
        ClozeItem("She is adept ___ solving complex puzzles.", "at", listOf("for", "with", "on"), "Adept AT (or in) = highly skilled at."),
        ClozeItem("Please adhere strictly ___ the safety guidelines.", "to", listOf("with", "by", "on"), "Adhere TO = stick firmly to rules."),
        ClozeItem("He is allergic ___ dust and pollen.", "to", listOf("from", "with", "of"), "Allergic TO = sensitive to."),
        ClozeItem("The committee is amenable ___ constructive criticism.", "to", listOf("for", "with", "at"), "Amenable TO = willing to accept/respond."),
        ClozeItem("Please bear ___ me while I check the records.", "with", listOf("for", "to", "by"), "Bear WITH = be patient with someone."),
        ClozeItem("Thieves broke ___ the locked warehouse last night.", "into", listOf("in", "out", "through"), "Break INTO = enter forcibly to steal."),
        ClozeItem("The new policy brought ___ major economic reforms.", "about", listOf("up", "out", "in"), "Bring ABOUT = cause to happen."),
        ClozeItem("Soldiers are trained to carry ___ orders swiftly.", "out", listOf("on", "off", "over"), "Carry OUT = execute a plan or order."),
        ClozeItem("All firms must comply ___ environmental norms.", "with", listOf("to", "by", "for"), "Comply WITH = act according to rules."),
        ClozeItem("We congratulated her ___ her brilliant selection.", "on", listOf("for", "at", "with"), "Congratulate ON (never 'for' in SSC!)."),
        ClozeItem("It was hard to cope ___ the sudden workload.", "with", listOf("up with", "by", "from"), "Cope WITH (never 'cope up with'!)."),
        ClozeItem("His family deals ___ wholesale textiles.", "in", listOf("with", "at", "of"), "Deal IN = trade in goods; Deal WITH = handle people/issues."),
        ClozeItem("His argument was completely devoid ___ logic.", "of", listOf("from", "with", "in"), "Devoid OF = completely lacking."),
        ClozeItem("The patient died ___ malaria last week.", "of", listOf("from", "with", "by"), "Die OF a disease; Die FROM an external cause/overwork."),
        ClozeItem("We can dispense ___ these outdated procedures.", "with", listOf("of", "from", "off"), "Dispense WITH = do without / get rid of."),
        ClozeItem("Only graduates are eligible ___ this post.", "for", listOf("to", "of", "with"), "Eligible FOR = qualified for a role/prize."),
        ClozeItem("She is endowed ___ extraordinary musical talent.", "with", listOf("by", "of", "in"), "Endowed WITH = naturally gifted with."),
        ClozeItem("We have savings to fall ___ on during emergencies.", "back", listOf("out", "through", "down"), "Fall BACK on = rely on as a backup."),
        ClozeItem("It took months to get rid ___ the old clutter.", "of", listOf("from", "off", "with"), "Get rid OF = free oneself from."),
        ClozeItem("After hours of pressure, he finally gave ___.", "in", listOf("up", "off", "away"), "Give IN = surrender/yield; Give UP = quit trying."),
        ClozeItem("A true leader never looks ___ upon the poor.", "down", listOf("out", "up", "over"), "Look DOWN upon = regard with contempt."),
        ClozeItem("Vaccines make the body immune ___ infection.", "to", listOf("from", "against", "of"), "Immune TO = protected against."),
        ClozeItem("She insisted ___ paying for the entire dinner.", "on", listOf("for", "to", "in"), "Insist ON + gerund/noun."),
        ClozeItem("Never be jealous ___ your colleague's success.", "of", listOf("with", "from", "at"), "Jealous OF = envious of."),
        ClozeItem("Walk faster to keep ___ with the rest of the group.", "up", listOf("on", "in", "out"), "Keep UP with = move at the same pace."),
        ClozeItem("He worked overtime to make ___ for the lost day.", "up", listOf("out", "over", "off"), "Make UP for = compensate for."),
        ClozeItem("He was oblivious ___ the danger ahead.", "of", listOf("from", "with", "at"), "Oblivious OF (or to) = unaware of."),
        ClozeItem("It was painful to part ___ his ancestral house.", "with", listOf("from", "of", "off"), "Part WITH a thing; Part FROM a person."),
        ClozeItem("I prefer hot tea ___ iced coffee.", "to", listOf("than", "over", "from"), "Prefer X TO Y (never 'than'!)."),
        ClozeItem("Passengers are requested to refrain ___ smoking.", "from", listOf("of", "to", "against"), "Refrain FROM = stop oneself from doing."),
        ClozeItem("You can always rely ___ his punctual nature.", "on", listOf("in", "at", "with"), "Rely ON = depend on."),
        ClozeItem("We have run ___ of printer paper.", "out", listOf("off", "down", "over"), "Run OUT of = exhaust supply."),
        ClozeItem("The trekkers set ___ at dawn for the summit.", "off", listOf("in", "up", "by"), "Set OFF = begin a journey."),
        ClozeItem("The board turned ___ his proposal politely.", "down", listOf("off", "out", "away"), "Turn DOWN = reject an offer/proposal."),
        ClozeItem("Vitamin C helps ward ___ seasonal colds.", "off", listOf("out", "away", "down"), "Ward OFF = keep away / prevent."),
        ClozeItem("The garrison refused to yield ___ the invaders.", "to", listOf("before", "against", "with"), "Yield TO = surrender to."),
        ClozeItem("The fire brigade quickly put ___ the blaze.", "out", listOf("off", "down", "away"), "Put OUT = extinguish fire; Put OFF = postpone."),
        ClozeItem("A sudden storm broke ___ in the coastal town.", "out", listOf("in", "up", "off"), "Break OUT = start suddenly (war, fire, epidemic)."),
        ClozeItem("She takes ___ her grandmother in appearance.", "after", listOf("over", "up", "to"), "Take AFTER = resemble a parent/ancestor."),
        ClozeItem("He is senior ___ me by three years.", "to", listOf("than", "from", "over"), "Senior / Junior / Superior / Inferior ALWAYS take TO."),
        ClozeItem("The bridge gave ___ under the weight of the flood.", "way", listOf("in", "out", "off"), "Give WAY = collapse under pressure."),
        ClozeItem("He was charged ___ embezzlement of public funds.", "with", listOf("of", "for", "by"), "Charged WITH a crime; Accused OF a crime."),
        ClozeItem("The detective looked ___ the mysterious disappearance.", "into", listOf("after", "at", "for"), "Look INTO = investigate."),
        ClozeItem("Hard work is indispensable ___ achieving top rank.", "to", listOf("with", "of", "at"), "Indispensable TO = absolutely essential for.")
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

    fun generateSpellingQuestion(mode: SpellingMode): DrillQuestion {
        return if (mode == SpellingMode.FIND_CORRECT) {
            val item = spellingBank.random()
            val options = (item.wrong.take(3) + item.correct).shuffled()
            DrillQuestion(
                id = "spell_c_${item.correct}",
                prompt = "Pick the CORRECT spelling",
                subLabel = "SPELLING TRAP • CORRECT",
                options = options,
                correctAnswer = item.correct,
                explanation = "${item.correct} — ${item.note}",
                aiTopicKey = "spell_${item.correct}",
                aiPromptPayload = "Hinglish spelling mnemonic for SSC trap word '${item.correct}' (${item.note})"
            )
        } else {
            // Find the Mis-spelt Word: 3 correctly spelled words + 1 misspelt word
            val target = spellingBank.random()
            val wrongWord = target.wrong.random()
            val correctOthers = spellingBank.filter { it.correct != target.correct }.shuffled().take(3).map { it.correct }
            val options = (correctOthers + wrongWord).shuffled()
            DrillQuestion(
                id = "spell_w_${target.correct}_$wrongWord",
                prompt = "Spot the MIS-SPELT word",
                subLabel = "SPELLING TRAP • ERROR",
                options = options,
                correctAnswer = wrongWord,
                explanation = "'$wrongWord' is wrong → Correct: ${target.correct} (${target.note})",
                aiTopicKey = "spell_${target.correct}",
                aiPromptPayload = "Hinglish spelling mnemonic for SSC trap word '${target.correct}' vs wrong '$wrongWord'"
            )
        }
    }

    fun generateClozeQuestion(): DrillQuestion {
        val item = clozeBank.random()
        return DrillQuestion(
            id = "cloze_${item.sentence.hashCode()}",
            prompt = item.sentence,
            subLabel = "FIXED PREPOSITION / PHRASAL VERB",
            options = (item.distractors + item.answer).shuffled(),
            correctAnswer = item.answer,
            explanation = item.rule,
            aiTopicKey = "cloze_${item.answer}_${item.sentence.take(24)}",
            aiPromptPayload = "Hinglish memory trick for SSC English rule: '${item.sentence}' -> '${item.answer}' (${item.rule})"
        )
    }

    fun generateVoiceNarrationQuestion(): DrillQuestion {
        val item = voiceNarrationBank.random()
        return DrillQuestion(
            id = "vn_${item.sentenceBefore.hashCode()}_${item.highlightedVerb}",
            prompt = "${item.sentenceBefore}${item.highlightedVerb}${item.sentenceAfter}",
            highlightText = item.highlightedVerb,
            subLabel = item.type,
            options = (item.distractors + item.correctShift).shuffled(),
            correctAnswer = item.correctShift,
            explanation = item.rule,
            aiTopicKey = "vn_${item.highlightedVerb}_${item.correctShift}",
            aiPromptPayload = "SSC Voice/Narration quick elimination rule: '${item.highlightedVerb}' -> '${item.correctShift}' (${item.rule})"
        )
    }
}
