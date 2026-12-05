package com.example.questions

import com.example.data.Chapter
import com.example.data.PracticeSession
import com.example.data.Question
import com.example.data.Subject

object MadhyamikEnglish {

    val subject = Subject(
        id = "mp_english",
        name = "English — BLISS Textbook (All 8 Lessons) & Grammar (Second Language)",
        examId = "madhyamik",
        subtitle = "Lesson 1: Father's Help, L2: Fable, L3: The Passing Away of Bapu, L4: My Own True Family, L5: Our Runaway Kite, L6: Sea Fever, L7: The Cat, L8: The Snail & WBBSE English Grammar",
        chapters = listOf(
            Chapter(
                id = "mp_eng_l1_l2",
                name = "Lesson 1: Father's Help (R.K. Narayan) & Lesson 2: Fable (Ralph Waldo Emerson)",
                subjectId = "mp_english",
                description = "Swaminathan & Samuel, Letter to Headmaster; The Mountain and the Squirrel (Bun) Poem",
                sessions = listOf(
                    PracticeSession(
                        id = "mp_eng_l1_l2_set1",
                        title = "Madhyamik English Set 01: Father's Help & Fable",
                        examId = "madhyamik",
                        examName = "Madhyamik",
                        subjectId = "mp_english",
                        subjectName = "English (Second Language)",
                        chapterId = "mp_eng_l1_l2",
                        chapterName = "Father's Help & Fable",
                        difficulty = "Easy",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 9201,
                                text = """Q1. In R.K. Narayan's 'Father's Help', what initial excuse did Swaminathan make on Monday morning to avoid going to school?""",
                                options = listOf(
                                    "He shuddered and complained that he had a headache",
                                    "He said he had a high fever",
                                    "He said it was a school holiday",
                                    "He said he had lost his arithmetic book"
                                ),
                                answerIndex = 0,
                                explanation = "Lying in bed on Monday morning, Swami wailed that he had a headache at 9 o'clock so that he could stay home.",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 9202,
                                text = """Q2. According to Swami in 'Father's Help', which teacher was very angry, especially with boys who came in late, and taught Arithmetic in the last period?""",
                                options = listOf(
                                    "Samuel",
                                    "The Headmaster",
                                    "The Peon",
                                    "Mr. Narayanan"
                                ),
                                answerIndex = 0,
                                explanation = "Swami gave an exaggerated account of his teacher Samuel to his father, who then wrote a complaint letter to the Headmaster.",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 9203,
                                text = """Q3. In Ralph Waldo Emerson's poem 'Fable', who called the squirrel 'Little Prig'?""",
                                options = listOf(
                                    "The Mountain",
                                    "The Forest",
                                    "The Poet",
                                    "The Tree"
                                ),
                                answerIndex = 0,
                                explanation = "'The mountain and the squirrel / Had a quarrel; / And the former called the latter 'Little Prig'.'",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 9204,
                                text = """Q4. In 'Fable', what can the squirrel (Bun) do that the big mountain cannot do?""",
                                options = listOf(
                                    "Crack a nut",
                                    "Carry forests on its back",
                                    "Make a very pretty squirrel track",
                                    "Move the earth"
                                ),
                                answerIndex = 0,
                                explanation = "Bun replies to the mountain: 'If I cannot carry forests on my back, / Neither can you crack a nut.'",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "mp_eng_l3_l4",
                name = "Lesson 3: The Passing Away of Bapu (Nayantara Sahgal) & Lesson 4: My Own True Family (Ted Hughes)",
                subjectId = "mp_english",
                description = "Mahatma Gandhi's funeral procession, Birla House & immersion of ashes; The boy in the oakwood & ecological promise",
                sessions = listOf(
                    PracticeSession(
                        id = "mp_eng_l3_l4_set1",
                        title = "Madhyamik English Set 02: Passing Away of Bapu & My Own True Family",
                        examId = "madhyamik",
                        examName = "Madhyamik",
                        subjectId = "mp_english",
                        subjectName = "English (Second Language)",
                        chapterId = "mp_eng_l3_l4",
                        chapterName = "Lessons 3 & 4",
                        difficulty = "Easy",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 9205,
                                text = """Q1. In Nayantara Sahgal's 'The Passing Away of Bapu', when and where was Gandhiji shot on his way to a prayer meeting?""",
                                options = listOf(
                                    "On the evening of 30th January 1948 at Birla House",
                                    "On 15th August 1947 at Red Fort",
                                    "On 2nd October 1948 at Sabarmati Ashram",
                                    "At Allahabad confluence"
                                ),
                                answerIndex = 0,
                                explanation = "The author was having tea at home on the evening of 30th January 1948 when she was called to Birla House by an urgent telephone call.",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 9206,
                                text = """Q2. How were Gandhiji's ashes taken to Allahabad for immersion in the Ganges?""",
                                options = listOf(
                                    "In a special train decked with flowers, amid bhajans",
                                    "By a military aircraft",
                                    "In a royal motorcade",
                                    "By boat from Delhi"
                                ),
                                answerIndex = 0,
                                explanation = "Some days after the funeral, a special train decked with flowers took Gandhiji's ashes to Allahabad where people sang bhajans.",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 9207,
                                text = """Q3. In Ted Hughes' poem 'My Own True Family', what was the poet looking for when he crept into an oakwood?""",
                                options = listOf(
                                    "A stag",
                                    "An old woman's bag",
                                    "Firewood",
                                    "A lost bird"
                                ),
                                answerIndex = 0,
                                explanation = "'Once I crept in an oakwood — I was looking for a stag. / I met an old woman there — all knobbly stick and rag.'",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 9208,
                                text = """Q4. In 'My Own True Family', what promise do the oak-trees demand from the poet whenever he sees an oak-tree felled?""",
                                options = listOf(
                                    "Swear now you will plant two oak-trees",
                                    "Swear you will never enter the forest",
                                    "Swear you will chop down the woodcutter",
                                    "Swear you will build a house"
                                ),
                                answerIndex = 0,
                                explanation = "The oak-trees say: 'Whenever you see an oak-tree felled, swear now you will plant two.' When the boy came out of the oakwood, his heart was that of a tree.",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "mp_eng_l5_l6",
                name = "Lesson 5: Our Runaway Kite (L.M. Montgomery) & Lesson 6: Sea Fever (John Masefield)",
                subjectId = "mp_english",
                description = "Big Half Moon Island, Philippa, Claude & Aunt Esther's letter on the kite; The call of the running tide & gypsy life",
                sessions = listOf(
                    PracticeSession(
                        id = "mp_eng_l5_l6_set1",
                        title = "Madhyamik English Set 03: Our Runaway Kite & Sea Fever",
                        examId = "madhyamik",
                        examName = "Madhyamik",
                        subjectId = "mp_english",
                        subjectName = "English (Second Language)",
                        chapterId = "mp_eng_l5_l6",
                        chapterName = "Lessons 5 & 6",
                        difficulty = "Easy",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 9209,
                                text = """Q1. In Lucy Maud Montgomery's 'Our Runaway Kite', what was the occupation of the narrator's father on the Big Half Moon Island?""",
                                options = listOf(
                                    "He was the keeper of the Big Half Moon lighthouse",
                                    "He was a ship captain",
                                    "He was a postmaster on the mainland",
                                    "He was a fisherman"
                                ),
                                answerIndex = 0,
                                explanation = "The narrator (Philippa), her brother Claude, and their father lived on the Big Half Moon Island because their father was the lighthouse keeper.",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 9210,
                                text = """Q2. With what did Philippa and Claude patch their torn big red-paper kite before it sailed away to the mainland?""",
                                options = listOf(
                                    "An old letter found in the bookcase (written by Aunt Esther to their father)",
                                    "A newspaper sheet",
                                    "A piece of white cloth",
                                    "Tinsel stars only"
                                ),
                                answerIndex = 0,
                                explanation = "They patched the hole in the kite using an old letter, which turned out to be the very letter Aunt Esther had written to her brother years ago, reuniting the family with Aunt Esther, Dick, and Mimi.",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 9211,
                                text = """Q3. In John Masefield's poem 'Sea Fever', what does the poet ask for to steer his tall ship by?""",
                                options = listOf(
                                    "A star to steer her by",
                                    "A compass and a map",
                                    "A lighthouse beacon",
                                    "The morning sun"
                                ),
                                answerIndex = 0,
                                explanation = "'I must go down to the seas again, to thelonely sea and the sky, / And all I ask is a tall ship and a star to steer her by.'",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 9212,
                                text = """Q4. In 'Sea Fever', the poet compares his desired sea voyage to the way of the whale and the gull, and to what kind of life?""",
                                options = listOf(
                                    "The vagrant gypsy life",
                                    "The quiet village life",
                                    "The royal palace life",
                                    "The soldier's disciplined life"
                                ),
                                answerIndex = 0,
                                explanation = "'I must go down to the seas again, to the vagrant gypsy life, / To the gull's way and the whale's way where the wind's like a whetted knife.'",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "mp_eng_l7_l8",
                name = "Lesson 7: The Cat (Andrew Barton Paterson) & Lesson 8: The Snail (William Cowper)",
                subjectId = "mp_english",
                description = "The dual character of the domestic cat at tea-time vs dusk; The self-sufficient life of the snail",
                sessions = listOf(
                    PracticeSession(
                        id = "mp_eng_l7_l8_set1",
                        title = "Madhyamik English Set 04: The Cat & The Snail",
                        examId = "madhyamik",
                        examName = "Madhyamik",
                        subjectId = "mp_english",
                        subjectName = "English (Second Language)",
                        chapterId = "mp_eng_l7_l8",
                        chapterName = "Lessons 7 & 8",
                        difficulty = "Easy",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 9213,
                                text = """Q1. According to Andrew Barton Paterson in 'The Cat', when does the cat's true character as a grim fighter and athlete appear?""",
                                options = listOf(
                                    "In the evening, as the shades of evening fall and the cat goes out into the backyard",
                                    "At noon while sleeping by the fire",
                                    "In the morning when milk is served",
                                    "Only during winter"
                                ),
                                answerIndex = 0,
                                explanation = "Watch him as the shades of evening fall — you can see the cat as he really is: a grim fighter, an acrobat, and a hunter prowling across the suburban backyards.",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 9214,
                                text = """Q2. In 'The Cat', how does the cat behave towards a guest at the family tea-table who is likely to have fish?""",
                                options = listOf(
                                    "He becomes particularly civil to the guest, purrs, rubs against his leg, and gently rakes him if ignored",
                                    "He runs away from the room",
                                    "He attacks the guest fiercely",
                                    "He goes to sleep under the sofa"
                                ),
                                answerIndex = 0,
                                explanation = "The cat is particularly civil to the guest at the family tea-table, gently sticking his claw into the guest's leg to remind him to share a bit of fish.",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 9215,
                                text = """Q3. In William Cowper's poem 'The Snail', what does the snail do at the slightest touch to its horns or when danger is imminent?""",
                                options = listOf(
                                    "He shrinks into his house (shell) with much displeasure",
                                    "He attacks with his horns",
                                    "He climbs higher up the tree",
                                    "He cries aloud for help"
                                ),
                                answerIndex = 0,
                                explanation = "'Give but his horns the slightest touch, / His self-collecting pow'r is such, / He shrinks into his house with much / Displeasure.'",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 9216,
                                text = """Q4. In 'The Snail', how does the snail live in his house and what is his greatest treasure?""",
                                options = listOf(
                                    "He dwells alone; well-satisfied to be his own whole treasure",
                                    "He lives in a large colony of snails",
                                    "He guards gold and jewels",
                                    "He depends on birds for food"
                                ),
                                answerIndex = 0,
                                explanation = "'Where'er he dwells, he dwells alone, / Except himself has chatells none, / Well satisfied to be his own / Whole treasure.'",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "mp_eng_grammar",
                name = "English Grammar & Vocabulary: Voice, Narration, Phrasal Verbs, Joining, Clauses & Prepositions",
                subjectId = "mp_english",
                description = "Complete WBBSE Grammar: Proper Verb Forms, Articles & Prepositions, Group/Phrasal Verbs, Voice Change, Narration & Transformation of Sentences",
                sessions = listOf(
                    PracticeSession(
                        id = "mp_eng_grammar_set1",
                        title = "Madhyamik English Set 05: Grammar & Phrasal Verbs",
                        examId = "madhyamik",
                        examName = "Madhyamik",
                        subjectId = "mp_english",
                        subjectName = "English (Second Language)",
                        chapterId = "mp_eng_grammar",
                        chapterName = "English Grammar & Phrasal Verbs",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 9217,
                                text = """Q1. Replace the underlined verb with the correct Phrasal Verb:
"The patient will recover soon." """,
                                options = listOf(
                                    "come round",
                                    "give in",
                                    "tell upon",
                                    "call off"
                                ),
                                answerIndex = 0,
                                explanation = "'Come round' means to recover from illness. ('Call off' = cancel, 'give in' = surrender, 'tell upon' = affect adversely).",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 9218,
                                text = """Q2. Change the voice of the sentence:
"Who taught you English?" """,
                                options = listOf(
                                    "By whom were you taught English? (or By whom was English taught to you?)",
                                    "Who was taught English by you?",
                                    "Whom were you taught English?",
                                    "By who you were taught English?"
                                ),
                                answerIndex = 0,
                                explanation = "An interrogative sentence beginning with 'Who' in Past Indefinite Tense changes to 'By whom were you + V3...' in the passive voice.",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 9219,
                                text = """Q3. Change into Indirect Speech (Narration Change):
The teacher said to the students, "The Earth moves round the Sun." """,
                                options = listOf(
                                    "The teacher told the students that the Earth moves round the Sun.",
                                    "The teacher told the students that the Earth moved round the Sun.",
                                    "The teacher asked the students if the Earth moves round the Sun.",
                                    "The teacher ordered the students that the Earth moves round the Sun."
                                ),
                                answerIndex = 0,
                                explanation = "Since 'The Earth moves round the Sun' is a universal truth, the tense of the reported speech remains unchanged (Present Indefinite) even though the reporting verb is in the past tense.",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 9220,
                                text = """Q4. Transform the sentence using 'so...that' (Negative):
"The old man is too weak to walk." """,
                                options = listOf(
                                    "The old man is so weak that he cannot walk.",
                                    "The old man is so weak that he could not walk.",
                                    "The old man is very weak to walk.",
                                    "The old man was so weak that he cannot walk."
                                ),
                                answerIndex = 0,
                                explanation = "'Too + adjective + to + verb' in present tense transforms into 'so + adjective + that + subject + cannot + verb'.",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            )
        )
    )
}
