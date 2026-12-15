package com.example.data

enum class QuantPyqTopic(val label: String) {
    ALL("All Topics"),
    ARITHMETIC("Profit/CI/Ratio"),
    TIME_SPEED("T&W / TSD"),
    GEOMETRY("Geometry/Mens")
}

data class QuantPyqItem(
    val id: String,
    val topic: QuantPyqTopic,
    val subTopic: String,
    val examTag: String,
    val prompt: String,
    val options: List<String>,
    val correctAnswer: String,
    val shortcut: String,
    val solutionSteps: String
)

object QuantPyqData {

    // 35 authentic SSC CGL Tier-1 & Tier-2 high-yield Quant PYQs
    val bank: List<QuantPyqItem> = listOf(
        // === ARITHMETIC: PROFIT & LOSS, CI-SI, RATIO, PERCENTAGE ===
        QuantPyqItem(
            "qp1", QuantPyqTopic.ARITHMETIC, "PROFIT & LOSS", "CGL T1 '23",
            "If the Cost Price of 15 articles equals the Selling Price of 12 articles, find the profit percentage.",
            listOf("25%", "20%", "30%", "16.67%"), "25%",
            "CP/SP = 12/15 = 4/5 → Profit = 1/4 = 25%",
            "Step 1: 15×CP = 12×SP ⟹ CP/SP = 12/15 = 4/5.\nStep 2: Profit on CP = (5 − 4)/4 × 100 = 25%."
        ),
        QuantPyqItem(
            "qp2", QuantPyqTopic.ARITHMETIC, "DISHONEST DEALER", "CGL T2 '23",
            "A shopkeeper sells goods at cost price but uses an 800g weight instead of 1 kg. Find his actual profit %.",
            listOf("25%", "20%", "22.5%", "16.67%"), "25%",
            "Profit % = (Error / Weight Given) × 100 = 200/800 = 25%",
            "Step 1: Customer pays for 1000g, shopkeeper's true cost is 800g.\nStep 2: Gain = 200g on 800g → (200/800) × 100 = 25%."
        ),
        QuantPyqItem(
            "qp3", QuantPyqTopic.ARITHMETIC, "SAME SP TRAP", "CGL T1 '22",
            "Two articles are sold at ₹990 each: one at 10% profit and the other at 10% loss. Find the overall gain/loss %.",
            listOf("1% loss", "No profit, no loss", "1% profit", "2% loss"), "1% loss",
            "Same SP with +x% & −x% ALWAYS gives (x²/100)% LOSS → 10²/100 = 1% loss",
            "Step 1: Ignore the selling price ₹990 completely.\nStep 2: Net % = −(x²/100)% = −(100/100)% = 1% loss."
        ),
        QuantPyqItem(
            "qp4", QuantPyqTopic.ARITHMETIC, "MARKUP & DISCOUNT", "CGL T2 '22",
            "After giving a 20% discount on Marked Price, a trader still earns 20% profit. What is the ratio CP : MP?",
            listOf("2 : 3", "3 : 4", "4 : 5", "5 : 6"), "2 : 3",
            "Golden SSC ratio: CP/MP = (100 − D%) / (100 + P%) = 80/120 = 2 : 3",
            "Step 1: Use CP / MP = (100 − Discount) / (100 + Profit).\nStep 2: CP / MP = (100 − 20) / (100 + 20) = 80/120 = 2 : 3."
        ),
        QuantPyqItem(
            "qp5", QuantPyqTopic.ARITHMETIC, "CI − SI (2 YEARS)", "CGL T1 '23",
            "The difference between CI and SI on a sum for 2 years at 10% p.a. is ₹65. Find the principal sum.",
            listOf("₹6,500", "₹6,000", "₹5,500", "₹7,500"), "₹6,500",
            "2-yr Diff = P(R/100)² → 65 = P(1/100) → P = ₹6,500",
            "Step 1: At 10%, 2-year CI−SI diff is R²/100 % = 1% of Principal.\nStep 2: 1% of P = ₹65 ⟹ P = ₹6,500."
        ),
        QuantPyqItem(
            "qp6", QuantPyqTopic.ARITHMETIC, "CI − SI (3 YEARS)", "CGL T2 '23",
            "Find the difference between CI and SI on ₹10,000 at 10% p.a. for 3 years.",
            listOf("₹310", "₹300", "₹331", "₹210"), "₹310",
            "At 10% for 3 yrs: SI = 30%, CI = 33.1% → Diff = 3.1% of 10,000 = ₹310",
            "Step 1: 3-year SI at 10% = 30%.\nStep 2: 3-year CI at 10% = 33.1% (1.1³ − 1).\nStep 3: Difference = 3.1% × 10,000 = ₹310."
        ),
        QuantPyqItem(
            "qp7", QuantPyqTopic.ARITHMETIC, "CI DOUBLING", "CHSL '23",
            "A sum at Compound Interest doubles in 5 years. In how many years will it become 8 times itself?",
            listOf("15 years", "20 years", "12 years", "10 years"), "15 years",
            "8 = 2³ → Multiply time by power: 5 × 3 = 15 years",
            "Step 1: Express target multiple as power of 2: 8 = 2³.\nStep 2: Every 5 years multiplies by 2 → 3 cycles × 5 yrs = 15 years."
        ),
        QuantPyqItem(
            "qp8", QuantPyqTopic.ARITHMETIC, "CONSUMPTION RATIO", "CGL T1 '24",
            "If the price of sugar increases by 25%, by what % must a family reduce consumption to keep expenditure unchanged?",
            listOf("20%", "25%", "16.67%", "18%"), "20%",
            "+25% = +1/4 → To cancel, reduce by 1/(4+1) = 1/5 = 20%",
            "Step 1: Price ratio = 4 : 5.\nStep 2: For constant spend, Consumption ratio = 5 : 4 → Reduction = 1/5 = 20%."
        ),
        QuantPyqItem(
            "qp9", QuantPyqTopic.ARITHMETIC, "MEAN PROPORTIONAL", "CGL T1 '23",
            "Find the mean proportional between 9 and 25, plus the third proportional to 4 and 12.",
            listOf("51", "45", "36", "54"), "51",
            "Mean prop = √(ab) = 15; Third prop = b²/a = 36 → 15 + 36 = 51",
            "Step 1: Mean proportional of (9, 25) = √(9×25) = 3×5 = 15.\nStep 2: Third proportional of (4, 12) = 12²/4 = 144/4 = 36.\nStep 3: Sum = 15 + 36 = 51."
        ),
        QuantPyqItem(
            "qp10", QuantPyqTopic.ARITHMETIC, "AVERAGE REPLACEMENT", "CGL T1 '22",
            "The average weight of 8 men increases by 1.5 kg when a man weighing 65 kg is replaced by a new man. Find the new man's weight.",
            listOf("77 kg", "75 kg", "73 kg", "80 kg"), "77 kg",
            "New = Old + (N × ΔAvg) = 65 + (8 × 1.5) = 77 kg",
            "Step 1: Total weight added to group = 8 × 1.5 = +12 kg.\nStep 2: New person's weight = 65 + 12 = 77 kg."
        ),
        QuantPyqItem(
            "qp11", QuantPyqTopic.ARITHMETIC, "MIXTURE REPLACEMENT", "CGL T2 '23",
            "A vessel holds 40L of pure milk. 4L is removed and replaced with water; this is done twice in total. Milk left now?",
            listOf("32.4 L", "32.0 L", "33.6 L", "31.8 L"), "32.4 L",
            "Left = Initial × (1 − x/V)ⁿ = 40 × (9/10)² = 32.4 L",
            "Step 1: Each step retains (40 − 4)/40 = 9/10 of milk.\nStep 2: After 2 cycles: 40 × 0.9 × 0.9 = 40 × 0.81 = 32.4 L."
        ),
        QuantPyqItem(
            "qp12", QuantPyqTopic.ARITHMETIC, "EQUIVALENT DISCOUNT", "CHSL '24",
            "A store offers 'Buy 5, Get 3 Free'. What is the effective discount percentage?",
            listOf("37.5%", "60%", "40%", "33.33%"), "37.5%",
            "Free / Total Items = 3 / (5 + 3) = 3/8 = 37.5%",
            "Step 1: Customer receives 5 + 3 = 8 items total, gets 3 free.\nStep 2: Effective discount = (3/8) × 100 = 37.5%."
        ),

        // === TIME & WORK, PIPES, TSD, TRAINS, BOATS ===
        QuantPyqItem(
            "qp13", QuantPyqTopic.TIME_SPEED, "TIME & WORK", "CGL T1 '23",
            "A can complete a job in 12 days and B in 18 days. Together they work for 4 days; what fraction of work remains?",
            listOf("4/9", "5/9", "1/3", "2/5"), "4/9",
            "LCM = 36 → Eff(A+B) = 3+2 = 5/day → 4 days = 20/36 done → 16/36 = 4/9 left",
            "Step 1: Total work = LCM(12, 18) = 36 units.\nStep 2: A = 3 u/day, B = 2 u/day → Together = 5 u/day.\nStep 3: Done in 4 days = 20 units → Left = 16/36 = 4/9."
        ),
        QuantPyqItem(
            "qp14", QuantPyqTopic.TIME_SPEED, "EFFICIENCY RATIO", "CGL T2 '22",
            "A is twice as efficient as B. Together they finish a task in 14 days. In how many days can A finish it alone?",
            listOf("21 days", "28 days", "18 days", "24 days"), "21 days",
            "Eff A:B = 2:1 → Total work = 3 × 14 = 42 → A alone = 42/2 = 21 days",
            "Step 1: Efficiency ratio A : B = 2 : 1, combined = 3 units/day.\nStep 2: Total work = 3 × 14 = 42 units.\nStep 3: A's time = 42 ÷ 2 = 21 days."
        ),
        QuantPyqItem(
            "qp15", QuantPyqTopic.TIME_SPEED, "ALTERNATE DAYS", "CGL T1 '24",
            "A and B can do a job in 10 and 15 days. If they work on alternate days starting with A, total days needed?",
            listOf("12 days", "12.5 days", "11.5 days", "13 days"), "12 days",
            "LCM = 30 → 2-day cycle = 3 + 2 = 5 units → 30/5 = 6 cycles = 12 days",
            "Step 1: Total work = 30 units (A = 3/day, B = 2/day).\nStep 2: One 2-day pair (A then B) completes 5 units.\nStep 3: 6 pairs complete all 30 units cleanly in 6 × 2 = 12 days."
        ),
        QuantPyqItem(
            "qp16", QuantPyqTopic.TIME_SPEED, "PIPES & CISTERNS", "CPO '23",
            "Pipe A fills a tank in 20 min, Pipe B in 30 min, and outlet Pipe C empties it in 60 min. Time to fill if all 3 open?",
            listOf("15 min", "12 min", "18 min", "20 min"), "15 min",
            "LCM = 60 → Net rate = +3 + 2 − 1 = 4/min → 60/4 = 15 min",
            "Step 1: Tank capacity = LCM(20, 30, 60) = 60 units.\nStep 2: Rates: A = +3, B = +2, C = −1 → Net = +4 units/min.\nStep 3: Time = 60 / 4 = 15 min."
        ),
        QuantPyqItem(
            "qp17", QuantPyqTopic.TIME_SPEED, "AVERAGE SPEED", "CGL T1 '23",
            "A car travels from P to Q at 40 km/h and returns at 60 km/h. Find the average speed for the whole journey.",
            listOf("48 km/h", "50 km/h", "45 km/h", "52 km/h"), "48 km/h",
            "Equal distance avg speed = 2xy / (x + y) = 4800 / 100 = 48 km/h",
            "Step 1: Never take simple mean (50 is the classic SSC trap!).\nStep 2: Harmonic mean = 2 × 40 × 60 / (40 + 60) = 48 km/h."
        ),
        QuantPyqItem(
            "qp18", QuantPyqTopic.TIME_SPEED, "EARLY / LATE TRAP", "CGL T2 '23",
            "Walking at 3/4 of his usual speed, a man reaches his office 15 minutes late. What is his usual time?",
            listOf("45 min", "60 min", "30 min", "40 min"), "45 min",
            "Speed 4→3 ⟹ Time 3→4 (+1 unit = 15 min) → Usual 3 units = 45 min",
            "Step 1: Speed ratio (Usual : New) = 4 : 3.\nStep 2: Time ratio is inverse = 3 : 4.\nStep 3: Diff = 1 unit = 15 min ⟹ Usual time = 3 × 15 = 45 min."
        ),
        QuantPyqItem(
            "qp19", QuantPyqTopic.TIME_SPEED, "TRAIN CROSSING", "CHSL '23",
            "A 180m train running at 72 km/h crosses a 220m platform in how many seconds?",
            listOf("20 sec", "18 sec", "22 sec", "15 sec"), "20 sec",
            "72 km/h × 5/18 = 20 m/s → Total dist = 400m → 400/20 = 20 sec",
            "Step 1: Convert speed: 72 × (5/18) = 20 m/s.\nStep 2: Total distance = Train + Platform = 180 + 220 = 400m.\nStep 3: Time = 400 / 20 = 20 sec."
        ),
        QuantPyqItem(
            "qp20", QuantPyqTopic.TIME_SPEED, "BOAT & STREAM", "CGL T1 '23",
            "A boat goes 24 km downstream in 2 hours and returns upstream in 3 hours. Find the speed of the stream.",
            listOf("2 km/h", "4 km/h", "10 km/h", "3 km/h"), "2 km/h",
            "Down D = 12, Up U = 8 → Stream = (D − U)/2 = (12 − 8)/2 = 2 km/h",
            "Step 1: Downstream speed D = 24/2 = 12 km/h; Upstream U = 24/3 = 8 km/h.\nStep 2: Stream speed = (D − U)/2 = 4/2 = 2 km/h (Boat = (D+U)/2 = 10)."
        ),
        QuantPyqItem(
            "qp21", QuantPyqTopic.TIME_SPEED, "POLICE & THIEF", "CGL T1 '24",
            "A thief is 200m ahead of a policeman. They run at 10 km/h and 12 km/h respectively. Time taken to catch the thief?",
            listOf("6 min", "5 min", "8 min", "4 min"), "6 min",
            "Rel speed = 2 km/h = 2000m / 60 min → 200m takes 1/10th = 6 min",
            "Step 1: Relative speed (same direction) = 12 − 10 = 2 km/h = 2000 m/hr.\nStep 2: Time = 200 / 2000 hr = 1/10 hr = 6 minutes."
        ),
        QuantPyqItem(
            "qp22", QuantPyqTopic.TIME_SPEED, "CIRCULAR RACE", "CGL T2 '23",
            "Two runners start together on a 600m circular track in opposite directions at 4 m/s and 6 m/s. When do they first meet?",
            listOf("60 sec", "150 sec", "100 sec", "300 sec"), "60 sec",
            "Opposite direction → Add speeds: 600 / (4 + 6) = 60 sec",
            "Step 1: Opposite directions add relative speed: 4 + 6 = 10 m/s.\nStep 2: First meeting time = Track length / Rel speed = 600 / 10 = 60 sec."
        ),

        // === GEOMETRY & MENSURATION ===
        QuantPyqItem(
            "qp23", QuantPyqTopic.GEOMETRY, "INCENTRE ANGLE", "CGL T1 '23",
            "In △ABC, the internal angle bisectors of ∠B and ∠C meet at I. If ∠A = 64°, find ∠BIC.",
            listOf("122°", "116°", "128°", "58°"), "122°",
            "Internal bisectors: ∠BIC = 90° + ∠A/2 = 90° + 32° = 122°",
            "Step 1: Standard SSC theorem: ∠BIC = 90° + (∠A / 2).\nStep 2: 90° + 64°/2 = 90° + 32° = 122°. (External bisectors use 90° − ∠A/2)."
        ),
        QuantPyqItem(
            "qp24", QuantPyqTopic.GEOMETRY, "CHORD & RADIUS", "CGL T1 '22",
            "A chord of length 24 cm is at a distance of 5 cm from the centre of a circle. Find the circle's radius.",
            listOf("13 cm", "12 cm", "15 cm", "17 cm"), "13 cm",
            "Half-chord = 12, dist = 5 → Triplet (5, 12, 13) gives R = 13 cm!",
            "Step 1: Perpendicular from centre bisects chord → 24/2 = 12 cm.\nStep 2: Right triangle with legs 5 and 12 → Hypotenuse R = 13 cm."
        ),
        QuantPyqItem(
            "qp25", QuantPyqTopic.GEOMETRY, "INTERSECTING CHORDS", "CGL T2 '23",
            "Two chords AB and CD of a circle intersect internally at P. If AP = 6 cm, PB = 4 cm, and CP = 3 cm, find PD.",
            listOf("8 cm", "6 cm", "9 cm", "12 cm"), "8 cm",
            "Chord product theorem: AP × PB = CP × PD → 24 / 3 = 8 cm",
            "Step 1: Internal chord theorem: AP · PB = CP · PD.\nStep 2: 6 × 4 = 3 × PD ⟹ PD = 24 / 3 = 8 cm."
        ),
        QuantPyqItem(
            "qp26", QuantPyqTopic.GEOMETRY, "TANGENT-SECANT", "CGL T2 '22",
            "From external point P, tangent PT = 12 cm and secant PAB meets the circle with PA = 8 cm. Find chord AB.",
            listOf("10 cm", "18 cm", "9 cm", "6 cm"), "10 cm",
            "PT² = PA × PB → 144 = 8 × PB → PB = 18 → AB = 18 − 8 = 10 cm",
            "Step 1: Tangent-Secant theorem: PT² = PA × PB → 144 = 8 × PB → PB = 18 cm.\nStep 2: Trap check! Question asks for chord AB, not PB → AB = 18 − 8 = 10 cm."
        ),
        QuantPyqItem(
            "qp27", QuantPyqTopic.GEOMETRY, "DIRECT COMMON TANGENT", "CGL T2 '23",
            "Two circles of radii 9 cm and 4 cm touch externally. Find the length of their Direct Common Tangent (DCT).",
            listOf("12 cm", "13 cm", "10 cm", "6 cm"), "12 cm",
            "Touching circles DCT = 2√(R·r) = 2√(9×4) = 2 × 6 = 12 cm",
            "Step 1: When two circles touch externally, d = R + r and DCT simplifies to 2√(R·r).\nStep 2: 2√(36) = 12 cm."
        ),
        QuantPyqItem(
            "qp28", QuantPyqTopic.GEOMETRY, "REGULAR POLYGON", "CGL T1 '23",
            "Each interior angle of a regular polygon is 150°. How many sides does the polygon have?",
            listOf("12", "10", "15", "8"), "12",
            "Exterior angle = 180° − 150° = 30° → Sides n = 360° / 30° = 12",
            "Step 1: Always switch to Exterior Angle = 180° − 150° = 30°.\nStep 2: Number of sides n = 360° / Exterior Angle = 360° / 30° = 12."
        ),
        QuantPyqItem(
            "qp29", QuantPyqTopic.GEOMETRY, "EQUILATERAL INRADIUS", "CGL T1 '24",
            "What is the ratio of the Area of the Circumcircle to the Area of the Incircle of an equilateral triangle?",
            listOf("4 : 1", "2 : 1", "3 : 1", "√3 : 1"), "4 : 1",
            "In equilateral △: R : r = 2 : 1 ⟹ Area ratio = 2² : 1² = 4 : 1",
            "Step 1: For any equilateral triangle, Circumradius R = 2 × Inradius r.\nStep 2: Circle Area ∝ radius² → R² : r² = 4 : 1."
        ),
        QuantPyqItem(
            "qp30", QuantPyqTopic.GEOMETRY, "RIGHT TRIANGLE INRADIUS", "CGL T2 '22",
            "Find the inradius (r) of a right-angled triangle with sides 8 cm, 15 cm, and 17 cm.",
            listOf("3 cm", "4 cm", "2.5 cm", "8.5 cm"), "3 cm",
            "Right △ inradius: r = (P + B − H)/2 = (8 + 15 − 17)/2 = 3 cm",
            "Step 1: For any right triangle, r = (a + b − c) / 2 and R = c / 2.\nStep 2: r = (23 − 17) / 2 = 6 / 2 = 3 cm."
        ),
        QuantPyqItem(
            "qp31", QuantPyqTopic.GEOMETRY, "RHOMBUS AREA", "CHSL '23",
            "The perimeter of a rhombus is 52 cm and one diagonal is 24 cm. Find the length of the other diagonal.",
            listOf("10 cm", "12 cm", "15 cm", "20 cm"), "10 cm",
            "Side = 52/4 = 13, half-d₁ = 12 → Triplet (5,12,13) → d₂ = 2×5 = 10 cm",
            "Step 1: Side = 52/4 = 13 cm; diagonals bisect at 90° so d₁/2 = 12 cm.\nStep 2: By (5, 12, 13) triplet, d₂/2 = 5 cm → Full d₂ = 10 cm."
        ),
        QuantPyqItem(
            "qp32", QuantPyqTopic.GEOMETRY, "SPHERE MELTING", "CGL T1 '23",
            "A metallic sphere of radius 6 cm is melted into small spheres of radius 2 cm. How many small spheres are formed?",
            listOf("27", "9", "18", "36"), "27",
            "Count N = (R / r)³ = (6 / 2)³ = 3³ = 27",
            "Step 1: Volume of sphere ∝ r³; 4/3 π cancels completely.\nStep 2: N = (6/2)³ = 3³ = 27 spheres."
        ),
        QuantPyqItem(
            "qp33", QuantPyqTopic.GEOMETRY, "CONE & CYLINDER", "CGL T2 '23",
            "A cone, hemisphere, and cylinder stand on equal bases and have the same height. Find the ratio of their volumes.",
            listOf("1 : 2 : 3", "1 : 3 : 2", "2 : 3 : 4", "1 : 2 : 4"), "1 : 2 : 3",
            "Classic SSC identity: Cone : Hemisphere : Cylinder = 1 : 2 : 3",
            "Step 1: Here height h = r (radius of hemisphere).\nStep 2: Volumes: (1/3)πr³ : (2/3)πr³ : πr³ = 1 : 2 : 3."
        ),
        QuantPyqItem(
            "qp34", QuantPyqTopic.GEOMETRY, "SIMILAR TRIANGLES", "CGL T1 '23",
            "If △ABC ~ △DEF with Area(ABC) = 64 cm² and Area(DEF) = 121 cm², and BC = 16 cm, find EF.",
            listOf("22 cm", "24 cm", "20 cm", "18 cm"), "22 cm",
            "Side ratio = √(Area ratio) = √(64/121) = 8/11 → 16/EF = 8/11 → EF = 22",
            "Step 1: For similar triangles, Side₁/Side₂ = √(Area₁/Area₂) = 8/11.\nStep 2: 8 units = 16 cm (×2) ⟹ 11 units = 22 cm."
        ),
        QuantPyqItem(
            "qp35", QuantPyqTopic.GEOMETRY, "ALTERNATE SEGMENT", "CGL T2 '23",
            "A tangent at point A of a circle makes an angle of 58° with chord AB. Find the angle subtended by AB in the major segment.",
            listOf("58°", "116°", "32°", "122°"), "58°",
            "Alternate Segment Theorem: Angle(tangent, chord) = Angle in alternate segment = 58°",
            "Step 1: By Alternate Segment Theorem, ∠BAT (tangent-chord) equals ∠ACB in the opposite arc.\nStep 2: Direct answer = 58° (zero calculation needed!)."
        )
    )

    fun generateQuestion(topic: QuantPyqTopic): DrillQuestion {
        val pool = if (topic == QuantPyqTopic.ALL) bank else bank.filter { it.topic == topic }
        val item = pool.random()
        return DrillQuestion(
            id = "qpyq_${item.id}_${System.nanoTime()}",
            prompt = item.prompt,
            subLabel = item.subTopic,
            examTag = item.examTag,
            options = item.options.shuffled(),
            correctAnswer = item.correctAnswer,
            shortcut = item.shortcut,
            solutionSteps = item.solutionSteps,
            isMonoPrompt = false,
            aiTopicKey = "qpyq_${item.id}",
            aiPromptPayload = "SSC CGL Quant PYQ shortcut in Hinglish: ${item.prompt} Answer: ${item.correctAnswer}. Shortcut: ${item.shortcut}"
        )
    }
}
