package com.example.data

import org.json.JSONArray
import org.json.JSONObject

enum class FlashcardCategory(val label: String) {
    IDIOMS("Idioms & Phrases"),
    OWS("One-Word Sub"),
    VOCAB("High-Freq Vocab"),
    STATIC_GK("Static GK")
}

data class Flashcard(
    val id: String,
    val front: String,
    val back: String,
    val category: FlashcardCategory,
    val tag: String = "",
    val isCustom: Boolean = false
)

object FlashcardData {

    val starterCards: List<Flashcard> = listOf(
        // === 1. IDIOMS & PHRASES (30 SSC PYQs) ===
        Flashcard("id1", "A bolt from the blue", "A sudden, completely unexpected shock or event.", FlashcardCategory.IDIOMS, "SSC Repeat"),
        Flashcard("id2", "Bite the bullet", "To face a difficult or painful situation bravely.", FlashcardCategory.IDIOMS, "SSC Repeat"),
        Flashcard("id3", "Burn the midnight oil", "To work or study very late into the night.", FlashcardCategory.IDIOMS, "SSC Repeat"),
        Flashcard("id4", "By fits and starts", "Irregularly; without steady progress.", FlashcardCategory.IDIOMS, "SSC Repeat"),
        Flashcard("id5", "Cry over spilt milk", "To regret something past that cannot be undone.", FlashcardCategory.IDIOMS, "SSC Repeat"),
        Flashcard("id6", "Cut corners", "To do something cheaply or carelessly to save time/money.", FlashcardCategory.IDIOMS, "SSC Repeat"),
        Flashcard("id7", "Feather one's own nest", "To make money dishonestly using one's position.", FlashcardCategory.IDIOMS, "CGL Tier-2"),
        Flashcard("id8", "Gift of the gab", "The natural talent for speaking fluently and persuasively.", FlashcardCategory.IDIOMS, "SSC Repeat"),
        Flashcard("id9", "Hobson's choice", "No real choice at all — take it or leave it.", FlashcardCategory.IDIOMS, "CGL PYQ"),
        Flashcard("id10", "In cold blood", "Deliberately, ruthlessly, and without emotion.", FlashcardCategory.IDIOMS, "SSC Repeat"),
        Flashcard("id11", "Keep the wolf from the door", "To have just enough money to avoid starvation.", FlashcardCategory.IDIOMS, "CHSL PYQ"),
        Flashcard("id12", "Leave no stone unturned", "To try every possible method to achieve a goal.", FlashcardCategory.IDIOMS, "SSC Repeat"),
        Flashcard("id13", "Make a clean breast of", "To confess the whole truth honestly.", FlashcardCategory.IDIOMS, "CGL PYQ"),
        Flashcard("id14", "Nip in the bud", "To stop a problem at its very earliest stage.", FlashcardCategory.IDIOMS, "SSC Repeat"),
        Flashcard("id15", "Once in a blue moon", "Happening very rarely.", FlashcardCategory.IDIOMS, "SSC Repeat"),
        Flashcard("id16", "Pay through the nose", "To pay an excessively high price.", FlashcardCategory.IDIOMS, "CPO PYQ"),
        Flashcard("id17", "Read between the lines", "To understand the hidden or implied meaning.", FlashcardCategory.IDIOMS, "SSC Repeat"),
        Flashcard("id18", "Red-letter day", "A very important, joyful, or memorable day.", FlashcardCategory.IDIOMS, "SSC Repeat"),
        Flashcard("id19", "Spill the beans", "To accidentally or prematurely reveal a secret.", FlashcardCategory.IDIOMS, "SSC Repeat"),
        Flashcard("id20", "Steal someone's thunder", "To take credit or attention away from someone else.", FlashcardCategory.IDIOMS, "CGL PYQ"),
        Flashcard("id21", "Take with a grain of salt", "To view something with skepticism; not take literally.", FlashcardCategory.IDIOMS, "CGL PYQ"),
        Flashcard("id22", "Throw in the towel", "To admit defeat and give up.", FlashcardCategory.IDIOMS, "SSC Repeat"),
        Flashcard("id23", "Turn a deaf ear", "To deliberately ignore someone's advice or plea.", FlashcardCategory.IDIOMS, "SSC Repeat"),
        Flashcard("id24", "Under a cloud", "Under suspicion or in disgrace.", FlashcardCategory.IDIOMS, "CGL Tier-2"),
        Flashcard("id25", "White elephant", "A costly possession that is useless or burdensome to maintain.", FlashcardCategory.IDIOMS, "SSC Repeat"),
        Flashcard("id26", "Wild goose chase", "A foolish, hopeless, and futile search.", FlashcardCategory.IDIOMS, "SSC Repeat"),
        Flashcard("id27", "At daggers drawn", "Bitterly hostile and ready to fight.", FlashcardCategory.IDIOMS, "CGL PYQ"),
        Flashcard("id28", "Beat around the bush", "To avoid coming directly to the main point.", FlashcardCategory.IDIOMS, "SSC Repeat"),
        Flashcard("id29", "Bury the hatchet", "To end a quarrel and make peace.", FlashcardCategory.IDIOMS, "SSC Repeat"),
        Flashcard("id30", "A dark horse", "An unexpected winner whose abilities were previously unknown.", FlashcardCategory.IDIOMS, "CGL PYQ"),

        // === 2. ONE-WORD SUBSTITUTIONS (30 SSC PYQs) ===
        Flashcard("ow1", "A person who loves mankind", "Philanthropist (Opposite: Misanthrope)", FlashcardCategory.OWS, "SSC Repeat"),
        Flashcard("ow2", "A speech delivered without prior preparation", "Extempore / Impromptu", FlashcardCategory.OWS, "SSC Repeat"),
        Flashcard("ow3", "One who is all-powerful", "Omnipotent (Omniscient = all-knowing; Omnipresent = everywhere)", FlashcardCategory.OWS, "SSC Repeat"),
        Flashcard("ow4", "A remedy for all diseases or troubles", "Panacea", FlashcardCategory.OWS, "SSC Repeat"),
        Flashcard("ow5", "A person who knows and speaks many languages", "Polyglot", FlashcardCategory.OWS, "CGL PYQ"),
        Flashcard("ow6", "One who walks in sleep", "Somnambulist (Somniloquist = talks in sleep)", FlashcardCategory.OWS, "SSC Repeat"),
        Flashcard("ow7", "Government by a small privileged group", "Oligarchy (Plutocracy = by the wealthy)", FlashcardCategory.OWS, "CGL PYQ"),
        Flashcard("ow8", "A place where birds are kept", "Aviary (Apiary = bees)", FlashcardCategory.OWS, "SSC Repeat"),
        Flashcard("ow9", "Fear of confined or closed spaces", "Claustrophobia (Agoraphobia = open spaces)", FlashcardCategory.OWS, "SSC Repeat"),
        Flashcard("ow10", "One who cannot be corrected or reformed", "Incorrigible", FlashcardCategory.OWS, "CGL Tier-2"),
        Flashcard("ow11", "That which cannot be read easily", "Illegible (Ineligible = not qualified)", FlashcardCategory.OWS, "SSC Repeat"),
        Flashcard("ow12", "A person who leaves their country to settle elsewhere", "Emigrant (Immigrant = enters a new country)", FlashcardCategory.OWS, "SSC Repeat"),
        Flashcard("ow13", "Murder of one's own brother", "Fratricide (Patricide = father; Regicide = king)", FlashcardCategory.OWS, "SSC Repeat"),
        Flashcard("ow14", "A person who is indifferent to pleasure or pain", "Stoic", FlashcardCategory.OWS, "SSC Repeat"),
        Flashcard("ow15", "Someone who collects stamps", "Philatelist (Numismatist = coins)", FlashcardCategory.OWS, "CGL PYQ"),
        Flashcard("ow16", "A lover of books", "Bibliophile", FlashcardCategory.OWS, "SSC Repeat"),
        Flashcard("ow17", "An office with high pay but no work", "Sinecure", FlashcardCategory.OWS, "CGL Tier-2"),
        Flashcard("ow18", "Lasting for a very short time", "Ephemeral / Transient", FlashcardCategory.OWS, "CGL PYQ"),
        Flashcard("ow19", "One who is hard to please", "Fastidious", FlashcardCategory.OWS, "SSC Repeat"),
        Flashcard("ow20", "A handwriting expert / art of beautiful writing", "Calligraphy (Cacography = bad handwriting)", FlashcardCategory.OWS, "SSC Repeat"),
        Flashcard("ow21", "One who pretends to be what they are not", "Hypocrite / Impostor", FlashcardCategory.OWS, "CHSL PYQ"),
        Flashcard("ow22", "A person who eats too much", "Glutton", FlashcardCategory.OWS, "SSC Repeat"),
        Flashcard("ow23", "A person who never drinks alcohol", "Teetotaller", FlashcardCategory.OWS, "SSC Repeat"),
        Flashcard("ow24", "One who believes in fate", "Fatalist", FlashcardCategory.OWS, "SSC Repeat"),
        Flashcard("ow25", "Words inscribed on a tomb", "Epitaph", FlashcardCategory.OWS, "SSC Repeat"),
        Flashcard("ow26", "A person who draws or makes maps", "Cartographer", FlashcardCategory.OWS, "CGL PYQ"),
        Flashcard("ow27", "Incapable of making mistakes", "Infallible", FlashcardCategory.OWS, "SSC Repeat"),
        Flashcard("ow28", "A person who doubts the existence of God", "Agnostic (Atheist = denies God)", FlashcardCategory.OWS, "CGL PYQ"),
        Flashcard("ow29", "Extreme obsession with stealing", "Kleptomania (Pyromania = fire)", FlashcardCategory.OWS, "CPO PYQ"),
        Flashcard("ow30", "A list of books / systematic catalog", "Catalogue / Bibliography", FlashcardCategory.OWS, "CHSL PYQ"),

        // === 3. HIGH-FREQ VOCAB (30 SSC PYQs) ===
        Flashcard("vc1", "Abase", "To humiliate or degrade. (Syn: Demean, Belittle)", FlashcardCategory.VOCAB, "Synonym"),
        Flashcard("vc2", "Benevolent", "Kind, charitable, well-meaning. (Ant: Malevolent)", FlashcardCategory.VOCAB, "Antonym"),
        Flashcard("vc3", "Candid", "Frank, honest, outspoken. (Syn: Forthright)", FlashcardCategory.VOCAB, "Synonym"),
        Flashcard("vc4", "Debacle", "A sudden, humiliating failure or collapse. (Syn: Fiasco)", FlashcardCategory.VOCAB, "CGL PYQ"),
        Flashcard("vc5", "Ebullient", "Overflowing with enthusiasm and energy. (Syn: Exuberant)", FlashcardCategory.VOCAB, "CGL Tier-2"),
        Flashcard("vc6", "Frugal", "Economical, thrifty. (Ant: Extravagant, Prodigal)", FlashcardCategory.VOCAB, "SSC Repeat"),
        Flashcard("vc7", "Garrulous", "Excessively talkative. (Syn: Loquacious; Ant: Taciturn)", FlashcardCategory.VOCAB, "SSC Repeat"),
        Flashcard("vc8", "Harbinger", "A forerunner or sign of something to come. (Syn: Herald)", FlashcardCategory.VOCAB, "CGL PYQ"),
        Flashcard("vc9", "Impeccable", "Flawless, faultless. (Syn: Unblemished)", FlashcardCategory.VOCAB, "SSC Repeat"),
        Flashcard("vc10", "Juxtapose", "To place side by side for comparison or contrast.", FlashcardCategory.VOCAB, "CGL PYQ"),
        Flashcard("vc11", "Lethargic", "Sluggish, lacking energy. (Syn: Torpid; Ant: Vigorous)", FlashcardCategory.VOCAB, "SSC Repeat"),
        Flashcard("vc12", "Magnanimous", "Generous and forgiving, especially toward a rival.", FlashcardCategory.VOCAB, "CGL PYQ"),
        Flashcard("vc13", "Nefarious", "Wicked, criminal, villainous. (Syn: Heinous)", FlashcardCategory.VOCAB, "CGL Tier-2"),
        Flashcard("vc14", "Obsolete", "Outdated, no longer in use. (Syn: Antiquated)", FlashcardCategory.VOCAB, "SSC Repeat"),
        Flashcard("vc15", "Pragmatic", "Practical and realistic rather than idealistic.", FlashcardCategory.VOCAB, "SSC Repeat"),
        Flashcard("vc16", "Quixotic", "Exceedingly idealistic and impractical.", FlashcardCategory.VOCAB, "CGL Tier-2"),
        Flashcard("vc17", "Reticent", "Reserved, reluctant to speak. (Syn: Taciturn)", FlashcardCategory.VOCAB, "SSC Repeat"),
        Flashcard("vc18", "Sycophant", "A flatterer who praises powerful people for gain. (Syn: Toady)", FlashcardCategory.VOCAB, "CGL PYQ"),
        Flashcard("vc19", "Tenacious", "Persistent, holding firmly to a goal. (Syn: Steadfast)", FlashcardCategory.VOCAB, "SSC Repeat"),
        Flashcard("vc20", "Ubiquitous", "Present everywhere at once. (Syn: Omnipresent)", FlashcardCategory.VOCAB, "SSC Repeat"),
        Flashcard("vc21", "Vacillate", "To waver between two opinions; be indecisive.", FlashcardCategory.VOCAB, "CGL PYQ"),
        Flashcard("vc22", "Zealous", "Passionate and fervent. (Ant: Apathetic)", FlashcardCategory.VOCAB, "SSC Repeat"),
        Flashcard("vc23", "Alacrity", "Brisk and cheerful readiness. (Syn: Eagerness)", FlashcardCategory.VOCAB, "CGL Tier-2"),
        Flashcard("vc24", "Capricious", "Unpredictable, changing mood suddenly. (Syn: Fickle)", FlashcardCategory.VOCAB, "SSC Repeat"),
        Flashcard("vc25", "Deleterious", "Causing harm or damage. (Syn: Pernicious, Detrimental)", FlashcardCategory.VOCAB, "CGL PYQ"),
        Flashcard("vc26", "Enervate", "To drain of energy or weaken. (Ant: Invigorate)", FlashcardCategory.VOCAB, "CGL Tier-2"),
        Flashcard("vc27", "Intrepid", "Fearless, adventurous. (Syn: Dauntless)", FlashcardCategory.VOCAB, "SSC Repeat"),
        Flashcard("vc28", "Mitigate", "To make less severe or painful. (Syn: Alleviate)", FlashcardCategory.VOCAB, "SSC Repeat"),
        Flashcard("vc29", "Ostentatious", "Showy, designed to impress. (Ant: Modest)", FlashcardCategory.VOCAB, "CGL PYQ"),
        Flashcard("vc30", "Perfunctory", "Done hastily without real interest or care. (Syn: Cursory)", FlashcardCategory.VOCAB, "CGL Tier-2"),

        // === 4. STATIC GK (30 SSC PYQs: Battles, Census 2011, Books, Instruments) ===
        Flashcard("gk1", "First Battle of Panipat (1526)", "Babur defeated Ibrahim Lodi → Founded Mughal Empire.", FlashcardCategory.STATIC_GK, "Battles"),
        Flashcard("gk2", "Battle of Khanwa (1527)", "Babur defeated Rana Sanga of Mewar.", FlashcardCategory.STATIC_GK, "Battles"),
        Flashcard("gk3", "Battle of Plassey (1757)", "Robert Clive defeated Siraj-ud-Daulah (betrayed by Mir Jafar).", FlashcardCategory.STATIC_GK, "Battles"),
        Flashcard("gk4", "Battle of Buxar (1764)", "Hector Munro defeated Mir Qasim + Shuja-ud-Daulah + Shah Alam II.", FlashcardCategory.STATIC_GK, "Battles"),
        Flashcard("gk5", "Third Battle of Panipat (1761)", "Ahmad Shah Abdali defeated the Marathas (Sadashivrao Bhau).", FlashcardCategory.STATIC_GK, "Battles"),
        Flashcard("gk6", "First & Second Battle of Tarain", "1191: Prithviraj Chauhan won; 1192: Muhammad Ghori won.", FlashcardCategory.STATIC_GK, "Battles"),
        Flashcard("gk7", "Battle of Haldighati (1576)", "Akbar's army (Raja Man Singh) vs Maharana Pratap.", FlashcardCategory.STATIC_GK, "Battles"),
        Flashcard("gk8", "Census 2011: Highest & Lowest Literacy", "Highest: Kerala (94.0%) | Lowest: Bihar (61.8%) | India: 74.04%.", FlashcardCategory.STATIC_GK, "Census 2011"),
        Flashcard("gk9", "Census 2011: Highest & Lowest Sex Ratio", "Highest: Kerala (1084) | Lowest: Haryana (879) | India: 943.", FlashcardCategory.STATIC_GK, "Census 2011"),
        Flashcard("gk10", "Census 2011: Population Density", "Highest: Bihar (1106/km²) | Lowest: Arunachal Pradesh (17/km²) | India: 382.", FlashcardCategory.STATIC_GK, "Census 2011"),
        Flashcard("gk11", "Census 2011: Decadal Growth Rate", "India: 17.7% | Highest: Meghalaya (27.9%) | Negative: Nagaland (−0.6%).", FlashcardCategory.STATIC_GK, "Census 2011"),
        Flashcard("gk12", "Census 2011: Most & Least Populous State", "Most: Uttar Pradesh | Least: Sikkim | UT Highest: Delhi.", FlashcardCategory.STATIC_GK, "Census 2011"),
        Flashcard("gk13", "Pt. Ravi Shankar & Vilayat Khan", "Sitar maestros (Ravi Shankar won Bharat Ratna 1999).", FlashcardCategory.STATIC_GK, "Instruments"),
        Flashcard("gk14", "Ustad Bismillah Khan", "Shehnai maestro (Bharat Ratna 2001; played at Red Fort 1947).", FlashcardCategory.STATIC_GK, "Instruments"),
        Flashcard("gk15", "Pt. Hariprasad Chaurasia & Pannalal Ghosh", "Flute (Bansuri) maestros.", FlashcardCategory.STATIC_GK, "Instruments"),
        Flashcard("gk16", "Ustad Zakir Hussain & Allah Rakha", "Tabla maestros (also Kishan Maharaj, Gudai Maharaj).", FlashcardCategory.STATIC_GK, "Instruments"),
        Flashcard("gk17", "Pt. Shivkumar Sharma & Bhajan Sopori", "Santoor maestros.", FlashcardCategory.STATIC_GK, "Instruments"),
        Flashcard("gk18", "Ustad Amjad Ali Khan & Ali Akbar Khan", "Sarod maestros.", FlashcardCategory.STATIC_GK, "Instruments"),
        Flashcard("gk19", "Ram Narayan & Ustad Sultan Khan", "Sarangi maestros.", FlashcardCategory.STATIC_GK, "Instruments"),
        Flashcard("gk20", "Arthashastra", "Written by Kautilya (Chanakya) — Mauryan statecraft & economics.", FlashcardCategory.STATIC_GK, "Books"),
        Flashcard("gk21", "Indica", "Written by Megasthenes (Greek ambassador to Chandragupta Maurya).", FlashcardCategory.STATIC_GK, "Books"),
        Flashcard("gk22", "Rajatarangini", "Written by Kalhana — History of the Kings of Kashmir.", FlashcardCategory.STATIC_GK, "Books"),
        Flashcard("gk23", "Harshacharita & Kadambari", "Written by Banabhatta (court poet of Harshavardhana).", FlashcardCategory.STATIC_GK, "Books"),
        Flashcard("gk24", "Akbarnama & Ain-i-Akbari", "Written by Abul Fazl in Persian.", FlashcardCategory.STATIC_GK, "Books"),
        Flashcard("gk25", "Poverty and Un-British Rule in India", "Dadabhai Naoroji (Drain of Wealth theory; Grand Old Man).", FlashcardCategory.STATIC_GK, "Books"),
        Flashcard("gk26", "The Discovery of India & Glimpses", "Jawaharlal Nehru (written in Ahmednagar Fort prison).", FlashcardCategory.STATIC_GK, "Books"),
        Flashcard("gk27", "Gulamgiri (1873)", "Jyotirao Phule (founder of Satyashodhak Samaj).", FlashcardCategory.STATIC_GK, "Books"),
        Flashcard("gk28", "Annihilation of Caste", "Dr. B.R. Ambedkar (also wrote Waiting for a Visa).", FlashcardCategory.STATIC_GK, "Books"),
        Flashcard("gk29", "Wings of Fire & Ignited Minds", "Dr. A.P.J. Abdul Kalam (with Arun Tiwari).", FlashcardCategory.STATIC_GK, "Books"),
        Flashcard("gk30", "Playing It My Way / The Test of My Life", "Sachin Tendulkar / Yuvraj Singh (SSC Sports Autobiographies).", FlashcardCategory.STATIC_GK, "Books")
    )

    fun parseBulkJson(rawJson: String, defaultCategory: FlashcardCategory): Result<List<Flashcard>> {
        return runCatching {
            val trimmed = rawJson.trim()
            if (trimmed.isEmpty()) error("Paste a JSON array of flashcards.")
            val arr = JSONArray(trimmed)
            if (arr.length() == 0) error("JSON array is empty.")
            val now = System.currentTimeMillis()
            buildList {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    val front = obj.optString("front", "").trim()
                    val back = obj.optString("back", "").trim()
                    if (front.isEmpty() || back.isEmpty()) {
                        error("Item #${i + 1} needs both 'front' and 'back' fields.")
                    }
                    val catStr = obj.optString("category", "").trim()
                    val cat = parseCategory(catStr) ?: defaultCategory
                    val tag = obj.optString("tag", "Custom").trim().ifEmpty { "Custom" }
                    add(
                        Flashcard(
                            id = "custom_${now}_$i",
                            front = front,
                            back = back,
                            category = cat,
                            tag = tag,
                            isCustom = true
                        )
                    )
                }
            }
        }
    }

    fun serializeCustomCards(cards: List<Flashcard>): String {
        val arr = JSONArray()
        cards.forEach { card ->
            arr.put(
                JSONObject().apply {
                    put("id", card.id)
                    put("front", card.front)
                    put("back", card.back)
                    put("category", card.category.name)
                    put("tag", card.tag)
                }
            )
        }
        return arr.toString()
    }

    fun deserializeCustomCards(json: String): List<Flashcard> {
        if (json.isBlank()) return emptyList()
        return runCatching {
            val arr = JSONArray(json)
            buildList {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    val cat = parseCategory(obj.optString("category", "")) ?: FlashcardCategory.VOCAB
                    add(
                        Flashcard(
                            id = obj.optString("id", "custom_$i"),
                            front = obj.getString("front"),
                            back = obj.getString("back"),
                            category = cat,
                            tag = obj.optString("tag", "Custom"),
                            isCustom = true
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    private fun parseCategory(raw: String): FlashcardCategory? {
        if (raw.isBlank()) return null
        val norm = raw.lowercase()
        return when {
            norm.contains("idiom") -> FlashcardCategory.IDIOMS
            norm.contains("ows") || norm.contains("one") || norm.contains("sub") -> FlashcardCategory.OWS
            norm.contains("vocab") -> FlashcardCategory.VOCAB
            norm.contains("gk") || norm.contains("static") -> FlashcardCategory.STATIC_GK
            else -> FlashcardCategory.entries.firstOrNull { it.name.equals(raw, ignoreCase = true) }
        }
    }
}
