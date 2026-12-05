package com.example.questions

import com.example.data.Chapter
import com.example.data.PracticeSession
import com.example.data.Question
import com.example.data.Subject

object MadhyamikHistory {

    val subject: Subject = Subject(
        id = "madhyamik_hist",
        name = "History & Environment (ইতিহাস ও পরিবেশ)",
        examId = "madhyamik",
        subtitle = "All 8 WBBSE History Chapters: Ideas of History, Reform, Rebellion, Associations, Press/Science, Peasant/Worker, Women/Students & Post-1947",
        chapters = listOf(
            Chapter(
                id = "madhyamik_hist_ch1_ideas",
                name = "Ch 1: ইতিহাসের ধারণা (Ideas of History)",
                subjectId = "madhyamik_hist",
                description = "New Social History, Sports, Food, Performing Arts, Photography, Autobiographies & Periodicals (Banga Darshan, Somprakash)",
                sessions = listOf(
                    PracticeSession(
                        id = "mh_ch1_ideas_set1",
                        title = "MCQ Practice Set 01: নতুন সামাজিক ইতিহাস ও সাময়িকপত্র",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_hist",
                        subjectName = "History",
                        chapterId = "madhyamik_hist_ch1_ideas",
                        chapterName = "Ideas of History (Ch 1)",
                        difficulty = "Easy",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1511,
                                text = """Q1. বাংলা ভাষায় প্রকাশিত প্রথম সাপ্তাহিক রাজনৈতিক সংবাদপত্র 'সোমপ্রকাশ'-এর সম্পাদক কে ছিলেন?""",
                                options = listOf(
                                    "দ্বারকানাথ বিদ্যাভূষণ",
                                    "বঙ্কিমচন্দ্র চট্টোপাধ্যায়",
                                    "হরিশচন্দ্র মুখোপাধ্যায়",
                                    "উমেশচন্দ্র দত্ত"
                                ),
                                answerIndex = 0,
                                explanation = "১৮৫৮ খ্রিস্টাব্দে ঈশ্বরচন্দ্র বিদ্যাসাগরের প্রেরণায় দ্বারকানাথ বিদ্যাভূষণের সম্পাদনায় 'সোমপ্রকাশ' প্রকাশিত হয়।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1512,
                                text = """Q2. 'জীবনস্মৃতি' ও 'সত্তর বৎসর' কার আত্মজীবনী?""",
                                options = listOf(
                                    "জীবনস্মৃতি: রবীন্দ্রনাথ ঠাকুর; সত্তর বৎসর: বিপিনচন্দ্র পাল",
                                    "জীবনস্মৃতি: দেবেন্দ্রনাথ ঠাকুর; সত্তর বৎসর: সুরেন্দ্রনাথ বন্দ্যোপাধ্যায়",
                                    "জীবনস্মৃতি: সরলাদেবী চৌধুরানী; সত্তর বৎসর: বিপিনচন্দ্র পাল",
                                    "উভয়ই রবীন্দ্রনাথ ঠাকুর"
                                ),
                                answerIndex = 0,
                                explanation = "'জীবনস্মৃতি' রবীন্দ্রনাথ ঠাকুরের, 'সত্তর বৎসর' বিপিনচন্দ্র পালের এবং 'জীবনের ঝরাপাতা' সরলাদেবী চৌধুরানীর আত্মজীবনী।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1513,
                                text = """Q3. ১৯১১ খ্রিস্টাব্দে কোন ফুটবল ক্লাব ব্রিটিশ দল ইস্ট ইয়র্কশায়ার রেজিমেন্টকে হারিয়ে প্রথম ভারতীয় দল হিসেবে আই.এফ.এ. শিল্ড (IFA Shield) জয় করে?""",
                                options = listOf(
                                    "মোহনবাগান ক্লাব",
                                    "ইস্টবেঙ্গল ক্লাব",
                                    "মহামেডান স্পোর্টিং",
                                    "শোভাবাজার ক্লাব"
                                ),
                                answerIndex = 0,
                                explanation = "১৯১১ সালের ২৯ জুলাই শিবদাস ভাদুড়ীর নেতৃত্বে মোহনবাগান ২-১ গোলে আইএফএ শিল্ড জয় করে জাতীয়তাবাদী উদ্দীপনা সৃষ্টি করে।",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_hist_renaissance",
                name = "Ch 2: সংস্কার: বৈশিষ্ট্য ও পর্যালোচনা (Reform: Characteristics & Observations)",
                subjectId = "madhyamik_hist",
                description = "Bamabodhini, Hindu Patriot,Nildarpan, Fort William College, Calcutta Medical College, Brahmo Samaj & Bengal Renaissance",
                sessions = listOf(
                    PracticeSession(
                        id = "mh_renaissance_set1",
                        title = "MCQ Practice Set 01: উনিশ শতকের সমাজ সংস্কার ও নবজাগরণ",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_hist",
                        subjectName = "History",
                        chapterId = "madhyamik_hist_renaissance",
                        chapterName = "Reform & Renaissance (Ch 2)",
                        difficulty = "Easy",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1501,
                                text = """Q1. ভারতের প্রথম আধুনিক মানুষ ও ব্রাহ্মসমাজের প্রতিষ্ঠাতা কাকে বলা হয়?""",
                                options = listOf(
                                    "রাজা রামমোহন রায়",
                                    "ঈশ্বরচন্দ্র বিদ্যাসাগর",
                                    "স্বামী বিবেকানন্দ",
                                    "ডিরোজিও"
                                ),
                                answerIndex = 0,
                                explanation = "রাজা রামমোহন রায় ১৮২৮ খ্রিস্টাব্দে ব্রাহ্মসভা (পরে ব্রাহ্মসমাজ) প্রতিষ্ঠা করেন এবং সতীদাহ প্রথা রদে মুখ্য ভূমিকা নেন।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1502,
                                text = """Q2. 'নীলদর্পণ' নাটকটি কে রচনা করেছিলেন?""",
                                options = listOf(
                                    "দীনবন্ধু মিত্র",
                                    "বঙ্কিমচন্দ্র চট্টোপাধ্যায়",
                                    "মাইকেল মধুসূদন দত্ত",
                                    "হরিশচন্দ্র মুখোপাধ্যায়"
                                ),
                                answerIndex = 0,
                                explanation = "১৮৬০ খ্রিস্টাব্দে নীলকর সাহেবদের অত্যাচারের বিরুদ্ধে দীনবন্ধু মিত্র 'নীলদর্পণ' নাটকটি রচনা করেন।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1503,
                                text = """Q3. কত খ্রিস্টাব্দে হিন্দু বিধবা বিবাহ আইন (Widow Remarriage Act) পাস হয়?""",
                                options = listOf(
                                    "1856 খ্রিস্টাব্দে",
                                    "1829 খ্রিস্টাব্দে",
                                    "1857 খ্রিস্টাব্দে",
                                    "1835 খ্রিস্টাব্দে"
                                ),
                                answerIndex = 0,
                                explanation = "পণ্ডিত ঈশ্বরচন্দ্র বিদ্যাসাগরের অক্লান্ত প্রচেষ্টায় ১৮৫৬ সালের ২৬ জুলাই বিধবা বিবাহ আইন পাস হয়।",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_hist_ch3_rebellion",
                name = "Ch 3: প্রতিরোধ ও বিদ্রোহ: বৈশিষ্ট্য ও বিশ্লেষণ (Resistance & Rebellion)",
                subjectId = "madhyamik_hist",
                description = "Forest Acts, Chuar, Kol, Santhal Hul (1855), Munda Ulgulan, Wahabi, Barasat (Titumir), Faraizi & Indigo Revolt (1859)",
                sessions = listOf(
                    PracticeSession(
                        id = "mh_ch3_rebel_set1",
                        title = "MCQ Practice Set 01: সাঁওতাল, মুন্ডা, তিতুমির ও নীল বিদ্রোহ",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_hist",
                        subjectName = "History",
                        chapterId = "madhyamik_hist_ch3_rebellion",
                        chapterName = "Resistance & Rebellion (Ch 3)",
                        difficulty = "Easy",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1521,
                                text = """Q1. ১৮৫৫ খ্রিস্টাব্দের সাঁওতাল বিদ্রোহের ('হুল') প্রধান দুই নেতা কে ছিলেন?""",
                                options = listOf(
                                    "সিধু ও কানহু মুর্মু",
                                    "বিরসা মুন্ডা ও গয়া মুন্ডা",
                                    "সুই মুন্ডা ও বুদ্ধু ভগৎ",
                                    "দিগম্বর বিশ্বাস ও বিষ্ণুচরণ বিশ্বাস"
                                ),
                                answerIndex = 0,
                                explanation = "১৮৫৫ সালের ৩০ জুন ভগনাডিহির মাঠে সিধু ও কানহুর নেতৃত্বে সাঁওতাল হুল বা বিদ্রোহ শুরু হয়।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1522,
                                text = """Q2. 'উলগুলান' (মহাবিদ্রোহ) কথার অর্থ কী এবং এই বিদ্রোহের নেতা কে ছিলেন?""",
                                options = listOf(
                                    "ভয়ংকর বিশৃঙ্খলা বা প্রবল বিক্ষোভ — নেতা: বিরসা মুন্ডা",
                                    "সাঁওতাল বিদ্রোহ — নেতা: সিধু",
                                    "নীল বিদ্রোহ — নেতা: দিগম্বর বিশ্বাস",
                                    "বারাসাত বিদ্রোহ — নেতা: তিতুমির"
                                ),
                                answerIndex = 0,
                                explanation = "১৮৯৯-১৯০০ খ্রিস্টাব্দে বিরসা মুন্ডার নেতৃত্বে সংঘটিত মুন্ডা বিদ্রোহকে 'উলগুলান' বলা হয়।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1523,
                                text = """Q3. বারাসাত বিদ্রোহের নেতা তিতুমিরের প্রকৃত নাম কী ছিল এবং তিনি কোথায় 'বাঁশের কেল্লা' নির্মাণ করেছিলেন?""",
                                options = listOf(
                                    "মির নিসার আলি — নারকেলবেড়িয়া গ্রামে",
                                    "হাজি শরিয়তউল্লাহ — ফরিদপুরে",
                                    "দুদু মিঞা — বাহাদুরপুরে",
                                    "মজনু শাহ — বগুড়ায়"
                                ),
                                answerIndex = 0,
                                explanation = "তিতুমিরের আসল নাম মির নিসার আলি; তিনি ১৮৩১ খ্রিস্টাব্দে বারাসাতের কাছে নারকেলবেড়িয়া গ্রামে বাঁশের কেল্লা তৈরি করেন।",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_hist_ch4_collective",
                name = "Ch 4: সংঘবদ্ধতার গোড়ার কথা: বৈশিষ্ট্য ও বিশ্লেষণ (Early Collective Action)",
                subjectId = "madhyamik_hist",
                description = "Revolt of 1857, Queen's Proclamation, Bangabhasha Prakashika Sabha, Hindu Mela, Indian Association, Anandamath & Bharat Mata",
                sessions = listOf(
                    PracticeSession(
                        id = "mh_ch4_coll_set1",
                        title = "MCQ Practice Set 01: ১৮৫৭-র মহাবিদ্রোহ ও সভাসমিতির যুগ",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_hist",
                        subjectName = "History",
                        chapterId = "madhyamik_hist_ch4_collective",
                        chapterName = "Early Collective Action (Ch 4)",
                        difficulty = "Easy",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1504,
                                text = """Q1. 'আনন্দমঠ' উপন্যাস এবং 'বন্দে মাতরম্' সংগীতের রচয়িতা কে?""",
                                options = listOf(
                                    "বঙ্কিমচন্দ্র চট্টোপাধ্যায়",
                                    "রবীন্দ্রনাথ ঠাকুর",
                                    "শরৎচন্দ্র চট্টোপাধ্যায়",
                                    "অবনীন্দ্রনাথ ঠাকুর"
                                ),
                                answerIndex = 0,
                                explanation = "১৮৮২ খ্রিস্টাব্দে প্রকাশিত বঙ্কিমচন্দ্র চট্টোপাধ্যায়ের 'আনন্দমঠ' উপন্যাসে 'বন্দে মাতরম্' মন্ত্রটি অন্তর্ভুক্ত ছিল।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1531,
                                text = """Q2. ১৮৫৭ খ্রিস্টাব্দের মহাবিদ্রোহকে কে 'ভারতের প্রথম স্বাধীনতা যুদ্ধ' বলে অভিহিত করেছেন?""",
                                options = listOf(
                                    "বিনায়ক দামোদর সাভারকর",
                                    "রমেশচন্দ্র মজুমদার",
                                    "সুরেন্দ্রনাথ সেন",
                                    "জওহরলাল নেহরু"
                                ),
                                answerIndex = 0,
                                explanation = "বিপ্লবী বিনায়ক দামোদর সাভারকর তাঁর গ্রন্থে ১৮৫৭ সালের বিদ্রোহকে 'ভারতের প্রথম স্বাধীনতা যুদ্ধ' বলেছেন।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1532,
                                text = """Q3. বিখ্যাত 'ভারতমাতা' (Bharat Mata) চিত্রটি কে অঙ্কন করেন এবং 'বর্তমান ভারত' গ্রন্থের রচয়িতা কে?""",
                                options = listOf(
                                    "ভারতমাতা চিত্র: অবনীন্দ্রনাথ ঠাকুর; বর্তমান ভারত: স্বামী বিবেকানন্দ",
                                    "ভারতমাতা চিত্র: গগনেন্দ্রনাথ ঠাকুর; বর্তমান ভারত: রবীন্দ্রনাথ ঠাকুর",
                                    "ভারতমাতা চিত্র: নন্দলাল বসু; বর্তমান ভারত: বঙ্কিমচন্দ্র",
                                    "উভয়ই অবনীন্দ্রনাথ ঠাকুর"
                                ),
                                answerIndex = 0,
                                explanation = "১৯০৫ খ্রিস্টাব্দে বঙ্গভঙ্গ বিরোধী আন্দোলনের প্রেক্ষাপটে অবনীন্দ্রনাথ ঠাকুর 'ভারতমাতা' চিত্রটি আঁকেন।",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_hist_ch5_alternative",
                name = "Ch 5: বিকল্প চিন্তা ও উদ্যোগ (১৯ শতকের মধ্যভাগ থেকে ২০ শতকের প্রথমভাগ)",
                subjectId = "madhyamik_hist",
                description = "Printing Press in Bengal (Wilkins, Serampore, Upendrakishore), IACS (Mahendralal Sircar), Bose Institute, Bengal Technical Institute & Visva-Bharati",
                sessions = listOf(
                    PracticeSession(
                        id = "mh_ch5_alt_set1",
                        title = "MCQ Practice Set 01: ছাপাখানা, বিজ্ঞানচর্চা ও বিশ্বভারতী",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_hist",
                        subjectName = "History",
                        chapterId = "madhyamik_hist_ch5_alternative",
                        chapterName = "Alternative Initiatives (Ch 5)",
                        difficulty = "Easy",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1541,
                                text = """Q1. 'বাংলার গুটেনবার্গ' বা বাংলা মুদ্রণ শিল্পের জনক কাকে বলা হয়?""",
                                options = listOf(
                                    "চার্লস উইলকিনস (Charles Wilkins)",
                                    "পঞ্চানন কর্মকার",
                                    "উপেন্দ্রকিশোর রায়চৌধুরী",
                                    "উইলিয়াম কেরি"
                                ),
                                answerIndex = 0,
                                explanation = "পঞ্চানন কর্মকারের সহায়তায় বাংলা বিচল হরফ তৈরির জন্য চার্লস উইলকিনসকে 'বাংলার গুটেনবার্গ' বলা হয়।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1542,
                                text = """Q2. ১৮৭৬ খ্রিস্টাব্দে 'ইন্ডিয়ান অ্যাসোসিয়েশন ফর দ্য কালটিভেশন অব সায়েন্স' (IACS) এবং ১৯১৭ খ্রিস্টাব্দে 'বসু বিজ্ঞান মন্দির' কারা প্রতিষ্ঠা করেন?""",
                                options = listOf(
                                    "IACS: ডা. মহেন্দ্রলাল সরকার; বসু বিজ্ঞান মন্দির: আচার্য জগদীশচন্দ্র বসু",
                                    "IACS: আচার্য প্রফুল্লচন্দ্র রায়; বসু বিজ্ঞান মন্দির: সত্যেন্দ্রনাথ বসু",
                                    "IACS: মেঘনাদ সাহা; বসু বিজ্ঞান মন্দির: জগদীশচন্দ্র বসু",
                                    "উভয়ই জগদীশচন্দ্র বসু"
                                ),
                                answerIndex = 0,
                                explanation = "ডা. মহেন্দ্রলাল সরকার ১৮৭৬ সালে IACS প্রতিষ্ঠা করেন (যেখানে সি. ভি. রমন গবেষণা করে নোবেল পান) এবং জগদীশচন্দ্র বসু ১৯১৭ সালে বসু বিজ্ঞান মন্দির প্রতিষ্ঠা করেন।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1543,
                                text = """Q3. রবীন্দ্রনাথ ঠাকুর কত খ্রিস্টাব্দে শান্তিনিকেতনে 'বিশ্বভারতী' প্রতিষ্ঠা করেন?""",
                                options = listOf(
                                    "1921 খ্রিস্টাব্দে",
                                    "1901 খ্রিস্টাব্দে",
                                    "1905 খ্রিস্টাব্দে",
                                    "1913 খ্রিস্টাব্দে"
                                ),
                                answerIndex = 0,
                                explanation = "রবীন্দ্রনাথ ঠাকুর ১৯০১ সালে ব্রহ্মচর্যাশ্রম এবং ১৯২১ সালের ২৩ ডিসেম্বর বিশ্বভারতী বিশ্ববিদ্যালয় প্রতিষ্ঠা করেন।",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_hist_ch6_peasant",
                name = "Ch 6: বিংশ শতকের ভারতে কৃষক, শ্রমিক ও বামপন্থী আন্দোলন",
                subjectId = "madhyamik_hist",
                description = "Bardoli Satyagraha, All India Kisan Sabha (1936), Tebhaga Movement, AITUC (1920), Meerut Conspiracy & Left Movement",
                sessions = listOf(
                    PracticeSession(
                        id = "mh_ch6_peasant_set1",
                        title = "MCQ Practice Set 01: কৃষক, শ্রমিক ও বামপন্থী আন্দোলন",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_hist",
                        subjectName = "History",
                        chapterId = "madhyamik_hist_ch6_peasant",
                        chapterName = "Peasant & Workers (Ch 6)",
                        difficulty = "Easy",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1551,
                                text = """Q1. ১৯২৮ খ্রিস্টাব্দে গুজরাটের বারদৌলি সত্যাগ্রহের নেতৃত্ব কে দিয়েছিলেন?""",
                                options = listOf(
                                    "বল্লভভাই প্যাটেল",
                                    "মহাত্মা গান্ধি",
                                    "বাবা রামচন্দ্র",
                                    "স্বামী সহজানন্দ সরস্বতী"
                                ),
                                answerIndex = 0,
                                explanation = "বারদৌলি সত্যাগ্রহে সফল নেতৃত্বের জন্য সেখানকার নারীরা ও গান্ধিজি বল্লভভাই প্যাটেলকে 'সর্দার' উপাধিতে ভূষিত করেন।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1552,
                                text = """Q2. ১৯২০ খ্রিস্টাব্দে প্রতিষ্ঠিত নিখিল ভারত ট্রেড ইউনিয়ন কংগ্রেস (AITUC)-এর প্রথম সভাপতি কে ছিলেন?""",
                                options = listOf(
                                    "লালা লাজপত রাই",
                                    "এন. এম. যোশি",
                                    "দেওয়ান চমনলাল",
                                    "মানবেন্দ্রনাথ রায়"
                                ),
                                answerIndex = 0,
                                explanation = "১৯২০ সালের ৩১ অক্টোবর বোম্বাইতে প্রতিষ্ঠিত AITUC-এর প্রথম সভাপতি ছিলেন লালা লাজপত রাই এবং সাধারণ সম্পাদক ছিলেন দেওয়ান চমনলাল।",
                                difficulty = "Medium"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_hist_ch7_women",
                name = "Ch 7: বিংশ শতকের ভারতে নারী, ছাত্র ও প্রান্তিক জনগোষ্ঠীর আন্দোলন",
                subjectId = "madhyamik_hist",
                description = "Pritilata Waddedar, Kalpana Datta, Matangini Hazra, Dipali Sangha, Rashid Ali Day, Dalit Movement (Ambedkar, Harichand-Guruchand Thakur)",
                sessions = listOf(
                    PracticeSession(
                        id = "mh_ch7_women_set1",
                        title = "MCQ Practice Set 01: নারী, ছাত্র ও দলিত আন্দোলন",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_hist",
                        subjectName = "History",
                        chapterId = "madhyamik_hist_ch7_women",
                        chapterName = "Women, Students & Dalits (Ch 7)",
                        difficulty = "Easy",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1561,
                                text = """Q1. ১৯২৩ খ্রিস্টাব্দে ঢাকায় 'দীপালি সংঘ' কে প্রতিষ্ঠা করেন এবং 'গান্ধিবুড়ি' নামে কে পরিচিত ছিলেন?""",
                                options = listOf(
                                    "দীপালি সংঘ: লীলা নাগ (রায়); গান্ধিবুড়ি: মাতঙ্গিনী হাজরা",
                                    "দীপালি সংঘ: প্রীতিলতা ওয়াদ্দেদার; গান্ধিবুড়ি: কল্পনা দত্ত",
                                    "দীপালি সংঘ: বীণা দাস; গান্ধিবুড়ি: সরোজিনী নাইডু",
                                    "উভয়ই মাতঙ্গিনী হাজরা"
                                ),
                                answerIndex = 0,
                                explanation = "লীলা নাগ (রায়) ১৯২৩ সালে ঢাকায় দীপালি সংঘ প্রতিষ্ঠা করেন এবং ১৯৪২-এর ভারত ছাড়ো আন্দোলনে তমলুকে শহিদ হন 'গান্ধিবুড়ি' মাতঙ্গিনী হাজরা।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1562,
                                text = """Q2. ১৯৩২ খ্রিস্টাব্দে 'পুনা চুক্তি' (Poona Pact) কাদের মধ্যে স্বাক্ষরিত হয়েছিল?""",
                                options = listOf(
                                    "মহাত্মা গান্ধি ও ড. বি. আর. আম্বেদকর",
                                    "মহাত্মা গান্ধি ও লর্ড আরউইন",
                                    "জওহরলাল নেহরু ও মহম্মদ আলি জিন্না",
                                    "সুভাষচন্দ্র বসু ও ব্রিটিশ সরকার"
                                ),
                                answerIndex = 0,
                                explanation = "সাম্প্রদায়িক বাঁটোয়ারা নীতির প্রেক্ষিতে ১৯৩২ সালে মহাত্মা গান্ধি ও ড. বি. আর. আম্বেদকরের মধ্যে পুনা চুক্তি স্বাক্ষরিত হয়।",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_hist_ch8_postcolonial",
                name = "Ch 8: উত্তর-ঔপনিবেশিক ভারত: বিশ শতকের দ্বিতীয় পর্ব (১৯৪৭–১৯৬৪)",
                subjectId = "madhyamik_hist",
                description = "Indian Independence Act 1947, Integration of Princely States (Junagadh, Hyderabad, Kashmir), Refugee Crisis & Linguistic States Reorganization (1956)",
                sessions = listOf(
                    PracticeSession(
                        id = "mh_ch8_post_set1",
                        title = "MCQ Practice Set 01: দেশীয় রাজ্যের ভারতভুক্তি ও রাজ্য পুনর্গঠন",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_hist",
                        subjectName = "History",
                        chapterId = "madhyamik_hist_ch8_postcolonial",
                        chapterName = "Post-Colonial India (Ch 8)",
                        difficulty = "Easy",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1571,
                                text = """Q1. স্বাধীন ভারতের কোন উপপ্রধানমন্ত্রী ও স্বরাষ্ট্রমন্ত্রীকে দেশীয় রাজ্যগুলির ভারতভুক্তির জন্য 'ভারতের লৌহমানব' (Iron Man of India) বলা হয়?""",
                                options = listOf(
                                    "সর্দার বল্লভভাই প্যাটেল",
                                    "জওহরলাল নেহরু",
                                    "ভি. পি. মেনন",
                                    "ড. রাজেন্দ্র প্রসাদ"
                                ),
                                answerIndex = 0,
                                explanation = "সর্দার বল্লভভাই প্যাটেল এবং সচিব ভি. পি. মেনন 'Instrument of Accession'-এর মাধ্যমে পাঁচ শতাধিক দেশীয় রাজ্যকে ভারতের অন্তর্ভুক্ত করেন।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1572,
                                text = """Q2. ১৯৫৩ খ্রিস্টাব্দে গঠিত রাজ্য পুনর্গঠন কমিশনের (States Reorganisation Commission) সভাপতি কে ছিলেন এবং ভাষার ভিত্তিতে গঠিত ভারতের প্রথম রাজ্য কোনটি?""",
                                options = listOf(
                                    "সভাপতি: বিচারপতি ফজল আলি; প্রথম ভাষাভিত্তিক রাজ্য: অন্ধ্রপ্রদেশ",
                                    "সভাপতি: কে. এম. পানিক্কর; প্রথম রাজ্য: তামিলনাড়ু",
                                    "সভাপতি: হৃদয়নাথ কুঞ্জরু; প্রথম রাজ্য: মহারাষ্ট্র",
                                    "সভাপতি: বল্লভভাই প্যাটেল; প্রথম রাজ্য: গুজরাট"
                                ),
                                answerIndex = 0,
                                explanation = "পত্তি শ্রীরামালুর আত্মত্যাগের পর ১৯৫৩ সালে অন্ধ্র রাজ্য গঠিত হয় এবং বিচারপতি ফজল আলির নেতৃত্বে রাজ্য পুনর্গঠন কমিশন গঠিত হয় (আইন পাস ১৯৫৬)।",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            )
        )
    )
}
