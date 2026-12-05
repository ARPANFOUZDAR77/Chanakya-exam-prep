package com.example.questions

import com.example.data.Chapter
import com.example.data.PracticeSession
import com.example.data.Question
import com.example.data.Subject

object MadhyamikPhysics {

    val subject: Subject = Subject(
        id = "madhyamik_phys",
        name = "Physical Science & Environment (ভৌত বিজ্ঞান ও পরিবেশ)",
        examId = "madhyamik",
        subtitle = "All 8 WBBSE Physical Science Topics (Ch 1 to Ch 7: Environment, Gas Laws, Calculations, Heat, Light, Electricity & Nucleus)",
        chapters = listOf(
            Chapter(
                id = "madhyamik_phys_ch1_env",
                name = "Ch 1: পরিবেশের জন্য ভাবনা (Concerns about Our Environment)",
                subjectId = "madhyamik_phys",
                description = "Atmospheric Layers, Ozone Depletion, Greenhouse Effect, Global Warming & Sustainable Energy",
                sessions = listOf(
                    PracticeSession(
                        id = "mp_ch1_env_set1",
                        title = "MCQ Practice Set 01: পরিবেশের জন্য ভাবনা",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_phys",
                        subjectName = "Physical Science",
                        chapterId = "madhyamik_phys_ch1_env",
                        chapterName = "Concerns about Our Environment",
                        difficulty = "Easy",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1011,
                                text = """Q1. বায়ুমণ্ডলের কোন স্তরকে 'ক্ষুব্ধমণ্ডল' (Turbulent Sphere) বলা হয়?""",
                                options = listOf(
                                    "ট্রপোস্ফিয়ার (Troposphere)",
                                    "স্ট্র্যাটোস্ফিয়ার (Stratosphere)",
                                    "মেসোস্ফিয়ার (Mesosphere)",
                                    "থার্মোস্ফিয়ার (Thermosphere)"
                                ),
                                answerIndex = 0,
                                explanation = "ট্রপোস্ফিয়ার স্তরে মেঘ, বৃষ্টি, ঝড়, বজ্রপাত ইত্যাদি আবহাওয়াজনিত ঘটনা ঘটে বলে একে ক্ষুব্ধমণ্ডল বলে।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1012,
                                text = """Q2. নিচের কোনটি একটি প্রধান গ্রিনহাউস গ্যাস (Greenhouse Gas) নয়?""",
                                options = listOf(
                                    "অক্সিজেন (O₂) ও নাইট্রোজেন (N₂)",
                                    "কার্বন ডাইঅক্সাইড (CO₂)",
                                    "মিথেন (CH₄)",
                                    "ক্লোরোফ্লুরোকার্বন (CFC)"
                                ),
                                answerIndex = 0,
                                explanation = "CO₂, CH₄, N₂O, CFC এবং জলীয় বাষ্প হলো গ্রিনহাউস গ্যাস; কিন্তু O₂ বা N₂ গ্রিনহাউস গ্যাস নয়।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1013,
                                text = """Q3. ওজোন স্তর (O₃) ক্ষয়ের জন্য প্রধানত দায়ী গ্যাস কোনটি?""",
                                options = listOf(
                                    "ক্লোরোফ্লুরোকার্বন (CFC - সক্রিয় ক্লোরিন পরমাণু)",
                                    "হাইড্রোজেন (H₂)",
                                    "হিলিয়াম (He)",
                                    "আর্গন (Ar)"
                                ),
                                answerIndex = 0,
                                explanation = "UV রশ্মির প্রভাবে CFC ভেঙে সক্রিয় ক্লোরিন পরমাণু (Cl•) উৎপন্ন করে, যা ওজোন অণুকে (O₃) ভেঙে অক্সিজেনে পরিণত করে।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1014,
                                text = """Q4. নিচের কোন জ্বালানিটির তাপন মূল্য (Calorific Value) সর্বাধিক?""",
                                options = listOf(
                                    "হাইড্রোজেন (Hydrogen - প্রায় 150 kJ/g)",
                                    "LPG (প্রায় 50 kJ/g)",
                                    "কয়লা (Coal - 25-33 kJ/g)",
                                    "কাঠ (Wood - 17 kJ/g)"
                                ),
                                answerIndex = 0,
                                explanation = "একক ভরের জ্বালানির সম্পূর্ণ দহনে উৎপন্ন তাপকে তাপন মূল্য বলে। হাইড্রোজেনের তাপন মূল্য সর্বাধিক (150 kJ/g)।",
                                difficulty = "Medium"
                            ),
                            Question(
                                id = 1015,
                                text = """Q5. 'ফায়ার আইস' (Fire Ice) বা মিথেন হাইড্রেটের সংকেত কোনটি?""",
                                options = listOf(
                                    "4CH₄ · 23H₂O (বা CH₄ · 5.75H₂O)",
                                    "CH₄ · 10H₂O",
                                    "C₂H₆ · 12H₂O",
                                    "CO₂ · 6H₂O"
                                ),
                                answerIndex = 0,
                                explanation = "মিথেন হাইড্রেট হলো বরফের কেলাসের মধ্যে আবদ্ধ মিথেন গ্যাস (4CH₄ · 23H₂O), যাকে ফায়ার আইস বলা হয়।",
                                difficulty = "Medium"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_phys_gas",
                name = "Ch 2: গ্যাসের আচরণ (Behaviour of Gases)",
                subjectId = "madhyamik_phys",
                description = "Boyle's Law, Charles's Law, Avogadro's Law & Ideal Gas Equation (PV = nRT)",
                sessions = listOf(
                    PracticeSession(
                        id = "mp_gas_set1",
                        title = "MCQ Practice Set 01: গ্যাসের আচরণ",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_phys",
                        subjectName = "Physical Science",
                        chapterId = "madhyamik_phys_gas",
                        chapterName = "Behaviour of Gases",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1001,
                                text = """Q1. একটি গ্যাসের চাপ ও আয়তনের মধ্যে
সম্পর্ক কী (স্থির উষ্ণতায়)?
(At constant temperature, what is the relation between pressure P and volume V of a gas?)""",
                                options = listOf(
                                    "ব্যস্তানুপাতিক (Inversely proportional: P ∝ 1/V)",
                                    "সমানুপাতিক (Directly proportional: P ∝ V)",
                                    "বর্গের সমানুপাতিক (P ∝ V²)",
                                    "কোনো সম্পর্ক নেই (Independent)"
                                ),
                                answerIndex = 0,
                                explanation = "বয়েলের সূত্র অনুযায়ী স্থির উষ্ণতায় নির্দিষ্ট ভরের কোনো গ্যাসের আয়তন ওই গ্যাসের চাপের ব্যস্তানুপাতিক (V ∝ 1/P বা PV = ধ্রুবক)।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1002,
                                text = """Q2. স্থির উষ্ণতায় নির্দিষ্ট ভরের গ্যাসের ক্ষেত্রে
PV - P লেখচিত্রের প্রকৃতি কেমন হবে?""",
                                options = listOf(
                                    "P-অক্ষের সমান্তরাল সরলরেখা (Straight line parallel to P-axis)",
                                    "বৃত্ত (Circle)",
                                    "সমপরাবৃত্ত (Rectangular Hyperbola)",
                                    "উপবৃত্ত (Ellipse)"
                                ),
                                answerIndex = 0,
                                explanation = "স্থির উষ্ণতায় PV = ধ্রুবক। তাই চাপ (P) পরিবর্তন করলেও PV-এর মান অপরিবর্তিত থাকে এবং লেখচিত্রটি P-অক্ষের সমান্তরাল সরলরেখা হয়।",
                                difficulty = "Medium"
                            ),
                            Question(
                                id = 1003,
                                text = """Q3. পরম শূন্য উষ্ণতার (Absolute Zero Temperature) মান সেলসিয়াস স্কেলে কত?""",
                                options = listOf(
                                    "0°C",
                                    "-273.15°C",
                                    "273.15°C",
                                    "-100°C"
                                ),
                                answerIndex = 1,
                                explanation = "চার্লসের সূত্র অনুযায়ী -273.15°C (বা 0 K) উষ্ণতায় সকল আদর্শ গ্যাসের আয়তন তাত্ত্বিকভাবে শূন্য হয়ে যায়।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1004,
                                text = """Q4. আদর্শ গ্যাস সমীকরণ PV = nRT-তে সর্বজনীন গ্যাস ধ্রুবক R-এর SI একক কী?""",
                                options = listOf(
                                    "J · mol⁻¹ · K⁻¹",
                                    "erg · mol⁻¹ · K⁻¹",
                                    "cal · mol⁻¹ · K",
                                    "N · m · K⁻¹"
                                ),
                                answerIndex = 0,
                                explanation = "R = PV / (nT)। SI পদ্ধতিতে কাজ বা শক্তির একক জুল (J), তাই R-এর SI একক J · mol⁻¹ · K⁻¹ (মান 8.314 J·mol⁻¹·K⁻¹)।",
                                difficulty = "Medium"
                            ),
                            Question(
                                id = 1005,
                                text = """Q5. STP-তে 22.4 লিটার কোনো আদর্শ গ্যাসে অণুর সংখ্যা কত?""",
                                options = listOf(
                                    "6.022 × 10²³",
                                    "6.022 × 10²²",
                                    "3.011 × 10²³",
                                    "1.6 × 10⁻¹⁹"
                                ),
                                answerIndex = 0,
                                explanation = "অ্যাভোগাড্রো সূত্রানুসারে STP-তে 1 মোল বা 22.4 লিটার যেকোনো আদর্শ গ্যাসে 6.022 × 10²³ টি অণু থাকে।",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_phys_ch3_calc",
                name = "Ch 3: রাসায়নিক গণনা (Chemical Calculations)",
                subjectId = "madhyamik_phys",
                description = "Law of Conservation of Mass, Mole Concept, Mass-Mass & Mass-Volume Problems, Vapour Density",
                sessions = listOf(
                    PracticeSession(
                        id = "mp_ch3_calc_set1",
                        title = "MCQ Practice Set 01: রাসায়নিক গণনা ও বাষ্পঘনত্ব",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_phys",
                        subjectName = "Physical Science",
                        chapterId = "madhyamik_phys_ch3_calc",
                        chapterName = "Chemical Calculations",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1021,
                                text = """Q1. কোনো গ্যাসের আণবিক গুরুত্ব (M) এবং বাষ্পঘনত্ব (D)-এর মধ্যে সম্পর্ক কী?""",
                                options = listOf(
                                    "M = 2D",
                                    "D = 2M",
                                    "M = D²",
                                    "M = D / 4"
                                ),
                                answerIndex = 0,
                                explanation = "হাইড্রোজেন সাপেক্ষে কোনো গ্যাসের আণবিক গুরুত্ব তার বাষ্পঘনত্বের দ্বিগুণ হয় (M = 2D)।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1022,
                                text = """Q2. 100 গ্রাম বিশুদ্ধ ক্যালসিয়াম কার্বনেটকে (CaCO₃) তীব্রভাবে উত্তপ্ত করলে কত গ্রাম ক্যালসিয়াম অক্সাইড (CaO) ও কার্বন ডাইঅক্সাইড (CO₂) পাওয়া যাবে?
(Ca = 40, C = 12, O = 16)""",
                                options = listOf(
                                    "56 গ্রাম CaO এবং 44 গ্রাম CO₂",
                                    "44 গ্রাম CaO এবং 56 গ্রাম CO₂",
                                    "50 গ্রাম CaO এবং 50 গ্রাম CO₂",
                                    "60 গ্রাম CaO এবং 40 গ্রাম CO₂"
                                ),
                                answerIndex = 0,
                                explanation = "CaCO₃ (100 g) → CaO (40+16 = 56 g) + CO₂ (12+32 = 44 g)।",
                                difficulty = "Medium"
                            ),
                            Question(
                                id = 1023,
                                text = """Q3. কার্বন ডাইঅক্সাইড (CO₂) গ্যাসের বাষ্পঘনত্ব (Vapour Density) কত?""",
                                options = listOf(
                                    "22",
                                    "44",
                                    "11",
                                    "16"
                                ),
                                answerIndex = 0,
                                explanation = "CO₂-এর আণবিক ভর M = 12 + 2×16 = 44। সুতরাং বাষ্পঘনত্ব D = M / 2 = 44 / 2 = 22।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1024,
                                text = """Q4. STP-তে 11.2 লিটার অক্সিজেন (O₂) গ্যাসের ভর কত গ্রাম?""",
                                options = listOf(
                                    "16 গ্রাম",
                                    "32 গ্রাম",
                                    "8 গ্রাম",
                                    "22.4 গ্রাম"
                                ),
                                answerIndex = 0,
                                explanation = "STP-তে 22.4 লিটার O₂-এর ভর = 32 গ্রাম (1 মোল)। অতএব 11.2 লিটার O₂-এর ভর = 16 গ্রাম।",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_phys_ch4_thermal",
                name = "Ch 4: তাপের ঘটনা সমূহ (Thermal Phenomena)",
                subjectId = "madhyamik_phys",
                description = "Thermal Expansion of Solids, Liquids & Gases (α : β : γ = 1 : 2 : 3) & Thermal Conductivity",
                sessions = listOf(
                    PracticeSession(
                        id = "mp_ch4_heat_set1",
                        title = "MCQ Practice Set 01: তাপীয় প্রসারণ ও পরিবহন",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_phys",
                        subjectName = "Physical Science",
                        chapterId = "madhyamik_phys_ch4_thermal",
                        chapterName = "Thermal Phenomena",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1031,
                                text = """Q1. কঠিন পদার্থের দৈর্ঘ্য প্রসারণ গুণাঙ্ক (α), ক্ষেত্র প্রসারণ গুণাঙ্ক (β) এবং আয়তন প্রসারণ গুণাঙ্কের (γ) মধ্যে সঠিক সম্পর্ক কোনটি?""",
                                options = listOf(
                                    "α = β / 2 = γ / 3  (বা α : β : γ = 1 : 2 : 3)",
                                    "α = 2β = 3γ",
                                    "α : β : γ = 3 : 2 : 1",
                                    "α + β = γ"
                                ),
                                answerIndex = 0,
                                explanation = "কঠিন পদার্থের ক্ষেত্রে β = 2α এবং γ = 3α, তাই α = β/2 = γ/3।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1032,
                                text = """Q2. তরলের প্রকৃত প্রসারণ গুণাঙ্ক (γ_r), আপাত প্রসারণ গুণাঙ্ক (γ_a) ও পাত্রের উপাদানের আয়তন প্রসারণ গুণাঙ্কের (γ_g) সম্পর্ক কী?""",
                                options = listOf(
                                    "γ_r = γ_a + γ_g",
                                    "γ_a = γ_r + γ_g",
                                    "γ_r = γ_a × γ_g",
                                    "γ_g = γ_r + γ_a"
                                ),
                                answerIndex = 0,
                                explanation = "তরলের প্রকৃত প্রসারণ = তরলের আপাত প্রসারণ + পাত্রের প্রসারণ, অর্থাৎ γ_r = γ_a + γ_g।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1033,
                                text = """Q3. SI পদ্ধতিতে তাপ পরিবাহিতাঙ্কের (Coefficient of Thermal Conductivity, K) একক কোনটি?""",
                                options = listOf(
                                    "W · m⁻¹ · K⁻¹ (বা J · s⁻¹ · m⁻¹ · K⁻¹)",
                                    "J · m⁻¹ · K⁻¹",
                                    "W · m · K",
                                    "cal · cm⁻¹ · s⁻¹"
                                ),
                                answerIndex = 0,
                                explanation = "Q = K A (θ₁ - θ₂) t / d থেকে K-এর SI একক হয় Watt · meter⁻¹ · Kelvin⁻¹ (W·m⁻¹·K⁻¹)।",
                                difficulty = "Medium"
                            ),
                            Question(
                                id = 1034,
                                text = """Q4. একটি আদর্শ তাপ পরিবাহী (Ideal Thermal Conductor) পদার্থের তাপীয় রোধের মান কত?""",
                                options = listOf(
                                    "শূন্য (Zero)",
                                    "অসীম (Infinity)",
                                    "1",
                                    "100"
                                ),
                                answerIndex = 0,
                                explanation = "আদর্শ তাপ পরিবাহীর তাপ পরিবাহিতাঙ্ক (K) অসীম হওয়ায় তার তাপীয় রোধ R = d / (KA) = 0 হয়।",
                                difficulty = "Medium"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_phys_light",
                name = "Ch 5: আলো (Light)",
                subjectId = "madhyamik_phys",
                description = "Spherical Mirrors, Refraction, Snell's Law, Lenses, Human Eye & Dispersion of Light",
                sessions = listOf(
                    PracticeSession(
                        id = "mp_light_set1",
                        title = "MCQ Practice Set 01: আলো ও প্রতিসরণ",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_phys",
                        subjectName = "Physical Science",
                        chapterId = "madhyamik_phys_light",
                        chapterName = "Light (আলো)",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1006,
                                text = """Q1. কোনো গোলীয় দর্পণের বক্রতা ব্যাসার্ধ (r) এবং ফোকাস দূরত্ব (f)-এর মধ্যে সঠিক সম্পর্ক কোনটি?""",
                                options = listOf(
                                    "r = 2f",
                                    "f = 2r",
                                    "r = f / 2",
                                    "r = 3f"
                                ),
                                answerIndex = 0,
                                explanation = "ক্ষুদ্র উন্মেষযুক্ত গোলীয় দর্পণের বক্রতা ব্যাসার্ধ (r) তার ফোকাস দূরত্বের (f) দ্বিগুণ হয়, অর্থাৎ r = 2f।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1007,
                                text = """Q2. মোটরগাড়ির ভিউ-ফাইন্ডার (Rear-view Mirror) হিসেবে কোন দর্পণ ব্যবহৃত হয়?""",
                                options = listOf(
                                    "উত্তল দর্পণ (Convex Mirror)",
                                    "অবতল দর্পণ (Concave Mirror)",
                                    "সমতল দর্পণ (Plane Mirror)",
                                    "অধিবৃত্তাকার দর্পণ (Parabolic Mirror)"
                                ),
                                answerIndex = 0,
                                explanation = "উত্তল দর্পণ সর্বদা বস্তুর সমশীর্ষ ও খর্বাকার প্রতিবিম্ব গঠন করে এবং এর দৃষ্টি-ক্ষেত্র (field of view) অনেক বড় হয়।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1008,
                                text = """Q3. আলোর প্রতিসরণের ক্ষেত্রে স্নেলের সূত্রের (Snell's Law) গাণিতিক রূপ কোনটি?""",
                                options = listOf(
                                    "sin i / sin r = ধ্রুবক (μ)",
                                    "sin r / sin i = 0",
                                    "cos i / cos r = ধ্রুবক",
                                    "tan i × tan r = 1"
                                ),
                                answerIndex = 0,
                                explanation = "নির্দিষ্ট দুটি মাধ্যম ও নির্দিষ্ট বর্ণের আলোর ক্ষেত্রে আপতন কোণের সাইন (sin i) ও প্রতিসরণ কোণের সাইনের (sin r) অনুপাত সর্বদা ধ্রুবক থাকে।",
                                difficulty = "Medium"
                            ),
                            Question(
                                id = 1009,
                                text = """Q4. সুস্থ মানুষের চোখের স্পষ্ট দর্শনের ন্যূনতম দূরত্ব (Least Distance of Distinct Vision) কত?""",
                                options = listOf(
                                    "25 cm",
                                    "50 cm",
                                    "100 cm",
                                    "অসীম (Infinity)"
                                ),
                                answerIndex = 0,
                                explanation = "সুস্থ স্বাভাবিক চোখের নিকট বিন্দু বা স্পষ্ট দর্শনের ন্যূনতম দূরত্ব 25 সেমি এবং দূর বিন্দু অসীমে অবস্থিত।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1010,
                                text = """Q5. সাদা আলোর বিচ্ছুরণে কোন বর্ণের আলোর চ্যুতি (Deviation) সর্বাধিক হয়?""",
                                options = listOf(
                                    "বেগুনি (Violet)",
                                    "লাল (Red)",
                                    "হলুদ (Yellow)",
                                    "সবুজ (Green)"
                                ),
                                answerIndex = 0,
                                explanation = "বেগুনি বর্ণের আলোর তরঙ্গদৈর্ঘ্য সবচেয়ে কম হওয়ায় প্রিজমের মধ্য দিয়ে প্রতিসরণের সময় এর চ্যুতি সর্বাধিক হয় এবং লাল আলোর চ্যুতি সর্বনিম্ন হয়।",
                                difficulty = "Medium"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_phys_ch6_elec",
                name = "Ch 6: চলতড়িৎ (Current Electricity)",
                subjectId = "madhyamik_phys",
                description = "Coulomb's Law, Ohm's Law, Resistance, Joule's Law of Heating, Electric Power (BOT/kWh) & Electromagnetism",
                sessions = listOf(
                    PracticeSession(
                        id = "mp_ch6_elec_set1",
                        title = "MCQ Practice Set 01: চলতড়িৎ ও তড়িৎচুম্বকত্ব",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_phys",
                        subjectName = "Physical Science",
                        chapterId = "madhyamik_phys_ch6_elec",
                        chapterName = "Current Electricity",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1041,
                                text = """Q1. 1 B.O.T. (Board of Trade Unit) বা 1 kWh তড়িৎশক্তি সমান কত জুল (Joule)?""",
                                options = listOf(
                                    "3.6 × 10⁶ J",
                                    "3.6 × 10⁵ J",
                                    "1000 J",
                                    "3.6 × 10⁴ J"
                                ),
                                answerIndex = 0,
                                explanation = "1 kWh = 1000 Watt × 3600 second = 3.6 × 10⁶ Joule।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1042,
                                text = """Q2. বৈদ্যুতিক ফিউজ তার (Fuse Wire) কোন দুটি ধাতুর সংকর ধাতু দিয়ে তৈরি এবং এর বৈশিষ্ট্য কী?""",
                                options = listOf(
                                    "টিন ও সিসা (উচ্চ রোধ ও নিম্ন গলনাঙ্ক)",
                                    "তামা ও দস্তা (নিম্ন রোধ ও উচ্চ গলনাঙ্ক)",
                                    "নিকেল ও ক্রোমিয়াম (উচ্চ গলনাঙ্ক)",
                                    "লোহা ও তামা"
                                ),
                                answerIndex = 0,
                                explanation = "ফিউজ তার টিন (25%) ও সিসার (75%) সংকর ধাতু দিয়ে তৈরি। এর রোধ বেশি এবং গলনাঙ্ক কম থাকে, এবং এটি মূল বর্তনীতে শ্রেণি সমবায়ে যুক্ত থাকে।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1043,
                                text = """Q3. তড়িৎপ্রবাহের তাপীয় ফল সংক্রান্ত জুলের সূত্রের গাণিতিক রূপ কোনটি?""",
                                options = listOf(
                                    "H = I²Rt / J (ক্যালোরি) বা H = I²Rt (জুল)",
                                    "H = I R² t",
                                    "H = I² t / R",
                                    "H = V / R"
                                ),
                                answerIndex = 0,
                                explanation = "জুলের সূত্রানুসারে পরিবাহীতে উৎপন্ন তাপ H ∝ I²Rt। SI এককে H = I²Rt জুল।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1044,
                                text = """Q4. তড়িৎচুম্বকীয় আবেশের ক্ষেত্রে আবিষ্ট তড়িৎপ্রবাহের অভিমুখ কোন সূত্র থেকে জানা যায়?""",
                                options = listOf(
                                    "লেনজের সূত্র (Lenz's Law) ও ফ্লেমিংয়ের দক্ষিণ-হস্ত নিয়ম",
                                    "অ্যাম্পিয়ারের সন্তরণ নিয়ম",
                                    "কুলম্বের সূত্র",
                                    "ওহমের সূত্র"
                                ),
                                answerIndex = 0,
                                explanation = "লেনজের সূত্র থেকে আবিষ্ট তড়িৎচালক বলের অভিমুখ জানা যায় এবং এটি শক্তির সংরক্ষণ সূত্র মেনে চলে।",
                                difficulty = "Medium"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_phys_ch7_nucleus",
                name = "Ch 7: পরমাণুর নিউক্লিয়াস (Atomic Nucleus)",
                subjectId = "madhyamik_phys",
                description = "Radioactivity (α, β, γ Rays), Mass Defect, Binding Energy, Nuclear Fission & Nuclear Fusion",
                sessions = listOf(
                    PracticeSession(
                        id = "mp_ch7_nuc_set1",
                        title = "MCQ Practice Set 01: তেজস্ক্রিয়তা ও নিউক্লীয় শক্তি",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_phys",
                        subjectName = "Physical Science",
                        chapterId = "madhyamik_phys_ch7_nucleus",
                        chapterName = "Atomic Nucleus",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1051,
                                text = """Q1. আলফা (α), বিটা (β) ও গামা (γ) রশ্মির মধ্যে কোনটির ভেদন ক্ষমতা (Penetrating Power) সর্বাধিক এবং কোনটির গ্যাসকে আয়নিত করার ক্ষমতা সর্বাধিক?""",
                                options = listOf(
                                    "ভেদন ক্ষমতা সর্বাধিক: γ-রশ্মি; আয়নায়ন ক্ষমতা সর্বাধিক: α-রশ্মি",
                                    "ভেদন ক্ষমতা সর্বাধিক: α-রশ্মি; আয়নায়ন ক্ষমতা সর্বাধিক: γ-রশ্মি",
                                    "উভয়ই β-রশ্মি",
                                    "উভয়ই α-রশ্মি"
                                ),
                                answerIndex = 0,
                                explanation = "গামা (γ) রশ্মি তড়িৎচুম্বকীয় তরঙ্গ হওয়ায় এর ভেদন ক্ষমতা সর্বাধিক (α < β < γ), আর ভারী কণা হওয়ায় α-রশ্মির আয়নায়ন ক্ষমতা সর্বাধিক (α > β > γ)।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1052,
                                text = """Q2. কোনো তেজস্ক্রিয় পরমাণুর নিউক্লিয়াস থেকে একটি আলফা কণা (₄He²) নির্গত হলে নতুন মৌলটির পারমাণবিক সংখ্যা ও ভরসংখ্যার কী পরিবর্তন হয়?""",
                                options = listOf(
                                    "পারমাণবিক সংখ্যা 2 একক কমে এবং ভরসংখ্যা 4 একক কমে",
                                    "পারমাণবিক সংখ্যা 1 একক বাড়ে এবং ভরসংখ্যা অপরিবর্তিত থাকে",
                                    "পারমাণবিক সংখ্যা 4 একক কমে এবং ভরসংখ্যা 2 একক কমে",
                                    "কোনো পরিবর্তন হয় না"
                                ),
                                answerIndex = 0,
                                explanation = "আলফা কণা হলো দ্বি-আয়নিত হিলিয়াম নিউক্লিয়াস (₂He⁴), তাই α-নির্গমনে পরমাণু ক্রমাঙ্ক 2 কমে ও ভরসংখ্যা 4 কমে।",
                                difficulty = "Medium"
                            ),
                            Question(
                                id = 1053,
                                text = """Q3. সূর্য ও অন্যান্য নক্ষত্রের বিপুল শক্তির উৎস কোন নিউক্লীয় বিক্রিয়া?""",
                                options = listOf(
                                    "নিউক্লীয় সংযোজন (Nuclear Fusion)",
                                    "নিউক্লীয় বিভাজন (Nuclear Fission)",
                                    "রাসায়নিক দহন",
                                    "আলোকতড়িৎ ক্রিয়া"
                                ),
                                answerIndex = 0,
                                explanation = "সূর্যের অভ্যন্তরে অতি উচ্চ উষ্ণতায় হাইড্রোজেন নিউক্লিয়াসগুলি সংযোজিত হয়ে হিলিয়াম নিউক্লিয়াস গঠন করে ও বিপুল শক্তি মুক্ত করে।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1054,
                                text = """Q4. তেজস্ক্রিয়তার SI একক কোনটি?""",
                                options = listOf(
                                    "বেকারেল (Becquerel - Bq)",
                                    "কুরি (Curie)",
                                    "রাদারফোর্ড (Rutherford)",
                                    "জুল (Joule)"
                                ),
                                answerIndex = 0,
                                explanation = "তেজস্ক্রিয়তার SI একক হলো বেকারেল (1 Bq = প্রতি সেকেন্ডে 1 টি নিউক্লীয় বিঘটন)।",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            )
        )
    )
}
