package com.example.data

enum class GaMatchCategory(val label: String, val leftHeader: String, val rightHeader: String) {
    ARTICLES("Articles", "Article", "Provision"),
    FOLK_DANCES("Folk Dances", "Dance", "State"),
    RIVERS("Rivers", "Main River", "Tributary"),
    VITAMINS("Vitamins", "Nutrient", "Deficiency / Fact")
}

data class MatchPair(
    val id: String,
    val left: String,
    val right: String
)

data class HistoryEvent(
    val id: String,
    val title: String,
    val year: Int,
    val detail: String
)

object GaData {

    val matchBanks: Map<GaMatchCategory, List<MatchPair>> = mapOf(
        GaMatchCategory.ARTICLES to listOf(
            MatchPair("art14", "Article 14", "Equality before law"),
            MatchPair("art15", "Article 15", "No discrimination"),
            MatchPair("art17", "Article 17", "Abolition of Untouchability"),
            MatchPair("art18", "Article 18", "Abolition of Titles"),
            MatchPair("art19", "Article 19", "Six Freedoms of Speech"),
            MatchPair("art21", "Article 21", "Life & Personal Liberty"),
            MatchPair("art21a", "Article 21A", "Right to Education (6–14)"),
            MatchPair("art24", "Article 24", "No Child Labour (<14)"),
            MatchPair("art32", "Article 32", "Constitutional Remedies"),
            MatchPair("art40", "Article 40", "Village Panchayats"),
            MatchPair("art44", "Article 44", "Uniform Civil Code"),
            MatchPair("art50", "Article 50", "Judiciary ≠ Executive"),
            MatchPair("art51a", "Article 51A", "Fundamental Duties"),
            MatchPair("art52", "Article 52", "President of India"),
            MatchPair("art61", "Article 61", "President Impeachment"),
            MatchPair("art72", "Article 72", "President Pardoning Power"),
            MatchPair("art76", "Article 76", "Attorney General"),
            MatchPair("art108", "Article 108", "Joint Sitting of Parliament"),
            MatchPair("art110", "Article 110", "Money Bill Definition"),
            MatchPair("art112", "Article 112", "Annual Financial Statement"),
            MatchPair("art123", "Article 123", "President Ordinance"),
            MatchPair("art124", "Article 124", "Supreme Court Setup"),
            MatchPair("art148", "Article 148", "CAG of India"),
            MatchPair("art214", "Article 214", "High Courts for States"),
            MatchPair("art226", "Article 226", "High Court Writ Power"),
            MatchPair("art280", "Article 280", "Finance Commission"),
            MatchPair("art315", "Article 315", "UPSC & State PSCs"),
            MatchPair("art324", "Article 324", "Election Commission"),
            MatchPair("art352", "Article 352", "National Emergency"),
            MatchPair("art368", "Article 368", "Constitutional Amendment")
        ),
        GaMatchCategory.FOLK_DANCES to listOf(
            MatchPair("fd1", "Garba / Dandiya", "Gujarat"),
            MatchPair("fd2", "Bihu", "Assam"),
            MatchPair("fd3", "Lavani", "Maharashtra"),
            MatchPair("fd4", "Ghoomar", "Rajasthan"),
            MatchPair("fd5", "Bhangra / Giddha", "Punjab"),
            MatchPair("fd6", "Yakshagana", "Karnataka"),
            MatchPair("fd7", "Rouf", "Jammu & Kashmir"),
            MatchPair("fd8", "Kalbelia", "Rajasthan (Sapera)"),
            MatchPair("fd9", "Nautanki", "Uttar Pradesh"),
            MatchPair("fd10", "Kuchipudi", "Andhra Pradesh"),
            MatchPair("fd11", "Kathakali", "Kerala"),
            MatchPair("fd12", "Mohiniyattam", "Kerala (Solo)"),
            MatchPair("fd13", "Sattriya", "Assam (Classical)"),
            MatchPair("fd14", "Odissi", "Odisha"),
            MatchPair("fd15", "Bharatanatyam", "Tamil Nadu"),
            MatchPair("fd16", "Cheraw (Bamboo)", "Mizoram"),
            MatchPair("fd17", "Hojagiri", "Tripura"),
            MatchPair("fd18", "Nati", "Himachal Pradesh"),
            MatchPair("fd19", "Fugdi", "Goa"),
            MatchPair("fd20", "Panthi", "Chhattisgarh"),
            MatchPair("fd21", "Karma / Chhau", "Jharkhand"),
            MatchPair("fd22", "Dollu Kunitha", "Karnataka (Drum)"),
            MatchPair("fd23", "Theyyam", "North Kerala"),
            MatchPair("fd24", "Wangala", "Meghalaya"),
            MatchPair("fd25", "Bidesia / Jat-Jatin", "Bihar"),
            MatchPair("fd26", "Matki / Jawara", "Madhya Pradesh"),
            MatchPair("fd27", "Chholiya", "Uttarakhand"),
            MatchPair("fd28", "Chang Lo", "Nagaland"),
            MatchPair("fd29", "Thang-Ta", "Manipur"),
            MatchPair("fd30", "Gotipua", "Odisha (Folk)")
        ),
        GaMatchCategory.RIVERS to listOf(
            MatchPair("rv1", "Ganga (Longest)", "Yamuna"),
            MatchPair("rv2", "Ganga (Sorrow of Bihar)", "Kosi"),
            MatchPair("rv3", "Ganga (Right Bank)", "Son"),
            MatchPair("rv4", "Ganga (Lucknow)", "Gomti"),
            MatchPair("rv5", "Ganga (Nepal)", "Gandak"),
            MatchPair("rv6", "Yamuna (Ravines)", "Chambal"),
            MatchPair("rv7", "Yamuna (Vindhyas)", "Betwa"),
            MatchPair("rv8", "Yamuna (Bundelkhand)", "Ken"),
            MatchPair("rv9", "Indus (Srinagar)", "Jhelum"),
            MatchPair("rv10", "Indus (Largest Trib.)", "Chenab"),
            MatchPair("rv11", "Indus (Bhakra Dam)", "Sutlej"),
            MatchPair("rv12", "Indus (Himachal)", "Beas"),
            MatchPair("rv13", "Brahmaputra (Arunachal)", "Lohit"),
            MatchPair("rv14", "Brahmaputra (Largest)", "Subansiri"),
            MatchPair("rv15", "Brahmaputra (Bhutan)", "Manas"),
            MatchPair("rv16", "Brahmaputra (Sikkim)", "Teesta"),
            MatchPair("rv17", "Godavari (Largest)", "Pranhita"),
            MatchPair("rv18", "Godavari (Chhattisgarh)", "Indravati"),
            MatchPair("rv19", "Godavari (Right Bank)", "Manjira"),
            MatchPair("rv20", "Krishna (Hampi)", "Tungabhadra"),
            MatchPair("rv21", "Krishna (Longest)", "Bhima"),
            MatchPair("rv22", "Krishna (Maharashtra)", "Koyna"),
            MatchPair("rv23", "Krishna (Hyderabad)", "Musi"),
            MatchPair("rv24", "Kaveri (Wayanad)", "Kabini"),
            MatchPair("rv25", "Kaveri (Karnataka)", "Hemavati"),
            MatchPair("rv26", "Narmada (Longest)", "Tawa"),
            MatchPair("rv27", "Mahanadi (Longest)", "Seonath"),
            MatchPair("rv28", "Mahanadi (Odisha)", "Tel"),
            MatchPair("rv29", "Tapi (Maharashtra)", "Purna"),
            MatchPair("rv30", "Damodar (Jharkhand)", "Barakar")
        ),
        GaMatchCategory.VITAMINS to listOf(
            MatchPair("vt1", "Vitamin A (Retinol)", "Night Blindness"),
            MatchPair("vt2", "Vitamin B1 (Thiamine)", "Beriberi"),
            MatchPair("vt3", "Vitamin B2 (Riboflavin)", "Cheilosis / Cracked Lips"),
            MatchPair("vt4", "Vitamin B3 (Niacin)", "Pellagra (3 Ds)"),
            MatchPair("vt5", "Vitamin B5 (Pantothenic)", "Paresthesia"),
            MatchPair("vt6", "Vitamin B6 (Pyridoxine)", "Microcytic Anemia"),
            MatchPair("vt7", "Vitamin B7 (Biotin)", "Hair Loss / Dermatitis"),
            MatchPair("vt8", "Vitamin B9 (Folic Acid)", "Megaloblastic Anemia"),
            MatchPair("vt9", "Vitamin B12 (Cobalamin)", "Pernicious Anemia"),
            MatchPair("vt10", "Vitamin C (Ascorbic)", "Scurvy / Bleeding Gums"),
            MatchPair("vt11", "Vitamin D (Calciferol)", "Rickets (Children)"),
            MatchPair("vt12", "Vitamin D (Adults)", "Osteomalacia"),
            MatchPair("vt13", "Vitamin E (Tocopherol)", "Infertility / Weakness"),
            MatchPair("vt14", "Vitamin K (Phylloquinone)", "No Blood Clotting"),
            MatchPair("vt15", "Vitamin A (Severe)", "Xerophthalmia"),
            MatchPair("vt16", "Iodine Deficiency", "Goitre (Thyroid)"),
            MatchPair("vt17", "Iron Deficiency", "Haemoglobin Anemia"),
            MatchPair("vt18", "Calcium Deficiency", "Osteoporosis"),
            MatchPair("vt19", "Protein Only", "Kwashiorkor"),
            MatchPair("vt20", "Protein + Calorie", "Marasmus"),
            MatchPair("vt21", "Sodium Deficiency", "Hyponatremia"),
            MatchPair("vt22", "Potassium Deficiency", "Hypokalemia"),
            MatchPair("vt23", "Fluoride Deficiency", "Dental Caries"),
            MatchPair("vt24", "Cobalt Metal Core", "Vitamin B12"),
            MatchPair("vt25", "Water-Soluble Pair", "Vitamins B & C"),
            MatchPair("vt26", "Fat-Soluble Group", "Vitamins A, D, E, K"),
            MatchPair("vt27", "Sunshine Vitamin", "Vitamin D"),
            MatchPair("vt28", "Beauty / Antioxidant", "Vitamin E"),
            MatchPair("vt29", "Gut Bacteria Synthesize", "Vitamin K & B12"),
            MatchPair("vt30", "Zinc Deficiency", "Stunted Growth")
        )
    )

    // 35 Major Indian Modern History Events (1857–1947) for Chronology Sorter
    val modernHistoryEvents: List<HistoryEvent> = listOf(
        HistoryEvent("mh1", "Revolt of 1857 (Sepoy Mutiny)", 1857, "Started at Meerut (May 10, 1857); ended Company rule."),
        HistoryEvent("mh2", "Formation of Indian National Congress", 1885, "Founded by A.O. Hume in Bombay; 1st President W.C. Bonnerjee."),
        HistoryEvent("mh3", "Partition of Bengal", 1905, "Announced by Lord Curzon; sparked Swadeshi Movement."),
        HistoryEvent("mh4", "Formation of All-India Muslim League", 1906, "Founded at Dhaka by Nawab Salimullah & Aga Khan."),
        HistoryEvent("mh5", "Surat Split of INC", 1907, "Moderates vs Extremists split; President Rash Behari Ghosh."),
        HistoryEvent("mh6", "Morley-Minto Reforms (Act of 1909)", 1909, "Introduced separate electorates for Muslims."),
        HistoryEvent("mh7", "Delhi Durbar & Capital Shift", 1911, "Bengal partition annulled; capital shifted Calcutta → Delhi."),
        HistoryEvent("mh8", "Ghadar Party Founded", 1913, "Founded in San Francisco by Lala Hardayal & Sohan Singh Bhakna."),
        HistoryEvent("mh9", "Mahatma Gandhi Returns to India", 1915, "Jan 9, 1915 from South Africa (Pravasi Bharatiya Divas)."),
        HistoryEvent("mh10", "Lucknow Pact & Home Rule League", 1916, "INC–League unity & Moderates–Extremists reunion; Tilak & Besant."),
        HistoryEvent("mh11", "Champaran Satyagraha", 1917, "Gandhi's 1st Satyagraha in India against Tinkathia indigo system."),
        HistoryEvent("mh12", "Kheda Satyagraha & Ahmedabad Mill", 1918, "Gandhi's 1st hunger strike (Ahmedabad) & non-cooperation (Kheda)."),
        HistoryEvent("mh13", "Rowlatt Act & Jallianwala Bagh", 1919, "April 13, 1919 Amritsar massacre under General Dyer."),
        HistoryEvent("mh14", "Non-Cooperation Movement Launched", 1920, "Aug 1, 1920; merged with Khilafat Movement."),
        HistoryEvent("mh15", "Chauri Chaura Incident", 1922, "Feb 1922 (Gorakhpur); Gandhi called off Non-Cooperation."),
        HistoryEvent("mh16", "Swaraj Party Formed", 1923, "Founded by C.R. Das & Motilal Nehru for council entry."),
        HistoryEvent("mh17", "Belgaum INC Session", 1924, "Only INC session presided over by Mahatma Gandhi."),
        HistoryEvent("mh18", "Kakori Train Action", 1925, "HRA revolutionaries Ram Prasad Bismil & Ashfaqulla Khan."),
        HistoryEvent("mh19", "Simon Commission Arrives in India", 1928, "All-white commission; Lala Lajpat Rai martyred in protests."),
        HistoryEvent("mh20", "Lahore Session (Purna Swaraj)", 1929, "Presided by Jawaharlal Nehru; Jan 26 declared Independence Day."),
        HistoryEvent("mh21", "Dandi March (Salt Satyagraha)", 1930, "March 12 – April 6, 1930; launched Civil Disobedience."),
        HistoryEvent("mh22", "Gandhi-Irwin Pact", 1931, "March 5, 1931; Gandhi agreed to attend 2nd Round Table."),
        HistoryEvent("mh23", "Poona Pact (Gandhi & Ambedkar)", 1932, "Sept 1932 at Yerwada Jail; reserved seats instead of separate electorates."),
        HistoryEvent("mh24", "Government of India Act, 1935", 1935, "Provincial autonomy & blueprint for Federal India / RBI."),
        HistoryEvent("mh25", "Forward Bloc Founded by Subhas Bose", 1939, "Formed after Tripuri session resignation."),
        HistoryEvent("mh26", "August Offer by Lord Linlithgow", 1940, "Dominion status promised after WWII; rejected by INC."),
        HistoryEvent("mh27", "Cripps Mission", 1942, "March 1942; Gandhi called it a 'post-dated cheque'."),
        HistoryEvent("mh28", "Quit India Movement (Aug Kranti)", 1942, "Aug 8, 1942 at Gowalia Tank, Bombay — 'Do or Die'."),
        HistoryEvent("mh29", "Azad Hind Government Proclaimed", 1943, "Oct 21, 1943 in Singapore by Netaji Subhas Chandra Bose."),
        HistoryEvent("mh30", "C. Rajagopalachari (CR) Formula", 1944, "Proposal to resolve INC–Muslim League deadlock."),
        HistoryEvent("mh31", "Wavell Plan & Shimla Conference", 1945, "June 1945; failed over Muslim League's sole-spokesman claim."),
        HistoryEvent("mh32", "Royal Indian Navy (RIN) Mutiny", 1946, "Feb 1946 aboard HMIS Talwar in Bombay."),
        HistoryEvent("mh33", "Cabinet Mission Plan", 1946, "Pethick-Lawrence, Cripps, Alexander; set up Constituent Assembly."),
        HistoryEvent("mh34", "Mountbatten Plan (June 3 Plan)", 1947, "Partition & transfer of power blueprint; Indian Independence Act."),
        HistoryEvent("mh35", "Direct Action Day", 1946, "Aug 16, 1946 called by Muslim League.")
    )

    fun dealMatchRound(category: GaMatchCategory): List<MatchPair> {
        val pool = matchBanks[category].orEmpty()
        return pool.shuffled().take(5)
    }

    fun dealChronologyRound(): List<HistoryEvent> {
        // Ensure all 4 events have STRICTLY DISTINCT years so ordering is 100% unambiguous
        val shuffled = modernHistoryEvents.shuffled()
        val picked = mutableListOf<HistoryEvent>()
        val usedYears = mutableSetOf<Int>()
        for (ev in shuffled) {
            if (ev.year !in usedYears) {
                picked.add(ev)
                usedYears.add(ev.year)
            }
            if (picked.size == 4) break
        }
        return picked.shuffled()
    }
}
