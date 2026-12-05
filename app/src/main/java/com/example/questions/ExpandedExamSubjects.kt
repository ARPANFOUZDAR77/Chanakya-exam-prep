package com.example.questions

import com.example.data.Chapter
import com.example.data.PracticeSession
import com.example.data.Question
import com.example.data.Subject

object ExpandedExamSubjects {

    // =========================================================================
    // HIGHER SECONDARY (CLASS 11–12): Additional Subjects (Bengali, English, Computer Science, Humanities & Commerce)
    // =========================================================================
    val hsExtraSubjects: List<Subject> = listOf(
        Subject(
            id = "hs_bengali",
            name = "HS Bengali (উচ্চমাধ্যমিক বাংলা - Class 11 & 12)",
            examId = "hs",
            subtitle = "গল্প (কে বাঁচায় কে বাঁচে, ভাত, ভারতবর্ষ, আদরিনী, হলুদ পোড়া, পোটরাজ, হারুণ সালেমের মাসি), কবিতা (রূপনারানের কূলে, মহুয়ার দেশ, আমি দেখি, ক্রন্দনরতা জননীর পাশে, প্রার্থনা, তিমির হননের গান), নাটক (বিভাব, নানা রঙের দিন), অলৌকিক, ডাকঘর ও ভাষা-সাহিত্যের ইতিহাস",
            chapters = listOf(
                Chapter(
                    id = "hs_ben_prose_classic",
                    name = "Unit 1: উচ্চমাধ্যমিক গল্প — কে বাঁচায় কে বাঁচে (মানিক), ভাত (মহাশ্বেতা দেবী) ও ভারতবর্ষ (সৈয়দ মুস্তফা সিরাজ)",
                    subjectId = "hs_bengali",
                    description = "মৃত্যুঞ্জয় ও নিখিল, উৎসব নাইয়া ও বড়োবাড়ি, রাঢ়বাংলার পৌষের বাদলা ও বুড়ি",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_ben_prose_set1",
                            title = "HS Bengali Set 01: কে বাঁচায় কে বাঁচে, ভাত ও ভারতবর্ষ",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_bengali",
                            subjectName = "HS Bengali",
                            chapterId = "hs_ben_prose_classic",
                            chapterName = "গল্প সংকলন (Classic)",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 9301,
                                    text = """Q1. মানিক বন্দ্যোপাধ্যায়ের 'কে বাঁচায়, কে বাঁচে!' গল্পে অফিসে যাওয়ার পথে প্রথম অনাহারে মৃত্যু দেখে কে মানসিকভাবে ভেঙে পড়েছিল?""",
                                    options = listOf(
                                        "মৃত্যুঞ্জয়",
                                        "নিখিল",
                                        "টুনুর মা",
                                        "অফিসের বড়োবাবু"
                                    ),
                                    answerIndex = 0,
                                    explanation = "পঞ্চাশের মন্বন্তরের পটভূমিতে লেখা এই গল্পে ফুটপাতে প্রথম অনাহারে মৃত্যু দেখে সংবেদনশীল মৃত্যুঞ্জয় অপরাধবোধে জর্জরিত হয়ে পড়ে।",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 9302,
                                    text = """Q2. মহাশ্বেতা দেবীর 'ভাত' গল্পে বড়োবাড়ির হোমযজ্ঞের জন্য কোন তান্ত্রিককে ডাকা হয়েছিল এবং উৎসব নাইয়ার গ্রামের বাড়ি কোথায় ছিল?""",
                                    options = listOf(
                                        "সুন্দরবনের মাতলা নদীর তীরে ছিল উৎসবের বাড়ি",
                                        "রাঢ়বাংলায় ছিল উৎসবের বাড়ি",
                                        "দার্জিলিংয়ে ছিল উৎসবের বাড়ি",
                                        "বর্ধমানে ছিল উৎসবের বাড়ি"
                                    ),
                                    answerIndex = 0,
                                    explanation = "মাতলা নদীর বন্যায় সর্বস্ব হারিয়ে সুন্দরবনের বাসিন্দা উৎসব নাইয়া ভাতের আশায় কলকাতার বড়োবাড়িতে কাঠ কাটার কাজ নেয়।",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 9303,
                                    text = """Q3. সৈয়দ মুস্তফা সিরাজের 'ভারতবর্ষ' গল্পে রাঢ়বাংলার শীতের বৃষ্টিকে ভদ্রলোকে এবং ছোটোলোকে কী বলে?""",
                                    options = listOf(
                                        "ভদ্রলোকে বলে 'পৌষের বাদলা', ছোটোলোকে বলে 'ডাওর'; আর বৃষ্টির সঙ্গে বাতাস জোরালো হলে বলে 'ফাপি'",
                                        "ভদ্রলোকে বলে 'কালবৈশাখী', ছোটোলোকে বলে 'ঝড়'",
                                        "ভদ্রলোকে বলে 'ফাপি', ছোটোলোকে বলে 'বাদলা'",
                                        "উভয়েই 'বর্ষা' বলে"
                                    ),
                                    answerIndex = 0,
                                    explanation = "মঙ্গলবারের পৌষের বৃষ্টিকে ভদ্রলোকে 'পৌষের বাদলা', ছোটোলোকে 'ডাওর' এবং কনকনে বাতাস বইলে তাকে 'ফাপি' বলে।",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "hs_ben_prose_new",
                    name = "Unit 2: নতুন পাঠ্যক্রম গল্প ও প্রবন্ধ — আদরিনী (প্রভাতকুমার), পোটরাজ, হলুদ পোড়া, হারুণ সালেমের মাসি ও বাঙ্গালা ভাষা (স্বামী বিবেকানন্দ)",
                    subjectId = "hs_bengali",
                    description = "WBCHSE Semester III & IV গদ্যাংশ ও প্রবন্ধ",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_ben_prose_new_set1",
                            title = "HS Bengali Set 02: আদরিনী, হলুদ পোড়া ও বাঙ্গালা ভাষা",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_bengali",
                            subjectName = "HS Bengali",
                            chapterId = "hs_ben_prose_new",
                            chapterName = "নতুন পাঠ্যক্রম গল্প ও প্রবন্ধ",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 9304,
                                    text = """Q1. প্রভাতকুমার মুখোপাধ্যায়ের 'আদরিনী' গল্পে 'আদরিনী' কে এবং তার মালিকের নাম কী ছিল?""",
                                    options = listOf(
                                        "আদরিনী একটি হস্তিনী (হাতি) এবং তার মালিক ছিলেন মুক্তার জয়রাম মুখোপাধ্যায়",
                                        "আদরিনী একটি পোষা হরিণ এবং মালিক রামবাবু",
                                        "আদরিনী একটি গাভী",
                                        "আদরিনী একটি ঘোড়া"
                                    ),
                                    answerIndex = 0,
                                    explanation = "জয়রাম মুখোপাধ্যায়ের অত্যন্ত প্রিয় হস্তিনী 'আদরিনী'কে পরিবারের সদস্যের মতোই ভালোবাসা হতো; বামনহাটের মেলায় তাকে বিক্রি করতে গিয়েও জয়রামবাবুর হৃদয় ভেঙে যায়।",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 9305,
                                    text = """Q2. স্বামী বিবেকানন্দের 'বাঙ্গালা ভাষা' প্রবন্ধ অনুযায়ী লেখার ভাষাকে কেমন হওয়া উচিত বলে তিনি মনে করতেন?""",
                                    options = listOf(
                                        "জীবন্ত, সহজ ও কথ্য ভাষার কাছাকাছি — যাতে দেশের সাধারণ মানুষ সহজে বুঝতে পারে ও শক্তিশালী ভাব প্রকাশ পায়",
                                        "কৃত্রিম ও জটিল সংস্কৃতবহুল ভাষা",
                                        "কেবল বিদেশি শব্দবহুল ভাষা",
                                        "প্রাচীন পুঁথির অপ্রচলিত ভাষা"
                                    ),
                                    answerIndex = 0,
                                    explanation = "স্বামী বিবেকানন্দ কৃত্রিম পণ্ডিতি ভাষার পরিবর্তে প্রচলিত জীবন্ত ও সহজাত বাংলা ভাষায় জ্ঞান-বিজ্ঞান ও সাহিত্য চর্চার পক্ষে মত প্রকাশ করেছেন।",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "hs_ben_poetry_drama",
                    name = "Unit 3: কবিতা ও নাটক — রূপনারানের কূলে, মহুয়ার দেশ, আমি দেখি, প্রার্থনা, তিমির হননের গান, বিভাব, নানা রঙের দিন ও ডাকঘর",
                    subjectId = "hs_bengali",
                    description = "রবীন্দ্রনাথ ঠাকুর, সমর সেন, শক্তি চট্টোপাধ্যায়, মৃদুল দাশগুপ্ত, জীবনানন্দ দাশ, শম্ভু মিত্র ও অজিতেশ বন্দ্যোপাধ্যায়",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_ben_poetry_set1",
                            title = "HS Bengali Set 03: কবিতা ও নাটক (বিভাব, নানা রঙের দিন, ডাকঘর)",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_bengali",
                            subjectName = "HS Bengali",
                            chapterId = "hs_ben_poetry_drama",
                            chapterName = "কবিতা ও নাটক",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 9306,
                                    text = """Q1. রবীন্দ্রনাথ ঠাকুরের 'রূপনারানের কূলে' কবিতায় কবি সত্যকে কী রূপে চিনেছিলেন?""",
                                    options = listOf(
                                        "\"সত্য যে কঠিন, / কঠিনেরে ভালোবাসিলাম, / সে কখনো করে না বঞ্চনা।\"",
                                        "\"সত্য যে স্বপ্নময় ও মায়াময়\"",
                                        "\"সত্য যে সহজ ও কোমল\"",
                                        "\"সত্য যে অজ্ঞাত\""
                                    ),
                                    answerIndex = 0,
                                    explanation = "'শেষ লেখা' কাব্যগ্রন্থের ১১ সংখ্যক কবিতা 'রূপনারানের কূলে'-তে কবি আঘাত ও বেদনার মধ্য দিয়ে কঠিন সত্যকে ভালোবেসেছেন কারণ সত্য কখনো বঞ্চনা করে না।",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 9307,
                                    text = """Q2. শক্তি চট্টোপাধ্যায়ের 'আমি দেখি' কবিতায় শহরের অসুখ হাঁ করে কেবল কী খায় এবং কবি তার প্রতিকারে কীসের আহ্বান জানিয়েছেন?""",
                                    options = listOf(
                                        "শহরের অসুখ কেবল সবুজ খায়; কবি বলেছেন — 'গাছ আনো, বাগানে বসাও / আমি দেখি'",
                                        "শহরের অসুখ জল খায়",
                                        "শহরের অসুখ আলো খায়",
                                        "শহরের অসুখ বাতাস খায়"
                                    ),
                                    answerIndex = 0,
                                    explanation = "নগরায়নের ফলে সবুজের ধ্বংসের বিরুদ্ধে কবি দেহ ও মনের আরোগ্যের জন্য গাছ তুলে এনে বাগানে বসানোর কথা বলেছেন।",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 9308,
                                    text = """Q3. অজিতেশ বন্দ্যোপাধ্যায়ের 'নানা রঙের দিন' একাঙ্ক নাটকে বৃদ্ধ অভিনেতা রজনীকান্ত চট্টোপাধ্যায়ের বয়স কত ছিল এবং প্রম্পটারের নাম কী?""",
                                    options = listOf(
                                        "রজনীকান্তের বয়স ৬৮ বছর এবং প্রম্পটার কালীনাথ সেন",
                                        "বয়স ৭৫ বছর এবং প্রম্পটার শম্ভু",
                                        "বয়স ৬০ বছর এবং প্রম্পটার অমর",
                                        "বয়স ৫০ বছর এবং প্রম্পটার হরিদা"
                                    ),
                                    answerIndex = 0,
                                    explanation = "আন্তন চেখভের 'সোয়ান সং' অবলম্বনে রচিত 'নানা রঙের দিন' নাটকে ৬৮ বছরের বৃদ্ধ অভিনেতা রজনীকান্ত ও প্রম্পটার কালীনাথ সেনের মধ্য দিয়ে মঞ্চশিল্পীর ট্র্যাজেডি ফুটে উঠেছে।",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "hs_ben_lang_hist",
                    name = "Unit 4: ভাষা ও বাঙালির শিল্প-সাহিত্য-সংস্কৃতির ইতিহাস",
                    subjectId = "hs_bengali",
                    description = "ভাষাবিজ্ঞান, ধ্বনিতত্ত্ব, রূপতত্ত্ব, বাক্যতত্ত্ব, বাংলা গান, চিত্রকলা, চলচ্চিত্র ও বিজ্ঞানচর্চার ইতিহাস",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_ben_lang_set1",
                            title = "HS Bengali Set 04: ভাষাবিজ্ঞান ও শিল্প-সংস্কৃতির ইতিহাস",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_bengali",
                            subjectName = "HS Bengali",
                            chapterId = "hs_ben_lang_hist",
                            chapterName = "ভাষা ও সংস্কৃতির ইতিহাস",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 9309,
                                    text = """Q1. ভাষার ক্ষুদ্রতম অর্থপূর্ণ একককে (Smallest meaningful unit of language) ভাষাবিজ্ঞানে কী বলা হয়?""",
                                    options = listOf(
                                        "রূপ বা রূপিম (Morpheme)",
                                        "ধ্বনিমূল বা স্বনিম (Phoneme)",
                                        "বাক্য (Sentence)",
                                        "অক্ষর বা দল (Syllable)"
                                    ),
                                    answerIndex = 0,
                                    explanation = "ভাষার ক্ষুদ্রতম অর্থহীন ধ্বনি-একক হলো স্বনিম (Phoneme), আর ক্ষুদ্রতম অর্থপূর্ণ একক হলো রূপিম (Morpheme)।",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 9310,
                                    text = """Q2. বাংলা চলচ্চিত্রের ইতিহাসে সত্যজিৎ রায় পরিচালিত প্রথম চলচ্চিত্র কোনটি (১৯৫৫)?""",
                                    options = listOf(
                                        "পথের পাঁচালী",
                                        "মেঘে ঢাকা তারা",
                                        "জলসাঘর",
                                        "চারুলতা"
                                    ),
                                    answerIndex = 0,
                                    explanation = "বিভূতিভূষণ বন্দ্যোপাধ্যায়ের উপন্যাস অবলম্বনে ১৯৫৫ সালে সত্যজিৎ রায় 'পথের পাঁচালী' নির্মাণ করেন যা বিশ্বচলচ্চিত্রে ভারতের স্থান সুপ্রতিষ্ঠিত করে।",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                )
            )
        ),
        Subject(
            id = "hs_english",
            name = "HS English (উচ্চমাধ্যমিক ইংরেজি - Class 11 & 12)",
            examId = "hs",
            subtitle = "Prose (The Eyes Have It, Strong Roots, Thank You Ma'am, Three Questions, The Night Train at Deoli), Poetry (On Killing a Tree, Asleep in the Valley, Shall I Compare Thee, The Poetry of Earth, Our Casuarina Tree, Ulysses), Drama (The Proposal, Tara, Riders to the Sea) & Grammar",
            chapters = listOf(
                Chapter(
                    id = "hs_eng_prose",
                    name = "Unit 1: HS Prose — The Eyes Have It, Strong Roots, Thank You Ma'am, Three Questions & The Night Train at Deoli",
                    subjectId = "hs_english",
                    description = "Ruskin Bond, A.P.J. Abdul Kalam, Langston Hughes & Leo Tolstoy",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_eng_prose_set1",
                            title = "HS English Set 01: Prose (The Eyes Have It, Strong Roots, Three Questions)",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_english",
                            subjectName = "HS English",
                            chapterId = "hs_eng_prose",
                            chapterName = "HS English Prose",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 9311,
                                    text = """Q1. In Ruskin Bond's 'The Eyes Have It', at which station did the girl board the train and where was she getting off?""",
                                    options = listOf(
                                        "She boarded at Rohana and got off at Saharanpur (where her aunt was meeting her)",
                                        "She boarded at Dehra and got off at Mussoorie",
                                        "She boarded at Delhi and got off at Rohana",
                                        "She boarded at Saharanpur and got off at Dehra"
                                    ),
                                    answerIndex = 0,
                                    explanation = "The narrator was alone in the compartment up to Rohana, where the blind girl got in; she alighted at Saharanpur.",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 9312,
                                    text = """Q2. In Dr. A.P.J. Abdul Kalam's autobiographical extract 'Strong Roots' (from Wings of Fire), what were the names of his parents and their ancestral town?""",
                                    options = listOf(
                                        "Father: Jainulabdeen, Mother: Ashiamma — in the island town of Rameswaram",
                                        "Father: Pakshi Lakshmana Sastry — in Madurai",
                                        "Father: Ahmed Jalaluddin — in Chennai",
                                        "Father: Shiva Subramania Iyer — in Trivandrum"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Dr. Kalam was born into a middle-class Tamil family in the island town of Rameswaram to Jainulabdeen and Ashiamma.",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 9313,
                                    text = """Q3. In Langston Hughes' 'Thank You, Ma'am', why did fourteen-year-old Roger try to snatch Mrs. Luella Bates Washington Jones's pocketbook?""",
                                    options = listOf(
                                        "He wanted to buy a pair of blue suede shoes",
                                        "He was starving and wanted food",
                                        "He wanted to buy a train ticket",
                                        "He wanted to pay school fees"
                                    ),
                                    answerIndex = 0,
                                    explanation = "When Mrs. Jones took Roger home, fed him, and asked why he tried to snatch her purse, he confessed he wanted a pair of blue suede shoes; she gave him ten dollars to buy them.",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 9314,
                                    text = """Q4. In Leo Tolstoy's 'Three Questions', according to the hermit, which is the most important time and who is the most important person?""",
                                    options = listOf(
                                        "The most important time is 'Now' (the present), and the most important man is the one with whom you are at that moment",
                                        "The future is the most important time, and councillors are the most important people",
                                        "The past is the most important time, and warriors are the most important people",
                                        "Morning is the best time, and magicians are the most important"
                                    ),
                                    answerIndex = 0,
                                    explanation = "The hermit explains that 'Now' is the only time over which we have any power, and the most important business is to do good to the person with you.",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "hs_eng_poetry",
                    name = "Unit 2: HS Poetry — On Killing a Tree, Asleep in the Valley, Shall I Compare Thee, The Poetry of Earth, Our Casuarina Tree & Ulysses",
                    subjectId = "hs_english",
                    description = "Gieve Patel, Arthur Rimbaud, William Shakespeare (Sonnet 18), John Keats, Toru Dutt & Alfred Lord Tennyson",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_eng_poetry_set1",
                            title = "HS English Set 02: Poetry (Classic & Semester Syllabus)",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_english",
                            subjectName = "HS English",
                            chapterId = "hs_eng_poetry",
                            chapterName = "HS English Poetry",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 9315,
                                    text = """Q1. In Gieve Patel's poem 'On Killing a Tree', what is described as the most sensitive, hidden source of the tree's strength that must be pulled out to kill it?""",
                                    options = listOf(
                                        "The root — white and wet, hidden for years inside the earth's cave",
                                        "The leprous hide (bark)",
                                        "The green twigs and miniature boughs",
                                        "The leaves"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Hacking and chopping alone will not kill a tree; the root must be pulled out entirely from the anchoring earth and scorched/choked in sun and air.",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 9316,
                                    text = """Q2. In Arthur Rimbaud's anti-war sonnet 'Asleep in the Valley', what reveals at the end of the poem that the young soldier lying open-mouthed in the sunlit valley is actually dead?""",
                                    options = listOf(
                                        "'In his side there are two red holes' (two fatal bullet wounds)",
                                        "His pale smile like an infant's",
                                        "His feet among the flowers",
                                        "The humming insects"
                                    ),
                                    answerIndex = 0,
                                    explanation = "The serene pastoral imagery is shattered in the final line: 'In his side there are two red holes', revealing the brutality of war.",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 9317,
                                    text = """Q3. In John Keats' sonnet 'The Poetry of Earth', which two creatures carry on the music of nature through the scorching summer heat and the frosty winter silence respectively?""",
                                    options = listOf(
                                        "The Grasshopper in summer and the Cricket in winter",
                                        "The Nightingale in summer and the Skylark in winter",
                                        "The Cuckoo in summer and the Owl in winter",
                                        "The Bee in summer and the Robin in winter"
                                    ),
                                    answerIndex = 0,
                                    explanation = "In the octave, the Grasshopper takes the lead in summer luxury; in the sestet, the Cricket's song shrill from the stove warms the lone winter evening.",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 9318,
                                    text = """Q4. What is the famous concluding line of Alfred Lord Tennyson's dramatic monologue 'Ulysses'?""",
                                    options = listOf(
                                        "\"To strive, to seek, to find, and not to yield.\"",
                                        "\"So long lives this, and this gives life to thee.\"",
                                        "\"The poetry of earth is ceasing never.\"",
                                        "\"And then it is done.\""
                                    ),
                                    answerIndex = 0,
                                    explanation = "Tennyson's 'Ulysses' concludes with the iconic call to unyielding human endeavour: 'To strive, to seek, to find, and not to yield.'",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "hs_eng_drama_gram",
                    name = "Unit 3: Drama & HS English Grammar — The Proposal (Anton Chekhov), Tara (Mahesh Dattani) & Sentence Transformation",
                    subjectId = "hs_english",
                    description = "Lomov, Natalia & Chubukov; Oxen Meadows & Guess vs Squeezer; Voice, Narration, Splitting & Joining",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_eng_drama_set1",
                            title = "HS English Set 03: Drama & Advanced Grammar",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_english",
                            subjectName = "HS English",
                            chapterId = "hs_eng_drama_gram",
                            chapterName = "Drama & Grammar",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 9319,
                                    text = """Q1. In Anton Chekhov's one-act farce 'The Proposal', what are the two petty topics over which Ivan Vassilevitch Lomov and Natalia Stepanovna quarrel violently?""",
                                    options = listOf(
                                        "First over the ownership of 'Oxen Meadows', and second over whose hunting dog ('Guess' vs 'Squeezer') is better",
                                        "Over wedding dowry and a horse carriage",
                                        "Over Birchwoods and Burnt Marsh",
                                        "Over a silver watch and farm workers"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Lomov comes to propose marriage to Natalia, but they get side-tracked into absurd arguments over Oxen Meadows (5 dessiatins worth ~300 roubles) and their dogs Guess and Squeezer.",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                )
            )
        ),
        Subject(
            id = "hs_cs_ca",
            name = "HS Computer Science & Modern Computer Application (Class 11–12)",
            examId = "hs",
            subtitle = "Logic Gates & Boolean Algebra, C++ / Python Programming, Data Structures, DBMS & SQL, Networking & HTML",
            chapters = listOf(
                Chapter(
                    id = "hs_cs_all",
                    name = "Complete Units: Digital Logic & Boolean Algebra, Programming, Data Structures, RDBMS (SQL) & Computer Networks",
                    subjectId = "hs_cs_ca",
                    description = "K-Maps, Adder/Multiplexer, Stack/Queue, SQL Queries, OSI Model & Web Technologies",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_cs_set1",
                            title = "HS Computer Science Set 01: Logic Gates, SQL & Networking",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_cs_ca",
                            subjectName = "HS Computer Science",
                            chapterId = "hs_cs_all",
                            chapterName = "Logic, SQL & Networking",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 9320,
                                    text = """Q1. ডিজিটাল ইলেকট্রনিক্সে কোন দুটি লজিক গেটকে 'সার্বজনীন গেট' (Universal Logic Gates) বলা হয়?""",
                                    options = listOf(
                                        "NAND এবং NOR গেট",
                                        "AND এবং OR গেট",
                                        "XOR এবং XNOR গেট",
                                        "NOT এবং AND গেট"
                                    ),
                                    answerIndex = 0,
                                    explanation = "কেবলমাত্র NAND অথবা কেবলমাত্র NOR গেট ব্যবহার করে যেকোনো মৌলিক গেট (AND, OR, NOT) এবং বুলিয়ান অপেক্ষক তৈরি করা যায়।",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 9321,
                                    text = """Q2. RDBMS-এ একটি টেবিলের প্রতিটি রো (Row বা Tuple)-কে অদ্বিতীয়ভাবে (Uniquely) শনাক্ত করার জন্য যে অ্যাট্রিবিউট ব্যবহৃত হয় এবং যা কখনো NULL হতে পারে না, তাকে কী বলে?""",
                                    options = listOf(
                                        "প্রাইমারি কি (Primary Key)",
                                        "ফরেন কি (Foreign Key)",
                                        "সুপার কি (Super Key)",
                                        "অল্টারনেট কি"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Primary Key টেবিলের প্রতিটি রেকর্ডকে অদ্বিতীয়ভাবে শনাক্ত করে এবং এতে UNIQUE ও NOT NULL শর্ত বজায় থাকে।",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                )
            )
        ),
        Subject(
            id = "hs_arts_comm",
            name = "HS Arts & Commerce (History, Geography, Political Science, Philosophy, Economics & Accountancy)",
            examId = "hs",
            subtitle = "WBCHSE Arts & Commerce Core: Modern History, Geomorphology & Economic Geography, Indian Constitution, Logic, Macroeconomics & Accountancy",
            chapters = listOf(
                Chapter(
                    id = "hs_arts_hist_pol_geo",
                    name = "Unit 1 (Arts): HS History, Geography, Political Science, Philosophy & Education",
                    subjectId = "hs_arts_comm",
                    description = "Imperialism, Cold War & Decolonization; Karst/Marine Landforms & Soil; Indian Parliament & Judiciary; Deductive/Inductive Logic",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_arts_set1",
                            title = "HS Arts Set 01: History, Geography & Political Science",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_arts_comm",
                            subjectName = "HS Arts & Commerce",
                            chapterId = "hs_arts_hist_pol_geo",
                            chapterName = "Arts & Humanities",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 9322,
                                    text = """Q1. কার্স্ট অঞ্চলে (চুনাপাথর গঠিত অঞ্চলে) গুহার ছাদ থেকে ঝুলন্ত চুনাপাথরের স্তম্ভকে কী বলা হয়?""",
                                    options = listOf(
                                        "স্ট্যালাকটাইট (Stalactite)",
                                        "স্ট্যালাগমাইট (গুহার মেঝে থেকে উত্থিত)",
                                        "পোলজে",
                                        "ডোলাইন"
                                    ),
                                    answerIndex = 0,
                                    explanation = "চুনাপাথরের গুহার ছাদ থেকে নিচের দিকে ঝুলন্ত দণ্ডকে স্ট্যালাকটাইট এবং মেঝে থেকে ওপরের দিকে গড়ে ওঠা স্তম্ভকে স্ট্যালাগমাইট বলে।",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 9323,
                                    text = """Q2. ভারতীয় সংবিধানের কোন সংশোধনীকে 'ক্ষুদ্র সংবিধান' (Mini Constitution) বলা হয় এবং মৌলিক কর্তব্যগুলি কোন অংশে যুক্ত হয়েছে?""",
                                    options = listOf(
                                        "৪২তম সংবিধান সংশোধনী (১৯৭৬) — চতুর্থ-ক অংশে (Article 51A)",
                                        "৪৪তম সংবিধান সংশোধনী",
                                        "৭৩তম সংবিধান সংশোধনী",
                                        "৮৬তম সংবিধান সংশোধনী"
                                    ),
                                    answerIndex = 0,
                                    explanation = "১৯৭৬ সালের ৪২তম সংবিধান সংশোধনী আইনের মাধ্যমে প্রস্তাবনায় 'সমাজতান্ত্রিক ও ধর্মনিরপেক্ষ' শব্দ এবং ৫১-ক ধারায় মৌলিক কর্তব্যসমূহ যুক্ত হয়।",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "hs_comm_eco_acc",
                    name = "Unit 2 (Commerce): HS Economics, Accountancy & Business Studies",
                    subjectId = "hs_arts_comm",
                    description = "Demand Elasticity, National Income (GDP/GNP), RBI & Monetary Policy, Partnership Accounting, Company Shares & Cash Flow",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_comm_set1",
                            title = "HS Commerce Set 01: Economics & Accountancy",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_arts_comm",
                            subjectName = "HS Arts & Commerce",
                            chapterId = "hs_comm_eco_acc",
                            chapterName = "Economics & Accountancy",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 9324,
                                    text = """Q1. কোনো দেশের কেন্দ্রীয় ব্যাংক (ভারতে RBI) বাজারে অর্থের যোগান ও ঋণ নিয়ন্ত্রণের জন্য যে হারে বাণিজ্যিক ব্যাংকগুলিকে স্বল্পমেয়াদি ঋণ দেয়, তাকে কী বলে?""",
                                    options = listOf(
                                        "রেপো রেট (Repo Rate)",
                                        "রিভার্স রেপো রেট",
                                        "নগদ জমার অনুপাত (CRR)",
                                        "বিধিবদ্ধ তারল্য অনুপাত (SLR)"
                                    ),
                                    answerIndex = 0,
                                    explanation = "যে সুদের হারে ভারতীয় রিজার্ভ ব্যাংক (RBI) বাণিজ্যিক ব্যাংকগুলিকে সরকারি সিকিউরিটির বিনিময়ে স্বল্পমেয়াদি ঋণ প্রদান করে তাকে রেপো রেট বলে।",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                )
            )
        )
    )

    // =========================================================================
    // JEE MAIN: Additional Subject — Paper 2 (B.Arch & B.Planning Aptitude, Math & Drawing Concepts)
    // =========================================================================
    val jeeMainExtraSubjects: List<Subject> = listOf(
        Subject(
            id = "jeemain_barch_bplan",
            name = "JEE Main Paper 2: B.Arch & B.Planning (Architectural & Planning Aptitude)",
            examId = "jee_main",
            subtitle = "3D Perception & Visualization, Architectural Awareness, Famous Monuments, Building Materials & Urban Planning",
            chapters = listOf(
                Chapter(
                    id = "jeemain_arch_apt",
                    name = "Unit 1: Architectural Aptitude, 3D Visualization, Colour Theory & Famous World/Indian Architecture",
                    subjectId = "jeemain_barch_bplan",
                    description = "Orthographic Projections, Perspectives, UNESCO Heritage Monuments, Architects & Town Planning",
                    sessions = listOf(
                        PracticeSession(
                            id = "jm_arch_set1",
                            title = "JEE Main Paper 2 Set 01: Architectural & Planning Aptitude",
                            examId = "jee_main",
                            examName = "JEE Main",
                            subjectId = "jeemain_barch_bplan",
                            subjectName = "JEE Main Paper 2 (B.Arch/B.Plan)",
                            chapterId = "jeemain_arch_apt",
                            chapterName = "Architectural & Planning Aptitude",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 9401,
                                    text = """Q1. Who was the master architect who planned the city of Chandigarh and designed the Capitol Complex?""",
                                    options = listOf(
                                        "Le Corbusier",
                                        "Edwin Lutyens",
                                        "Charles Correa",
                                        "B.V. Doshi"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Swiss-French architect Le Corbusier prepared the master plan for Chandigarh and designed the High Court, Secretariat, and Open Hand Monument.",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 9402,
                                    text = """Q2. Which eminent Indian architect became the first from India to win the prestigious Pritzker Architecture Prize (2018)?""",
                                    options = listOf(
                                        "Balkrishna Vithaldas Doshi (B.V. Doshi)",
                                        "Laurie Baker",
                                        "Hafeez Contractor",
                                        "Raj Rewal"
                                    ),
                                    answerIndex = 0,
                                    explanation = "B.V. Doshi (architect of IIM Bangalore, CEPT Ahmedabad, and Aranya Low Cost Housing) received the Pritzker Architecture Prize in 2018.",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                )
            )
        )
    )

    // =========================================================================
    // JEE ADVANCED: Additional Subject — Architecture Aptitude Test (AAT) & Experimental Physics/Chemistry
    // =========================================================================
    val jeeAdvExtraSubjects: List<Subject> = listOf(
        Subject(
            id = "jeeadv_aat_exp",
            name = "JEE Advanced AAT (Architecture Aptitude) & Experimental Lab Skills",
            examId = "jee_adv",
            subtitle = "Error Analysis, Vernier Callipers & Screw Gauge, Qualitative Salt Analysis & AAT Geometrical Drawing/3D Perception",
            chapters = listOf(
                Chapter(
                    id = "jeeadv_exp_lab",
                    name = "Unit 1: Experimental Physics (Vernier/Screw Gauge/Error Analysis), Salt Analysis & AAT",
                    subjectId = "jeeadv_aat_exp",
                    description = "Least Count, Zero Error, Significant Figures, Cation/Anion Radical Tests & 3D Geometry Perception",
                    sessions = listOf(
                        PracticeSession(
                            id = "ja_exp_set1",
                            title = "JEE Advanced Set 01: Experimental Physics & Salt Analysis",
                            examId = "jee_adv",
                            examName = "JEE Advanced",
                            subjectId = "jeeadv_aat_exp",
                            subjectName = "JEE Adv Experimental & AAT",
                            chapterId = "jeeadv_exp_lab",
                            chapterName = "Experimental Skills & AAT",
                            difficulty = "Medium",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 9403,
                                    text = """Q1. In a Vernier Callipers, if N divisions of the Vernier Scale coincide with (N - 1) divisions of the Main Scale (where 1 MSD = s), then the Least Count (LC) is:""",
                                    options = listOf(
                                        "s / N",
                                        "s / (N - 1)",
                                        "N · s",
                                        "s / (N + 1)"
                                    ),
                                    answerIndex = 0,
                                    explanation = "1 VSD = [(N - 1)/N] MSD. Therefore, Least Count = 1 MSD - 1 VSD = s [1 - (N - 1)/N] = s / N.",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 9404,
                                    text = """Q2. In inorganic qualitative analysis, the 'Brown Ring Test' used to confirm the presence of Nitrate ion (NO₃⁻) forms which brown complex?""",
                                    options = listOf(
                                        "[Fe(H₂O)₅(NO)]²⁺",
                                        "K₄[Fe(CN)₆]",
                                        "[Cu(NH₃)₄]²⁺",
                                        "Fe(SCN)₃"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Freshly prepared FeSO₄ and conc. H₂SO₄ reduce NO₃⁻ to NO, which coordinates with Fe²⁺ to form the brown ring complex [Fe(H₂O)₅(NO)]SO₄.",
                                    difficulty = "Medium"
                                )
                            )
                        )
                    )
                )
            )
        )
    )

    // =========================================================================
    // NEET UG: Separate Detailed Botany & Zoology Subject Modules + Experimental Skills
    // =========================================================================
    val neetExtraSubjects: List<Subject> = listOf(
        Subject(
            id = "neet_botany",
            name = "NEET Botany (Specialized Plant Sciences - Class 11 & 12 NCERT)",
            examId = "neet",
            subtitle = "Plant Kingdom, Morphology & Anatomy of Flowering Plants, Cell Cycle, Photosynthesis, Respiration, Plant Growth, Sexual Reproduction in Flowering Plants, Genetics & Ecology",
            chapters = listOf(
                Chapter(
                    id = "neet_bot_morph_anat",
                    name = "Unit 1: Plant Kingdom, Morphology & Anatomy of Flowering Plants",
                    subjectId = "neet_botany",
                    description = "Algae/Bryophytes/Gymnosperms, Aestivation, Placentation, Vascular Bundles, Dicot vs Monocot Root/Stem",
                    sessions = listOf(
                        PracticeSession(
                            id = "neet_bot_set1",
                            title = "NEET Botany Set 01: Plant Morphology, Anatomy & Reproduction",
                            examId = "neet",
                            examName = "NEET UG",
                            subjectId = "neet_botany",
                            subjectName = "NEET Botany",
                            chapterId = "neet_bot_morph_anat",
                            chapterName = "Plant Morphology & Anatomy",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 9501,
                                    text = """Q1. Conjoint, collateral, and OPEN vascular bundles (containing cambium between xylem and phloem) are characteristic of:""",
                                    options = listOf(
                                        "Dicotyledonous stems",
                                        "Monocotyledonous stems (Closed bundles)",
                                        "Dicot roots (Radial bundles)",
                                        "Monocot roots"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Dicot stems have vascular bundles arranged in a ring that are conjoint, collateral, and open (with intrafascicular cambium for secondary growth).",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 9502,
                                    text = """Q2. Vexillary aestivation (1 standard, 2 wings, and 2 keel petals) is a diagnostic feature of which plant family?""",
                                    options = listOf(
                                        "Fabaceae (Papilionoideae — e.g., Pea, Bean, Gram)",
                                        "Solanaceae",
                                        "Liliaceae",
                                        "Brassicaceae"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Vexillary or papilionaceous corolla (1+2+(2)) is characteristic of family Fabaceae (Pea family).",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                )
            )
        ),
        Subject(
            id = "neet_zoology",
            name = "NEET Zoology (Specialized Animal Sciences & Human Physiology - Class 11 & 12 NCERT)",
            examId = "neet",
            subtitle = "Animal Kingdom, Structural Organisation in Animals, Biomolecules, Complete Human Physiology, Human Reproduction, Reproductive Health, Evolution, Human Health & Biotechnology",
            chapters = listOf(
                Chapter(
                    id = "neet_zoo_anim_human",
                    name = "Unit 1: Animal Kingdom, Animal Tissues, Human Physiology, Reproduction & Immunology",
                    subjectId = "neet_zoology",
                    description = "Non-Chordates & Chordates, Epithelial/Connective Tissues, Endocrine Hormones, Gametogenesis & Humoral/Cell-Mediated Immunity",
                    sessions = listOf(
                        PracticeSession(
                            id = "neet_zoo_set1",
                            title = "NEET Zoology Set 01: Animal Kingdom, Human Physiology & Immunity",
                            examId = "neet",
                            examName = "NEET UG",
                            subjectId = "neet_zoology",
                            subjectName = "NEET Zoology",
                            chapterId = "neet_zoo_anim_human",
                            chapterName = "Animal Kingdom & Human Biology",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 9503,
                                    text = """Q1. Presence of a 'Water Vascular System' (Ambulacral system) for locomotion, capture of food, and respiration is the most distinctive feature of which phylum?""",
                                    options = listOf(
                                        "Phylum Echinodermata (e.g., Asterias / Starfish)",
                                        "Phylum Porifera (Water canal system)",
                                        "Phylum Coelenterata",
                                        "Phylum Mollusca"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Porifera (sponges) have a water canal system, whereas Echinoderms (all marine, spiny-skinned animals) possess a unique water vascular system with tube feet.",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 9504,
                                    text = """Q2. Which class of antibodies (Immunoglobulins) is abundantly present in mother's first milk (Colostrum) and provides passive immunity to the newborn infant?""",
                                    options = listOf(
                                        "IgA",
                                        "IgG (crosses placenta)",
                                        "IgE (allergic reactions)",
                                        "IgM"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Colostrum secreted during the initial days of lactation contains abundant IgA antibodies to protect the infant's gastrointestinal and respiratory tracts.",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                )
            )
        )
    )

    // =========================================================================
    // BITSAT: Separate Dedicated Subjects for Physics, Chemistry, Mathematics, English Proficiency & Logical Reasoning
    // =========================================================================
    val bitsatDedicatedSubjects: List<Subject> = listOf(
        Subject(
            id = "bitsat_phys",
            name = "BITSAT Physics (All NCERT Class 11 & 12 Units)",
            examId = "bitsat",
            subtitle = "Units & Kinematics, Mechanics, Gravitation, Thermodynamics, Electrostatics, Current, Magnetism, Optics & Modern Physics",
            chapters = listOf(
                Chapter(
                    id = "bitsat_phys_core",
                    name = "Complete BITSAT Physics: Mechanics, Thermodynamics, Electrodynamics, Optics & Modern Physics",
                    subjectId = "bitsat_phys",
                    description = "High-Speed 30-Question Section Practice for BITS Pilani Entrance",
                    sessions = listOf(
                        PracticeSession(
                            id = "bitsat_phys_set1",
                            title = "BITSAT Physics Set 01: Speed Mechanics & Electrodynamics",
                            examId = "bitsat",
                            examName = "BITSAT",
                            subjectId = "bitsat_phys",
                            subjectName = "BITSAT Physics",
                            chapterId = "bitsat_phys_core",
                            chapterName = "BITSAT Physics Core",
                            difficulty = "Medium",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 9601,
                                    text = """Q1. The de Broglie wavelength λ associated with an electron accelerated through a potential difference of V volts is approximately:""",
                                    options = listOf(
                                        "λ = 12.27 / √V  Å",
                                        "λ = 1.227 / V  Å",
                                        "λ = 122.7 / √V  Å",
                                        "λ = √(150 × V)  Å"
                                    ),
                                    answerIndex = 0,
                                    explanation = "λ = h / √(2meV) = √(150 / V) Å ≈ 12.27 / √V Å.",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 9602,
                                    text = """Q2. A body is projected at an angle of 45° with the horizontal with kinetic energy K. What will be its kinetic energy at the highest point of its trajectory?""",
                                    options = listOf(
                                        "K / 2",
                                        "K / 4",
                                        "K / √2",
                                        "Zero"
                                    ),
                                    answerIndex = 0,
                                    explanation = "At the highest point, velocity is v = u cos 45° = u / √2. Therefore, kinetic energy K' = ½ m (u/√2)² = K / 2.",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                )
            )
        ),
        Subject(
            id = "bitsat_chem",
            name = "BITSAT Chemistry (Physical, Inorganic & Organic)",
            examId = "bitsat",
            subtitle = "Atomic Structure, Chemical Bonding, Thermodynamics, Equilibrium, Electrochemistry, Kinetics, p/d/f-Block, Coordination & Organic Chemistry",
            chapters = listOf(
                Chapter(
                    id = "bitsat_chem_core",
                    name = "Complete BITSAT Chemistry: Physical, Inorganic & Organic High-Speed MCQs",
                    subjectId = "bitsat_chem",
                    description = "High-Speed 30-Question Section Practice for BITSAT Chemistry",
                    sessions = listOf(
                        PracticeSession(
                            id = "bitsat_chem_set1",
                            title = "BITSAT Chemistry Set 01: Bonding, Kinetics & Organic",
                            examId = "bitsat",
                            examName = "BITSAT",
                            subjectId = "bitsat_chem",
                            subjectName = "BITSAT Chemistry",
                            chapterId = "bitsat_chem_core",
                            chapterName = "BITSAT Chemistry Core",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 9603,
                                    text = """Q1. According to Molecular Orbital Theory (MOT), what is the bond order of the O₂⁺ (dioxygenyl) ion?""",
                                    options = listOf(
                                        "2.5 (Paramagnetic)",
                                        "2.0",
                                        "1.5",
                                        "3.0"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Neutral O₂ has bond order 2.0 (10 bonding - 6 antibonding)/2. Losing one antibonding π* electron in O₂⁺ increases the bond order to (10 - 5)/2 = 2.5.",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 9604,
                                    text = """Q2. For a first-order reaction, if the half-life (t_{1/2}) is 10 minutes, how much time is required for 75% completion of the reaction?""",
                                    options = listOf(
                                        "20 minutes (2 half-lives)",
                                        "15 minutes",
                                        "30 minutes",
                                        "40 minutes"
                                    ),
                                    answerIndex = 0,
                                    explanation = "For a first-order reaction, t_{75%} = 2 × t_{50%} = 2 × 10 = 20 minutes.",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                )
            )
        ),
        Subject(
            id = "bitsat_math",
            name = "BITSAT Mathematics (40-Question High-Weightage Section)",
            examId = "bitsat",
            subtitle = "Algebra, Trigonometry, 2D Conics, Differential & Integral Calculus, Vectors, 3D Geometry, Linear Programming & Probability",
            chapters = listOf(
                Chapter(
                    id = "bitsat_math_core",
                    name = "Complete BITSAT Mathematics: Algebra, Conics, Calculus, Vectors/3D & Probability",
                    subjectId = "bitsat_math",
                    description = "Speed Shortcuts for BITSAT's highest-weightage 40-question Mathematics section",
                    sessions = listOf(
                        PracticeSession(
                            id = "bitsat_math_set1",
                            title = "BITSAT Mathematics Set 01: Speed Calculus, Conics & Algebra",
                            examId = "bitsat",
                            examName = "BITSAT",
                            subjectId = "bitsat_math",
                            subjectName = "BITSAT Mathematics",
                            chapterId = "bitsat_math_core",
                            chapterName = "BITSAT Mathematics Core",
                            difficulty = "Medium",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 7003,
                                    text = """Q1. What is the eccentricity (e) of a rectangular hyperbola?""",
                                    options = listOf(
                                        "√2",
                                        "1",
                                        "2",
                                        "1 / √2"
                                    ),
                                    answerIndex = 0,
                                    explanation = "For a rectangular hyperbola, lengths of transverse and conjugate axes are equal (a = b), so e = √(1 + b²/a²) = √2.",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 9605,
                                    text = """Q2. What is the value of lim_{x → 0} (e^x - 1 - x) / x² ?""",
                                    options = listOf(
                                        "1 / 2",
                                        "1",
                                        "0",
                                        "e"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Using the Maclaurin expansion e^x = 1 + x + x²/2! + ..., (e^x - 1 - x)/x² = 1/2! + x/3! + ... → 1/2 as x → 0.",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                )
            )
        )
    )

    // =========================================================================
    // OTHER EXAMS (SSC, Railways, WBPSC, Banking, CUET, NDA & Skills): All Core Subjects
    // =========================================================================
    val otherExamsExtraSubjects: List<Subject> = listOf(
        Subject(
            id = "other_reasoning",
            name = "Logical & Analytical Reasoning (GI & Reasoning)",
            examId = "other_exams",
            subtitle = "Number/Letter Series, Coding-Decoding, Blood Relations, Syllogism, Direction Sense, Seating Arrangement, Clock & Calendar",
            chapters = listOf(
                Chapter(
                    id = "other_reas_all",
                    name = "Complete General Intelligence & Reasoning: Verbal & Non-Verbal",
                    subjectId = "other_reasoning",
                    description = "SSC CGL/CHSL, RRB NTPC, WBPSC, Banking & Campus Placement Reasoning",
                    sessions = listOf(
                        PracticeSession(
                            id = "other_reas_set1",
                            title = "Reasoning Set 01: Coding-Decoding, Blood Relations & Clocks",
                            examId = "other_exams",
                            examName = "Other Exams & Skills",
                            subjectId = "other_reasoning",
                            subjectName = "Logical Reasoning",
                            chapterId = "other_reas_all",
                            chapterName = "Verbal & Analytical Reasoning",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 9701,
                                    text = """Q1. What is the angle between the hour hand and the minute hand of a clock at 3:30?""",
                                    options = listOf(
                                        "75°",
                                        "90°",
                                        "60°",
                                        "85°"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Angle θ = |30H - (11/2)M| = |30(3) - (11/2)(30)| = |90 - 165| = 75°.",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 9702,
                                    text = """Q2. Pointing to a photograph, a man said, "I have no brother or sister, but that man's father is my father's son." Whose photograph was it?""",
                                    options = listOf(
                                        "His own son's photograph",
                                        "His father's photograph",
                                        "His own photograph",
                                        "His nephew's photograph"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Since the narrator has no brother or sister, 'my father's son' is the narrator himself. Thus, 'that man's father is I (myself)', meaning the photograph is of his son.",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                )
            )
        ),
        Subject(
            id = "other_gk_gs",
            name = "General Awareness, Indian Polity, History, Geography, Economy & General Science",
            examId = "other_exams",
            subtitle = "Indian Constitution, Freedom Movement, Indian & West Bengal Geography, Five-Year Plans/Economy & Everyday Science",
            chapters = listOf(
                Chapter(
                    id = "other_gk_all",
                    name = "Complete General Knowledge & General Studies (WBCS / SSC / RRB / NDA / CUET)",
                    subjectId = "other_gk_gs",
                    description = "High-Yield Indian Polity, Modern History, Geography, Economics & Static GK",
                    sessions = listOf(
                        PracticeSession(
                            id = "other_gk_set1",
                            title = "General Awareness Set 01: Polity, Geography & Economy",
                            examId = "other_exams",
                            examName = "Other Exams & Skills",
                            subjectId = "other_gk_gs",
                            subjectName = "General Knowledge & GS",
                            chapterId = "other_gk_all",
                            chapterName = "Polity, History & Geography",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 9703,
                                    text = """Q1. Which Article of the Indian Constitution was described by Dr. B.R. Ambedkar as the 'Heart and Soul of the Constitution'?""",
                                    options = listOf(
                                        "Article 32 (Right to Constitutional Remedies)",
                                        "Article 14 (Right to Equality)",
                                        "Article 19 (Right to Freedom)",
                                        "Article 21 (Right to Life and Personal Liberty)"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Article 32 empowers citizens to move the Supreme Court directly for the enforcement of Fundamental Rights via writs (Habeas Corpus, Mandamus, Prohibition, Certiorari, Quo-Warranto).",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 9704,
                                    text = """The Tropic of Cancer passes through how many states in India, including West Bengal districts like Nadia, Purba Bardhaman, Bankura, and Purulia?""",
                                    options = listOf(
                                        "8 Indian States",
                                        "5 Indian States",
                                        "10 Indian States",
                                        "6 Indian States"
                                    ),
                                    answerIndex = 0,
                                    explanation = "The Tropic of Cancer (কর্কটক্রান্তি রেখা) passes through 8 Indian states, including Krishnanagar, Durgapur, Bankura, and Purulia in West Bengal.",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                )
            )
        ),
        Subject(
            id = "other_english_bengali_comp",
            name = "Competitive English & Bengali Language Proficiency",
            examId = "other_exams",
            subtitle = "One-Word Substitution, Idioms & Phrases, Error Spotting, Synonyms/Antonyms & বাংলা ব্যাকরণ (সন্ধি, সমাস, বাগধারা, এককথায় প্রকাশ)",
            chapters = listOf(
                Chapter(
                    id = "other_lang_all",
                    name = "Complete Competitive English & Bengali Grammar (WBPSC Clerkship / WBP / SSC / TET)",
                    subjectId = "other_english_bengali_comp",
                    description = "English Vocabulary & Grammar Rules + বাংলা সন্ধি, বাগধারা, সমার্থক শব্দ ও এককথায় প্রকাশ",
                    sessions = listOf(
                        PracticeSession(
                            id = "other_lang_set1",
                            title = "Language Proficiency Set 01: Competitive English & Bengali",
                            examId = "other_exams",
                            examName = "Other Exams & Skills",
                            subjectId = "other_english_bengali_comp",
                            subjectName = "Competitive English & Bengali",
                            chapterId = "other_lang_all",
                            chapterName = "English & Bengali Proficiency",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 9705,
                                    text = """Q1. Choose the correct One-Word Substitution for: 'A person who knows or can speak many languages':""",
                                    options = listOf(
                                        "Polyglot",
                                        "Bilingual",
                                        "Philanthropist",
                                        "Omniscient"
                                    ),
                                    answerIndex = 0,
                                    explanation = "A 'Polyglot' is a person who knows and is able to use several languages.",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 9706,
                                    text = """Q2. বাংলা ব্যাকরণে 'গড্ডলিকা প্রবাহ' বাগধারাটির প্রকৃত অর্থ কী?""",
                                    options = listOf(
                                        "অন্ধ অনুকরণ (বিচার-বিবেচনা না করে অন্যের দেখাদেখি চলা)",
                                        "নদীর প্রবল স্রোত",
                                        "তুমুল কলহ",
                                        "অসম্ভব কল্পনা"
                                    ),
                                    answerIndex = 0,
                                    explanation = "'গড্ডল' শব্দের অর্থ ভেড়া; ভেড়ার পালের মতো ভালো-মন্দ বিচার না করে অন্ধভাবে অনুকরণ করাকে 'গড্ডলিকা প্রবাহ' বলে।",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                )
            )
        )
    )
}
