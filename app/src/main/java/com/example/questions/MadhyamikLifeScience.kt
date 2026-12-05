package com.example.questions

import com.example.data.Chapter
import com.example.data.PracticeSession
import com.example.data.Question
import com.example.data.Subject

object MadhyamikLifeScience {

    val subject: Subject = Subject(
        id = "madhyamik_life",
        name = "Life Science & Environment (জীবন বিজ্ঞান ও পরিবেশ)",
        examId = "madhyamik",
        subtitle = "All 5 WBBSE Life Science Chapters (Ch 1 to Ch 5: Control & Coordination, Continuity of Life, Heredity, Evolution & Environment)",
        chapters = listOf(
            Chapter(
                id = "madhyamik_life_hormone",
                name = "Ch 1: জীবজগতে নিয়ন্ত্রণ ও সমন্বয় (Control & Coordination)",
                subjectId = "madhyamik_life",
                description = "Plant Movements, Phytohormones, Human Endocrine Glands, Nervous System & Locomotion",
                sessions = listOf(
                    PracticeSession(
                        id = "ml_hormone_set1",
                        title = "MCQ Practice Set 01: চলন, হরমোন ও স্নায়ুতন্ত্র",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_life",
                        subjectName = "Life Science",
                        chapterId = "madhyamik_life_hormone",
                        chapterName = "Control & Coordination",
                        difficulty = "Easy",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1201,
                                text = """Q1. লজ্জাবতী লতার (Mimosa pudica) পাতা স্পর্শ করলে মুদে যায়—এটি কী প্রকার চলন?""",
                                options = listOf(
                                    "সিসমোনাস্টিক চলন (Seismonastic Movement)",
                                    "ফোটোট্রপিক চলন (Phototropic Movement)",
                                    "কেমোনাস্টিক চলন (Chemonastic Movement)",
                                    "থার্মোনাস্টিক চলন (Thermonastic Movement)"
                                ),
                                answerIndex = 0,
                                explanation = "স্পর্শ বা আঘাতের তীব্রতার প্রভাবে উদ্ভিদ অঙ্গের রসস্ফীতিজনিত চলনকে সিসমোনাস্টিক চলন বলে।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1202,
                                text = """Q2. নিচের কোনটি একটি প্রাকৃতিক উদ্ভিদ হরমোন (Natural Phytohormone)?""",
                                options = listOf(
                                    "অক্সিন (Auxin / IAA)",
                                    "2,4-D",
                                    "NAA",
                                    "IPA"
                                ),
                                answerIndex = 0,
                                explanation = "ইন্ডোল অ্যাসিটিক অ্যাসিড (IAA বা অক্সিন), জিব্বেরেলিন ও সাইটোকাইনিন হলো প্রাকৃতিক উদ্ভিদ হরমোন।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1203,
                                text = """Q3. মানবদেহের কোন অন্তঃক্ষরা গ্রন্থিকে 'প্রভু গ্রন্থি' (Master Gland) বলা হয়?""",
                                options = listOf(
                                    "পিটুইটারি গ্রন্থি (Pituitary Gland)",
                                    "থাইরয়েড গ্রন্থি (Thyroid Gland)",
                                    "অ্যাড্রিনাল গ্রন্থি (Adrenal Gland)",
                                    "অগ্ন্যাশয় (Pancreas)"
                                ),
                                answerIndex = 0,
                                explanation = "পিটুইটারি গ্রন্থি নিঃসৃত ট্রপিক হরমোনগুলি দেহের অন্যান্য অন্তঃক্ষরা গ্রন্থির ক্ষরণ নিয়ন্ত্রণ করে বলে একে প্রভু গ্রন্থি বলে।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1204,
                                text = """Q4. রক্তে শর্করার মাত্রা (Blood Glucose Level) কমাতে সাহায্য করে কোন হরমোন?""",
                                options = listOf(
                                    "ইনসুলিন (Insulin)",
                                    "গ্লুকাগন (Glucagon)",
                                    "অ্যাড্রিনালিন (Adrenaline)",
                                    "থাইরক্সিন (Thyroxine)"
                                ),
                                answerIndex = 0,
                                explanation = "অগ্ন্যাশয়ের আইলেটস অব ল্যাঙ্গারহ্যান্সের বিটা (β) কোষ থেকে নিঃসৃত ইনসুলিন রক্তে গ্লুকোজের মাত্রা হ্রাস করে।",
                                difficulty = "Medium"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_life_ch2_continuity",
                name = "Ch 2: জীবনের প্রবাহমানতা (Continuity of Life)",
                subjectId = "madhyamik_life",
                description = "Chromosomes, DNA/RNA, Cell Cycle, Mitosis & Meiosis, Asexual & Sexual Reproduction, Pollination",
                sessions = listOf(
                    PracticeSession(
                        id = "ml_ch2_cell_set1",
                        title = "MCQ Practice Set 01: কোষ বিভাজন ও জনন",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_life",
                        subjectName = "Life Science",
                        chapterId = "madhyamik_life_ch2_continuity",
                        chapterName = "Continuity of Life",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1211,
                                text = """Q1. মানুষের দেহকোষে (Somatic Cell) ক্রোমোজোম সংখ্যা কত?""",
                                options = listOf(
                                    "46 টি (23 জোড়া: 44A + XY বা 44A + XX)",
                                    "23 টি",
                                    "48 টি (24 জোড়া)",
                                    "44 টি"
                                ),
                                answerIndex = 0,
                                explanation = "মানুষের দেহকোষে 2n = 46 টি ক্রোমোজোম থাকে, যার মধ্যে 44 টি অটোজোম এবং 2 টি সেক্স ক্রোমোজোম।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1212,
                                text = """Q2. মাইটোসিস কোষ বিভাজনের কোন দশায় ক্রোমোজোমগুলি বেমের বিষুব অঞ্চলে (Equatorial Plane) সজ্জিত থাকে?""",
                                options = listOf(
                                    "মেটাফেজ (Metaphase)",
                                    "প্রোফেজ (Prophase)",
                                    "অ্যানাফেজ (Anaphase)",
                                    "টেলোফেজ (Telophase)"
                                ),
                                answerIndex = 0,
                                explanation = "মেটাফেজ দশায় ক্রোমোজোমগুলি সবচেয়ে স্পষ্ট ও স্থূল হয় এবং বেমের বিষুব অঞ্চলে সজ্জিত থাকে।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1213,
                                text = """Q3. কোন প্রকার কোষ বিভাজনকে 'হ্রাস বিভাজন' (Reduction Division) বলা হয়?""",
                                options = listOf(
                                    "মিয়োসিস (Meiosis)",
                                    "মাইটোসিস (Mitosis)",
                                    "অ্যামাইটোসিস (Amitosis)",
                                    "দ্বিবিভাজন"
                                ),
                                answerIndex = 0,
                                explanation = "মিয়োসিস বিভাজনে অপত্য কোষে ক্রোমোজোম সংখ্যা মাতৃকোষের অর্ধেক (2n → n) হয়ে যায় বলে একে হ্রাস বিভাজন বলে।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1214,
                                text = """Q4. পাথরকুচি (Bryophyllum) উদ্ভিদে কোন অঙ্গের মাধ্যমে প্রাকৃতিক অঙ্গজ জনন ঘটে?""",
                                options = listOf(
                                    "পত্রাশ্রয়ী মুকুল বা পাতার মাধ্যমে (Adventitious Leaf Buds)",
                                    "মূলের মাধ্যমে",
                                    "কাণ্ডের মাধ্যমে",
                                    "ফুলের মাধ্যমে"
                                ),
                                answerIndex = 0,
                                explanation = "পাথরকুচি পাতার কিনারায় অস্থানিক পত্রাশ্রয়ী মুকুল সৃষ্টি হয় যা থেকে নতুন চারাগাছ জন্মায়।",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_life_ch3_heredity",
                name = "Ch 3: বংশগতি এবং কয়েকটি সাধারণ জিনগত রোগ (Heredity & Genetic Diseases)",
                subjectId = "madhyamik_life",
                description = "Mendel's Laws of Inheritance, Monohybrid & Dihybrid Cross, Sex Determination, Thalassemia, Haemophilia & Colour Blindness",
                sessions = listOf(
                    PracticeSession(
                        id = "ml_ch3_heredity_set1",
                        title = "MCQ Practice Set 01: বংশগতি ও জিনগত রোগ",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_life",
                        subjectName = "Life Science",
                        chapterId = "madhyamik_life_ch3_heredity",
                        chapterName = "Heredity & Genetic Diseases",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1205,
                                text = """Q1. মেন্ডেলের একসংকর জনন (Monohybrid Cross) পরীক্ষায় F₂ জনুর ফিনোটাইপিক অনুপাত কত?""",
                                options = listOf(
                                    "3 : 1",
                                    "1 : 2 : 1",
                                    "9 : 3 : 3 : 1",
                                    "1 : 1"
                                ),
                                answerIndex = 0,
                                explanation = "মেন্ডেলের একসংকর জননে F₂ জনুতে ফিনোটাইপিক অনুপাত 3 : 1 এবং জিনোটাইপিক অনুপাত 1 : 2 : 1।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1221,
                                text = """Q2. মেন্ডেলের দ্বিসংকর জননের (Dihybrid Cross) F₂ জনুর ফিনোটাইপিক অনুপাত কোনটি?""",
                                options = listOf(
                                    "9 : 3 : 3 : 1",
                                    "3 : 1",
                                    "1 : 2 : 1",
                                    "1 : 1 : 1 : 1"
                                ),
                                answerIndex = 0,
                                explanation = "মটর গাছের দ্বিসংকর জননে F₂ জনুতে প্রাপ্ত ফিনোটাইপিক অনুপাত হলো 9 : 3 : 3 : 1।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1222,
                                text = """Q3. নিচের কোনটি একটি অটোজোমবাহিত প্রচ্ছন্ন জিনগত রোগ (Autosomal Recessive Disorder)?""",
                                options = listOf(
                                    "থ্যালাসেমিয়া (Thalassemia)",
                                    "হিমোফিলিয়া (Haemophilia)",
                                    "বর্ণান্ধতা (Colour Blindness)",
                                    "রাতকানা"
                                ),
                                answerIndex = 0,
                                explanation = "থ্যালাসেমিয়া হলো অটোজোমবাহিত প্রচ্ছন্ন জিনগত রক্তাল্পতা রোগ, আর হিমোফিলিয়া ও বর্ণান্ধতা হলো X-ক্রোমোজোম বাহিত প্রচ্ছন্ন রোগ।",
                                difficulty = "Medium"
                            ),
                            Question(
                                id = 1223,
                                text = """Q4. কোন রোগটিকে 'রয়াল হিমোফিলিয়া' (Royal Disease) বলা হয় এবং কোন ফ্যাক্টরের অভাবে হিমোফিলিয়া-A হয়?""",
                                options = listOf(
                                    "ফ্যাক্টর VIII (অ্যান্টি-হিমোফিলিক ফ্যাক্টর)-এর অভাবে",
                                    "ফ্যাক্টর IX-এর অভাবে",
                                    "হিমোগ্লোবিনের অভাবে",
                                    "ভিটামিন C-এর অভাবে"
                                ),
                                answerIndex = 0,
                                explanation = "রক্ত তঞ্চনকারী ফ্যাক্টর VIII-এর অভাবে হিমোফিলিয়া-A (রয়াল হিমোফিলিয়া) এবং ফ্যাক্টর IX-এর অভাবে হিমোফিলিয়া-B (ক্রিসমাস ডিজিজ) হয়।",
                                difficulty = "Medium"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_life_ch4_evolution",
                name = "Ch 4: অভিব্যক্তি ও অভিযোজন (Evolution & Adaptation)",
                subjectId = "madhyamik_life",
                description = "Origin of Life (Oparin-Haldane), Lamarckism, Darwinism, Homologous/Analogous Organs & Adaptations (Cactus, Rohu, Sundari, Camel)",
                sessions = listOf(
                    PracticeSession(
                        id = "ml_ch4_evo_set1",
                        title = "MCQ Practice Set 01: অভিব্যক্তি ও অভিযোজন",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_life",
                        subjectName = "Life Science",
                        chapterId = "madhyamik_life_ch4_evolution",
                        chapterName = "Evolution & Adaptation",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1231,
                                text = """Q1. 'যোগ্যতমের উদ্বর্তন' (Survival of the Fittest) ও 'প্রাকৃতিক নির্বাচনবাদ' (Natural Selection) তত্ত্বের প্রবক্তা কে?""",
                                options = listOf(
                                    "চার্লস ডারউইন (Charles Darwin)",
                                    "জ্যাঁ ব্যাপটিস্ট ল্যামার্ক (Lamarck)",
                                    "হুগো দ্য ভ্রিস",
                                    "গ্রেগর জোহান মেন্ডেল"
                                ),
                                answerIndex = 0,
                                explanation = "বিজ্ঞানী চার্লস ডারউইন তাঁর 'On the Origin of Species' গ্রন্থে প্রাকৃতিক নির্বাচনবাদের তত্ত্ব প্রকাশ করেন।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1232,
                                text = """Q2. ঘোড়ার বিবর্তনের ইতিহাসে প্রাচীনতম পূর্বপুরুষ কোনটি?""",
                                options = listOf(
                                    "ইওহিপ্পাস (Eohippus - উষাকালের ঘোড়া)",
                                    "মেসোহিপ্পাস (Mesohippus)",
                                    "মেরিচিপ্পাস (Merychippus)",
                                    "প্লায়োহিপ্পাস (Pliohippus)"
                                ),
                                answerIndex = 0,
                                explanation = "ঘোড়ার বিবর্তনের সঠিক ক্রম: ইওহিপ্পাস → মেসোহিপ্পাস → মেরিচিপ্পাস → প্লায়োহিপ্পাস → ইকুয়াস (আধুনিক ঘোড়া)।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1233,
                                text = """Q3. সুন্দরী বা গরান প্রভৃতি লবণাম্বু উদ্ভিদে (Halophytes) শ্বাসকার্যের জন্য কোন বিশেষ অঙ্গ দেখা যায়?""",
                                options = listOf(
                                    "শ্বাসমূল বা নিউম্যাটোফোর (Pneumatophores)",
                                    "পর্ণকাণ্ড (Phylloclade)",
                                    "পটকা (Swim Bladder)",
                                    "আকর্ষ"
                                ),
                                answerIndex = 0,
                                explanation = "লবণাক্ত কর্দমাক্ত মাটিতে অক্সিজেনের অভাব থাকায় সুন্দরী গাছে অভিকর্ষের বিপরীতে শ্বাসমূল মাটির ওপরে উঠে আসে।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1234,
                                text = """Q4. বাষ্পমোচন রোধের জন্য ফণিমনসা (Cactus) গাছের পাতা কিসে রূপান্তরিত হয়েছে?""",
                                options = listOf(
                                    "কাঁটায় (Spines) এবং কাণ্ডটি পর্ণকাণ্ডে (Phylloclade)",
                                    "আকর্ষে",
                                    "শ্বাসমূলে",
                                    "ফুলে"
                                ),
                                answerIndex = 0,
                                explanation = "মরু অঞ্চলের জাঙ্গল উদ্ভিদ ফণিমনসায় বাষ্পমোচন কমানোর জন্য পাতা কাঁটায় এবং চ্যাপ্টা সবুজ কাণ্ড পর্ণকাণ্ডে রূপান্তরিত হয়।",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_life_ch5_env",
                name = "Ch 5: পরিবেশ, তার সম্পদ এবং তাদের সংরক্ষণ (Environment, Resources & Conservation)",
                subjectId = "madhyamik_life",
                description = "Nitrogen Cycle, Environmental Pollution, Biodiversity Hotspots, In-situ & Ex-situ Conservation (JFM, PBR)",
                sessions = listOf(
                    PracticeSession(
                        id = "ml_ch5_env_set1",
                        title = "MCQ Practice Set 01: নাইট্রোজেন চক্র ও জীববৈচিত্র্য সংরক্ষণ",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_life",
                        subjectName = "Life Science",
                        chapterId = "madhyamik_life_ch5_env",
                        chapterName = "Environment & Conservation",
                        difficulty = "Easy",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1241,
                                text = """Q1. নিচের কোনটি একটি স্বাধীনজীবী নাইট্রোজেন সংবন্ধনকারী ব্যাকটেরিয়া এবং কোনটি মিথোজীবী ব্যাকটেরিয়া?""",
                                options = listOf(
                                    "স্বাধীনজীবী: অ্যাজোটোব্যাকটর (Azotobacter); মিথোজীবী: রাইজোবিয়াম (Rhizobium)",
                                    "স্বাধীনজীবী: রাইজোবিয়াম; মিথোজীবী: সিউডোমোনাস",
                                    "স্বাধীনজীবী: নাইট্রোসোমোনাস; মিথোজীবী: ব্যাসিলাস",
                                    "উভয়ই সিউডোমোনাস"
                                ),
                                answerIndex = 0,
                                explanation = "অ্যাজোটোব্যাকটর ও ক্লসট্রিডিয়াম স্বাধীনজীবী এবং শিম্বগোত্রীয় উদ্ভিদের অর্বুদে বসবাসকারী রাইজোবিয়াম হলো মিথোজীবী N₂ সংবন্ধনকারী ব্যাকটেরিয়া।",
                                difficulty = "Medium"
                            ),
                            Question(
                                id = 1242,
                                text = """Q2. নিচের কোনটি 'এক্স-সিটু' (Ex-situ) সংরক্ষণের উদাহরণ এবং কোনটি 'ইন-সিটু' (In-situ) সংরক্ষণের উদাহরণ?""",
                                options = listOf(
                                    "এক্স-সিটু: চিড়িয়াখানা / ক্রায়োপ্রিজারভেশন; ইন-সিটু: জাতীয় উদ্যান / অভয়ারণ্য",
                                    "এক্স-সিটু: জাতীয় উদ্যান; ইন-সিটু: বোটানিক্যাল গার্ডেন",
                                    "উভয়ই ইন-সিটু",
                                    "উভয়ই এক্স-সিটু"
                                ),
                                answerIndex = 0,
                                explanation = "নিজস্ব প্রাকৃতিক বাসস্থানে সংরক্ষণ হলো ইন-সিটু (যেমন সুন্দরবন বা জলদাপাড়া জাতীয় উদ্যান) এবং বাসস্থানের বাইরে সংরক্ষণ হলো এক্স-সিটু (যেমন চিড়িয়াখানা, জিন ব্যাংক, ক্রায়োপ্রিজারভেশন)।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1243,
                                text = """Q3. ক্রায়োপ্রিজারভেশন (Cryopreservation) পদ্ধতিতে কত উষ্ণতায় তরল নাইট্রোজেনের মধ্যে নমুনা সংরক্ষণ করা হয়?""",
                                options = listOf(
                                    "-196°C উষ্ণতায় তরল নাইট্রোজেনে",
                                    "-100°C উষ্ণতায়",
                                    "0°C উষ্ণতায়",
                                    "-40°C উষ্ণতায়"
                                ),
                                answerIndex = 0,
                                explanation = "ক্রায়োপ্রিজারভেশন পদ্ধতিতে -196°C উষ্ণতায় তরল নাইট্রোজেনে উদ্ভিদের পরাগরেণু, বীজ বা প্রাণীর শুক্রাণু দীর্ঘকাল সংরক্ষণ করা হয়।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1244,
                                text = """Q4. ভারতে অবস্থিত ৪টি জীববৈচিত্র্য হটস্পটের (Biodiversity Hotspots) মধ্যে কোন দুটি প্রধান?""",
                                options = listOf(
                                    "পূর্ব হিমালয় ও পশ্চিমঘাট পর্বতমালা (সাথে ইন্দো-বার্মা ও সুন্দাল্যান্ড)",
                                    "আবোলি ও বিন্ধ্য পর্বত",
                                    "থর মরুভূমি ও দাক্ষিণাত্য মালভূমি",
                                    "গাঙ্গেয় সমভূমি"
                                ),
                                answerIndex = 0,
                                explanation = "ভারতের চারটি প্রধান জীববৈচিত্র্য হটস্পট হলো: পূর্ব হিমালয়, পশ্চিমঘাট পর্বতমালা ও শ্রীলঙ্কা, ইন্দো-বার্মা এবং সুন্দাল্যান্ড (আন্দামান-নিকোবর)।",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            )
        )
    )
}
