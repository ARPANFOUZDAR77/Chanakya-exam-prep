package com.example.questions

import com.example.data.Chapter
import com.example.data.PracticeSession
import com.example.data.Question
import com.example.data.Subject

object MadhyamikMathematics {

    val subject: Subject = Subject(
        id = "madhyamik_math",
        name = "Mathematics (গণিত প্রকাশ)",
        examId = "madhyamik",
        subtitle = "All 6 WBBSE Math Branches: Arithmetic, Algebra, Geometry, Trigonometry, Mensuration & Statistics",
        chapters = listOf(
            Chapter(
                id = "madhyamik_math_arith",
                name = "Unit 1: পাটিগণিত — সরল সুদ, চক্রবৃদ্ধি সুদ ও অংশীদারি কারবার (Arithmetic)",
                subjectId = "madhyamik_math",
                description = "Simple Interest, Compound Interest, Uniform Rate of Growth & Partnership Business",
                sessions = listOf(
                    PracticeSession(
                        id = "mm_arith_set1",
                        title = "MCQ Practice Set 01: পাটিগণিত (সুদকষা ও অংশীদারি)",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_math",
                        subjectName = "Mathematics",
                        chapterId = "madhyamik_math_arith",
                        chapterName = "Arithmetic (পাটিগণিত)",
                        difficulty = "Easy",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1305,
                                text = """Q1. বার্ষিক 10% সরল সুদের হারে কত বছরে কোনো আসল সুদে-আসলে দ্বিগুণ হবে?""",
                                options = listOf(
                                    "10 বছর",
                                    "5 বছর",
                                    "12 বছর",
                                    "20 বছর"
                                ),
                                answerIndex = 0,
                                explanation = "আসল P হলে সুদ I = P। সুতরাং T = (100 × I) / (P × R) = (100 × P) / (P × 10) = 10 বছর।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1311,
                                text = """Q2. কোনো মূলধন বার্ষিক r% চক্রবৃদ্ধি সুদের হারে n বছরে সবৃদ্ধিমূল (Amount) কত হবে (আসল = P)?""",
                                options = listOf(
                                    "P (1 + r / 100)ⁿ",
                                    "P (1 - r / 100)ⁿ",
                                    "P + (P × r × n) / 100",
                                    "P (1 + n / 100)^r"
                                ),
                                answerIndex = 0,
                                explanation = "বার্ষিক চক্রবৃদ্ধি সুদের ক্ষেত্রে n বছর পর সমূল চক্রবৃদ্ধি A = P(1 + r/100)ⁿ।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1312,
                                text = """Q3. একটি অংশীদারি ব্যবসায় তিন বন্ধুর মূলধনের অনুপাত 2 : 3 : 4। বৎসরান্তে মোট 18,000 টাকা লাভ হলে তৃতীয় বন্ধুর লভ্যাংশ কত?""",
                                options = listOf(
                                    "8,000 টাকা",
                                    "6,000 টাকা",
                                    "4,000 টাকা",
                                    "9,000 টাকা"
                                ),
                                answerIndex = 0,
                                explanation = "তৃতীয় বন্ধুর আনুপাতিক ভাগহার = 4 / (2+3+4) = 4/9। সুতরাং লভ্যাংশ = 18000 × (4/9) = 8,000 টাকা।",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_math_alg",
                name = "Unit 2: বীজগণিত — দ্বিঘাত সমীকরণ, অনুপাত, করণী ও ভেদ (Algebra)",
                subjectId = "madhyamik_math",
                description = "Quadratic Equations in One Variable, Ratio & Proportion, Quadratic Surds & Variation",
                sessions = listOf(
                    PracticeSession(
                        id = "mm_alg_set1",
                        title = "MCQ Practice Set 01: দ্বিঘাত সমীকরণ, করণী ও ভেদ",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_math",
                        subjectName = "Mathematics",
                        chapterId = "madhyamik_math_alg",
                        chapterName = "Algebra (বীজগণিত)",
                        difficulty = "Medium",
                        durationMinutes = 12,
                        questions = listOf(
                            Question(
                                id = 1301,
                                text = """Q1. ax² + bx + c = 0 (a ≠ 0) দ্বিঘাত সমীকরণের বীজদ্বয় বাস্তব ও সমান হওয়ার শর্ত কোনটি?""",
                                options = listOf(
                                    "b² - 4ac = 0",
                                    "b² - 4ac > 0",
                                    "b² - 4ac < 0",
                                    "b² + 4ac = 0"
                                ),
                                answerIndex = 0,
                                explanation = "নিরূপক (Discriminant) D = b² - 4ac = 0 হলে দ্বিঘাত সমীকরণের বীজদ্বয় বাস্তব ও পরস্পর সমান হয়।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1302,
                                text = """Q2. x² - 7x + 12 = 0 সমীকরণের বীজদ্বয়ের সমষ্টি (α + β) এবং গুণফল (αβ) যথাক্রমে কত?""",
                                options = listOf(
                                    "7 এবং 12",
                                    "-7 এবং 12",
                                    "7 এবং -12",
                                    "12 এবং 7"
                                ),
                                answerIndex = 0,
                                explanation = "α + β = -(-7)/1 = 7 এবং αβ = 12/1 = 12। (বীজদ্বয় হলো 3 এবং 4)।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1313,
                                text = """Q3. (√5 + √3)-এর অনুবন্ধী করণী (Conjugate Surd) এবং এদের গুণফল কত?""",
                                options = listOf(
                                    "অনুবন্ধী করণী: (-√5 + √3) বা (√3 - √5), এবং (√5 + √3)(√5 - √3) = 2",
                                    "গুণফল = 8",
                                    "গুণফল = √15",
                                    "গুণফল = 4"
                                ),
                                answerIndex = 0,
                                explanation = "(√5 + √3)(√5 - √3) = (√5)² - (√3)² = 5 - 3 = 2।",
                                difficulty = "Medium"
                            ),
                            Question(
                                id = 1314,
                                text = """Q4. যদি y ∝ 1/x হয় এবং x = 4 হলে y = 6 হয়, তবে x = 8 হলে y-এর মান কত?""",
                                options = listOf(
                                    "3",
                                    "12",
                                    "4",
                                    "2"
                                ),
                                answerIndex = 0,
                                explanation = "y ∝ 1/x হলে xy = ধ্রুবক (k)। এখানে k = 4 × 6 = 24। সুতরাং x = 8 হলে y = 24 / 8 = 3।",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_math_geom",
                name = "Unit 3: জ্যামিতি — বৃত্ত, স্পর্শক, সদৃশতা ও পিথাগোরাস (Geometry)",
                subjectId = "madhyamik_math",
                description = "Theorems on Circles, Cyclic Quadrilaterals, Tangents to a Circle, Similarity & Pythagoras Theorem",
                sessions = listOf(
                    PracticeSession(
                        id = "mm_geom_set1",
                        title = "MCQ Practice Set 01: বৃত্তের উপপাদ্য ও স্পর্শক",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_math",
                        subjectName = "Mathematics",
                        chapterId = "madhyamik_math_geom",
                        chapterName = "Geometry (জ্যামিতি)",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1321,
                                text = """Q1. কোনো বৃত্তস্থ চতুর্ভুজের (Cyclic Quadrilateral) বিপরীত কোণগুলির সমষ্টি সর্বদা কত হয়?""",
                                options = listOf(
                                    "180° (দুই সমকোণ বা সম্পূরক)",
                                    "90° (এক সমকোণ)",
                                    "360° (চার সমকোণ)",
                                    "120°"
                                ),
                                answerIndex = 0,
                                explanation = "উপপাদ্য অনুযায়ী বৃত্তস্থ চতুর্ভুজের বিপরীত কোণগুলি পরস্পর সম্পূরক, অর্থাৎ তাদের সমষ্টি 180°।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1322,
                                text = """Q2. অর্ধবৃত্তস্থ কোণের (Angle in a Semicircle) মান সর্বদা কত?""",
                                options = listOf(
                                    "90° (এক সমকোণ)",
                                    "180°",
                                    "60°",
                                    "45°"
                                ),
                                answerIndex = 0,
                                explanation = "অর্ধবৃত্তস্থ কোণ সর্বদা সমকোণ (90°) হয় কারণ কেন্দ্রস্থ সরলকোণ 180°-এর অর্ধেক হলো 90°।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1323,
                                text = """Q3. দুটি বৃত্ত পরস্পরকে বহিস্থভাবে স্পর্শ করলে তাদের সর্বাধিক কয়টি সাধারণ স্পর্শক (Common Tangents) অঙ্কন করা যায়?""",
                                options = listOf(
                                    "3 টি",
                                    "2 টি",
                                    "4 টি",
                                    "1 টি"
                                ),
                                answerIndex = 0,
                                explanation = "দুটি বৃত্ত পরস্পরকে বহিস্থভাবে স্পর্শ করলে 2 টি সরল সাধারণ স্পর্শক ও স্পর্শবিন্দুতে 1 টি তির্যক সাধারণ স্পর্শক—মোট 3 টি স্পর্শক আঁকা যায়।",
                                difficulty = "Medium"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_math_trig",
                name = "Unit 4: ত্রিকোণমিতি — কোণ, অভেদাবলি ও উচ্চতা-দূরত্ব (Trigonometry)",
                subjectId = "madhyamik_math",
                description = "Circular & Sexagesimal Angle Measurement, Trigonometric Ratios, Complementary Angles & Heights and Distances",
                sessions = listOf(
                    PracticeSession(
                        id = "mm_trig_set1",
                        title = "MCQ Practice Set 01: ত্রিকোণমিতিক অনুপাত ও উচ্চতা-দূরত্ব",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_math",
                        subjectName = "Mathematics",
                        chapterId = "madhyamik_math_trig",
                        chapterName = "Trigonometry (ত্রিকোণমিতি)",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1303,
                                text = """Q1. যদি sin θ = cos θ হয় (যেখানে 0° < θ < 90°), তবে tan 2θ-এর মান কত?""",
                                options = listOf(
                                    "অসংজ্ঞাত (Undefined)",
                                    "1",
                                    "0",
                                    "√3"
                                ),
                                answerIndex = 0,
                                explanation = "sin θ = cos θ হলে tan θ = 1, অর্থাৎ θ = 45°। সুতরাং tan 2θ = tan 90° = অসংজ্ঞাত।",
                                difficulty = "Medium"
                            ),
                            Question(
                                id = 1331,
                                text = """Q2. বৃত্তীয় পদ্ধতিতে π/3 রেডিয়ান (Radian)-এর ষষ্টিক মান কত ডিগ্রি?""",
                                options = listOf(
                                    "60°",
                                    "30°",
                                    "45°",
                                    "90°"
                                ),
                                answerIndex = 0,
                                explanation = "π রেডিয়ান = 180°, অতএব π/3 রেডিয়ান = 180° / 3 = 60°।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1332,
                                text = """Q3. একটি উল্লম্ব স্তম্ভের ছায়ার দৈর্ঘ্য এবং স্তম্ভের উচ্চতার অনুপাত √3 : 1 হলে সূর্যের উন্নতি কোণ (Angle of Elevation) কত?""",
                                options = listOf(
                                    "30°",
                                    "60°",
                                    "45°",
                                    "90°"
                                ),
                                answerIndex = 0,
                                explanation = "tan θ = উচ্চতা / ছায়ার দৈর্ঘ্য = 1 / √3 = tan 30°। সুতরাং সূর্যের উন্নতি কোণ θ = 30°।",
                                difficulty = "Medium"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_math_mens",
                name = "Unit 5: পরিমিতি — আয়তঘন, চোঙ, গোলক ও শঙ্কু (Mensuration)",
                subjectId = "madhyamik_math",
                description = "Cuboid, Right Circular Cylinder, Sphere, Right Circular Cone & Real-life Solid Combination Problems",
                sessions = listOf(
                    PracticeSession(
                        id = "mm_mens_set1",
                        title = "MCQ Practice Set 01: ঘনবস্তুর ক্ষেত্রফল ও আয়তন",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_math",
                        subjectName = "Mathematics",
                        chapterId = "madhyamik_math_mens",
                        chapterName = "Mensuration (পরিমিতি)",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1304,
                                text = """Q1. দুটি গোলকের আয়তনের অনুপাত 8 : 27 হলে তাদের বক্রতলের ক্ষেত্রফলের অনুপাত কত হবে?""",
                                options = listOf(
                                    "4 : 9",
                                    "2 : 3",
                                    "16 : 81",
                                    "8 : 27"
                                ),
                                answerIndex = 0,
                                explanation = "ব্যাসার্ধের অনুপাত r₁ : r₂ = ³√8 : ³√27 = 2 : 3। ক্ষেত্রফলের অনুপাত r₁² : r₂² = 2² : 3² = 4 : 9।",
                                difficulty = "Medium"
                            ),
                            Question(
                                id = 1341,
                                text = """Q2. একটি ঘনকের (Cube) প্রতিটি ধারের দৈর্ঘ্য a একক হলে তার কর্ণের দৈর্ঘ্য এবং সমগ্রতলের ক্ষেত্রফল কত?""",
                                options = listOf(
                                    "কর্ণ = √3 a একক এবং সমগ্রতলের ক্ষেত্রফল = 6a² বর্গএকক",
                                    "কর্ণ = √2 a একক এবং ক্ষেত্রফল = 4a² বর্গএকক",
                                    "কর্ণ = 3a একক এবং ক্ষেত্রফল = a³ বর্গএকক",
                                    "কর্ণ = 2a একক এবং ক্ষেত্রফল = 6a বর্গএকক"
                                ),
                                answerIndex = 0,
                                explanation = "ঘনকের কর্ণের দৈর্ঘ্য = a√3 একক, সমগ্রতলের ক্ষেত্রফল = 6a² বর্গএকক এবং আয়তন = a³ ঘনএকক।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1342,
                                text = """Q3. r ব্যাসার্ধ ও h উচ্চতাবিশিষ্ট একটি লম্ব বৃত্তাকার শঙ্কুর (Right Circular Cone) আয়তনের সূত্র কোনটি?""",
                                options = listOf(
                                    "(1 / 3) π r² h ঘনএকক",
                                    "π r² h ঘনএকক",
                                    "(4 / 3) π r³ ঘনএকক",
                                    "π r l ঘনএকক"
                                ),
                                answerIndex = 0,
                                explanation = "লম্ব বৃত্তাকার শঙ্কুর আয়তন সমান ব্যাসার্ধ ও উচ্চতার চোঙের আয়তনের এক-তৃতীয়াংশ, অর্থাৎ ⅓ πr²h।",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_math_stat",
                name = "Unit 6: রাশিবিজ্ঞান — গড়, মধ্যমা, ওজাইভ ও সংখ্যাগুরু মান (Statistics)",
                subjectId = "madhyamik_math",
                description = "Mean (Direct, Assumed, Step-Deviation), Median, Ogive Curves & Mode",
                sessions = listOf(
                    PracticeSession(
                        id = "mm_stat_set1",
                        title = "MCQ Practice Set 01: গড়, মধ্যমা ও সংখ্যাগুরু মান",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_math",
                        subjectName = "Mathematics",
                        chapterId = "madhyamik_math_stat",
                        chapterName = "Statistics (রাশিবিজ্ঞান)",
                        difficulty = "Easy",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1351,
                                text = """Q1. কোনো তথ্যের গড় (Mean), মধ্যমা (Median) ও সংখ্যাগুরু মানের (Mode) মধ্যে অভিজ্ঞতালব্ধ সম্পর্ক কোনটি?""",
                                options = listOf(
                                    "সংখ্যাগুরু মান (Mode) = 3 × মধ্যমা (Median) - 2 × গড় (Mean)",
                                    "গড় = 3 × মধ্যমা - 2 × সংখ্যাগুরু মান",
                                    "মধ্যমা = 3 × গড় - 2 × সংখ্যাগুরু মান",
                                    "সংখ্যাগুরু মান = 2 × মধ্যমা - 3 × গড়"
                                ),
                                answerIndex = 0,
                                explanation = "কেন্দ্রীয় প্রবণতার পরিমাপ তিনটির সম্পর্ক: Mode = 3 Median - 2 Mean।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1352,
                                text = """Q2. প্রথম 5 টি মৌলিক সংখ্যার (2, 3, 5, 7, 11) মধ্যমা (Median) কত?""",
                                options = listOf(
                                    "5",
                                    "3",
                                    "7",
                                    "5.6"
                                ),
                                answerIndex = 0,
                                explanation = "মানের ঊর্ধ্বক্রমে সাজানো 5 টি সংখ্যার ঠিক মাঝের (৩য়) পদটি হলো 5, তাই মধ্যমা = 5।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1353,
                                text = """Q3. ওজাইভ (Ogive) বা ক্রমযৌগিক পরিসংখ্যা লেখচিত্র দুটি পরস্পরকে যে বিন্দুতে ছেদ করে, তার ভুজ (x-স্থানাঙ্ক) থেকে কী পাওয়া যায়?""",
                                options = listOf(
                                    "মধ্যমা (Median)",
                                    "গৌণ গড় (Mean)",
                                    "সংখ্যাগুরু মান (Mode)",
                                    "প্রসার (Range)"
                                ),
                                answerIndex = 0,
                                explanation = "ক্ষুদ্রতর সূচক ও বৃহত্তর সূচক ওজাইভ দুটির ছেদবিন্দু থেকে x-অক্ষের ওপর লম্ব টানলে মধ্যমা পাওয়া যায়।",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            )
        )
    )
}
