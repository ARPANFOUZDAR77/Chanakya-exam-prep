package com.example.questions

import com.example.data.Chapter
import com.example.data.PracticeSession
import com.example.data.Question
import com.example.data.Subject

object MadhyamikChemistry {

    val subject: Subject = Subject(
        id = "madhyamik_chem",
        name = "Chemistry - Ch 8 (পদার্থের ভৌত ও রাসায়নিক ধর্মসমূহ)",
        examId = "madhyamik",
        subtitle = "All 6 WBBSE Chemistry Sections (8.1 Periodic Table, 8.2 Bonding, 8.3 Electrolysis, 8.4 Lab Gases, 8.5 Metallurgy, 8.6 Organic)",
        chapters = listOf(
            Chapter(
                id = "madhyamik_chem_8_1_periodic",
                name = "Ch 8.1: পর্যায় সারণি ও মৌলদের ধর্মের পর্যাবৃত্ততা (Periodic Table)",
                subjectId = "madhyamik_chem",
                description = "Mendeleev & Modern Periodic Law, Atomic Radius, Ionization Energy & Electronegativity",
                sessions = listOf(
                    PracticeSession(
                        id = "mc_periodic_set1",
                        title = "MCQ Practice Set 01: পর্যায় সারণি",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_chem",
                        subjectName = "Chemistry",
                        chapterId = "madhyamik_chem_8_1_periodic",
                        chapterName = "Periodic Table (8.1)",
                        difficulty = "Easy",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1101,
                                text = """Q1. আধুনিক দীর্ঘ পর্যায় সারণিতে কয়টি পর্যায় (Periods) ও কয়টি শ্রেণি (Groups) আছে?""",
                                options = listOf(
                                    "7 টি পর্যায় ও 18 টি শ্রেণি",
                                    "7 টি পর্যায় ও 9 টি শ্রেণি",
                                    "8 টি পর্যায় ও 18 টি শ্রেণি",
                                    "6 টি পর্যায় ও 16 টি শ্রেণি"
                                ),
                                answerIndex = 0,
                                explanation = "IUPAC অনুমোদিত আধুনিক দীর্ঘ পর্যায় সারণিতে 7 টি অনুভূমিক পর্যায় এবং 18 টি উল্লম্ব শ্রেণি রয়েছে।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1102,
                                text = """Q2. নিচের কোন মৌলটির তড়িৎ-ঋণাত্মকতা (Electronegativity) সর্বাধিক?""",
                                options = listOf(
                                    "ফ্লুরিন (F)",
                                    "ক্লোরিন (Cl)",
                                    "অক্সিজেন (O)",
                                    "নাইট্রোজেন (N)"
                                ),
                                answerIndex = 0,
                                explanation = "পাউলিং স্কেল অনুযায়ী পর্যায় সারণিতে ফ্লুরিন (F)-এর তড়িৎ-ঋণাত্মকতা সর্বাধিক (প্রায় 4.0)।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1106,
                                text = """Q3. মেন্ডেলিভের পর্যায় সারণিতে কোন মৌলটিকে 'দুষ্ট মৌল' (Rogue Element) বলা হয়েছিল?""",
                                options = listOf(
                                    "হাইড্রোজেন (H)",
                                    "হিলিয়াম (He)",
                                    "সোডিয়াম (Na)",
                                    "ক্লোরিন (Cl)"
                                ),
                                answerIndex = 0,
                                explanation = "হাইড্রোজেনের ধর্ম ক্ষার ধাতু (Group 1) এবং হ্যালোজেন মৌল (Group 17) উভয়ের সাথেই সাদৃশ্যপূর্ণ হওয়ায় মেন্ডেলিভ একে দুষ্ট মৌল বলেছিলেন।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1107,
                                text = """Q4. কোনো পর্যায়ের বামদিক থেকে ডানদিকে গেলে মৌলের পারমাণবিক ব্যাসার্ধ কীভাবে পরিবর্তিত হয়?""",
                                options = listOf(
                                    "ক্রমশ হ্রাস পায় (Decreases)",
                                    "ক্রমশ বৃদ্ধি পায় (Increases)",
                                    "অপরিবর্তিত থাকে",
                                    "প্রথমে বাড়ে পরে কমে"
                                ),
                                answerIndex = 0,
                                explanation = "পর্যায় বরাবর বাম থেকে ডানে নিউক্লিয়াসের ধনাত্মক আধান বৃদ্ধির ফলে ইলেকট্রনগুলির ওপর আকর্ষণ বল বাড়ে, তাই পারমাণবিক ব্যাসার্ধ হ্রাস পায়।",
                                difficulty = "Medium"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_chem_8_2_bonding",
                name = "Ch 8.2: আয়নীয় ও সমযোজী বন্ধন (Ionic & Covalent Bonding)",
                subjectId = "madhyamik_chem",
                description = "Octet Rule, Lewis Dot Structures, Properties of Ionic & Covalent Compounds",
                sessions = listOf(
                    PracticeSession(
                        id = "mc_bonding_set1",
                        title = "MCQ Practice Set 01: আয়নীয় ও সমযোজী বন্ধন",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_chem",
                        subjectName = "Chemistry",
                        chapterId = "madhyamik_chem_8_2_bonding",
                        chapterName = "Chemical Bonding (8.2)",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1103,
                                text = """Q1. সোডিয়াম ক্লোরাইড (NaCl) যৌগে কী ধরনের রাসায়নিক বন্ধন বর্তমান?""",
                                options = listOf(
                                    "তড়িৎযোজী বা আয়নীয় বন্ধন (Ionic Bond)",
                                    "সমযোজী বন্ধন (Covalent Bond)",
                                    "অসমযোজী বন্ধন (Coordinate Bond)",
                                    "ধাতব বন্ধন (Metallic Bond)"
                                ),
                                answerIndex = 0,
                                explanation = "Na পরমাণু 1টি ইলেকট্রন বর্জন করে Na⁺ এবং Cl পরমাণু 1টি ইলেকট্রন গ্রহণ করে Cl⁻ আয়নে পরিণত হয় ও স্থির-তড়িৎ আকর্ষণ বল দ্বারা যুক্ত থাকে।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1104,
                                text = """Q2. নাইট্রোজেন অণুতে (N₂) দুটি নাইট্রোজেন পরমাণুর মধ্যে কয়টি সমযোজী বন্ধন থাকে?""",
                                options = listOf(
                                    "ত্রিবন্ধন (Triple Covalent Bond: N ≡ N)",
                                    "একবন্ধন (Single Bond: N - N)",
                                    "দ্বিবন্ধন (Double Bond: N = N)",
                                    "চতুর্বন্ধন (Quadruple Bond)"
                                ),
                                answerIndex = 0,
                                explanation = "অষ্টক পূর্তির জন্য দুটি নাইট্রোজেন পরমাণু পরস্পর 3 জোড়া ইলেকট্রন সমভাবে ব্যবহার করে ত্রিবন্ধন (N ≡ N) গঠন করে।",
                                difficulty = "Medium"
                            ),
                            Question(
                                id = 1108,
                                text = """Q3. নিচের কোন যৌগটির ক্ষেত্রে 'আণবিক ভর'-এর পরিবর্তে 'সংকেত ভর' (Formula Mass) কথাটি ব্যবহার করা যুক্তিযুক্ত?""",
                                options = listOf(
                                    "সোডিয়াম ক্লোরাইড (NaCl)",
                                    "জল (H₂O)",
                                    "মিথেন (CH₄)",
                                    "অ্যামোনিয়া (NH₃)"
                                ),
                                answerIndex = 0,
                                explanation = "আয়নীয় যৌগ NaCl-এ কোনো বিচ্ছিন্ন অণুর অস্তিত্ব নেই, তাই এর ক্ষেত্রে সংকেত ভর (58.5) ব্যবহৃত হয়।",
                                difficulty = "Medium"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_chem_8_3_electrolysis",
                name = "Ch 8.3: তড়িৎপ্রবাহ ও রাসায়নিক বিক্রিয়া (Electricity & Chemical Reactions)",
                subjectId = "madhyamik_chem",
                description = "Electrolytes, Electrolysis of Water & CuSO₄, Electroplating & Electrorefining",
                sessions = listOf(
                    PracticeSession(
                        id = "mc_electro_set1",
                        title = "MCQ Practice Set 01: তড়িৎবিশ্লেষণ ও তড়িৎলেপন",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_chem",
                        subjectName = "Chemistry",
                        chapterId = "madhyamik_chem_8_3_electrolysis",
                        chapterName = "Electrolysis (8.3)",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1111,
                                text = """Q1. তড়িৎবিশ্লেষণ প্রক্রিয়ায় ক্যাথোডে ও অ্যানোডে যথাক্রমে কোন রাসায়নিক বিক্রিয়া ঘটে?""",
                                options = listOf(
                                    "ক্যাথোডে বিজারণ (Reduction) এবং অ্যানোডে জারণ (Oxidation)",
                                    "ক্যাথোডে জারণ এবং অ্যানোডে বিজারণ",
                                    "উভয় তড়িৎদ্বারেই জারণ",
                                    "উভয় তড়িৎদ্বারেই বিজারণ"
                                ),
                                answerIndex = 0,
                                explanation = "ক্যাথোডে ক্যাটায়ন ইলেকট্রন গ্রহণ করে বিজারিত হয় এবং অ্যানোডে অ্যানায়ন ইলেকট্রন বর্জন করে জারিত হয়।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1112,
                                text = """Q2. লোহার চামচের ওপর নিকেলের তড়িৎলেপন (Electroplating) করতে তড়িৎবিশ্লেষ্য হিসেবে কী ব্যবহৃত হয়?""",
                                options = listOf(
                                    "সামান্য বোরিক অ্যাসিড মিশ্রিত নিকেল সালফেট (NiSO₄) দ্রবণ",
                                    "কপার সালফেট (CuSO₄) দ্রবণ",
                                    "পটাশিয়াম আর্জেন্টোসায়ানাইড",
                                    "পটাশিয়াম অরোসায়ানাইড"
                                ),
                                answerIndex = 0,
                                explanation = "নিকেলের প্রলেপ দিতে ক্যাথোড হিসেবে লোহার চামচ, অ্যানোড হিসেবে বিশুদ্ধ নিকেল দণ্ড এবং তড়িৎবিশ্লেষ্য হিসেবে বোরিক অ্যাসিড যুক্ত NiSO₄ ব্যবহৃত হয়।",
                                difficulty = "Medium"
                            ),
                            Question(
                                id = 1113,
                                text = """Q3. নিচের কোনটি একটি মৃদু তড়িৎবিশ্লেষ্য (Weak Electrolyte) পদার্থ?""",
                                options = listOf(
                                    "অ্যাসিটিক অ্যাসিড (CH₃COOH)",
                                    "সালফিউরিক অ্যাসিড (H₂SO₄)",
                                    "সোডিয়াম হাইড্রক্সাইড (NaOH)",
                                    "সোডিয়াম ক্লোরাইড (NaCl)"
                                ),
                                answerIndex = 0,
                                explanation = "জলীয় দ্রবণে অ্যাসিটিক অ্যাসিড আংশিক বিয়োজিত হয় বলে এটি মৃদু তড়িৎবিশ্লেষ্য।",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_chem_8_4_inorganic",
                name = "Ch 8.4: পরীক্ষাগারে ও রাসায়নিক শিল্পে অজৈব রসায়ন (Inorganic Chemistry)",
                subjectId = "madhyamik_chem",
                description = "Preparation & Properties of NH₃, H₂S, N₂, HCl, HNO₃ (Ostwald) & H₂SO₄ (Contact Process)",
                sessions = listOf(
                    PracticeSession(
                        id = "mc_inorg_set1",
                        title = "MCQ Practice Set 01: অ্যামোনিয়া, H₂S ও শিল্পোৎপাদন",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_chem",
                        subjectName = "Chemistry",
                        chapterId = "madhyamik_chem_8_4_inorganic",
                        chapterName = "Inorganic Chemistry (8.4)",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1105,
                                text = """Q1. অ্যামোনিয়া (NH₃) গ্যাস শুষ্ক করতে কোন পদার্থটি ব্যবহার করা হয়?""",
                                options = listOf(
                                    "পোড়াচুন (Quicklime - CaO)",
                                    "গাঢ় H₂SO₄",
                                    "অনাদ্র CaCl₂",
                                    "P₂O₅"
                                ),
                                answerIndex = 0,
                                explanation = "অ্যামোনিয়া ক্ষারধর্মী গ্যাস হওয়ায় অম্লধর্মী H₂SO₄ বা P₂O₅-এর সাথে বিক্রিয়া করে ফেলে। তাই ক্ষারকীয় পোড়াচুন (CaO) দিয়ে NH₃ শুষ্ক করা হয়।",
                                difficulty = "Medium"
                            ),
                            Question(
                                id = 1114,
                                text = """Q2. নেসলার বিকারকের (Nessler's Reagent) সাথে অ্যামোনিয়ার বিক্রিয়ায় কী বর্ণের অধঃক্ষেপ পড়ে?""",
                                options = listOf(
                                    "তামাটে বা বাদামি (Brown)",
                                    "নীল (Blue)",
                                    "সাদা (White)",
                                    "কালো (Black)"
                                ),
                                answerIndex = 0,
                                explanation = "ক্ষারীয় পটাশিয়াম মারকিউরিক আয়োডাইড (K₂[HgI₄]) বা নেসলার বিকারক অ্যামোনিয়ার সংস্পর্শে তামাটে বাদামি বর্ণ ধারণ করে।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1115,
                                text = """Q3. স্পর্শ পদ্ধতিতে (Contact Process) সালফিউরিক অ্যাসিড (H₂SO₄) প্রস্তুতিতে অনুঘটক হিসেবে কী ব্যবহৃত হয়?""",
                                options = listOf(
                                    "ভ্যানাডিয়াম পেন্টাক্সাইড (V₂O₅) বা প্ল্যাটিনাম চূর্ণ",
                                    "লোহা চূর্ণ (Fe)",
                                    "নিকেল চূর্ণ (Ni)",
                                    "ম্যাঙ্গানিজ ডাইঅক্সাইড (MnO₂)"
                                ),
                                answerIndex = 0,
                                explanation = "SO₂ কে SO₃-তে জারিত করতে 450°C উষ্ণতায় V₂O₅ বা প্ল্যাটিনাম অ্যাসবেস্টস অনুঘটক ব্যবহৃত হয়।",
                                difficulty = "Medium"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_chem_8_5_metallurgy",
                name = "Ch 8.5: ধাতুবিদ্যা (Metallurgy)",
                subjectId = "madhyamik_chem",
                description = "Ores & Minerals of Fe, Cu, Zn, Al; Thermite Process, Rusting & Alloys",
                sessions = listOf(
                    PracticeSession(
                        id = "mc_metal_set1",
                        title = "MCQ Practice Set 01: আকরিক, সংকর ধাতু ও থার্মিট পদ্ধতি",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_chem",
                        subjectName = "Chemistry",
                        chapterId = "madhyamik_chem_8_5_metallurgy",
                        chapterName = "Metallurgy (8.5)",
                        difficulty = "Easy",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1116,
                                text = """Q1. অ্যালুমিনিয়ামের প্রধান আকরিক কোনটি?""",
                                options = listOf(
                                    "বক্সাইট (Bauxite - Al₂O₃ · 2H₂O)",
                                    "রেড হিমাটাইট (Fe₂O₃)",
                                    "কপার পাইরাইটিস (CuFeS₂)",
                                    "জিংক ব্লেন্ড (ZnS)"
                                ),
                                answerIndex = 0,
                                explanation = "অ্যালুমিনিয়ামের প্রধান আকরিক হলো বক্সাইট (Al₂O₃·2H₂O)।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1117,
                                text = """Q2. রেললাইন বা বড় লোহার যন্ত্রাংশ জোড়া দিতে ব্যবহৃত 'থার্মিট মিশ্রণ' (Thermite Mixture)-এর উপাদান ও অনুপাত কী?""",
                                options = listOf(
                                    "3 ভাগ ফেরিক অক্সাইড (Fe₂O₃) ও 1 ভাগ অ্যালুমিনিয়াম (Al) চূর্ণ",
                                    "1 ভাগ Fe₂O₃ ও 3 ভাগ Al চূর্ণ",
                                    "তামা ও দস্তা চূর্ণ",
                                    "ম্যাগনেশিয়াম ও লোহা চূর্ণ"
                                ),
                                answerIndex = 0,
                                explanation = "3 : 1 অনুপাতে Fe₂O₃ ও Al চূর্ণের মিশ্রণকে থার্মিট মিশ্রণ বলে। প্রায় 2000°C উষ্ণতায় গলিত লোহা উৎপন্ন হয়ে ফাটল জোড়া লাগে।",
                                difficulty = "Medium"
                            ),
                            Question(
                                id = 1118,
                                text = """Q3. পিতল (Brass) ও ব্রোঞ্জ (Bronze) উভয় সংকর ধাতুতেই উপস্থিত সাধারণ ধাতু কোনটি?""",
                                options = listOf(
                                    "তামা (Copper - Cu)",
                                    "টিন (Tin - Sn)",
                                    "দস্তা (Zinc - Zn)",
                                    "লোহা (Iron - Fe)"
                                ),
                                answerIndex = 0,
                                explanation = "পিতল (Cu + Zn) এবং ব্রোঞ্জ (Cu + Sn) উভয়েরই প্রধান উপাদান তামা (Cu)।",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_chem_8_6_organic",
                name = "Ch 8.6: জৈব রসায়ন (Organic Chemistry)",
                subjectId = "madhyamik_chem",
                description = "Catenation, Functional Groups, IUPAC Nomenclature, Alkanes, Alkenes, Alkynes & Polymers (PVC, Teflon)",
                sessions = listOf(
                    PracticeSession(
                        id = "mc_org_set1",
                        title = "MCQ Practice Set 01: জৈব যৌগ, IUPAC নাম ও পলিমার",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_chem",
                        subjectName = "Chemistry",
                        chapterId = "madhyamik_chem_8_6_organic",
                        chapterName = "Organic Chemistry (8.6)",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1119,
                                text = """Q1. গবেষণাগারে প্রথম সংশ্লেষিত জৈব যৌগ কোনটি এবং কে এটি প্রস্তুত করেন?""",
                                options = listOf(
                                    "ইউরিয়া [CO(NH₂)₂] — বিজ্ঞানী ভোলার (Wöhler)",
                                    "মিথেন [CH₄] — বার্থেলো",
                                    "অ্যাসিটিক অ্যাসিড [CH₃COOH] — কোলবে",
                                    "বেনজিন [C₆H₆] — ফ্যারাডে"
                                ),
                                answerIndex = 0,
                                explanation = "১৮২৮ খ্রিস্টাব্দে বিজ্ঞানী ফ্রেডরিক ভোলার অজৈব যৌগ অ্যামোনিয়াম সায়ানেট (NH₄CNO) উত্তপ্ত করে প্রথম জৈব যৌগ ইউরিয়া প্রস্তুত করেন।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1120,
                                text = """Q2. অ্যালকিন (Alkene) ও অ্যালকাইন (Alkyne) শ্রেণির সাধারণ সংকেত যথাক্রমে কোনটি?""",
                                options = listOf(
                                    "C_n H_(2n) এবং C_n H_(2n-2)",
                                    "C_n H_(2n+2) এবং C_n H_(2n)",
                                    "C_n H_(2n-2) এবং C_n H_(2n+2)",
                                    "C_n H_n এবং C_n H_(2n)"
                                ),
                                answerIndex = 0,
                                explanation = "অ্যালকেন: C_n H_(2n+2), অ্যালকিন: C_n H_(2n), এবং অ্যালকাইন: C_n H_(2n-2)।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1121,
                                text = """Q3. নন-স্টিক বাসনপত্র তৈরিতে ব্যবহৃত পলিমার 'টেফলন' (Teflon বা PTFE)-এর মনোমার কোনটি?""",
                                options = listOf(
                                    "টেট্রাফ্লুরোইথিলিন (CF₂ = CF₂)",
                                    "ভিনাইল ক্লোরাইড (CH₂ = CHCl)",
                                    "ইথিলিন (CH₂ = CH₂)",
                                    "প্রোপিলিন"
                                ),
                                answerIndex = 0,
                                explanation = "টেট্রাফ্লুরোইথিলিন (F₂C=CF₂)-এর পলিমারাইজেশন বিক্রিয়ায় পলিটেট্রাফ্লুরোইথিলিন বা টেফলন উৎপন্ন হয়।",
                                difficulty = "Medium"
                            )
                        )
                    )
                )
            )
        )
    )
}
