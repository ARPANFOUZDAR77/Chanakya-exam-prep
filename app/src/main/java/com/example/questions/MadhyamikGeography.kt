package com.example.questions

import com.example.data.Chapter
import com.example.data.PracticeSession
import com.example.data.Question
import com.example.data.Subject

object MadhyamikGeography {

    val subject: Subject = Subject(
        id = "madhyamik_geo",
        name = "Geography & Environment (ভূগোল ও পরিবেশ)",
        examId = "madhyamik",
        subtitle = "All 6 WBBSE Geography Chapters: Exogenetic Processes, Atmosphere, Hydrosphere, Waste Management, India & Maps",
        chapters = listOf(
            Chapter(
                id = "madhyamik_geo_ch1_exo",
                name = "Ch 1: বহির্জাত প্রক্রিয়া ও তাদের দ্বারা সৃষ্ট ভূমিরূপ (Exogenetic Processes)",
                subjectId = "madhyamik_geo",
                description = "Work of Rivers, Glaciers & Wind — Erosional and Depositional Landforms",
                sessions = listOf(
                    PracticeSession(
                        id = "mg_ch1_exo_set1",
                        title = "MCQ Practice Set 01: নদী, হিমবাহ ও বায়ুর কার্য",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_geo",
                        subjectName = "Geography",
                        chapterId = "madhyamik_geo_ch1_exo",
                        chapterName = "Exogenetic Processes",
                        difficulty = "Easy",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1401,
                                text = """Q1. পৃথিবীর বৃহত্তম ব-দ্বীপ (Largest Delta in the World) কোনটি?""",
                                options = listOf(
                                    "গঙ্গা-ব্রহ্মপুত্র ব-দ্বীপ",
                                    "নীলনদ ব-দ্বীপ",
                                    "মিসিসিপি ব-দ্বীপ",
                                    "আমাজন ব-দ্বীপ"
                                ),
                                answerIndex = 0,
                                explanation = "ভারত ও বাংলাদেশে অবস্থিত গঙ্গা-ব্রহ্মপুত্র-মেঘনা নদীর ব-দ্বীপ হলো পৃথিবীর বৃহত্তম ব-দ্বীপ।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1411,
                                text = """Q2. হিমবাহের ক্ষয়কার্যের ফলে পর্বতের চূড়াটি পিরামিডের মতো আকৃতি ধারণ করলে তাকে কী বলে?""",
                                options = listOf(
                                    "পিরামিড চূড়া বা হর্ন (Matterhorn / Pyramidal Peak)",
                                    "ড্রামলিন (Drumlin)",
                                    "বারখান (Barchan)",
                                    "মন্থকূপ (Pothole)"
                                ),
                                answerIndex = 0,
                                explanation = "কয়েকটি করি বা সার্ক পরস্পরের দিকে ক্ষয় পেলে মাঝের পর্বতশৃঙ্গটি পিরামিড চূড়া বা হর্ন গঠন করে (যেমন ম্যাটারহর্ন)।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1412,
                                text = """Q3. মরু অঞ্চলে বায়ুর সঞ্চয়কার্যের ফলে গঠিত অর্ধচন্দ্রাকার বালিয়াড়িকে কী বলা হয়?""",
                                options = listOf(
                                    "বারখান (Barchan)",
                                    "সিফ বালিয়াড়ি (Seif)",
                                    "ইয়ার্দাং (Yardang)",
                                    "গৌর (Gour)"
                                ),
                                answerIndex = 0,
                                explanation = "বায়ুর প্রবাহপথে আড়াআড়িভাবে গড়ে ওঠা অর্ধচন্দ্রাকার বালিয়াড়িকে বারখান বলে।",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_geo_ch2_atm",
                name = "Ch 2: বায়ুমণ্ডল (Atmosphere)",
                subjectId = "madhyamik_geo",
                description = "Composition & Layers of Atmosphere, Heat Budget, Pressure Belts, Planetary Winds, Cyclones & Rainfall",
                sessions = listOf(
                    PracticeSession(
                        id = "mg_ch2_atm_set1",
                        title = "MCQ Practice Set 01: বায়ুমণ্ডলের স্তর, বায়ুচাপ ও বৃষ্টিপাত",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_geo",
                        subjectName = "Geography",
                        chapterId = "madhyamik_geo_ch2_atm",
                        chapterName = "Atmosphere (বায়ুমণ্ডল)",
                        difficulty = "Easy",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1402,
                                text = """Q1. বায়ুমণ্ডলের কোন স্তরে ওজোন গ্যাসের (O₃) ঘনত্ব সবচেয়ে বেশি দেখা যায়?""",
                                options = listOf(
                                    "স্ট্র্যাটোস্ফিয়ার (Stratosphere)",
                                    "ট্রপোস্ফিয়ার (Troposphere)",
                                    "মেসোস্ফিয়ার (Mesosphere)",
                                    "থার্মোস্ফিয়ার (Thermosphere)"
                                ),
                                answerIndex = 0,
                                explanation = "স্ট্র্যাটোস্ফিয়ার স্তরে (২০-৩৫ কিমি উচ্চতায়) ওজোন স্তর সূর্যের ক্ষতিকারক অতিবেগুনি রশ্মি (UV rays) শোষণ করে।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1421,
                                text = """Q2. ট্রপোস্ফিয়ারে প্রতি 1 কিমি (1000 মিটার) উচ্চতা বৃদ্ধিতে বায়ুর উষ্ণতা গড়ে কত হ্রাস পায় (Normal Lapse Rate)?""",
                                options = listOf(
                                    "6.4°C (বা 6.5°C)",
                                    "10°C",
                                    "2.5°C",
                                    "1°C"
                                ),
                                answerIndex = 0,
                                explanation = "ট্রপোস্ফিয়ারে প্রতি 1000 মিটার উচ্চতা বৃদ্ধিতে উষ্ণতা প্রায় 6.4°C হারে কমে, একে স্বাভাবিক উষ্ণতা হ্রাসের হার বলে।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1422,
                                text = """Q3. বায়ুর আপেক্ষিক আর্দ্রতা (Relative Humidity) পরিমাপ করার যন্ত্রের নাম কী?""",
                                options = listOf(
                                    "হাইগ্রোমিটার (Hygrometer)",
                                    "ব্যারোমিটার (Barometer)",
                                    "অ্যানিমোমিটার (Anemometer)",
                                    "রেনগেজ (Rain Gauge)"
                                ),
                                answerIndex = 0,
                                explanation = "হাইগ্রোমিটার যন্ত্রের সাহায্যে বায়ুর আর্দ্রতা এবং অ্যানিমোমিটার দিয়ে বায়ুর গতিবেগ মাপা হয়।",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_geo_ch3_hydro",
                name = "Ch 3: বারিমণ্ডল (Hydrosphere)",
                subjectId = "madhyamik_geo",
                description = "Ocean Currents (Warm & Cold), Grand Banks, Sargasso Sea, High & Low Tides (Neap & Spring Tides)",
                sessions = listOf(
                    PracticeSession(
                        id = "mg_ch3_hydro_set1",
                        title = "MCQ Practice Set 01: সমুদ্রস্রোত ও জোয়ার-ভাটা",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_geo",
                        subjectName = "Geography",
                        chapterId = "madhyamik_geo_ch3_hydro",
                        chapterName = "Hydrosphere (বারিমণ্ডল)",
                        difficulty = "Easy",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1431,
                                text = """Q1. কোনো স্থানে একটি মুখ্য জোয়ার ও পরবর্তী গৌণ জোয়ারের মধ্যে সময়ের ব্যবধান কত?""",
                                options = listOf(
                                    "12 ঘণ্টা 26 মিনিট",
                                    "6 ঘণ্টা 13 মিনিট",
                                    "24 ঘণ্টা 52 মিনিট",
                                    "24 ঘণ্টা"
                                ),
                                answerIndex = 0,
                                explanation = "মুখ্য জোয়ার ও গৌণ জোয়ারের ব্যবধান 12 ঘণ্টা 26 মিনিট এবং জোয়ার ও ভাটার ব্যবধান 6 ঘণ্টা 13 মিনিট।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1432,
                                text = """Q2. উত্তর আটলান্টিক মহাসাগরে কোন দুটি স্রোতের মিলনস্থলে 'গ্র্যান্ড ব্যাংক' মগ্নচড়া ও ঘন কুয়াশা সৃষ্টি হয়?""",
                                options = listOf(
                                    "শীতল ল্যাব্রাডর স্রোত ও উষ্ণ উপসাগরীয় স্রোত (Gulf Stream)",
                                    "হামবোল্ট স্রোত ও নিরক্ষীয় স্রোত",
                                    "বেঙ্গুয়েলা স্রোত ও আগুলহাস স্রোত",
                                    "কুরোশিও ও ক্যালিফোর্নিয়া স্রোত"
                                ),
                                answerIndex = 0,
                                explanation = "শীতল ল্যাব্রাডর স্রোত ও উষ্ণ উপসাগরীয় স্রোতের মিলনে নিউফাউন্ডল্যান্ডের কাছে হিমপ্রাচীর ও গ্র্যান্ড ব্যাংক মগ্নচড়া গড়ে উঠেছে।",
                                difficulty = "Medium"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_geo_ch4_waste",
                name = "Ch 4: বর্জ্য ব্যবস্থাপনা (Waste Management)",
                subjectId = "madhyamik_geo",
                description = "Biodegradable & Non-biodegradable Waste, 4R Principle (Reduce, Reuse, Recycle, Refuse), Composting & Scrubber",
                sessions = listOf(
                    PracticeSession(
                        id = "mg_ch4_waste_set1",
                        title = "MCQ Practice Set 01: বর্জ্য ব্যবস্থাপনা ও 4R নীতি",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_geo",
                        subjectName = "Geography",
                        chapterId = "madhyamik_geo_ch4_waste",
                        chapterName = "Waste Management",
                        difficulty = "Easy",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1441,
                                text = """Q1. কলকারখানার ধোঁয়া ও গ্যাসীয় বর্জ্য শোধনের জন্য কোন যন্ত্রটি ব্যবহৃত হয়?""",
                                options = listOf(
                                    "স্ক্রাবার (Scrubber)",
                                    "ইনসিনারেটর",
                                    "ল্যান্ডফিল",
                                    "হাইগ্রোমিটার"
                                ),
                                answerIndex = 0,
                                explanation = "শিল্পকারখানার চিমনি থেকে নির্গত বিষাক্ত গ্যাস ও ধূলিকণা মুক্ত করতে স্ক্রাবার যন্ত্র ব্যবহার করা হয়।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1442,
                                text = """Q2. কেঁচোর সাহায্যে জৈব বর্জ্য পচিয়ে সার তৈরির পদ্ধতিকে কী বলে?""",
                                options = listOf(
                                    "ভার্মিকম্পোস্টিং (Vermicomposting)",
                                    "ল্যান্ডফিলিং",
                                    "পাইরোলাইসিস",
                                    "ইউট্রোফিকেশন"
                                ),
                                answerIndex = 0,
                                explanation = "কেঁচোর সাহায্যে জৈব ভঙ্গুর বর্জ্যকে হিউমাস সমৃদ্ধ জৈব সারে পরিণত করাকে ভার্মিকম্পোস্টিং বলে।",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_geo_india",
                name = "Ch 5: ভারত — প্রাকৃতিক ও অর্থনৈতিক পরিবেশ (India: Physical & Economic)",
                subjectId = "madhyamik_geo",
                description = "Physiography, Rivers, Climate, Soil, Forest, Agriculture, Iron/Petrochemical/IT Industries & Population",
                sessions = listOf(
                    PracticeSession(
                        id = "mg_india_set1",
                        title = "MCQ Practice Set 01: ভারতের প্রাকৃতিক ও অর্থনৈতিক ভূগোল",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_geo",
                        subjectName = "Geography",
                        chapterId = "madhyamik_geo_india",
                        chapterName = "India: Physical & Economic",
                        difficulty = "Easy",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1403,
                                text = """Q1. দক্ষিণ ভারতের দীর্ঘতম নদী কোনটি, যাকে 'দক্ষিণ ভারতের গঙ্গা' বলা হয়?""",
                                options = listOf(
                                    "গোদাবরী (Godavari)",
                                    "কৃষ্ণা (Krishna)",
                                    "কাবেরী (Kaveri)",
                                    "মহানদী (Mahanadi)"
                                ),
                                answerIndex = 0,
                                explanation = "গোদাবরী নদী দক্ষিণ ভারতের দীর্ঘতম নদী (দৈর্ঘ্য প্রায় ১৪৬৫ কিমি)।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1404,
                                text = """Q2. কার্পাস (তুলা) চাষের জন্য ভারতের কোন মৃত্তিকা সবচেয়ে উপযোগী?""",
                                options = listOf(
                                    "কৃষ্ণ মৃত্তিকা বা রেগুর (Black Cotton Soil)",
                                    "লোহিত মৃত্তিকা (Red Soil)",
                                    "ল্যাটেরাইট মৃত্তিকা (Laterite Soil)",
                                    "পার্বত্য মৃত্তিকা (Mountain Soil)"
                                ),
                                answerIndex = 0,
                                explanation = "দাক্ষিণাত্য মালভূমির ব্যাসল্ট শিলা থেকে সৃষ্ট কৃষ্ণ মৃত্তিকা বা রেগুর মাটির জলধারণ ক্ষমতা বেশি হওয়ায় তুলা চাষের জন্য আদর্শ।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1451,
                                text = """Q3. ভারতের কোন শহরকে 'ভারতের সিলিকন ভ্যালি' (Silicon Valley of India) এবং কোন শহরকে 'দক্ষিণ ভারতের ম্যানচেস্টার' বলা হয়?""",
                                options = listOf(
                                    "সিলিকন ভ্যালি: বেঙ্গালুরু; দক্ষিণ ভারতের ম্যানচেস্টার: কোয়াম্বাটুর",
                                    "সিলিকন ভ্যালি: হায়দ্রাবাদ; দক্ষিণ ভারতের ম্যানচেস্টার: চেন্নাই",
                                    "সিলিকন ভ্যালি: মুম্বাই; দক্ষিণ ভারতের ম্যানচেস্টার: আহমেদাবাদ",
                                    "সিলিকন ভ্যালি: পুনে; দক্ষিণ ভারতের ম্যানচেস্টার: মাদুরাই"
                                ),
                                answerIndex = 0,
                                explanation = "তথ্যপ্রযুক্তি শিল্পের কেন্দ্র বেঙ্গালুরুকে ভারতের সিলিকন ভ্যালি এবং কার্পাস বয়ন কেন্দ্র কোয়াম্বাটুরকে দক্ষিণ ভারতের ম্যানচেস্টার বলে।",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "madhyamik_geo_ch6_satellite",
                name = "Ch 6: উপগ্রহ চিত্র ও ভূ-বৈচিত্র্যসূচক মানচিত্র (Satellite Imagery & Topographical Maps)",
                subjectId = "madhyamik_geo",
                description = "Remote Sensing, Geostationary vs Sun-Synchronous Satellites (IRS), Survey of India Topographical Map Scales & R.F.",
                sessions = listOf(
                    PracticeSession(
                        id = "mg_ch6_sat_set1",
                        title = "MCQ Practice Set 01: উপগ্রহ চিত্র ও টোপোগ্রাফিক্যাল মানচিত্র",
                        examId = "madhyamik",
                        examName = "Madhyamik 2027",
                        subjectId = "madhyamik_geo",
                        subjectName = "Geography",
                        chapterId = "madhyamik_geo_ch6_satellite",
                        chapterName = "Satellite Imagery & Maps",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 1461,
                                text = """Q1. ভারতের মহাকাশ গবেষণা সংস্থা (ISRO) এবং সার্ভে অব ইন্ডিয়া (Survey of India)-এর সদর দপ্তর যথাক্রমে কোথায় অবস্থিত?""",
                                options = listOf(
                                    "ISRO: বেঙ্গালুরু; Survey of India: দেরাদুন",
                                    "ISRO: দেরাদুন; Survey of India: বেঙ্গালুরু",
                                    "ISRO: শ্রীহরিকোটা; Survey of India: নতুন দিল্লি",
                                    "ISRO: মুম্বাই; Survey of India: কলকাতা"
                                ),
                                answerIndex = 0,
                                explanation = "ISRO-এর সদর দপ্তর কর্ণাটকের বেঙ্গালুরুতে এবং Survey of India-এর সদর দপ্তর উত্তরাখণ্ডের দেরাদুনে অবস্থিত।",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 1462,
                                text = """Q2. উপগ্রহ চিত্রে (False Colour Composite - FCC) স্বাভাবিক উদ্ভিদ বা বনভূমিকে কোন রঙে দেখানো হয়?""",
                                options = listOf(
                                    "লাল রঙে (Red)",
                                    "সবুজ রঙে (Green)",
                                    "নীল রঙে (Blue)",
                                    "হলুদ রঙে (Yellow)"
                                ),
                                answerIndex = 0,
                                explanation = "ছদ্ম রঙের উপগ্রহ চিত্রে (FCC) উদ্ভিদের ক্লোরোফিল অবলোহিত রশ্মি প্রতিফলিত করে বলে বনভূমিকে গাঢ় লাল রঙে দেখায়।",
                                difficulty = "Medium"
                            )
                        )
                    )
                )
            )
        )
    )
}
