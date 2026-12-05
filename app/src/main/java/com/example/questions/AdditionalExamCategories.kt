package com.example.questions

import com.example.data.Chapter
import com.example.data.ExamCategory
import com.example.data.PracticeSession
import com.example.data.Question
import com.example.data.Subject

/**
 * Additional 8 major national and state competitive exam categories for Chanakya:
 * 1. UPSC CSE (IAS / IPS Prelims)
 * 2. WBCS (West Bengal Civil Service)
 * 3. SSC CGL & CHSL
 * 4. CUET (UG)
 * 5. GATE (Engineering & CS)
 * 6. NDA & CDS (Defence)
 * 7. CAT & MBA Entrance
 * 8. Banking (IBPS / SBI PO / RBI)
 */
object AdditionalExamCategories {

    val categories: List<ExamCategory> = listOf(
        // =====================================================================
        // 9. UPSC CSE (IAS / IPS Prelims)
        // =====================================================================
        ExamCategory(
            id = "upsc_cse",
            name = "UPSC CSE (IAS / IPS)",
            badge = "Civil Services Prelims",
            subtitle = "GS Paper I: History, Indian Polity, Geography, Ecology, Economy, Science & CSAT Paper II Aptitude",
            courseTag = "Exam Preparation",
            logoUrls = listOf(
                "https://upload.wikimedia.org/wikipedia/commons/thumb/5/55/Emblem_of_India.svg/200px-Emblem_of_India.svg.png",
                "https://upsc.gov.in/sites/default/files/emblem_0.png"
            ),
            subjects = listOf(
                Subject(
                    id = "upsc_polity",
                    name = "Indian Polity, Constitution & Governance",
                    examId = "upsc_cse",
                    subtitle = "Constitutional Framework, Fundamental Rights, DPSP, Parliament, Judiciary, Federalism & Constitutional Bodies",
                    chapters = listOf(
                        Chapter(
                            id = "upsc_pol_ch1",
                            name = "Unit 1: Constitutional Framework, Preamble, Fundamental Rights & DPSP",
                            subjectId = "upsc_polity",
                            description = "Historical Underpinnings, Preamble, Citizenship, Fundamental Rights, Directive Principles, Fundamental Duties & Basic Structure Doctrine",
                            sessions = listOf(
                                PracticeSession(
                                    id = "upsc_pol_ch1_set1",
                                    title = "UPSC Polity Set 01: Preamble, Fundamental Rights & Basic Structure",
                                    examId = "upsc_cse",
                                    examName = "UPSC CSE",
                                    subjectId = "upsc_polity",
                                    subjectName = "Indian Polity & Constitution",
                                    chapterId = "upsc_pol_ch1",
                                    chapterName = "Constitutional Framework & Rights",
                                    difficulty = "Medium",
                                    durationMinutes = 15,
                                    questions = listOf(
                                        Question(
                                            id = 11001,
                                            text = "In which landmark judgment did the Supreme Court of India propound the 'Basic Structure Doctrine' of the Constitution?",
                                            options = listOf(
                                                "Kesavananda Bharati v. State of Kerala",
                                                "Golaknath v. State of Punjab",
                                                "Minerva Mills v. Union of India",
                                                "A.K. Gopalan v. State of Madras"
                                            ),
                                            answerIndex = 0,
                                            explanation = "In Kesavananda Bharati v. State of Kerala (1973), a 13-judge bench ruled that Parliament under Article 368 cannot alter the basic structure of the Constitution.",
                                            difficulty = "Medium"
                                        ),
                                        Question(
                                            id = 11002,
                                            text = "Which writ is issued by the Supreme Court or a High Court to command a public authority to perform a public duty that it has refused or failed to perform?",
                                            options = listOf(
                                                "Mandamus",
                                                "Habeas Corpus",
                                                "Quo-Warranto",
                                                "Certiorari"
                                            ),
                                            answerIndex = 0,
                                            explanation = "Mandamus literally means 'We Command' and is issued by a superior court to a public official or body directing them to perform a statutory public duty.",
                                            difficulty = "Easy"
                                        ),
                                        Question(
                                            id = 11003,
                                            text = "Which Schedule of the Indian Constitution contains provisions regarding the disqualification of members of Parliament and State Legislatures on the ground of defection?",
                                            options = listOf(
                                                "Tenth Schedule",
                                                "Ninth Schedule",
                                                "Eighth Schedule",
                                                "Eleventh Schedule"
                                            ),
                                            answerIndex = 0,
                                            explanation = "The Tenth Schedule (Anti-Defection Law) was added by the 52nd Constitutional Amendment Act of 1985.",
                                            difficulty = "Easy"
                                        )
                                    )
                                )
                            )
                        ),
                        Chapter(
                            id = "upsc_pol_ch2",
                            name = "Unit 2: Union Parliament, Executive, Judiciary & Constitutional Bodies",
                            subjectId = "upsc_polity",
                            description = "President, Prime Minister, Parliamentary Committees, Supreme Court, Election Commission, CAG & UPSC",
                            sessions = listOf(
                                PracticeSession(
                                    id = "upsc_pol_ch2_set1",
                                    title = "UPSC Polity Set 02: Parliament, Judiciary & Constitutional Bodies",
                                    examId = "upsc_cse",
                                    examName = "UPSC CSE",
                                    subjectId = "upsc_polity",
                                    subjectName = "Indian Polity & Constitution",
                                    chapterId = "upsc_pol_ch2",
                                    chapterName = "Parliament, Judiciary & Bodies",
                                    difficulty = "Hard",
                                    durationMinutes = 15,
                                    questions = listOf(
                                        Question(
                                            id = 11004,
                                            text = "Under Article 110 of the Indian Constitution, who has the final authority to decide whether a particular Bill is a Money Bill or not?",
                                            options = listOf(
                                                "The Speaker of the Lok Sabha",
                                                "The President of India",
                                                "The Chairman of the Rajya Sabha",
                                                "The Union Finance Minister"
                                            ),
                                            answerIndex = 0,
                                            explanation = "Under Article 110(3), if any question arises whether a Bill is a Money Bill or not, the decision of the Speaker of the House of the People (Lok Sabha) is final.",
                                            difficulty = "Easy"
                                        ),
                                        Question(
                                            id = 11005,
                                            text = "Which Parliamentary Committee in India consists of 22 members — 15 from Lok Sabha and 7 from Rajya Sabha — and examines the audit reports of the Comptroller and Auditor General?",
                                            options = listOf(
                                                "Public Accounts Committee",
                                                "Estimates Committee",
                                                "Committee on Public Undertakings",
                                                "Business Advisory Committee"
                                            ),
                                            answerIndex = 0,
                                            explanation = "The Public Accounts Committee comprises 22 members (15 Lok Sabha + 7 Rajya Sabha) and scrutinizes the appropriation accounts and CAG reports.",
                                            difficulty = "Medium"
                                        )
                                    )
                                )
                            )
                        )
                    )
                ),
                Subject(
                    id = "upsc_history",
                    name = "Indian History, Art, Culture & National Movement",
                    examId = "upsc_cse",
                    subtitle = "Ancient, Medieval, Modern Indian History, Art & Architecture, and Freedom Struggle",
                    chapters = listOf(
                        Chapter(
                            id = "upsc_hist_ch1",
                            name = "Unit 1: Ancient, Medieval & Modern Indian History",
                            subjectId = "upsc_history",
                            description = "Indus Valley Civilization, Vedic Age, Mauryan & Gupta Empires, Bhakti-Sufi Movements, 1857 Revolt & Gandhian Era",
                            sessions = listOf(
                                PracticeSession(
                                    id = "upsc_hist_ch1_set1",
                                    title = "UPSC History Set 01: Heritage, Architecture & Freedom Struggle",
                                    examId = "upsc_cse",
                                    examName = "UPSC CSE",
                                    subjectId = "upsc_history",
                                    subjectName = "Indian History & Culture",
                                    chapterId = "upsc_hist_ch1",
                                    chapterName = "Ancient, Medieval & Modern History",
                                    difficulty = "Medium",
                                    durationMinutes = 15,
                                    questions = listOf(
                                        Question(
                                            id = 11006,
                                            text = "Which Major Rock Edict of Emperor Ashoka gives a detailed account of the Kalinga War and his subsequent remorse and adoption of Dhamma-Vijaya?",
                                            options = listOf(
                                                "Major Rock Edict XIII",
                                                "Major Rock Edict I",
                                                "Major Rock Edict VII",
                                                "Major Rock Edict XII"
                                            ),
                                            answerIndex = 0,
                                            explanation = "Ashoka's Major Rock Edict XIII records the casualties and suffering of the Kalinga War and proclaims conquest by Dhamma (Dhamma-Vijaya) as the highest victory.",
                                            difficulty = "Medium"
                                        ),
                                        Question(
                                            id = 11007,
                                            text = "Who presided over the historic Lahore Session of the Indian National Congress in December 1929 where the resolution for 'Purna Swaraj' was adopted?",
                                            options = listOf(
                                                "Jawaharlal Nehru",
                                                "Subhas Chandra Bose",
                                                "Sardar Vallabhbhai Patel",
                                                "Motilal Nehru"
                                            ),
                                            answerIndex = 0,
                                            explanation = "Jawaharlal Nehru presided over the 1929 Lahore Congress Session, declaring Purna Swaraj (Complete Independence) as the national goal.",
                                            difficulty = "Easy"
                                        )
                                    )
                                )
                            )
                        )
                    )
                ),
                Subject(
                    id = "upsc_geo_eco",
                    name = "Geography, Ecology, Environment & Indian Economy",
                    examId = "upsc_cse",
                    subtitle = "Physical & Indian Geography, Biodiversity, Climate Change, Macroeconomics, Banking & Union Budget",
                    chapters = listOf(
                        Chapter(
                            id = "upsc_geo_ch1",
                            name = "Unit 1: Indian Geography, Ecology & Economic Development",
                            subjectId = "upsc_geo_eco",
                            description = "Monsoon Mechanism, River Systems, Biosphere Reserves, Monetary Policy, Fiscal Deficit & Balance of Payments",
                            sessions = listOf(
                                PracticeSession(
                                    id = "upsc_geo_ch1_set1",
                                    title = "UPSC GS Set 01: Geography, Environment & Macroeconomics",
                                    examId = "upsc_cse",
                                    examName = "UPSC CSE",
                                    subjectId = "upsc_geo_eco",
                                    subjectName = "Geography, Ecology & Economy",
                                    chapterId = "upsc_geo_ch1",
                                    chapterName = "Geography, Ecology & Economy",
                                    difficulty = "Medium",
                                    durationMinutes = 15,
                                    questions = listOf(
                                        Question(
                                            id = 11008,
                                            text = "Which international convention specifically focuses on the conservation and wise use of wetlands of international importance?",
                                            options = listOf(
                                                "Ramsar Convention",
                                                "Basel Convention",
                                                "Minamata Convention",
                                                "Vienna Convention"
                                            ),
                                            answerIndex = 0,
                                            explanation = "Adopted in Ramsar, Iran in 1971, the Ramsar Convention provides the framework for national action and international cooperation for wetland conservation.",
                                            difficulty = "Easy"
                                        ),
                                        Question(
                                            id = 11009,
                                            text = "In Indian Monetary Policy, an increase in the Cash Reserve Ratio by the Reserve Bank of India leads to:",
                                            options = listOf(
                                                "A decrease in the credit creation capacity and lendable resources of commercial banks",
                                                "An increase in the money supply in the economy",
                                                "A reduction in the statutory liquidity requirement",
                                                "Unlimited credit expansion by scheduled banks"
                                            ),
                                            answerIndex = 0,
                                            explanation = "When RBI raises the CRR, commercial banks must hold a larger fraction of their Net Demand and Time Liabilities as cash reserves with the RBI, reducing lendable funds.",
                                            difficulty = "Medium"
                                        )
                                    )
                                )
                            )
                        )
                    )
                ),
                Subject(
                    id = "upsc_csat",
                    name = "CSAT Paper II — Quantitative, Logical Reasoning & Comprehension",
                    examId = "upsc_cse",
                    subtitle = "Number System, Permutations, Data Interpretation, Syllogism, Analytical Reasoning & Decision Making",
                    chapters = listOf(
                        Chapter(
                            id = "upsc_csat_ch1",
                            name = "Unit 1: CSAT Quantitative Aptitude & Logical Reasoning",
                            subjectId = "upsc_csat",
                            description = "Number Theory, Percentages, Time & Work, Combinatorics, Logical Deduction & Data Sufficiency",
                            sessions = listOf(
                                PracticeSession(
                                    id = "upsc_csat_ch1_set1",
                                    title = "UPSC CSAT Set 01: Quantitative & Analytical Reasoning",
                                    examId = "upsc_cse",
                                    examName = "UPSC CSE",
                                    subjectId = "upsc_csat",
                                    subjectName = "CSAT Paper II",
                                    chapterId = "upsc_csat_ch1",
                                    chapterName = "Quantitative & Logical Reasoning",
                                    difficulty = "Medium",
                                    durationMinutes = 15,
                                    questions = listOf(
                                        Question(
                                            id = 11010,
                                            text = "What is the remainder when 2^100 is divided by 3?",
                                            options = listOf(
                                                "1",
                                                "2",
                                                "0",
                                                "3"
                                            ),
                                            answerIndex = 0,
                                            explanation = "Since 2 ≡ -1 (mod 3), 2^100 ≡ (-1)^100 = 1 (mod 3). Thus the remainder is 1.",
                                            difficulty = "Medium"
                                        )
                                    )
                                )
                            )
                        )
                    )
                )
            )
        ),

        // =====================================================================
        // 10. WBCS (West Bengal Civil Service)
        // =====================================================================
        ExamCategory(
            id = "wbcs",
            name = "WBCS (WBPSC Executive)",
            badge = "West Bengal Civil Service",
            subtitle = "West Bengal Geography, Bengal Renaissance & Freedom Movement, English Composition, General Science, Polity & Mental Ability",
            courseTag = "Exam Preparation",
            logoUrls = listOf(
                "https://upload.wikimedia.org/wikipedia/commons/thumb/d/d5/Emblem_of_West_Bengal.svg/200px-Emblem_of_West_Bengal.svg.png",
                "https://upload.wikimedia.org/wikipedia/commons/thumb/5/55/Emblem_of_India.svg/200px-Emblem_of_India.svg.png"
            ),
            subjects = listOf(
                Subject(
                    id = "wbcs_wb_geo_hist",
                    name = "Geography & History of West Bengal & India",
                    examId = "wbcs",
                    subtitle = "Physiography of West Bengal, Rivers, Sundarbans, Bengal Renaissance, Revolutionary Movements & Indian National Movement",
                    chapters = listOf(
                        Chapter(
                            id = "wbcs_geo_ch1",
                            name = "Unit 1: Physiography, Rivers, Climate & Districts of West Bengal",
                            subjectId = "wbcs_wb_geo_hist",
                            description = "Darjeeling Himalayas, Rarh Plain, Sundarbans Delta, Damodar & Teesta Rivers, Soil & Mineral Resources of West Bengal",
                            sessions = listOf(
                                PracticeSession(
                                    id = "wbcs_geo_ch1_set1",
                                    title = "WBCS Set 01: Geography of West Bengal & India",
                                    examId = "wbcs",
                                    examName = "WBCS",
                                    subjectId = "wbcs_wb_geo_hist",
                                    subjectName = "Geography & History of West Bengal",
                                    chapterId = "wbcs_geo_ch1",
                                    chapterName = "Geography of West Bengal",
                                    difficulty = "Easy",
                                    durationMinutes = 15,
                                    questions = listOf(
                                        Question(
                                            id = 11011,
                                            text = "Which is the highest mountain peak in West Bengal, located in the Singalila Ridge of Darjeeling district?",
                                            options = listOf(
                                                "Sandakphu",
                                                "Phalut",
                                                "Sabargram",
                                                "Tiger Hill"
                                            ),
                                            answerIndex = 0,
                                            explanation = "Sandakphu (3,636 meters / 11,930 ft) in the Singalila range of Darjeeling district is the highest peak in West Bengal.",
                                            difficulty = "Easy"
                                        ),
                                        Question(
                                            id = 11012,
                                            text = "The Farakka Barrage in Murshidabad district of West Bengal was constructed primarily to divert water from the Ganga into which river to maintain the navigability of Kolkata Port?",
                                            options = listOf(
                                                "Bhagirathi-Hooghly River",
                                                "Damodar River",
                                                "Teesta River",
                                                "Subarnarekha River"
                                            ),
                                            answerIndex = 0,
                                            explanation = "Farakka Barrage diverts 40,000 cusecs of Ganga water via a feeder canal into the Bhagirathi-Hooghly river system to flush silt from Kolkata Port.",
                                            difficulty = "Easy"
                                        )
                                    )
                                )
                            )
                        ),
                        Chapter(
                            id = "wbcs_hist_ch2",
                            name = "Unit 2: Bengal Renaissance, Partition of Bengal & Freedom Struggle",
                            subjectId = "wbcs_wb_geo_hist",
                            description = "Raja Rammohan Roy, Vidyasagar, Swadeshi Movement of 1905, Anushilan Samiti, Jugantar, Masterda Surya Sen & Netaji Subhas Chandra Bose",
                            sessions = listOf(
                                PracticeSession(
                                    id = "wbcs_hist_ch2_set1",
                                    title = "WBCS Set 02: Bengal Freedom Movement & National Awakening",
                                    examId = "wbcs",
                                    examName = "WBCS",
                                    subjectId = "wbcs_wb_geo_hist",
                                    subjectName = "Geography & History of West Bengal",
                                    chapterId = "wbcs_hist_ch2",
                                    chapterName = "Bengal Freedom Movement",
                                    difficulty = "Medium",
                                    durationMinutes = 15,
                                    questions = listOf(
                                        Question(
                                            id = 11013,
                                            text = "Who led the heroic Chittagong Armoury Raid on 18 April 1930 under the banner of the Indian Republican Army?",
                                            options = listOf(
                                                "Masterda Surya Sen",
                                                "Bagha Jatin",
                                                "Rash Behari Bose",
                                                "Pulin Bihari Das"
                                            ),
                                            answerIndex = 0,
                                            explanation = "Masterda Surya Sen organized and led the Chittagong Armoury Raid on 18 April 1930 along with Pritilata Waddedar, Kalpana Datta, Ananta Singh, and Ganesh Ghosh.",
                                            difficulty = "Easy"
                                        )
                                    )
                                )
                            )
                        )
                    )
                ),
                Subject(
                    id = "wbcs_eng_sci_pol",
                    name = "WBCS English Composition, General Science, Polity & Reasoning",
                    examId = "wbcs",
                    subtitle = "Idioms, Phrasal Verbs, Antonyms, Everyday Physics, Chemistry & Biology, Five-Year Plans & Mental Ability",
                    chapters = listOf(
                        Chapter(
                            id = "wbcs_eng_ch1",
                            name = "Unit 1: WBCS Prelims English Composition & General Science",
                            subjectId = "wbcs_eng_sci_pol",
                            description = "Synonyms, Antonyms, Prepositions, One-Word Substitution, Everyday Physics, Chemistry, Human Physiology & Indian Polity",
                            sessions = listOf(
                                PracticeSession(
                                    id = "wbcs_eng_ch1_set1",
                                    title = "WBCS Set 03: English Composition & General Science",
                                    examId = "wbcs",
                                    examName = "WBCS",
                                    subjectId = "wbcs_eng_sci_pol",
                                    subjectName = "WBCS English, Science & Polity",
                                    chapterId = "wbcs_eng_ch1",
                                    chapterName = "English & General Science",
                                    difficulty = "Medium",
                                    durationMinutes = 15,
                                    questions = listOf(
                                        Question(
                                            id = 11014,
                                            text = "Choose the correct meaning of the idiom 'To burn the midnight oil':",
                                            options = listOf(
                                                "To study or work late into the night",
                                                "To waste valuable fuel",
                                                "To create an unnecessary dispute",
                                                "To abandon a project suddenly"
                                            ),
                                            answerIndex = 0,
                                            explanation = "'To burn the midnight oil' means to work or study diligently late at night.",
                                            difficulty = "Easy"
                                        )
                                    )
                                )
                            )
                        )
                    )
                )
            )
        ),

        // =====================================================================
        // 11. SSC CGL & CHSL
        // =====================================================================
        ExamCategory(
            id = "ssc_cgl",
            name = "SSC CGL & CHSL",
            badge = "Staff Selection Commission",
            subtitle = "Tier I & II Quantitative Aptitude, General Intelligence & Reasoning, English Comprehension, General Awareness & Computer Proficiency",
            courseTag = "Exam Preparation",
            logoUrls = listOf(
                "https://upload.wikimedia.org/wikipedia/commons/thumb/5/55/Emblem_of_India.svg/200px-Emblem_of_India.svg.png"
            ),
            subjects = listOf(
                Subject(
                    id = "ssc_quant",
                    name = "SSC Quantitative Aptitude & Advanced Maths",
                    examId = "ssc_cgl",
                    subtitle = "Percentage, Profit & Loss, SI & CI, Time & Work, Algebra, Trigonometry, Geometry & Mensuration",
                    chapters = listOf(
                        Chapter(
                            id = "ssc_quant_ch1",
                            name = "Unit 1: Arithmetic, Algebra, Geometry & Trigonometry",
                            subjectId = "ssc_quant",
                            description = "Ratio & Proportion, Profit & Loss, Time Speed Distance, Circle Chords, Triangles, Trigonometric Identities & Heights",
                            sessions = listOf(
                                PracticeSession(
                                    id = "ssc_quant_ch1_set1",
                                    title = "SSC CGL Set 01: Quantitative Aptitude & Geometry",
                                    examId = "ssc_cgl",
                                    examName = "SSC CGL & CHSL",
                                    subjectId = "ssc_quant",
                                    subjectName = "Quantitative Aptitude",
                                    chapterId = "ssc_quant_ch1",
                                    chapterName = "Arithmetic & Advanced Maths",
                                    difficulty = "Medium",
                                    durationMinutes = 15,
                                    questions = listOf(
                                        Question(
                                            id = 11015,
                                            text = "If x + 1/x = 5, then what is the value of x² + 1/x²?",
                                            options = listOf(
                                                "23",
                                                "25",
                                                "27",
                                                "21"
                                            ),
                                            answerIndex = 0,
                                            explanation = "Squaring both sides of x + 1/x = 5 gives x² + 1/x² + 2 = 25 ⇒ x² + 1/x² = 23.",
                                            difficulty = "Easy"
                                        ),
                                        Question(
                                            id = 11016,
                                            text = "A can complete a piece of work in 12 days and B can complete the same work in 15 days. If they work together, in how many days will they finish the work?",
                                            options = listOf(
                                                "60 / 9 = 20 / 3 days",
                                                "8 days",
                                                "13.5 days",
                                                "6 days"
                                            ),
                                            answerIndex = 0,
                                            explanation = "Combined 1-day work = 1/12 + 1/15 = (5 + 4)/60 = 9/60 = 3/20. Hence total time taken together = 20/3 days.",
                                            difficulty = "Easy"
                                        )
                                    )
                                )
                            )
                        )
                    )
                ),
                Subject(
                    id = "ssc_reasoning_eng",
                    name = "SSC General Intelligence, Reasoning, English & GK",
                    examId = "ssc_cgl",
                    subtitle = "Analogy, Number Series, Coding-Decoding, Blood Relations, Error Spotting, Cloze Test & Static GK",
                    chapters = listOf(
                        Chapter(
                            id = "ssc_reas_ch1",
                            name = "Unit 1: General Intelligence, English & General Awareness",
                            subjectId = "ssc_reasoning_eng",
                            description = "Verbal & Non-Verbal Reasoning, Syllogisms, Dice & Cubes, Active/Passive Voice, Direct/Indirect Speech & Indian Static GK",
                            sessions = listOf(
                                PracticeSession(
                                    id = "ssc_reas_ch1_set1",
                                    title = "SSC CGL Set 02: Reasoning, English & General Awareness",
                                    examId = "ssc_cgl",
                                    examName = "SSC CGL & CHSL",
                                    subjectId = "ssc_reasoning_eng",
                                    subjectName = "Reasoning, English & GK",
                                    chapterId = "ssc_reas_ch1",
                                    chapterName = "Reasoning, English & GK",
                                    difficulty = "Easy",
                                    durationMinutes = 15,
                                    questions = listOf(
                                        Question(
                                            id = 11017,
                                            text = "Find the missing number in the series: 3, 7, 15, 31, 63, ?",
                                            options = listOf(
                                                "127",
                                                "125",
                                                "129",
                                                "115"
                                            ),
                                            answerIndex = 0,
                                            explanation = "Each term follows the pattern 2n + 1: 3×2+1=7, 7×2+1=15, 15×2+1=31, 31×2+1=63, 63×2+1=127.",
                                            difficulty = "Easy"
                                        )
                                    )
                                )
                            )
                        )
                    )
                )
            )
        ),

        // =====================================================================
        // 12. CUET (UG) — Common University Entrance Test
        // =====================================================================
        ExamCategory(
            id = "cuet_ug",
            name = "CUET (UG)",
            badge = "Central Universities UG",
            subtitle = "Section IA Languages, Section II Science/Humanities/Commerce Domains & Section III General Test",
            courseTag = "Exam Preparation",
            logoUrls = listOf(
                "https://upload.wikimedia.org/wikipedia/en/b/b0/National_Testing_Agency_logo.png"
            ),
            subjects = listOf(
                Subject(
                    id = "cuet_domain_science",
                    name = "CUET Domain: Physics, Chemistry, Mathematics & Biology",
                    examId = "cuet_ug",
                    subtitle = "NCERT Class 12 Core Domain Subjects for Central University Admissions",
                    chapters = listOf(
                        Chapter(
                            id = "cuet_sci_ch1",
                            name = "Unit 1: NCERT Class 12 Physics, Chemistry, Maths & Biology Core",
                            subjectId = "cuet_domain_science",
                            description = "Electrostatics, Current Electricity, Optics, Electrochemistry, Coordination Compounds, Calculus, Genetics & Biotechnology",
                            sessions = listOf(
                                PracticeSession(
                                    id = "cuet_sci_ch1_set1",
                                    title = "CUET Set 01: Science Domain Core",
                                    examId = "cuet_ug",
                                    examName = "CUET (UG)",
                                    subjectId = "cuet_domain_science",
                                    subjectName = "CUET Science Domain",
                                    chapterId = "cuet_sci_ch1",
                                    chapterName = "Science Domain Core",
                                    difficulty = "Medium",
                                    durationMinutes = 15,
                                    questions = listOf(
                                        Question(
                                            id = 11018,
                                            text = "What is the SI unit of Electric Flux?",
                                            options = listOf(
                                                "N · m² / C or V · m",
                                                "N / C",
                                                "C / m²",
                                                "J / C"
                                            ),
                                            answerIndex = 0,
                                            explanation = "Electric flux Φ_E = E · A, so its SI unit is (N/C)·m² = N·m²/C, which is equivalent to Volt-meter (V·m).",
                                            difficulty = "Easy"
                                        )
                                    )
                                )
                            )
                        )
                    )
                ),
                Subject(
                    id = "cuet_general_lang",
                    name = "CUET Section IA Language & Section III General Test",
                    examId = "cuet_ug",
                    subtitle = "Reading Comprehension, Verbal Ability, Quantitative Reasoning, Logical Reasoning & General Knowledge",
                    chapters = listOf(
                        Chapter(
                            id = "cuet_gen_ch1",
                            name = "Unit 1: Language Proficiency & General Aptitude Test",
                            subjectId = "cuet_general_lang",
                            description = "Vocabulary, Rearranging Sentences, Numerical Ability, Data Interpretation, Analytical Reasoning & Current GK",
                            sessions = listOf(
                                PracticeSession(
                                    id = "cuet_gen_ch1_set1",
                                    title = "CUET Set 02: Language & General Test",
                                    examId = "cuet_ug",
                                    examName = "CUET (UG)",
                                    subjectId = "cuet_general_lang",
                                    subjectName = "CUET Language & General Test",
                                    chapterId = "cuet_gen_ch1",
                                    chapterName = "Language & General Test",
                                    difficulty = "Easy",
                                    durationMinutes = 15,
                                    questions = listOf(
                                        Question(
                                            id = 11019,
                                            text = "Choose the word that is closest in meaning to 'PRAGMATIC':",
                                            options = listOf(
                                                "Practical and realistic",
                                                "Idealistic and imaginary",
                                                "Careless and hasty",
                                                "Ambiguous and vague"
                                            ),
                                            answerIndex = 0,
                                            explanation = "'Pragmatic' means dealing with things sensibly and realistically in a way that is based on practical rather than theoretical considerations.",
                                            difficulty = "Easy"
                                        )
                                    )
                                )
                            )
                        )
                    )
                )
            )
        ),

        // =====================================================================
        // 13. GATE (Engineering & CS)
        // =====================================================================
        ExamCategory(
            id = "gate_exam",
            name = "GATE (Engineering & CS)",
            badge = "IIT / IISc PG & PSU",
            subtitle = "Engineering Mathematics, General Aptitude, Data Structures & Algorithms, Operating Systems, DBMS & Computer Networks",
            courseTag = "Exam Preparation",
            logoUrls = listOf(
                "https://upload.wikimedia.org/wikipedia/en/thumb/1/1c/IIT_Kharagpur_Logo.svg/200px-IIT_Kharagpur_Logo.svg.png"
            ),
            subjects = listOf(
                Subject(
                    id = "gate_cs_core",
                    name = "Computer Science & IT Core Subjects",
                    examId = "gate_exam",
                    subtitle = "Data Structures, Algorithms, Operating Systems, DBMS, Computer Networks, Digital Logic & Theory of Computation",
                    chapters = listOf(
                        Chapter(
                            id = "gate_cs_ch1",
                            name = "Unit 1: Data Structures, Algorithms, OS & DBMS",
                            subjectId = "gate_cs_core",
                            description = "Asymptotic Time Complexity, Trees & Graphs, CPU Scheduling, Deadlocks, Virtual Memory, B+ Trees, SQL & Normalization",
                            sessions = listOf(
                                PracticeSession(
                                    id = "gate_cs_ch1_set1",
                                    title = "GATE CS Set 01: Algorithms, Operating Systems & DBMS",
                                    examId = "gate_exam",
                                    examName = "GATE",
                                    subjectId = "gate_cs_core",
                                    subjectName = "GATE Computer Science Core",
                                    chapterId = "gate_cs_ch1",
                                    chapterName = "Algorithms, OS & DBMS",
                                    difficulty = "Hard",
                                    durationMinutes = 20,
                                    questions = listOf(
                                        Question(
                                            id = 11020,
                                            text = "What is the worst-case time complexity of searching for an element in a balanced Binary Search Tree (such as an AVL Tree or Red-Black Tree) with n nodes?",
                                            options = listOf(
                                                "O(log n)",
                                                "O(n)",
                                                "O(n log n)",
                                                "O(1)"
                                            ),
                                            answerIndex = 0,
                                            explanation = "A height-balanced BST (AVL or Red-Black Tree) maintains height O(log n), guaranteeing O(log n) worst-case search, insertion, and deletion.",
                                            difficulty = "Medium"
                                        ),
                                        Question(
                                            id = 11021,
                                            text = "In Relational Database design, which normal form eliminates all non-trivial functional dependencies where the determinant is not a superkey?",
                                            options = listOf(
                                                "Boyce-Codd Normal Form",
                                                "First Normal Form",
                                                "Second Normal Form",
                                                "Unnormalized Form"
                                            ),
                                            answerIndex = 0,
                                            explanation = "In BCNF (Boyce-Codd Normal Form), for every non-trivial functional dependency X → Y, X must be a superkey of the relation.",
                                            difficulty = "Medium"
                                        )
                                    )
                                )
                            )
                        )
                    )
                ),
                Subject(
                    id = "gate_eng_math",
                    name = "Engineering Mathematics & General Aptitude",
                    examId = "gate_exam",
                    subtitle = "Linear Algebra, Eigenvalues, Calculus, Differential Equations, Probability, Discrete Mathematics & Quantitative Aptitude",
                    chapters = listOf(
                        Chapter(
                            id = "gate_math_ch1",
                            name = "Unit 1: Linear Algebra, Discrete Maths & Probability",
                            subjectId = "gate_eng_math",
                            description = "Rank of Matrix, Eigenvalues & Eigenvectors, Graph Theory, Propositional Logic, Bayes' Theorem & Random Variables",
                            sessions = listOf(
                                PracticeSession(
                                    id = "gate_math_ch1_set1",
                                    title = "GATE Set 02: Engineering Mathematics",
                                    examId = "gate_exam",
                                    examName = "GATE",
                                    subjectId = "gate_eng_math",
                                    subjectName = "Engineering Mathematics",
                                    chapterId = "gate_math_ch1",
                                    chapterName = "Linear Algebra & Probability",
                                    difficulty = "Hard",
                                    durationMinutes = 20,
                                    questions = listOf(
                                        Question(
                                            id = 11022,
                                            text = "If the eigenvalues of a 3×3 matrix A are 2, 3, and 5, what are the trace and determinant of matrix A respectively?",
                                            options = listOf(
                                                "Trace = 10 and Determinant = 30",
                                                "Trace = 30 and Determinant = 10",
                                                "Trace = 15 and Determinant = 25",
                                                "Trace = 10 and Determinant = 0"
                                            ),
                                            answerIndex = 0,
                                            explanation = "The trace of a matrix equals the sum of its eigenvalues (2 + 3 + 5 = 10), and the determinant equals the product of its eigenvalues (2 × 3 × 5 = 30).",
                                            difficulty = "Easy"
                                        )
                                    )
                                )
                            )
                        )
                    )
                )
            )
        ),

        // =====================================================================
        // 14. NDA & CDS (Defence Exams)
        // =====================================================================
        ExamCategory(
            id = "nda_cds",
            name = "NDA & CDS (Defence)",
            badge = "UPSC Armed Forces",
            subtitle = "Paper I Mathematics (Algebra, Trigonometry, Calculus, Vectors & Statistics) & Paper II GAT (English, Physics, Chemistry, GK & Defence)",
            courseTag = "Exam Preparation",
            logoUrls = listOf(
                "https://upload.wikimedia.org/wikipedia/commons/thumb/5/55/Emblem_of_India.svg/200px-Emblem_of_India.svg.png"
            ),
            subjects = listOf(
                Subject(
                    id = "nda_math",
                    name = "NDA Paper I — Mathematics",
                    examId = "nda_cds",
                    subtitle = "Matrices & Determinants, Trigonometry, Analytical Geometry, Differential & Integral Calculus, Vector Algebra & Probability",
                    chapters = listOf(
                        Chapter(
                            id = "nda_math_ch1",
                            name = "Unit 1: NDA Algebra, Trigonometry, Calculus & Vectors",
                            subjectId = "nda_math",
                            description = "Complex Numbers, Quadratic Equations, Trigonometric Ratios, Conic Sections, Definite Integrals & Cross Product",
                            sessions = listOf(
                                PracticeSession(
                                    id = "nda_math_ch1_set1",
                                    title = "NDA Set 01: Paper I Mathematics",
                                    examId = "nda_cds",
                                    examName = "NDA & CDS",
                                    subjectId = "nda_math",
                                    subjectName = "NDA Mathematics",
                                    chapterId = "nda_math_ch1",
                                    chapterName = "Algebra, Trigonometry & Calculus",
                                    difficulty = "Medium",
                                    durationMinutes = 15,
                                    questions = listOf(
                                        Question(
                                            id = 11023,
                                            text = "What is the value of sin² 15° + sin² 75°?",
                                            options = listOf(
                                                "1",
                                                "0",
                                                "1/2",
                                                "√3 / 2"
                                            ),
                                            answerIndex = 0,
                                            explanation = "Since sin 75° = cos(90° - 75°) = cos 15°, sin² 15° + sin² 75° = sin² 15° + cos² 15° = 1.",
                                            difficulty = "Easy"
                                        )
                                    )
                                )
                            )
                        )
                    )
                ),
                Subject(
                    id = "nda_gat",
                    name = "NDA & CDS Paper II — General Ability Test (GAT)",
                    examId = "nda_cds",
                    subtitle = "English Proficiency, Physics, Chemistry, General Science, Indian History, Geography & Defence Commands",
                    chapters = listOf(
                        Chapter(
                            id = "nda_gat_ch1",
                            name = "Unit 1: English, General Science & Indian Defence Awareness",
                            subjectId = "nda_gat",
                            description = "Spotting Errors, Vocabulary, Optics, Mechanics, Chemical Reactions, Indian Armed Forces Commands & Gallantry Awards",
                            sessions = listOf(
                                PracticeSession(
                                    id = "nda_gat_ch1_set1",
                                    title = "NDA Set 02: General Ability Test & Defence GK",
                                    examId = "nda_cds",
                                    examName = "NDA & CDS",
                                    subjectId = "nda_gat",
                                    subjectName = "General Ability Test",
                                    chapterId = "nda_gat_ch1",
                                    chapterName = "English, Science & Defence GK",
                                    difficulty = "Easy",
                                    durationMinutes = 15,
                                    questions = listOf(
                                        Question(
                                            id = 11024,
                                            text = "Where is the headquarters of the Eastern Command of the Indian Army located?",
                                            options = listOf(
                                                "Fort William, Kolkata",
                                                "Pune",
                                                "Udhampur",
                                                "Shimla"
                                            ),
                                            answerIndex = 0,
                                            explanation = "The Eastern Command of the Indian Army is headquartered at Fort William in Kolkata, West Bengal.",
                                            difficulty = "Easy"
                                        )
                                    )
                                )
                            )
                        )
                    )
                )
            )
        ),

        // =====================================================================
        // 15. CAT & MBA Entrance
        // =====================================================================
        ExamCategory(
            id = "cat_mba",
            name = "CAT & MBA Entrance",
            badge = "IIM / Management",
            subtitle = "Quantitative Ability (QA), Data Interpretation & Logical Reasoning (DILR) & Verbal Ability and Reading Comprehension (VARC)",
            courseTag = "Skills",
            logoUrls = listOf(
                "https://upload.wikimedia.org/wikipedia/en/thumb/5/55/IIM_Calcutta_Logo.svg/200px-IIM_Calcutta_Logo.svg.png"
            ),
            subjects = listOf(
                Subject(
                    id = "cat_qa_dilr",
                    name = "CAT Quantitative Ability (QA) & DILR",
                    examId = "cat_mba",
                    subtitle = "Number Theory, Arithmetic, Modern Maths, Functions, Arrangements, Caselets & Data Interpretation",
                    chapters = listOf(
                        Chapter(
                            id = "cat_qa_ch1",
                            name = "Unit 1: Quantitative Ability & Logical Data Interpretation",
                            subjectId = "cat_qa_dilr",
                            description = "Remainders, Modular Arithmetic, Mixtures & Alligations, Permutations, Probability, Games & Tournaments",
                            sessions = listOf(
                                PracticeSession(
                                    id = "cat_qa_ch1_set1",
                                    title = "CAT Set 01: Quantitative Ability & DILR",
                                    examId = "cat_mba",
                                    examName = "CAT & MBA",
                                    subjectId = "cat_qa_dilr",
                                    subjectName = "CAT QA & DILR",
                                    chapterId = "cat_qa_ch1",
                                    chapterName = "Quantitative Ability & DILR",
                                    difficulty = "Hard",
                                    durationMinutes = 20,
                                    questions = listOf(
                                        Question(
                                            id = 11025,
                                            text = "How many trailing zeros are there at the end of 100! (100 factorial)?",
                                            options = listOf(
                                                "24",
                                                "20",
                                                "25",
                                                "22"
                                            ),
                                            answerIndex = 0,
                                            explanation = "The number of trailing zeros in 100! equals the highest power of 5 dividing 100!: ⌊100/5⌋ + ⌊100/25⌋ = 20 + 4 = 24.",
                                            difficulty = "Medium"
                                        )
                                    )
                                )
                            )
                        )
                    )
                ),
                Subject(
                    id = "cat_varc",
                    name = "CAT Verbal Ability & Reading Comprehension (VARC)",
                    examId = "cat_mba",
                    subtitle = "Reading Comprehension Inference, Para-Jumbles, Para-Summary, Critical Reasoning & Odd Sentence Out",
                    chapters = listOf(
                        Chapter(
                            id = "cat_varc_ch1",
                            name = "Unit 1: Critical Reasoning, Para-Summary & Verbal Logic",
                            subjectId = "cat_varc",
                            description = "Strengthening/Weakening Arguments, Para-Completion, Contextual Vocabulary & Logical Deduction",
                            sessions = listOf(
                                PracticeSession(
                                    id = "cat_varc_ch1_set1",
                                    title = "CAT Set 02: Verbal Ability & Critical Reasoning",
                                    examId = "cat_mba",
                                    examName = "CAT & MBA",
                                    subjectId = "cat_varc",
                                    subjectName = "CAT VARC",
                                    chapterId = "cat_varc_ch1",
                                    chapterName = "Verbal Ability & Reasoning",
                                    difficulty = "Medium",
                                    durationMinutes = 15,
                                    questions = listOf(
                                        Question(
                                            id = 11026,
                                            text = "Choose the word that best fits the blank: 'The scientist's ___ remarks helped clarify a complex theory in just a few precise words.'",
                                            options = listOf(
                                                "succinct",
                                                "verbose",
                                                "redundant",
                                                "circuitous"
                                            ),
                                            answerIndex = 0,
                                            explanation = "'Succinct' means briefly and clearly expressed, contrasting with verbose, redundant, or circuitous.",
                                            difficulty = "Medium"
                                        )
                                    )
                                )
                            )
                        )
                    )
                )
            )
        ),

        // =====================================================================
        // 16. Banking (IBPS PO / SBI PO / RBI Grade B)
        // =====================================================================
        ExamCategory(
            id = "banking_exams",
            name = "Banking (IBPS / SBI / RBI)",
            badge = "PO, Clerk & RBI Grade B",
            subtitle = "Quantitative Aptitude, Reasoning & Seating Puzzles, English Language, Banking & Financial Awareness & Computer Aptitude",
            courseTag = "Skills",
            logoUrls = listOf(
                "https://upload.wikimedia.org/wikipedia/commons/thumb/5/55/Emblem_of_India.svg/200px-Emblem_of_India.svg.png"
            ),
            subjects = listOf(
                Subject(
                    id = "bank_quant_reas",
                    name = "Banking Quantitative Aptitude, DI & Reasoning Puzzles",
                    examId = "banking_exams",
                    subtitle = "Simplification, Quadratic Inequalities, Number Series, Data Interpretation, Syllogism, Seating Arrangement & Blood Relations",
                    chapters = listOf(
                        Chapter(
                            id = "bank_qr_ch1",
                            name = "Unit 1: Quantitative Aptitude, Number Series & Logical Reasoning",
                            subjectId = "bank_quant_reas",
                            description = "Compound Interest, Partnership, Data Sufficiency, Coding-Decoding, Direction Sense & Linear/Circular Arrangements",
                            sessions = listOf(
                                PracticeSession(
                                    id = "bank_qr_ch1_set1",
                                    title = "Banking Set 01: Quantitative & Reasoning Ability",
                                    examId = "banking_exams",
                                    examName = "Banking Exams",
                                    subjectId = "bank_quant_reas",
                                    subjectName = "Quantitative & Reasoning",
                                    chapterId = "bank_qr_ch1",
                                    chapterName = "Quant & Reasoning Ability",
                                    difficulty = "Medium",
                                    durationMinutes = 15,
                                    questions = listOf(
                                        Question(
                                            id = 11027,
                                            text = "What is the compound interest on ₹10,000 at 10% per annum for 2 years, compounded annually?",
                                            options = listOf(
                                                "₹2,100",
                                                "₹2,000",
                                                "₹2,200",
                                                "₹1,900"
                                            ),
                                            answerIndex = 0,
                                            explanation = "Amount = 10000 × (1 + 10/100)² = 10000 × 1.21 = ₹12,100. Compound Interest = 12,100 - 10,000 = ₹2,100.",
                                            difficulty = "Easy"
                                        )
                                    )
                                )
                            )
                        )
                    )
                ),
                Subject(
                    id = "bank_awareness",
                    name = "Banking, Financial & Economic Awareness + Computer Aptitude",
                    examId = "banking_exams",
                    subtitle = "RBI Monetary Policy, Basel Norms, NPCI, UPI, NEFT/RTGS, Capital Markets, Money Market Instruments & Computer Networking",
                    chapters = listOf(
                        Chapter(
                            id = "bank_aw_ch1",
                            name = "Unit 1: RBI Monetary Policy, Payment Systems & Financial Markets",
                            subjectId = "bank_awareness",
                            description = "Repo Rate, Reverse Repo, CRR, SLR, Priority Sector Lending, NEFT, RTGS, IMPS, UPI & Treasury Bills",
                            sessions = listOf(
                                PracticeSession(
                                    id = "bank_aw_ch1_set1",
                                    title = "Banking Set 02: Financial & Banking Awareness",
                                    examId = "banking_exams",
                                    examName = "Banking Exams",
                                    subjectId = "bank_awareness",
                                    subjectName = "Banking & Financial Awareness",
                                    chapterId = "bank_aw_ch1",
                                    chapterName = "RBI & Payment Systems",
                                    difficulty = "Easy",
                                    durationMinutes = 15,
                                    questions = listOf(
                                        Question(
                                            id = 11028,
                                            text = "What is the minimum transaction limit for transferring funds through RTGS (Real Time Gross Settlement) in India?",
                                            options = listOf(
                                                "₹2,00,000",
                                                "₹1,00,000",
                                                "₹5,00,000",
                                                "₹50,000"
                                            ),
                                            answerIndex = 0,
                                            explanation = "RTGS is designed for high-value real-time fund transfers and has a minimum transaction floor of ₹2 lakh with no upper ceiling.",
                                            difficulty = "Easy"
                                        )
                                    )
                                )
                            )
                        )
                    )
                )
            )
        )
    )
}
