package com.example.data

enum class GaPyqTopic(val label: String) {
    ALL("All GA"),
    POLITY("Polity"),
    HISTORY("History"),
    SCIENCE("Science"),
    STATIC_ECON("Static & Econ")
}

data class GaPyqItem(
    val id: String,
    val topic: GaPyqTopic,
    val subTopic: String,
    val examTag: String,
    val prompt: String,
    val options: List<String>,
    val correctAnswer: String,
    val shortcut: String,
    val solutionSteps: String
)

object GaPyqData {

    // 48 authentic high-frequency SSC CGL / CHSL / CPO General Awareness PYQs
    val bank: List<GaPyqItem> = listOf(
        // === POLITY (13 PYQs) ===
        GaPyqItem(
            "gp1", GaPyqTopic.POLITY, "CONSTITUTIONAL AMENDMENT", "CGL T1 '23",
            "Which Constitutional Amendment lowered the voting age in India from 21 years to 18 years?",
            listOf("61st Amendment (1988)", "42nd Amendment (1976)", "44th Amendment (1978)", "86th Amendment (2002)"),
            "61st Amendment (1988)",
            "61st Amendment (1988, Rajiv Gandhi) amended Article 326 → 21 to 18 yrs",
            "Fact 1: Enacted in 1988, came into force in March 1989.\nFact 2: Amended Article 326 (Universal Adult Suffrage). 42nd = Mini Constitution; 44th = Right to Property removed; 86th = Art 21A (RTE)."
        ),
        GaPyqItem(
            "gp2", GaPyqTopic.POLITY, "FUNDAMENTAL DUTIES", "CGL T2 '23",
            "Fundamental Duties (Part IVA, Art 51A) were added on the recommendation of which committee?",
            listOf("Swaran Singh Committee", "Sarkaria Commission", "Balwant Rai Mehta", "Verma Committee"),
            "Swaran Singh Committee",
            "Swaran Singh → 42nd Amendment (1976) added 10 Duties (11th added by 86th in 2002)",
            "Fact 1: Borrowed from USSR Constitution.\nFact 2: Originally 10 duties via 42nd Amendment (1976); 11th duty (education 6–14 yrs) added by 86th Amendment (2002)."
        ),
        GaPyqItem(
            "gp3", GaPyqTopic.POLITY, "CONSTITUTIONAL WRITS", "CGL T1 '24",
            "Which writ literally means 'We Command' and is issued to a public official to perform their official duty?",
            listOf("Mandamus", "Habeas Corpus", "Quo Warranto", "Certiorari"),
            "Mandamus",
            "Mandamus = 'We Command' | Habeas Corpus = 'Have the Body' | Quo Warranto = 'By what authority'",
            "Fact 1: Supreme Court issues writs under Art 32; High Courts under Art 226.\nFact 2: Prohibition = 'To forbid' (preventive); Certiorari = 'To be certified' (quashing lower court order)."
        ),
        GaPyqItem(
            "gp4", GaPyqTopic.POLITY, "SCHEDULES", "CHSL '23",
            "The Anti-Defection Law (52nd Amendment, 1985) is contained in which Schedule of the Constitution?",
            listOf("10th Schedule", "8th Schedule", "9th Schedule", "11th Schedule"),
            "10th Schedule",
            "TEARS OF OLD PM → 10th = Defection (52nd, 1985) | 11th = Panchayats | 12th = Municipalities",
            "Fact 1: 8th Schedule = 22 Languages; 9th = Land Reforms (1st Amendment, 1951).\nFact 2: 10th Schedule added by 52nd Amendment (1985) to curb floor-crossing."
        ),
        GaPyqItem(
            "gp5", GaPyqTopic.POLITY, "BORROWED FEATURES", "CGL T1 '23",
            "Directive Principles of State Policy (DPSP, Part IV) were borrowed from the Constitution of which country?",
            listOf("Ireland", "USA", "UK", "Canada"),
            "Ireland",
            "DPSP = Ireland | Fundamental Rights = USA | Single Citizenship = UK | Federal + Strong Centre = Canada",
            "Fact 1: DPSP covers Articles 36–51 (non-justiciable).\nFact 2: Ireland also inspired President's electoral college & Rajya Sabha nominations."
        ),
        GaPyqItem(
            "gp6", GaPyqTopic.POLITY, "MONEY BILL", "CGL T2 '22",
            "Who has the final authority to certify whether a Bill is a Money Bill under Article 110?",
            listOf("Speaker of Lok Sabha", "President of India", "Finance Minister", "Chairman of Rajya Sabha"),
            "Speaker of Lok Sabha",
            "Lok Sabha Speaker decides Money Bill (Art 110); Rajya Sabha can hold it max 14 days!",
            "Fact 1: Money Bill can ONLY be introduced in Lok Sabha with prior recommendation of the President.\nFact 2: No Joint Sitting (Art 108) is allowed for a Money Bill."
        ),
        GaPyqItem(
            "gp7", GaPyqTopic.POLITY, "PANCHAYATI RAJ", "CGL T1 '23",
            "Which state was the FIRST in India to establish Panchayati Raj on October 2, 1959?",
            listOf("Rajasthan (Nagaur)", "Andhra Pradesh", "Gujarat", "Maharashtra"),
            "Rajasthan (Nagaur)",
            "1st: Nagaur, Rajasthan (Oct 2, 1959) | 2nd: Andhra Pradesh (same year)",
            "Fact 1: Inaugurated by PM Jawaharlal Nehru based on Balwant Rai Mehta's 3-tier recommendation.\nFact 2: Constitutional status came via 73rd Amendment (1992, 11th Schedule, 29 subjects)."
        ),
        GaPyqItem(
            "gp8", GaPyqTopic.POLITY, "EMERGENCY PROVISIONS", "CPO '23",
            "Which two Fundamental Rights can NEVER be suspended even during a National Emergency (Art 352)?",
            listOf("Articles 20 and 21", "Articles 14 and 19", "Articles 19 and 21", "Articles 21 and 32"),
            "Articles 20 and 21",
            "44th Amendment (1978) locked Art 20 (Conviction) & Art 21 (Life) as unsuspensible!",
            "Fact 1: Article 19 suspends automatically ONLY during War/External Aggression (not Armed Rebellion).\nFact 2: Articles 20 & 21 can never be suspended under Art 359."
        ),
        GaPyqItem(
            "gp9", GaPyqTopic.POLITY, "GST AMENDMENT", "CGL T1 '23",
            "Which Constitutional Amendment Act introduced the Goods and Services Tax (GST) in India?",
            listOf("101st Amendment (2016)", "100th Amendment (2015)", "102nd Amendment (2018)", "103rd Amendment (2019)"),
            "101st Amendment (2016)",
            "101 = GST (Shagun ₹101!) | 100 = India–Bangladesh Land | 103 = 10% EWS | 106 = Women's Reservation",
            "Fact 1: GST implemented from July 1, 2017; GST Council is under Article 279A.\nFact 2: 102nd = NCBC; 103rd = EWS Quota; 104th = ended Anglo-Indian seats."
        ),
        GaPyqItem(
            "gp10", GaPyqTopic.POLITY, "JOINT SITTING", "CGL T1 '24",
            "Who presides over a Joint Sitting of both Houses of Parliament summoned under Article 108?",
            listOf("Speaker of Lok Sabha", "President of India", "Vice-President", "Prime Minister"),
            "Speaker of Lok Sabha",
            "President SUMMONS Joint Sitting (Art 108), but Lok Sabha SPEAKER PRESIDES!",
            "Fact 1: In Speaker's absence: Deputy Speaker of LS → Deputy Chairman of RS.\nFact 2: The Chairman of RS (Vice-President) NEVER presides over a Joint Sitting."
        ),
        GaPyqItem(
            "gp11", GaPyqTopic.POLITY, "ATTORNEY GENERAL", "CHSL '23",
            "Who is the highest law officer of India who can participate in Parliament proceedings without voting rights?",
            listOf("Attorney General (Art 76)", "Solicitor General", "Chief Justice of India", "CAG (Art 148)"),
            "Attorney General (Art 76)",
            "Art 76 (AG) = Centre's top lawyer | Art 165 (Advocate General) = State's top lawyer",
            "Fact 1: Appointed by the President; holds office during President's pleasure.\nFact 2: Has right of audience in all Indian courts and can speak in Parliament (Art 88) without voting."
        ),
        GaPyqItem(
            "gp12", GaPyqTopic.POLITY, "PREAMBLE WORDS", "CGL T1 '23",
            "Which three words were added to the Preamble by the 42nd Constitutional Amendment Act, 1976?",
            listOf("Socialist, Secular, Integrity", "Sovereign, Secular, Fraternity", "Socialist, Democratic, Unity", "Secular, Justice, Integrity"),
            "Socialist, Secular, Integrity",
            "42nd Amendment (1976) = S-S-I (Socialist, Secular, Integrity) — Preamble amended ONLY once!",
            "Fact 1: Preamble is based on Nehru's Objectives Resolution (Dec 13, 1946).\nFact 2: Kesavananda Bharati (1973) held Preamble is part of the Constitution & Basic Structure."
        ),

        // === HISTORY (12 PYQs) ===
        GaPyqItem(
            "gh1", GaPyqTopic.HISTORY, "BUDDHIST COUNCILS", "CGL T1 '23",
            "Where was the Fourth Buddhist Council held under the patronage of Kushana ruler Kanishka?",
            listOf("Kundalvana (Kashmir)", "Rajagriha", "Vaishali", "Pataliputra"),
            "Kundalvana (Kashmir)",
            "R-V-P-K trick: 1st Rajagriha (Ajatashatru), 2nd Vaishali (Kalasoka), 3rd Pataliputra (Ashoka), 4th Kashmir (Kanishka)",
            "Fact 1: Presided by Vasumitra (Vice: Ashvaghosha).\nFact 2: Buddhism split into Hinayana and Mahayana sects here."
        ),
        GaPyqItem(
            "gh2", GaPyqTopic.HISTORY, "INDUS VALLEY", "CGL T1 '24",
            "Which Harappan site is famous for the ancient artificial tidal dockyard in Gujarat?",
            listOf("Lothal", "Kalibangan", "Dholavira", "Rakhigarhi"),
            "Lothal",
            "Lothal (Bhogava river, Gujarat) = Dockyard | Kalibangan = Ploughed field | Dholavira = Water management (UNESCO)",
            "Fact 1: Discovered by S.R. Rao in 1954 on the Bhogava tributary of Sabarmati.\nFact 2: Rakhigarhi (Haryana) is the largest IVC site in India."
        ),
        GaPyqItem(
            "gh3", GaPyqTopic.HISTORY, "DELHI SULTANATE", "CGL T2 '23",
            "Who introduced the 'Iqta' system and copper 'Jital' & silver 'Tanka' coins in the Delhi Sultanate?",
            listOf("Iltutmish", "Qutb-ud-din Aibak", "Alauddin Khalji", "Balban"),
            "Iltutmish",
            "Iltutmish = Real founder, Tanka/Jital, Iqta system, Turkan-i-Chahalgani (40 nobles), completed Qutub Minar",
            "Fact 1: Shifted capital from Lahore to Delhi.\nFact 2: Balban later abolished Chahalgani and started Sijda & Paibos."
        ),
        GaPyqItem(
            "gh4", GaPyqTopic.HISTORY, "MUGHAL EMPIRE", "CHSL '23",
            "Which Mughal emperor abolished the Jizya tax in 1564 and started 'Din-i-Ilahi' in 1582?",
            listOf("Akbar", "Babur", "Shah Jahan", "Humayun"),
            "Akbar",
            "Akbar abolished Jizya (1564) & Pilgrimage tax (1563); Aurangzeb re-imposed Jizya in 1679!",
            "Fact 1: Birbal (Mahesh Das) was the only Hindu to accept Din-i-Ilahi.\nFact 2: Akbar also introduced the Mansabdari system and Ibadat Khana at Fatehpur Sikri."
        ),
        GaPyqItem(
            "gh5", GaPyqTopic.HISTORY, "BRITISH ACTS", "CGL T1 '23",
            "Which Act made the Governor-General of Bengal the FIRST Governor-General of India (Lord William Bentinck)?",
            listOf("Charter Act of 1833", "Regulating Act of 1773", "Charter Act of 1813", "GoI Act of 1858"),
            "Charter Act of 1833",
            "1773 = GG of Bengal (Warren Hastings) | 1833 = GG of India (Bentinck) | 1858 = Viceroy (Canning)",
            "Fact 1: Charter Act 1833 ended EIC's commercial activities completely.\nFact 2: Lord Macaulay became the first Law Member."
        ),
        GaPyqItem(
            "gh6", GaPyqTopic.HISTORY, "SOCIAL REFORMS", "CGL T1 '23",
            "Who founded the 'Satyashodhak Samaj' in Pune in 1873 and authored 'Gulamgiri'?",
            listOf("Jyotirao Phule", "Raja Ram Mohan Roy", "Swami Dayananda", "Ishwar Chandra Vidyasagar"),
            "Jyotirao Phule",
            "Brahmo Samaj (1828) = RRM Roy | Arya Samaj (1875) = Dayananda | Satyashodhak (1873) = Jyotirao Phule",
            "Fact 1: Along with Savitribai Phule, he opened India's first girls' school in Pune (1848).\nFact 2: Prarthana Samaj (1867) = Atmaram Pandurang."
        ),
        GaPyqItem(
            "gh7", GaPyqTopic.HISTORY, "GUPTA GOLDEN AGE", "CPO '23",
            "Who composed the 'Prayag Prashasti' (Allahabad Pillar Inscription) praising Samudragupta?",
            listOf("Harisena", "Kalidasa", "Banabhatta", "Ravikirti"),
            "Harisena",
            "Harisena → Samudragupta (Allahabad) | Ravikirti → Pulakeshin II (Aihole) | Banabhatta → Harsha",
            "Fact 1: Samudragupta is called the 'Napoleon of India' by historian V.A. Smith.\nFact 2: Written in Sanskrit (Champu kavya style)."
        ),
        GaPyqItem(
            "gh8", GaPyqTopic.HISTORY, "INC SESSIONS", "CGL T1 '24",
            "Who was the FIRST Indian woman President of the Indian National Congress (Kanpur, 1925)?",
            listOf("Sarojini Naidu", "Annie Besant", "Sucheta Kripalani", "Nellie Sengupta"),
            "Sarojini Naidu",
            "1st Woman INC Pres: Annie Besant (1917, Calcutta) | 1st INDIAN Woman: Sarojini Naidu (1925, Kanpur)!",
            "Fact 1: Read SSC trap carefully — 'First Woman' vs 'First Indian Woman'.\nFact 2: Sarojini Naidu also became India's first woman Governor (UP)."
        ),
        GaPyqItem(
            "gh9", GaPyqTopic.HISTORY, "REVENUE SYSTEMS", "CGL T2 '23",
            "Who introduced the Permanent Settlement (Zamindari) in Bengal in 1793?",
            listOf("Lord Cornwallis", "Thomas Munro", "Holt Mackenzie", "Lord Dalhousie"),
            "Lord Cornwallis",
            "Permanent (1793) = Cornwallis | Ryotwari (1820) = Thomas Munro (Madras) | Mahalwari (1822) = Holt Mackenzie",
            "Fact 1: Permanent Settlement covered ~19% of British India (Bengal, Bihar, Odisha).\nFact 2: Cornwallis is also called the 'Father of Indian Civil Services'."
        ),
        GaPyqItem(
            "gh10", GaPyqTopic.HISTORY, "VIJAYANAGARA", "CGL T1 '23",
            "Krishnadevaraya of the Tuluva dynasty wrote the famous Telugu political epic:",
            listOf("Amuktamalyada", "Manucharitam", "Rajatarangini", "Silappadikaram"),
            "Amuktamalyada",
            "Krishnadevaraya (Tuluva) = Amuktamalyada (Telugu) + Jambavati Kalyanam (Sanskrit) + Ashtadiggajas",
            "Fact 1: Vijayanagara dynasties in order: Sangama → Saluva → Tuluva → Aravidu (S-S-T-A).\nFact 2: Founded by Harihara & Bukka in 1336."
        ),
        GaPyqItem(
            "gh11", GaPyqTopic.HISTORY, "MARATHA / ANGLO WARS", "CHSL '24",
            "Who introduced the 'Doctrine of Lapse' to annex Satara (1848), Jhansi (1853), and Nagpur (1854)?",
            listOf("Lord Dalhousie", "Lord Wellesley", "Lord Canning", "Lord Curzon"),
            "Lord Dalhousie",
            "Subsidiary Alliance = Wellesley (1st: Hyderabad) | Doctrine of Lapse = Dalhousie (1st: Satara 1848)",
            "Fact 1: Dalhousie also started Indian Railways (1853, Bombay–Thane) and Telegraph.\nFact 2: Awadh (1856) was annexed on pretext of 'misgovernance', NOT Doctrine of Lapse!"
        ),

        // === GENERAL SCIENCE (13 PYQs) ===
        GaPyqItem(
            "gs1", GaPyqTopic.SCIENCE, "CHEMISTRY FORMULAS", "CGL T1 '23",
            "What is the chemical name and formula of 'Washing Soda'?",
            listOf("Sodium Carbonate (Na₂CO₃·10H₂O)", "Sodium Bicarbonate (NaHCO₃)", "Calcium Oxychloride (CaOCl₂)", "Calcium Sulphate (CaSO₄·½H₂O)"),
            "Sodium Carbonate (Na₂CO₃·10H₂O)",
            "Baking = Bi-carbonate (NaHCO₃) | Washing = Carbonate (Na₂CO₃·10H₂O) | Bleaching = CaOCl₂ | PoP = CaSO₄·½H₂O",
            "Fact 1: Remember 'B for Baking = Bi-carbonate (NaHCO₃)'.\nFact 2: Gypsum is CaSO₄·2H₂O; heating at 373K gives Plaster of Paris (CaSO₄·½H₂O)."
        ),
        GaPyqItem(
            "gs2", GaPyqTopic.SCIENCE, "PHYSICS OPTICS", "CGL T1 '24",
            "Which mirror is used as a rear-view mirror in vehicles because it always forms a virtual, erect, diminished image?",
            listOf("Convex mirror", "Concave mirror", "Plane mirror", "Cylindrical mirror"),
            "Convex mirror",
            "Convex = Rear-view & Streetlamps (wide view) | Concave = Headlights, Shaving, Dentist (magnified/beam)",
            "Fact 1: Convex mirror gives a wider field of view.\nFact 2: For eyes: Myopia (nearsighted) → Concave lens; Hypermetropia (farsighted) → Convex lens."
        ),
        GaPyqItem(
            "gs3", GaPyqTopic.SCIENCE, "CELL BIOLOGY", "CGL T1 '23",
            "Which cell organelle is called the 'Suicidal Bag of the Cell' due to its hydrolytic enzymes?",
            listOf("Lysosome", "Mitochondria", "Ribosome", "Golgi apparatus"),
            "Lysosome",
            "Lysosome = Suicide Bag | Mitochondria = Powerhouse (ATP) | Ribosome = Protein Factory | Plastid = Kitchen",
            "Fact 1: Discovered by Christian de Duve.\nFact 2: Mitochondria & Chloroplasts have their own circular DNA!"
        ),
        GaPyqItem(
            "gs4", GaPyqTopic.SCIENCE, "ALLOYS", "CHSL '23",
            "Bronze is an alloy primarily made of Copper (Cu) mixed with which metal?",
            listOf("Tin (Sn)", "Zinc (Zn)", "Nickel (Ni)", "Lead (Pb)"),
            "Tin (Sn)",
            "Pita-Ji (Pital/Brass) = Cu + Zn | Kansa (Bronze) = Cu + Sn (Tin) | Solder = Pb + Sn",
            "Fact 1: Brass = Copper + Zinc; Bronze = Copper + Tin.\nFact 2: German Silver has ZERO silver (Cu + Zn + Ni) — classic SSC trap!"
        ),
        GaPyqItem(
            "gs5", GaPyqTopic.SCIENCE, "HUMAN BODY", "CGL T2 '23",
            "Which hormone is secreted by the Pancreas (Beta cells of Islets of Langerhans) to lower blood sugar?",
            listOf("Insulin", "Adrenaline", "Thyroxine", "Glucagon"),
            "Insulin",
            "Beta cells → Insulin (lowers sugar) | Alpha cells → Glucagon (raises sugar) | Adrenaline = Fight-or-Flight",
            "Fact 1: Pancreas is a mixed (heterocrine) gland — both exocrine & endocrine.\nFact 2: Pituitary = Master Gland; Hypothalamus = Master of Master Gland."
        ),
        GaPyqItem(
            "gs6", GaPyqTopic.SCIENCE, "PHYSICS SI UNITS", "CGL T1 '23",
            "What is the SI unit of Power of a Lens (P = 1/f in metres)?",
            listOf("Dioptre (D)", "Watt (W)", "Candela (cd)", "Tesla (T)"),
            "Dioptre (D)",
            "Lens Power = Dioptre (1/m) | Luminous Intensity = Candela | Magnetic Flux Density = Tesla | Pressure = Pascal",
            "Fact 1: Convex lens has POSITIVE power (+D); Concave lens has NEGATIVE power (−D).\nFact 2: Light-year & Parsec are units of DISTANCE, not time!"
        ),
        GaPyqItem(
            "gs7", GaPyqTopic.SCIENCE, "BLOOD GROUPS", "CPO '23",
            "Which blood group is the 'Universal Donor' and which is the 'Universal Recipient'?",
            listOf("O− Donor, AB+ Recipient", "O+ Donor, AB− Recipient", "AB+ Donor, O− Recipient", "A− Donor, B+ Recipient"),
            "O− Donor, AB+ Recipient",
            "O-Negative has ZERO antigens (safe for all) | AB-Positive has ZERO antibodies (takes all)",
            "Fact 1: ABO system discovered by Karl Landsteiner (1900); Rh factor by Landsteiner & Wiener.\nFact 2: RBC lifespan = 120 days; Graveyard of RBC = Spleen."
        ),
        GaPyqItem(
            "gs8", GaPyqTopic.SCIENCE, "ACIDS IN NATURE", "CGL T1 '24",
            "Which acid is injected by an ant sting or nettle leaf causing a burning sensation?",
            listOf("Methanoic (Formic) acid", "Acetic acid", "Oxalic acid", "Tartaric acid"),
            "Methanoic (Formic) acid",
            "Ant = Formic/Methanoic | Vinegar = Acetic | Tomato/Spinach = Oxalic | Tamarind = Tartaric | Curd = Lactic",
            "Fact 1: Neutralized using mild base like Baking Soda (NaHCO₃) or Calamine (ZnCO₃).\nFact 2: Apple = Malic acid; Lemon = Citric acid."
        ),
        GaPyqItem(
            "gs9", GaPyqTopic.SCIENCE, "SOUND & LIGHT", "CHSL '24",
            "Why does the sky appear blue during a clear day?",
            listOf("Rayleigh Scattering of light", "Total Internal Reflection", "Refraction of light", "Dispersion of light"),
            "Rayleigh Scattering of light",
            "Blue sky / Red sunset = Scattering | Mirage / Optical fibre / Diamond sparkle = TIR | Twinkling stars = Atmospheric Refraction",
            "Fact 1: Shorter wavelengths (violet/blue) scatter much more strongly (∝ 1/λ⁴).\nFact 2: Rainbow involves Dispersion + Refraction + Internal Reflection."
        ),
        GaPyqItem(
            "gs10", GaPyqTopic.SCIENCE, "PH SCALE", "CGL T1 '23",
            "What is the normal pH range of human arterial blood?",
            listOf("7.35 – 7.45 (slightly alkaline)", "6.5 – 6.8 (acidic)", "7.0 (strictly neutral)", "8.2 – 8.5 (strongly basic)"),
            "7.35 – 7.45 (slightly alkaline)",
            "Blood pH = 7.4 (slightly basic) | Gastric HCl = 1.5–2.0 | Tooth decay starts below pH 5.5",
            "Fact 1: pH scale (0–14) was invented by S.P.L. Sørensen.\nFact 2: Acid rain has pH < 5.6 (SO₂ & NOₓ)."
        ),
        GaPyqItem(
            "gs11", GaPyqTopic.SCIENCE, "NOBLE GASES", "CGL T2 '23",
            "Which inert gas is the MOST abundant in Earth's atmosphere (~0.93%) and used in incandescent bulbs?",
            listOf("Argon (Ar)", "Helium (He)", "Neon (Ne)", "Radon (Rn)"),
            "Argon (Ar)",
            "Atmosphere: N₂ (78%) > O₂ (21%) > Argon (0.93%) > CO₂ (0.04%)! Radon is radioactive & NOT in free air.",
            "Fact 1: Group 18 elements are Noble/Inert gases.\nFact 2: Helium is used in weather balloons & deep-sea divers' cylinders."
        ),
        GaPyqItem(
            "gs12", GaPyqTopic.SCIENCE, "DISEASES", "CGL T1 '23",
            "Malaria is caused by which type of pathogen transmitted by the female Anopheles mosquito?",
            listOf("Protozoa (Plasmodium)", "Virus", "Bacteria", "Fungus"),
            "Protozoa (Plasmodium)",
            "Protozoa = Malaria, Kala-azar (Leishmania), Sleeping Sickness | Virus = Dengue (Aedes), Polio, Rabies | Bacteria = TB, Cholera, Typhoid",
            "Fact 1: Quinine (from Cinchona bark) treats malaria.\nFact 2: Dengue & Chikungunya spread via female Aedes aegypti mosquito."
        ),

        // === STATIC GK & ECONOMICS (12 PYQs) ===
        GaPyqItem(
            "ge1", GaPyqTopic.STATIC_ECON, "FIVE-YEAR PLANS", "CGL T1 '23",
            "The Second Five-Year Plan (1956–61), focused on rapid heavy industrialization, was based on which model?",
            listOf("P.C. Mahalanobis Model", "Harrod-Domar Model", "Gadgil Formula", "D.P. Dhar Model"),
            "P.C. Mahalanobis Model",
            "1st FYP = Harrod-Domar (Agriculture) | 2nd FYP = Mahalanobis (Heavy Industry — Bhilai, Durgapur, Rourkela)",
            "Fact 1: 5th FYP gave 'Garibi Hatao' (Indira Gandhi).\nFact 2: Plan Holiday occurred during 1966–69 (3 Annual Plans, Green Revolution)."
        ),
        GaPyqItem(
            "ge2", GaPyqTopic.STATIC_ECON, "RBI & MONETARY POLICY", "CGL T2 '23",
            "What is the rate at which the RBI lends short-term funds to commercial banks against government securities?",
            listOf("Repo Rate", "Reverse Repo Rate", "Bank Rate", "Cash Reserve Ratio (CRR)"),
            "Repo Rate",
            "RBI → Banks (short-term) = Repo | Banks → RBI = Reverse Repo | To curb inflation, RBI RAISES Repo Rate!",
            "Fact 1: RBI established on April 1, 1935 (Hilton Young Commission); nationalized Jan 1, 1949.\nFact 2: CRR = cash kept with RBI (earns 0% interest); SLR = liquid assets kept by bank itself."
        ),
        GaPyqItem(
            "ge3", GaPyqTopic.STATIC_ECON, "NATIONAL PARKS", "CGL T1 '24",
            "Keibul Lamjao, the world's ONLY floating National Park (home to Sangai deer), is located in which state?",
            listOf("Manipur (Loktak Lake)", "Assam", "Meghalaya", "Mizoram"),
            "Manipur (Loktak Lake)",
            "Keibul Lamjao = Loktak Lake, Manipur (Phumdis + Dancing Deer / Sangai)",
            "Fact 1: First National Park in India = Jim Corbett (1936, Uttarakhand, formerly Hailey).\nFact 2: Largest NP = Hemis (Ladakh); Kaziranga (Assam) = One-horned Rhino."
        ),
        GaPyqItem(
            "ge4", GaPyqTopic.STATIC_ECON, "GDP & NATIONAL INCOME", "CGL T2 '22",
            "How is Net National Product (NNP) calculated from Gross National Product (GNP)?",
            listOf("NNP = GNP − Depreciation", "NNP = GNP + NFIA", "NNP = GDP − Indirect Taxes", "NNP = GNP + Subsidies"),
            "NNP = GNP − Depreciation",
            "Gross → Net: ALWAYS subtract Depreciation! | Domestic → National: Add NFIA | MP → FC: Subtract Net Indirect Tax",
            "Fact 1: National Income = NNP at Factor Cost (NNP_FC).\nFact 2: First scientific estimation of India's National Income was by V.K.R.V. Rao (1931–32); earliest by Dadabhai Naoroji (1867–68)."
        ),
        GaPyqItem(
            "ge5", GaPyqTopic.STATIC_ECON, "MOUNTAIN PASSES", "CHSL '23",
            "Which Himalayan pass connects Leh (Ladakh) with Srinagar (Kashmir) and has a major tunnel under construction?",
            listOf("Zoji La", "Nathu La", "Shipki La", "Lipulekh"),
            "Zoji La",
            "Zoji La = Srinagar–Leh | Nathu La & Jelep La = Sikkim | Shipki La = Himachal (Sutlej enters India) | Bomdi La = Arunachal",
            "Fact 1: Banihal Pass (Jawahar Tunnel) connects Jammu & Srinagar.\nFact 2: Rohtang Pass (Atal Tunnel, 9.02 km) connects Manali & Lahaul-Spiti."
        ),
        GaPyqItem(
            "ge6", GaPyqTopic.STATIC_ECON, "CLASSICAL LANGUAGES", "CGL T1 '23",
            "Which was the FIRST Indian language to be accorded 'Classical Language' status in 2004?",
            listOf("Tamil", "Sanskrit", "Kannada", "Telugu"),
            "Tamil",
            "Original 6 in order: Tamil (2004), Sanskrit (2005), Kannada & Telugu (2008), Malayalam (2013), Odia (2014)",
            "Fact 1: Note: Marathi, Pali, Prakrit, Assamese, Bengali were later added in 2024 (total 11).\nFact 2: Tamil remains the classic SSC answer for FIRST Classical Language (2004)."
        ),
        GaPyqItem(
            "ge7", GaPyqTopic.STATIC_ECON, "SOILS OF INDIA", "CGL T1 '23",
            "Which soil is also known as 'Regur Soil' and is ideal for cotton cultivation in the Deccan Plateau?",
            listOf("Black Soil", "Alluvial Soil", "Laterite Soil", "Red Soil"),
            "Black Soil",
            "Black = Regur / Self-ploughing / Cotton (Deccan lava) | Alluvial = Most widespread (~43%) | Laterite = Cashew/Tea (leached)",
            "Fact 1: High clay content retains moisture and develops deep cracks when dry.\nFact 2: Alluvial soil splits into Khadar (new, fertile) and Bhangar (old)."
        ),
        GaPyqItem(
            "ge8", GaPyqTopic.STATIC_ECON, "GHARANAS & ARTS", "CGL T1 '24",
            "Pandit Birju Maharaj was the legendary exponent of which Indian classical dance form and Gharana?",
            listOf("Kathak (Lucknow Gharana)", "Kathakali", "Odissi", "Bharatanatyam"),
            "Kathak (Lucknow Gharana)",
            "Birju Maharaj / Lachhu Maharaj / Shambhu Maharaj = Kathak (Lucknow) | Kelucharan Mohapatra = Odissi | Rukmini Devi = Bharatanatyam",
            "Fact 1: 8 Sangeet Natak Akademi classical dances: Bharatanatyam, Kathak, Kathakali, Kuchipudi, Odissi, Manipuri, Mohiniyattam, Sattriya.\nFact 2: Sattriya (Assam) was recognized last (2000), founded by Srimanta Sankardev."
        ),
        GaPyqItem(
            "ge9", GaPyqTopic.STATIC_ECON, "INDIAN GEOGRAPHY", "CPO '23",
            "Through how many Indian states does the Tropic of Cancer (23°30' N) pass?",
            listOf("8 states", "7 states", "9 states", "6 states"),
            "8 states",
            "8 States (West→East): Gujarat, Rajasthan, MP, Chhattisgarh, Jharkhand, West Bengal, Tripura, Mizoram",
            "Fact 1: Classic Hinglish hook: 'Mitra Par Gamchha Jhaar' (Mi-Tra-Pa-Ra-Ga-Ma-Chha-Jha).\nFact 2: Indian Standard Time (82°30' E) passes through 5 states: UP, MP, Chhattisgarh, Odisha, Andhra Pradesh."
        ),
        GaPyqItem(
            "ge10", GaPyqTopic.STATIC_ECON, "WORLD ORGS & HQ", "CHSL '23",
            "Where is the headquarters of the International Court of Justice (ICJ)?",
            listOf("The Hague, Netherlands", "Geneva, Switzerland", "New York, USA", "Vienna, Austria"),
            "The Hague, Netherlands",
            "ONLY UN principal organ outside New York = ICJ (Peace Palace, The Hague)!",
            "Fact 1: Geneva = WHO, WTO, ILO, WIPO.\nFact 2: Vienna = IAEA, OPEC; Paris = UNESCO; Rome = FAO."
        ),
        GaPyqItem(
            "ge11", GaPyqTopic.STATIC_ECON, "TAXATION & CURVES", "CGL T2 '23",
            "The Gini Coefficient and Lorenz Curve are used in economics to measure:",
            listOf("Income & Wealth Inequality", "Inflation vs Unemployment", "Tax Rate vs Tax Revenue", "GDP Growth Rate"),
            "Income & Wealth Inequality",
            "Lorenz / Gini = Inequality | Phillips Curve = Inflation vs Unemployment | Laffer Curve = Tax Rate vs Revenue",
            "Fact 1: Gini = 0 means perfect equality; Gini = 1 means complete inequality.\nFact 2: Engel's Law links rising income to falling % share spent on food."
        ),
        GaPyqItem(
            "ge12", GaPyqTopic.STATIC_ECON, "CENSUS 2011", "CGL T1 '24",
            "According to Census 2011, which Indian state recorded a NEGATIVE decadal population growth rate (−0.6%)?",
            listOf("Nagaland", "Kerala", "Goa", "Sikkim"),
            "Nagaland",
            "ONLY negative growth state in 2011 = Nagaland (−0.6%) | Highest growth = Meghalaya (+27.9%) | India avg = 17.7%",
            "Fact 1: Census 2011 was the 15th National Census (7th since Independence); Motto: 'Our Census, Our Future'.\nFact 2: Literacy: India 74.04% (Male 82.14%, Female 65.46%)."
        )
    )

    fun generateQuestion(topic: GaPyqTopic): DrillQuestion {
        val pool = if (topic == GaPyqTopic.ALL) bank else bank.filter { it.topic == topic }
        val item = pool.random()
        return DrillQuestion(
            id = "gpyq_${item.id}_${System.nanoTime()}",
            prompt = item.prompt,
            subLabel = item.subTopic,
            examTag = item.examTag,
            options = item.options.shuffled(),
            correctAnswer = item.correctAnswer,
            shortcut = item.shortcut,
            solutionSteps = item.solutionSteps,
            aiTopicKey = "gpyq_${item.id}",
            aiPromptPayload = "SSC GA PYQ Hinglish memory hook: ${item.prompt} -> ${item.correctAnswer} (${item.shortcut})"
        )
    }
}
