package com.example.questions

import com.example.data.Chapter
import com.example.data.PracticeSession
import com.example.data.Question
import com.example.data.Subject

object AllExamsRepository {

    // 2. HIGHER SECONDARY (CLASS 11–12): Physics, Chemistry, Mathematics, Biology
    val hsSubjects: List<Subject> = listOf(
        Subject(
            id = "hs_phys",
            name = "HS Physics (Class 11–12)",
            examId = "hs",
            subtitle = "All 6 Units: Mechanics, Gravitation & Thermodynamics, Electrostatics & Current, Magnetism & AC, Optics, Modern Physics & Electronics",
            chapters = listOf(
                Chapter(
                    id = "hs_phys_mech",
                    name = "Unit 1 (Class 11): Kinematics, Laws of Motion, Work-Energy & Rotational Motion",
                    subjectId = "hs_phys",
                    description = "Units & Dimensions, Vectors, Newton's Laws, Collisions & Moment of Inertia",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_p_mech_set1",
                            title = "HS Physics Set 01: Mechanics & Rotation",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_phys",
                            subjectName = "HS Physics",
                            chapterId = "hs_phys_mech",
                            chapterName = "Mechanics & Rotational Motion",
                            difficulty = "Medium",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 3021,
                                    text = """Q1. কোনো বস্তুর রৈখিক ভরবেগ (Linear Momentum, p) যদি 50% বৃদ্ধি পায়, তবে তার গতিশক্তি (Kinetic Energy, K = p² / 2m) শতকরা কত বৃদ্ধি পাবে?""",
                                    options = listOf(
                                        "125%",
                                        "100%",
                                        "50%",
                                        "225%"
                                    ),
                                    answerIndex = 0,
                                    explanation = "ভরবেগ 50% বাড়লে নতুন ভরবেগ p' = 1.5p। নতুন গতিশক্তি K' = (1.5)² K = 2.25 K। সুতরাং গতিশক্তি বৃদ্ধি = (2.25 - 1) × 100% = 125%।",
                                    difficulty = "Medium"
                                ),
                                Question(
                                    id = 3022,
                                    text = """Q2. বাহ্যিক টর্ক (External Torque) শূন্য হলে কোনো ঘূর্ণায়মান বস্তুর কোন ভৌত রাশিটি সংরক্ষিত থাকে?""",
                                    options = listOf(
                                        "কৌণিক ভরবেগ (Angular Momentum, L = Iω)",
                                        "রৈখিক ভরবেগ",
                                        "জড়তা ভ্রামক",
                                        "কৌণিক ত্বরণ"
                                    ),
                                    answerIndex = 0,
                                    explanation = "যেহেতু τ = dL/dt, তাই বাহ্যিক টর্ক τ = 0 হলে কৌণিক ভরবেগ L = Iω ধ্রুবক বা সংরক্ষিত থাকে।",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "hs_phys_thermo_waves",
                    name = "Unit 2 (Class 11): Gravitation, Bulk Matter, Thermodynamics, KTG & Waves",
                    subjectId = "hs_phys",
                    description = "Kepler's Laws, Surface Tension, First & Second Laws of Thermodynamics, SHM & Doppler Effect",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_p_thermo_set1",
                            title = "HS Physics Set 01: Gravitation, Thermodynamics & SHM",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_phys",
                            subjectName = "HS Physics",
                            chapterId = "hs_phys_thermo_waves",
                            chapterName = "Thermodynamics & Waves",
                            difficulty = "Medium",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 3023,
                                    text = """Q1. পৃথিবীপৃষ্ঠ থেকে মুক্তিবেগের (Escape Velocity, v_e) মান প্রায় কত?""",
                                    options = listOf(
                                        "11.2 km/s",
                                        "7.9 km/s",
                                        "9.8 km/s",
                                        "2.4 km/s"
                                    ),
                                    answerIndex = 0,
                                    explanation = "v_e = √(2gR) ≈ 11.2 km/s।",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 3024,
                                    text = """Q2. মেয়ারের সূত্র (Mayer's Relation) অনুযায়ী আদর্শ গ্যাসের মোলার আপেক্ষিক তাপদ্বয়ের (C_p ও C_v) সম্পর্ক কী?""",
                                    options = listOf(
                                        "C_p - C_v = R",
                                        "C_p + C_v = R",
                                        "C_p / C_v = R",
                                        "C_v - C_p = R"
                                    ),
                                    answerIndex = 0,
                                    explanation = "1 মোল আদর্শ গ্যাসের ক্ষেত্রে স্থির চাপে ও স্থির আয়তনে মোলার আপেক্ষিক তাপের অন্তর C_p - C_v = R।",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "hs_phys_electro",
                    name = "Unit 3 (Class 12): Electrostatics, Capacitance & Current Electricity",
                    subjectId = "hs_phys",
                    description = "Coulomb's Law, Gauss's Theorem, Capacitors, Kirchhoff's Laws & Potentiometer",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_p_set1",
                            title = "HS Board Practice Set 01: Electrostatics & Current",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_phys",
                            subjectName = "HS Physics",
                            chapterId = "hs_phys_electro",
                            chapterName = "Electrostatics & Current",
                            difficulty = "Medium",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 3001,
                                    text = """Q1. শূন্যস্থানে তড়িৎভেদ্যতা (Permittivity of Free Space, ε₀)-এর SI একক কোনটি?
(What is the SI unit of ε₀?)""",
                                    options = listOf(
                                        "C² · N⁻¹ · m⁻²",
                                        "N · m² · C⁻²",
                                        "C · N⁻¹ · m⁻¹",
                                        "V · m"
                                    ),
                                    answerIndex = 0,
                                    explanation = "কুলম্বের সূত্র F = (1 / 4πε₀) (q₁q₂ / r²) থেকে পাওয়া যায় ε₀-এর একক C² · N⁻¹ · m⁻² (বা Farad/meter)।",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 3002,
                                    text = """Q2. কারশফের প্রথম সূত্রটি (Kirchhoff's Current Law - KCL) কোন ভৌত রাশির সংরক্ষণ সূত্র মেনে চলে?""",
                                    options = listOf(
                                        "তড়িৎ আধানের সংরক্ষণ (Conservation of Electric Charge)",
                                        "শক্তির সংরক্ষণ (Conservation of Energy)",
                                        "ভরবেগের সংরক্ষণ (Conservation of Momentum)",
                                        "কৌণিক ভরবেগের সংরক্ষণ"
                                    ),
                                    answerIndex = 0,
                                    explanation = "KCL তড়িৎ আধানের সংরক্ষণ নীতি এবং দ্বিতীয় সূত্র (KVL) শক্তির সংরক্ষণ নীতির ওপর প্রতিষ্ঠিত।",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 3003,
                                    text = """Q3. একটি সুষম তড়িৎক্ষেত্রে E-এর মধ্যে p দ্বিমেরু ভ্রামকবিশিষ্ট তড়িৎ দ্বিমেরুর ওপর ক্রিয়াশীল সর্বাধিক টর্কের (Torque) মান কত?""",
                                    options = listOf(
                                        "pE",
                                        "p / E",
                                        "Zero",
                                        "pE / 2"
                                    ),
                                    answerIndex = 0,
                                    explanation = "টর্ক τ = pE sin θ। যখন θ = 90°, তখন sin 90° = 1 এবং সর্বাধিক টর্ক τ_max = pE।",
                                    difficulty = "Medium"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "hs_phys_mag_ac",
                    name = "Unit 4 (Class 12): Magnetic Effects of Current, EMI & Alternating Current (AC)",
                    subjectId = "hs_phys",
                    description = "Biot-Savart Law, Moving Coil Galvanometer, Faraday's Laws, LCR Circuits & Transformers",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_p_mag_set1",
                            title = "HS Physics Set 01: Magnetism, EMI & AC",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_phys",
                            subjectName = "HS Physics",
                            chapterId = "hs_phys_mag_ac",
                            chapterName = "Magnetism, EMI & AC",
                            difficulty = "Medium",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 3025,
                                    text = """Q1. একটি গ্যালভানোমিটারকে অ্যামমিটারে (Ammeter) এবং ভোল্টমিটারে (Voltmeter) রূপান্তরিত করতে কী যুক্ত করা হয়?""",
                                    options = listOf(
                                        "অ্যামমিটারে: সমান্তরালে নিম্ন রোধ (Shunt); ভোল্টমিটারে: শ্রেণিতে উচ্চ রোধ",
                                        "অ্যামমিটারে: শ্রেণিতে উচ্চ রোধ; ভোল্টমিটারে: সমান্তরালে নিম্ন রোধ",
                                        "উভয় ক্ষেত্রেই সমান্তরালে উচ্চ রোধ",
                                        "উভয় ক্ষেত্রেই শ্রেণিতে নিম্ন রোধ"
                                    ),
                                    answerIndex = 0,
                                    explanation = "গ্যালভানোমিটারের সমান্তরালে ক্ষুদ্র রোধ (শান্ট) যুক্ত করলে অ্যামমিটার এবং শ্রেণিতে উচ্চ রোধ যুক্ত করলে ভোল্টমিটার পাওয়া যায়।",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 3026,
                                    text = """Q2. পরিবর্তী প্রবাহের (AC) শীর্ষ মান (I₀) এবং কার্যকর বা RMS মানের (I_rms) সম্পর্ক কী?""",
                                    options = listOf(
                                        "I_rms = I₀ / √2  (≈ 0.707 I₀)",
                                        "I_rms = √2 I₀",
                                        "I_rms = 2 I₀ / π",
                                        "I_rms = I₀ / 2"
                                    ),
                                    answerIndex = 0,
                                    explanation = "পরিবর্তী প্রবাহের RMS মান শীর্ষ মানের 1/√2 গুণ (বা 70.7%) হয়।",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "hs_phys_optics",
                    name = "Unit 5 (Class 12): Ray Optics, Wave Optics & Electromagnetic Waves",
                    subjectId = "hs_phys",
                    description = "Total Internal Reflection, Lens Maker's Formula, Microscopes/Telescopes, Huygens Principle, YDSE & Polarization",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_p_optics_set1",
                            title = "HS Physics Set 01: Ray & Wave Optics",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_phys",
                            subjectName = "HS Physics",
                            chapterId = "hs_phys_optics",
                            chapterName = "Ray & Wave Optics",
                            difficulty = "Medium",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 3027,
                                    text = """Q1. অপটিক্যাল ফাইবার (Optical Fibre) আলোর কোন ধর্মের ওপর ভিত্তি করে কাজ করে?""",
                                    options = listOf(
                                        "আলোর অভ্যন্তরীণ পূর্ণ প্রতিফলন (Total Internal Reflection - TIR)",
                                        "আলোর ব্যতিচার (Interference)",
                                        "আলোর সমবর্তন (Polarization)",
                                        "আলোর বিচ্ছুরণ (Dispersion)"
                                    ),
                                    answerIndex = 0,
                                    explanation = "অপটিক্যাল ফাইবারে আলোকরশ্মি ক্রমাগত অভ্যন্তরীণ পূর্ণ প্রতিফলনের মাধ্যমে শক্তি ক্ষয় ছাড়াই দীর্ঘ পথ অতিক্রম করে।",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 3028,
                                    text = """Q2. নিচের কোন ঘটনাটি প্রমাণ করে যে আলোকতরঙ্গ একটি তির্যক তরঙ্গ (Transverse Wave)?""",
                                    options = listOf(
                                        "আলোর সমবর্তন (Polarization of Light)",
                                        "আলোর প্রতিসরণ",
                                        "আলোর ব্যতিচার",
                                        "আলোর অপবর্তন"
                                    ),
                                    answerIndex = 0,
                                    explanation = "কেবলমাত্র তির্যক তরঙ্গেরই সমবর্তন (Polarization) ঘটে; শব্দতরঙ্গ অনুদৈর্ঘ্য হওয়ায় তার সমবর্তন ঘটে না।",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "hs_phys_modern_semi",
                    name = "Unit 6 (Class 12): Dual Nature, Atoms & Nuclei, Semiconductors & Logic Gates",
                    subjectId = "hs_phys",
                    description = "Einstein's Photoelectric Equation, Bohr's Theory, Radioactivity, p-n Junction Diode, Zener Diode & Logic Gates",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_p_modern_set1",
                            title = "HS Physics Set 01: Modern Physics & Semiconductors",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_phys",
                            subjectName = "HS Physics",
                            chapterId = "hs_phys_modern_semi",
                            chapterName = "Modern Physics & Electronics",
                            difficulty = "Medium",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 3004,
                                    text = """Q1. কোনো পরিবাহীর উষ্ণতা বৃদ্ধি করলে তার রোধাঙ্ক (Resistivity) বৃদ্ধি পায়, কিন্তু অর্ধপরিবাহীর (Semiconductor) ক্ষেত্রে কী ঘটে?""",
                                    options = listOf(
                                        "রোধাঙ্ক হ্রাস পায় (Resistivity decreases)",
                                        "রোধাঙ্ক অপরিবর্তিত থাকে",
                                        "রোধাঙ্ক দ্বিগুণ হয়",
                                        "রোধাঙ্ক অসীম হয়"
                                    ),
                                    answerIndex = 0,
                                    explanation = "অর্ধপরিবাহীর রোধের উষ্ণতা গুণাঙ্ক ঋণাত্মক (Negative Temperature Coefficient), তাই উষ্ণতা বাড়লে মুক্ত আধান বাহকের সংখ্যা বাড়ে ও রোধাঙ্ক কমে।",
                                    difficulty = "Medium"
                                ),
                                Question(
                                    id = 3029,
                                    text = """Q2. n-টাইপ এবং p-টাইপ অর্ধপরিবাহীতে সংখ্যাগুরু আধান বাহক (Majority Charge Carriers) যথাক্রমে কোনগুলি?""",
                                    options = listOf(
                                        "n-টাইপে: মুক্ত ইলেকট্রন (Electrons); p-টাইপে: হোল (Holes)",
                                        "n-টাইপে: হোল; p-টাইপে: ইলেকট্রন",
                                        "উভয় ক্ষেত্রেই প্রোটন",
                                        "উভয় ক্ষেত্রেই মুক্ত ইলেকট্রন"
                                    ),
                                    answerIndex = 0,
                                    explanation = "পঞ্চযোজী অশুদ্ধি মেশানো n-টাইপ অর্ধপরিবাহীতে ইলেকট্রন এবং ত্রিযোজী অশুদ্ধি মেশানো p-টাইপ অর্ধপরিবাহীতে হোল হলো সংখ্যাগুরু আধান বাহক।",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                )
            )
        ),
        Subject(
            id = "hs_chem",
            name = "HS Chemistry (Class 11–12)",
            examId = "hs",
            subtitle = "All 4 Units: Physical Chemistry (Class 11 & 12), Inorganic Chemistry, Organic Chemistry & Biomolecules",
            chapters = listOf(
                Chapter(
                    id = "hs_chem_phys",
                    name = "Unit 1: Physical Chemistry — Atomic Structure, Thermodynamics, Solutions, Electrochemistry & Kinetics",
                    subjectId = "hs_chem",
                    description = "Mole Concept, Quantum Numbers, Equilibrium, Colligative Properties, Nernst Equation & Rate Laws",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_c_phys_set1",
                            title = "HS Chemistry Set 01: Physical Chemistry",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_chem",
                            subjectName = "HS Chemistry",
                            chapterId = "hs_chem_phys",
                            chapterName = "Physical Chemistry",
                            difficulty = "Medium",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 3101,
                                    text = """Q1. কোনো দ্রবণের সংখ্যাগত ধর্ম (Colligative Property) নিচের কোনটির ওপর নির্ভর করে?""",
                                    options = listOf(
                                        "দ্রাবের কণার সংখ্যার ওপর (দ্রাবের প্রকৃতির ওপর নয়)",
                                        "কেবল দ্রাবের রাসায়নিক প্রকৃতির ওপর",
                                        "কেবল দ্রাবকের রঙের ওপর",
                                        "পাত্রের আয়তনের ওপর"
                                    ),
                                    answerIndex = 0,
                                    explanation = "বাষ্পচাপের আপেক্ষিক অবনমন, স্ফুটনাঙ্কের উন্নয়ন, হিমাঙ্কের অবনমন ও অভিস্রবণ চাপ কেবল দ্রাবের কণার সংখ্যার ওপর নির্ভর করে।",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 3102,
                                    text = """Q2. শূন্য ক্রম বিক্রিয়ার (Zero-Order Reaction) হার ধ্রুবক k-এর একক কী?""",
                                    options = listOf(
                                        "mol · L⁻¹ · s⁻¹",
                                        "s⁻¹",
                                        "L · mol⁻¹ · s⁻¹",
                                        "mol² · L⁻² · s⁻¹"
                                    ),
                                    answerIndex = 0,
                                    explanation = "শূন্য ক্রম বিক্রিয়ার হার = k [A]⁰ = k, তাই হার ধ্রুবকের একক এবং বিক্রিয়ার হারের একক একই (mol·L⁻¹·s⁻¹)।",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "hs_chem_inorg",
                    name = "Unit 2: Inorganic Chemistry — Chemical Bonding, p-Block, d & f-Block & Coordination Compounds",
                    subjectId = "hs_chem",
                    description = "VSEPR, Hybridization, Group 15-18 Elements, Transition Metals & Coordination Chemistry",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_c_inorg_set1",
                            title = "HS Chemistry Set 01: Inorganic & Coordination",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_chem",
                            subjectName = "HS Chemistry",
                            chapterId = "hs_chem_inorg",
                            chapterName = "Inorganic Chemistry",
                            difficulty = "Medium",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 3103,
                                    text = """Q1. হ্যালোজেন অ্যাসিডগুলির (HF, HCl, HBr, HI) আম্লিক তীব্রতার (Acidic Strength) সঠিক ক্রম কোনটি?""",
                                    options = listOf(
                                        "HF < HCl < HBr < HI",
                                        "HI < HBr < HCl < HF",
                                        "HCl > HF > HBr > HI",
                                        "সবকটির সমান"
                                    ),
                                    answerIndex = 0,
                                    explanation = "H-I বন্ধন দৈর্ঘ্য সবচেয়ে বেশি হওয়ায় বন্ধন বিয়োজন শক্তি সবচেয়ে কম, তাই HI সহজেই H⁺ ত্যাগ করে এবং তীব্রতম অ্যাসিড হয়।",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 3104,
                                    text = """Q2. K₄[Fe(CN)₆] জটিল যৌগে কেন্দ্রীয় পরমাণু Fe-এর জারণ সংখ্যা (Oxidation State) কত?""",
                                    options = listOf(
                                        "+2",
                                        "+3",
                                        "+4",
                                        "+6"
                                    ),
                                    answerIndex = 0,
                                    explanation = "4(+1) + x + 6(-1) = 0 ⇒ x - 2 = 0 ⇒ x = +2।",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "hs_chem_org",
                    name = "Unit 3: Organic Chemistry — GOC, Hydrocarbons, Haloalkanes, Alcohols, Carbonyls & Amines",
                    subjectId = "hs_chem",
                    description = "Reaction Mechanisms, Named Reactions (Aldol, Cannizzaro, Hoffmann Bromamide, Sandmeyer) & Distinction Tests",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_c_org_set1",
                            title = "HS Chemistry Set 01: Organic Chemistry & Named Reactions",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_chem",
                            subjectName = "HS Chemistry",
                            chapterId = "hs_chem_org",
                            chapterName = "Organic Chemistry",
                            difficulty = "Medium",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 3105,
                                    text = """Q1. নিচের কোন অ্যালডিহাইডটি ক্যানিজারো বিক্রিয়া (Cannizzaro Reaction) প্রদর্শন করে?""",
                                    options = listOf(
                                        "ফরম্যালডিহাইড (HCHO) ও বেনজ্যালডিহাইড (C₆H₅CHO) [যাদের α-H নেই]",
                                        "অ্যাসিট্যালডিহাইড (CH₃CHO)",
                                        "প্রোপান্যাল (CH₃CH₂CHO)",
                                        "অ্যাসিটোন"
                                    ),
                                    answerIndex = 0,
                                    explanation = "যেসব অ্যালডিহাইডে আলফা-হাইড্রোজেন (α-H) পরমাণু নেই (যেমন HCHO, C₆H₅CHO), তারা গাঢ় ক্ষারের উপস্থিতিতে ক্যানিজারো বিক্রিয়া দেয়।",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 3106,
                                    text = """Q2. অ্যামাইড (R-CONH₂) থেকে এক কার্বন কম বিশিষ্ট প্রাইমারি অ্যামিন (R-NH₂) প্রস্তুতির জন্য Br₂ / KOH ব্যবহারের বিক্রিয়াটিকে কী বলে?""",
                                    options = listOf(
                                        "হফম্যান ব্রোমামাইড অবনমন বিক্রিয়া (Hoffmann Bromamide Degradation)",
                                        "কার্বিলঅ্যামিন বিক্রিয়া",
                                        "স্যান্ডমেয়ার বিক্রিয়া",
                                        "উর্জ বিক্রিয়া"
                                    ),
                                    answerIndex = 0,
                                    explanation = "R-CONH₂ + Br₂ + 4KOH → R-NH₂ + K₂CO₃ + 2KBr + 2H₂O হলো হফম্যান ব্রোমামাইড বিক্রিয়া।",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "hs_chem_bio",
                    name = "Unit 4: Biomolecules, Polymers & Practical Chemistry",
                    subjectId = "hs_chem",
                    description = "Carbohydrates, Amino Acids, Proteins, Vitamins, DNA/RNA & Functional Group Tests",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_c_bio_set1",
                            title = "HS Chemistry Set 01: Biomolecules",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_chem",
                            subjectName = "HS Chemistry",
                            chapterId = "hs_chem_bio",
                            chapterName = "Biomolecules",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 3107,
                                    text = """Q1. গ্লুকোজকে ব্রোমিন জলের (Br₂ / H₂O) সাহায্যে মৃদু জারিত করলে কী উৎপন্ন হয়?""",
                                    options = listOf(
                                        "গ্লুকোনিক অ্যাসিড (Gluconic Acid)",
                                        "স্যাকারিক অ্যাসিড",
                                        "সরবিটল",
                                        "এন-হেক্সেন"
                                    ),
                                    answerIndex = 0,
                                    explanation = "মৃদু জারক ব্রোমিন জল গ্লুকোজের -CHO মূলককে জারিত করে -COOH মূলকে পরিণত করে ও গ্লুকোনিক অ্যাসিড উৎপন্ন করে।",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                )
            )
        ),
        Subject(
            id = "hs_math",
            name = "HS Mathematics (Class 11–12)",
            examId = "hs",
            subtitle = "All 5 Units: Sets/Relations/Functions, Algebra (Matrices/Complex), Coordinate Geometry, Calculus (Diff/Int/ODE) & Vectors/3D/Probability",
            chapters = listOf(
                Chapter(
                    id = "hs_math_rel_func",
                    name = "Unit 1: Sets, Relations, Functions & Inverse Trigonometric Functions",
                    subjectId = "hs_math",
                    description = "Equivalence Relations, Bijective Functions, Domain/Range & Principal Values of ITF",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_m_rel_set1",
                            title = "HS Math Set 01: Relations, Functions & ITF",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_math",
                            subjectName = "HS Mathematics",
                            chapterId = "hs_math_rel_func",
                            chapterName = "Relations & Functions",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 3014,
                                    text = """Q1. যদি কোনো সেট A-তে 3 টি পদ থাকে, তবে A সেটের ওপর মোট কয়টি স্বসম সম্বন্ধ (Reflexive Relations) সংজ্ঞাত করা যায়?""",
                                    options = listOf(
                                        "2⁶ = 64 টি",
                                        "2⁹ = 512 টি",
                                        "2³ = 8 টি",
                                        "9 টি"
                                    ),
                                    answerIndex = 0,
                                    explanation = "n সংখ্যক পদবিশিষ্ট সেটের ওপর স্বসম সম্বন্ধের সংখ্যা = 2^(n² - n)। এখানে n = 3, তাই 2^(9 - 3) = 2⁶ = 64 টি।",
                                    difficulty = "Medium"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "hs_math_alg",
                    name = "Unit 2: Algebra — Complex Numbers, P&C, Binomial, Matrices & Determinants",
                    subjectId = "hs_math",
                    description = "Argand Plane, AP/GP, Matrix Multiplication, Adjoint, Inverse & Cramer's Rule",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_m_alg_set1",
                            title = "HS Math Set 01: Matrices & Determinants",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_math",
                            subjectName = "HS Mathematics",
                            chapterId = "hs_math_alg",
                            chapterName = "Algebra & Matrices",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 3015,
                                    text = """Q1. একটি বর্গ ম্যাট্রিক্স A-কে প্রতিসম (Symmetric) ও বিপ্রতিসম (Skew-Symmetric) বলা হয় যখন যথাক্রমে:""",
                                    options = listOf(
                                        "প্রতিসম: Aᵀ = A; বিপ্রতিসম: Aᵀ = -A",
                                        "প্রতিসম: Aᵀ = -A; বিপ্রতিসম: Aᵀ = A",
                                        "A² = I",
                                        "|A| = 0"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Aᵀ = A হলে A প্রতিসম ম্যাট্রিক্স এবং Aᵀ = -A হলে A বিপ্রতিসম ম্যাট্রিক্স (যার মুখ্য কর্ণের প্রতিটি পদ শূন্য)।",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "hs_math_calc",
                    name = "Unit 3: Calculus — Limits, Continuity, Differentiation, Integration & Differential Equations",
                    subjectId = "hs_math",
                    description = "Derivatives, Maxima/Minima, Indefinite & Definite Integrals, Area & Order/Degree of ODEs",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_m_set1",
                            title = "HS Board Practice Set 01: Calculus & ODEs",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_math",
                            subjectName = "HS Mathematics",
                            chapterId = "hs_math_calc",
                            chapterName = "Calculus",
                            difficulty = "Medium",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 3011,
                                    text = """Q1. What is the derivative of y = log_e(sin x) with respect to x?""",
                                    options = listOf(
                                        "cot x",
                                        "tan x",
                                        "sec x",
                                        "-cosec x"
                                    ),
                                    answerIndex = 0,
                                    explanation = "dy/dx = (1 / sin x) × d/dx(sin x) = cos x / sin x = cot x.",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 3012,
                                    text = """Q2. What is the order and degree of the differential equation:
(d²y/dx²)³ + (dy/dx)⁴ + y = 0 ?""",
                                    options = listOf(
                                        "Order = 2, Degree = 3",
                                        "Order = 3, Degree = 2",
                                        "Order = 2, Degree = 4",
                                        "Order = 1, Degree = 4"
                                    ),
                                    answerIndex = 0,
                                    explanation = "The highest order derivative present is d²y/dx² (Order = 2), and its highest power is 3 (Degree = 3).",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "hs_math_vec_3d_prob",
                    name = "Unit 4: Vectors, 3D Geometry, Linear Programming (LPP) & Probability",
                    subjectId = "hs_math",
                    description = "Scalar & Vector Product, Direction Cosines, Straight Lines & Planes in 3D, Bayes' Theorem",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_m_prob_set1",
                            title = "HS Math Set 01: Vectors, 3D & Probability",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_math",
                            subjectName = "HS Mathematics",
                            chapterId = "hs_math_vec_3d_prob",
                            chapterName = "Vectors, 3D & Probability",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 3013,
                                    text = """Q1. If P(A) = 0.4, P(B) = 0.5 and A, B are independent events, then what is P(A ∩ B)?""",
                                    options = listOf(
                                        "0.20",
                                        "0.90",
                                        "0.10",
                                        "0.45"
                                    ),
                                    answerIndex = 0,
                                    explanation = "For independent events A and B, P(A ∩ B) = P(A) × P(B) = 0.4 × 0.5 = 0.20.",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 3016,
                                    text = """Q2. ত্রিমাত্রিক দেশে কোনো সরলরেখার দিক কোসাইনগুলি (Direction Cosines) l, m, n হলে নিচের কোন সম্পর্কটি সর্বদা সত্য?""",
                                    options = listOf(
                                        "l² + m² + n² = 1",
                                        "l + m + n = 1",
                                        "l² + m² + n² = 0",
                                        "l² - m² - n² = 1"
                                    ),
                                    answerIndex = 0,
                                    explanation = "cos²α + cos²β + cos²γ = l² + m² + n² = 1 এবং sin²α + sin²β + sin²γ = 2।",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                )
            )
        ),
        Subject(
            id = "hs_bio",
            name = "HS Biology / Biological Sciences (Class 11–12)",
            examId = "hs",
            subtitle = "All 4 Units: Cell & Plant Physiology, Human Physiology, Reproduction & Genetics, Biotechnology & Ecology",
            chapters = listOf(
                Chapter(
                    id = "hs_bio_cell_plant",
                    name = "Unit 1 (Class 11): Diversity, Cell Structure, Biomolecules & Plant Physiology",
                    subjectId = "hs_bio",
                    description = "Taxonomy, Cell Organelles, Photosynthesis (C3/C4 Cycles), Respiration (Krebs Cycle) & Plant Hormones",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_b_plant_set1",
                            title = "HS Biology Set 01: Cell & Plant Physiology",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_bio",
                            subjectName = "HS Biology",
                            chapterId = "hs_bio_cell_plant",
                            chapterName = "Cell & Plant Physiology",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 3201,
                                    text = """Q1. সালোকসংশ্লেষের অন্ধকার দশায় (Calvin Cycle / C₃ চক্রে) উৎপন্ন প্রথম স্থায়ী যৌগ কোনটি?""",
                                    options = listOf(
                                        "3-ফসফোগ্লিসারিক অ্যাসিড (3-PGA, 3-কার্বন যুক্ত)",
                                        "অক্সালোঅ্যাসিটিক অ্যাসিড (OAA)",
                                        "রাইবিউলোজ বিসফসফেট (RuBP)",
                                        "গ্লুকোজ"
                                    ),
                                    answerIndex = 0,
                                    explanation = "C₃ চক্রে RuBP CO₂ গ্রহণ করে প্রথম স্থায়ী যৌগ হিসেবে ৩-কার্বন বিশিষ্ট PGA গঠন করে, আর C₄ চক্রে প্রথম স্থায়ী যৌগ ৪-কার্বন বিশিষ্ট OAA।",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "hs_bio_human",
                    name = "Unit 2 (Class 11): Human Physiology — Digestion, Circulation, Excretion & Neural Control",
                    subjectId = "hs_bio",
                    description = "Cardiac Cycle, ECG, Oxygen Dissociation Curve, Nephron Ultrafiltration & Synapse",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_b_human_set1",
                            title = "HS Biology Set 01: Human Physiology",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_bio",
                            subjectName = "HS Biology",
                            chapterId = "hs_bio_human",
                            chapterName = "Human Physiology",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 3202,
                                    text = """Q1. মানব বৃক্কের নেফ্রনের কোন অংশে পুনঃশোষণের জন্য 'হেনলির লুপ' (Loop of Henle) কাউন্টার-কারেন্ট (Counter-current) পদ্ধতিতে মূত্রের ঘনত্ব বৃদ্ধি করে?""",
                                    options = listOf(
                                        "মেডালা অঞ্চলে হেনলির লুপ ও ভাসা রেক্টা (Vasa Recta)",
                                        "বোম্যানস ক্যাপসুল",
                                        "গ্লোমেরুলাস",
                                        "গবিনী"
                                    ),
                                    answerIndex = 0,
                                    explanation = "হেনলির লুপ ও ভাসা রেক্টা কাউন্টার-কারেন্ট মেকানিজমের মাধ্যমে মানবদেহে ঘন মূত্র উৎপাদনে সাহায্য করে।",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "hs_bio_repro_gen",
                    name = "Unit 3 (Class 12): Reproduction, Genetics, Molecular Basis of Inheritance & Evolution",
                    subjectId = "hs_bio",
                    description = "Double Fertilization, Human Reproduction, DNA Replication, Transcription, Lac Operon & Hardy-Weinberg Principle",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_b_gen_set1",
                            title = "HS Biology Set 01: Reproduction & Molecular Genetics",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_bio",
                            subjectName = "HS Biology",
                            chapterId = "hs_bio_repro_gen",
                            chapterName = "Reproduction & Genetics",
                            difficulty = "Medium",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 3203,
                                    text = """Q1. গুপ্তবীজী উদ্ভিদের দ্বিনিষেক (Double Fertilization) প্রক্রিয়ায় উৎপন্ন শস্য নিউক্লিয়াসটির (Endosperm Nucleus) ক্রোমোজোম সংখ্যা কী রূপ হয়?""",
                                    options = listOf(
                                        "ট্রিপ্লয়েড (3n)",
                                        "ডিপ্লয়েড (2n)",
                                        "হ্যাপ্লয়েড (n)",
                                        "টেট্রাপ্লয়েড (4n)"
                                    ),
                                    answerIndex = 0,
                                    explanation = "একটি পুংগ্যামেট (n) ও নির্ণীত নিউক্লিয়াসের (2n) ত্রিসংযোজনের ফলে ট্রিপ্লয়েড (3n) শস্য নিউক্লিয়াস গঠিত হয়।",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 3204,
                                    text = """Q2. প্রোটিন সংশ্লেষের (Translation) প্রারম্ভিক কোডন (Start Codon) কোনটি, যা মেথিওনিন অ্যামিনো অ্যাসিডকে সংকেতাবদ্ধ করে?""",
                                    options = listOf(
                                        "AUG",
                                        "UAA",
                                        "UAG",
                                        "UGA"
                                    ),
                                    answerIndex = 0,
                                    explanation = "AUG হলো প্রারম্ভিক কোডন (Start Codon), আর UAA, UAG এবং UGA হলো সমাপ্তি কোডন (Stop Codons)।",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "hs_bio_biotech_eco",
                    name = "Unit 4 (Class 12): Human Health, Biotechnology & Ecology",
                    subjectId = "hs_bio",
                    description = "Immunity & Antibodies, Recombinant DNA, PCR, Bt Crops, Ecosystem Energy Flow (10% Law) & Biodiversity",
                    sessions = listOf(
                        PracticeSession(
                            id = "hs_b_biotech_set1",
                            title = "HS Biology Set 01: Biotechnology & Ecology",
                            examId = "hs",
                            examName = "Higher Secondary (11–12)",
                            subjectId = "hs_bio",
                            subjectName = "HS Biology",
                            chapterId = "hs_bio_biotech_eco",
                            chapterName = "Biotechnology & Ecology",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 3205,
                                    text = """Q1. জৈবপ্রযুক্তিতে কোন উৎসেচকটিকে 'আণবিক কাঁচি' (Molecular Scissors) বলা হয়?""",
                                    options = listOf(
                                        "রেস্ট্রিকশন এন্ডোনিউক্লিয়েজ (Restriction Endonuclease)",
                                        "DNA লাইগেজ (আণবিক আঠা)",
                                        "DNA পলিমারেজ",
                                        "আরএনএ পলিমারেজ"
                                    ),
                                    answerIndex = 0,
                                    explanation = "রেস্ট্রিকশন এন্ডোনিউক্লিয়েজ DNA-এর নির্দিষ্ট প্যালিনড্রোমিক সিকোয়েন্সে কাটতে পারে বলে একে আণবিক কাঁচি বলা হয়।",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                )
            )
        )
    )

    // 3. JEE MAIN: Physics, Chemistry, Mathematics
    val jeeMainSubjects: List<Subject> = listOf(
        Subject(
            id = "jeemain_phys",
            name = "JEE Main Physics",
            examId = "jee_main",
            subtitle = "All 4 Units: Mechanics & Waves, Thermodynamics & Fluids, Electrodynamics, Optics & Modern Physics",
            chapters = listOf(
                Chapter(
                    id = "jeemain_phys_mech",
                    name = "Unit 1: Mechanics, Gravitation, Rotational Motion & SHM/Waves",
                    subjectId = "jeemain_phys",
                    description = "Kinematics, NLM, Work-Energy, Rotational Dynamics, Gravitation & Simple Harmonic Motion",
                    sessions = listOf(
                        PracticeSession(
                            id = "jm_p_mech_set1",
                            title = "JEE Main Physics Set 01: Mechanics & SHM",
                            examId = "jee_main",
                            examName = "JEE Main",
                            subjectId = "jeemain_phys",
                            subjectName = "JEE Main Physics",
                            chapterId = "jeemain_phys_mech",
                            chapterName = "Mechanics & SHM",
                            difficulty = "Medium",
                            durationMinutes = 12,
                            questions = listOf(
                                Question(
                                    id = 4011,
                                    text = """Q1. A block of mass 2 kg is moving with velocity 6 m/s on a frictionless horizontal surface and compresses a spring of force constant k = 200 N/m.
The maximum compression of the spring is:""",
                                    options = listOf(
                                        "0.6 m",
                                        "0.3 m",
                                        "1.2 m",
                                        "0.5 m"
                                    ),
                                    answerIndex = 0,
                                    explanation = "By energy conservation, ½ m v² = ½ k x_max² ⇒ x_max = v √(m/k) = 6 × √(2/200) = 6 × 0.1 = 0.6 m.",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 4012,
                                    text = """Q2. Two satellites A and B revolve around a planet in circular orbits of radii R and 4R respectively.
The ratio of their time periods (T_A : T_B) is:""",
                                    options = listOf(
                                        "1 : 8",
                                        "1 : 4",
                                        "1 : 2",
                                        "1 : 16"
                                    ),
                                    answerIndex = 0,
                                    explanation = "By Kepler's Third Law, T² ∝ R³ ⇒ T_A / T_B = (R / 4R)^(3/2) = 1 / 8.",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "jeemain_phys_electro",
                    name = "Unit 2: Electrostatics, Current Electricity, Magnetism, EMI & AC",
                    subjectId = "jeemain_phys",
                    description = "Electric Field & Potential, Capacitors, Kirchhoff's Circuits, Magnetic Force, Inductance & LCR Circuits",
                    sessions = listOf(
                        PracticeSession(
                            id = "jm_p_elec_set1",
                            title = "JEE Main Physics Set 01: Electrodynamics",
                            examId = "jee_main",
                            examName = "JEE Main",
                            subjectId = "jeemain_phys",
                            subjectName = "JEE Main Physics",
                            chapterId = "jeemain_phys_electro",
                            chapterName = "Electrodynamics",
                            difficulty = "Medium",
                            durationMinutes = 12,
                            questions = listOf(
                                Question(
                                    id = 4004,
                                    text = """Q1. An ideal inductor of inductance 0.5 H carries a current changing at the rate of 4 A/s.
The magnitude of self-induced EMF across the inductor is:""",
                                    options = listOf(
                                        "2.0 V",
                                        "8.0 V",
                                        "0.125 V",
                                        "4.0 V"
                                    ),
                                    answerIndex = 0,
                                    explanation = "|e| = L |dI/dt| = 0.5 H × 4 A/s = 2.0 V.",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 4013,
                                    text = """Q2. Three identical resistors each of resistance 6 Ω are connected in parallel. Their equivalent resistance is:""",
                                    options = listOf(
                                        "2 Ω",
                                        "18 Ω",
                                        "3 Ω",
                                        "6 Ω"
                                    ),
                                    answerIndex = 0,
                                    explanation = "For n identical resistors in parallel, R_eq = R / n = 6 Ω / 3 = 2 Ω.",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "jeemain_phys_modern",
                    name = "Unit 3: Thermodynamics, Optics, Modern Physics & Semiconductors",
                    subjectId = "jeemain_phys",
                    description = "Carnot Engine, Ray & Wave Optics (YDSE), Photoelectric Effect, Bohr Atom, Nuclei & Logic Gates",
                    sessions = listOf(
                        PracticeSession(
                            id = "jm_p_set1",
                            title = "JEE Main Mock Set 01: Thermodynamics, Optics & Modern Physics",
                            examId = "jee_main",
                            examName = "JEE Main",
                            subjectId = "jeemain_phys",
                            subjectName = "JEE Main Physics",
                            chapterId = "jeemain_phys_modern",
                            chapterName = "Optics & Modern Physics",
                            difficulty = "Medium",
                            durationMinutes = 15,
                            questions = listOf(
                                Question(
                                    id = 4001,
                                    text = """Q1. A Carnot engine operates between temperatures 600 K and 300 K.
If it absorbs 1200 J of heat from the source per cycle, the work done per cycle is:""",
                                    options = listOf(
                                        "600 J",
                                        "400 J",
                                        "800 J",
                                        "300 J"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Efficiency η = 1 - T₂/T₁ = 1 - 300/600 = 0.5. Work done W = η × Q₁ = 0.5 × 1200 J = 600 J.",
                                    difficulty = "Medium"
                                ),
                                Question(
                                    id = 4002,
                                    text = """Q2. In a Young's Double Slit Experiment (YDSE), if the slit separation is halved and the screen distance is doubled, the fringe width β becomes:""",
                                    options = listOf(
                                        "4 times the original",
                                        "2 times the original",
                                        "Unchanged",
                                        "Half of the original"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Fringe width β = λD / d. When D' = 2D and d' = d/2, new fringe width β' = λ(2D)/(d/2) = 4β.",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 4003,
                                    text = """Q3. The ratio of radii of the 2nd and 3rd Bohr orbits in a Hydrogen atom is:""",
                                    options = listOf(
                                        "4 : 9",
                                        "2 : 3",
                                        "9 : 4",
                                        "8 : 27"
                                    ),
                                    answerIndex = 0,
                                    explanation = "In Bohr's model, radius r_n ∝ n² / Z. Hence r₂ : r₃ = 2² : 3² = 4 : 9.",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                )
            )
        ),
        Subject(
            id = "jeemain_chem",
            name = "JEE Main Chemistry",
            examId = "jee_main",
            subtitle = "All 3 Branches: Physical Chemistry, Inorganic Chemistry & Organic Chemistry",
            chapters = listOf(
                Chapter(
                    id = "jeemain_chem_phys",
                    name = "Unit 1: Physical Chemistry — Mole, Atomic Structure, Thermodynamics, Equilibrium, Electrochemistry & Kinetics",
                    subjectId = "jeemain_chem",
                    description = "Stoichiometry, Bohr Model, ΔG & K_eq, Ionic Equilibrium, Nernst Equation & First-Order Kinetics",
                    sessions = listOf(
                        PracticeSession(
                            id = "jm_c_phys_set1",
                            title = "JEE Main Chemistry Set 01: Physical Chemistry",
                            examId = "jee_main",
                            examName = "JEE Main",
                            subjectId = "jeemain_chem",
                            subjectName = "JEE Main Chemistry",
                            chapterId = "jeemain_chem_phys",
                            chapterName = "Physical Chemistry",
                            difficulty = "Medium",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 4101,
                                    text = """Q1. What is the maximum number of electrons that can be associated with the quantum numbers n = 3 and l = 2?""",
                                    options = listOf(
                                        "10 electrons (3d subshell)",
                                        "6 electrons",
                                        "14 electrons",
                                        "2 electrons"
                                    ),
                                    answerIndex = 0,
                                    explanation = "l = 2 corresponds to the d-subshell, which has 2l + 1 = 5 orbitals and can hold at most 2 × 5 = 10 electrons.",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 4102,
                                    text = """Q2. For a reaction at 298 K, if standard Gibbs free energy change ΔG° is negative, then the equilibrium constant K_eq is:""",
                                    options = listOf(
                                        "K_eq > 1",
                                        "K_eq < 1",
                                        "K_eq = 1",
                                        "K_eq = 0"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Since ΔG° = -RT ln(K_eq), a negative ΔG° requires ln(K_eq) > 0, which means K_eq > 1.",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "jeemain_chem_inorg",
                    name = "Unit 2: Inorganic Chemistry — Periodicity, Chemical Bonding, p/d/f-Block & Coordination Compounds",
                    subjectId = "jeemain_chem",
                    description = "VSEPR, MOT, Dipole Moment, Transition Elements & Crystal Field Theory (CFT)",
                    sessions = listOf(
                        PracticeSession(
                            id = "jm_c_inorg_set1",
                            title = "JEE Main Chemistry Set 01: Bonding & Coordination",
                            examId = "jee_main",
                            examName = "JEE Main",
                            subjectId = "jeemain_chem",
                            subjectName = "JEE Main Chemistry",
                            chapterId = "jeemain_chem_inorg",
                            chapterName = "Inorganic Chemistry",
                            difficulty = "Medium",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 4103,
                                    text = """Q1. Between NH₃ and NF₃, which molecule has a higher dipole moment and why?""",
                                    options = listOf(
                                        "NH₃, because the lone pair dipole and N–H bond dipoles act in the same direction",
                                        "NF₃, because Fluorine is more electronegative than Hydrogen",
                                        "Both have equal dipole moment",
                                        "Both have zero dipole moment"
                                    ),
                                    answerIndex = 0,
                                    explanation = "In NH₃ (μ ≈ 1.47 D), the orbital dipole due to lone pair and resultant of three N–H bond dipoles point in the same direction, whereas in NF₃ (μ ≈ 0.24 D) they oppose each other.",
                                    difficulty = "Medium"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "jeemain_chem_org",
                    name = "Unit 3: Organic Chemistry — GOC, Hydrocarbons, Haloalkanes, Alcohols, Carbonyls, Amines & Biomolecules",
                    subjectId = "jeemain_chem",
                    description = "Aromaticity, Stereoisomerism, SN1/SN2/E1/E2, Named Reactions & Biomolecules",
                    sessions = listOf(
                        PracticeSession(
                            id = "jm_c_org_set1",
                            title = "JEE Main Chemistry Set 01: Organic Mechanisms",
                            examId = "jee_main",
                            examName = "JEE Main",
                            subjectId = "jeemain_chem",
                            subjectName = "JEE Main Chemistry",
                            chapterId = "jeemain_chem_org",
                            chapterName = "Organic Chemistry",
                            difficulty = "Medium",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 4104,
                                    text = """Q1. Which reagent is used to distinguish between Aldehydes (like CH₃CHO) and Ketones (like CH₃COCH₃)?""",
                                    options = listOf(
                                        "Tollens' Reagent (Ammoniacal AgNO₃ — Silver Mirror Test)",
                                        "Lucas Reagent (Conc. HCl + anhyd. ZnCl₂)",
                                        "Hinsberg's Reagent",
                                        "Neutral FeCl₃"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Aldehydes reduce Tollens' reagent to form a bright silver mirror, whereas ketones do not react.",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                )
            )
        ),
        Subject(
            id = "jeemain_math",
            name = "JEE Main Mathematics",
            examId = "jee_main",
            subtitle = "All 4 Units: Algebra & Matrices, Coordinate Geometry (2D), Differential & Integral Calculus, Vectors/3D & Probability",
            chapters = listOf(
                Chapter(
                    id = "jeemain_math_alg",
                    name = "Unit 1: Algebra — Complex Numbers, Quadratic, Sequences, P&C, Binomial, Matrices & Determinants",
                    subjectId = "jeemain_math",
                    description = "Roots of Unity, AP/GP, Binomial Coefficients, System of Linear Equations & Determinants",
                    sessions = listOf(
                        PracticeSession(
                            id = "jm_m_alg_set1",
                            title = "JEE Main Math Set 01: Algebra & Matrices",
                            examId = "jee_main",
                            examName = "JEE Main",
                            subjectId = "jeemain_math",
                            subjectName = "JEE Main Mathematics",
                            chapterId = "jeemain_math_alg",
                            chapterName = "Algebra & Matrices",
                            difficulty = "Medium",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 4201,
                                    text = """Q1. What is the sum of all binomial coefficients in the expansion of (1 + x)¹⁰, i.e., ¹⁰C₀ + ¹⁰C₁ + ... + ¹⁰C₁₀?""",
                                    options = listOf(
                                        "2¹⁰ = 1024",
                                        "2⁹ = 512",
                                        "100",
                                        "2¹¹ = 2048"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Substituting x = 1 in (1 + x)ⁿ = Σ ⁿC_r x^r gives Σ ⁿC_r = 2ⁿ. For n = 10, 2¹⁰ = 1024.",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "jeemain_math_calc",
                    name = "Unit 2: Calculus — Limits, Continuity, Derivatives, Definite Integrals, Area & Differential Equations",
                    subjectId = "jeemain_math",
                    description = "L'Hôpital's Rule, Maxima & Minima, Leibnitz Rule, Definite Integration & Linear ODEs",
                    sessions = listOf(
                        PracticeSession(
                            id = "jm_m_calc_set1",
                            title = "JEE Main Math Set 01: Differential & Integral Calculus",
                            examId = "jee_main",
                            examName = "JEE Main",
                            subjectId = "jeemain_math",
                            subjectName = "JEE Main Mathematics",
                            chapterId = "jeemain_math_calc",
                            chapterName = "Calculus",
                            difficulty = "Medium",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 4202,
                                    text = """Q1. What is the value of the definite integral ∫_{-π/2}^{π/2} sin⁷(x) dx ?""",
                                    options = listOf(
                                        "0",
                                        "1",
                                        "2",
                                        "π / 2"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Since f(x) = sin⁷(x) is an odd function [f(-x) = -f(x)], its integral over any symmetric interval [-a, a] is 0.",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "jeemain_math_coord_vec",
                    name = "Unit 3: Coordinate Geometry (Conics), Vectors, 3D Geometry & Probability",
                    subjectId = "jeemain_math",
                    description = "Circles, Parabola, Ellipse, Hyperbola, Shortest Distance Between Skew Lines & Bayes' Theorem",
                    sessions = listOf(
                        PracticeSession(
                            id = "jm_m_vec_set1",
                            title = "JEE Main Math Set 01: Conics, Vectors & 3D",
                            examId = "jee_main",
                            examName = "JEE Main",
                            subjectId = "jeemain_math",
                            subjectName = "JEE Main Mathematics",
                            chapterId = "jeemain_math_coord_vec",
                            chapterName = "Conics, Vectors & 3D",
                            difficulty = "Medium",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 4203,
                                    text = """Q1. If |a × b| = |a · b| for two non-zero vectors a and b, then the angle θ between a and b is:""",
                                    options = listOf(
                                        "π / 4 (45°)",
                                        "π / 2 (90°)",
                                        "π / 3 (60°)",
                                        "0°"
                                    ),
                                    answerIndex = 0,
                                    explanation = "|a||b| sin θ = |a||b| |cos θ| ⇒ tan θ = 1 ⇒ θ = π/4 (or 3π/4).",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                )
            )
        )
    )

    // 4. JEE ADVANCED: Physics, Chemistry, Mathematics
    val jeeAdvSubjects: List<Subject> = listOf(
        Subject(
            id = "jeeadv_phys",
            name = "JEE Advanced Physics",
            examId = "jee_adv",
            subtitle = "Rotational Mechanics, Fluid & Thermal Physics, Electrodynamics & Modern Physics",
            chapters = listOf(
                Chapter(
                    id = "jeeadv_phys_rot",
                    name = "Unit 1: Rigid Body Rotational Dynamics, Center of Mass & Gravitation",
                    subjectId = "jeeadv_phys",
                    description = "Pure Rolling on Inclined Planes, Angular Momentum Conservation & Variable Mass Systems",
                    sessions = listOf(
                        PracticeSession(
                            id = "ja_p_rot_set1",
                            title = "JEE Advanced Physics Set 01: Rotational Dynamics",
                            examId = "jee_adv",
                            examName = "JEE Advanced",
                            subjectId = "jeeadv_phys",
                            subjectName = "JEE Advanced Physics",
                            chapterId = "jeeadv_phys_rot",
                            chapterName = "Rotational Dynamics",
                            difficulty = "Hard",
                            durationMinutes = 15,
                            questions = listOf(
                                Question(
                                    id = 5001,
                                    text = """Q1. A solid sphere rolls without slipping down an inclined plane of inclination θ.
What is the acceleration of its center of mass?""",
                                    options = listOf(
                                        "(5 / 7) g sin θ",
                                        "(2 / 3) g sin θ",
                                        "(1 / 2) g sin θ",
                                        "g sin θ"
                                    ),
                                    answerIndex = 0,
                                    explanation = "For pure rolling on an incline, a = g sin θ / (1 + I / mR²). For a solid sphere, I / mR² = 2/5, so a = g sin θ / (7/5) = (5/7) g sin θ.",
                                    difficulty = "Hard"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "jeeadv_phys_electro_mod",
                    name = "Unit 2: Electrodynamics, Optics & Modern Quantum Physics",
                    subjectId = "jeeadv_phys",
                    description = "Gauss's Law in Dielectrics, Motional EMF, RC/RL Transients & Nuclear Reactions",
                    sessions = listOf(
                        PracticeSession(
                            id = "ja_p_elec_set1",
                            title = "JEE Advanced Physics Set 01: Electrodynamics & Modern",
                            examId = "jee_adv",
                            examName = "JEE Advanced",
                            subjectId = "jeeadv_phys",
                            subjectName = "JEE Advanced Physics",
                            chapterId = "jeeadv_phys_electro_mod",
                            chapterName = "Electrodynamics & Modern",
                            difficulty = "Hard",
                            durationMinutes = 15,
                            questions = listOf(
                                Question(
                                    id = 5011,
                                    text = """Q1. In an RC charging circuit with resistance R and capacitance C connected to a DC source V₀, what is the time constant τ and charge at t = τ?""",
                                    options = listOf(
                                        "τ = RC and q(τ) = C V₀ (1 - 1/e) ≈ 0.632 C V₀",
                                        "τ = R / C and q(τ) = 0.5 C V₀",
                                        "τ = C / R and q(τ) = C V₀ / e",
                                        "τ = √(RC)"
                                    ),
                                    answerIndex = 0,
                                    explanation = "q(t) = CV₀(1 - e^(-t/RC)). At t = τ = RC, q = CV₀(1 - e⁻¹) ≈ 63.2% of maximum charge.",
                                    difficulty = "Medium"
                                )
                            )
                        )
                    )
                )
            )
        ),
        Subject(
            id = "jeeadv_chem",
            name = "JEE Advanced Chemistry",
            examId = "jee_adv",
            subtitle = "Advanced Physical, Stereoselective Organic & Coordination Inorganic Chemistry",
            chapters = listOf(
                Chapter(
                    id = "jeeadv_chem_coord_org",
                    name = "Unit 1: Coordination Stereochemistry, Electrochemistry & Multi-Step Organic Synthesis",
                    subjectId = "jeeadv_chem",
                    description = "Geometrical & Optical Isomerism in Complexes, Stereochemistry & Reaction Intermediates",
                    sessions = listOf(
                        PracticeSession(
                            id = "ja_c_set1",
                            title = "JEE Advanced Chemistry Set 01",
                            examId = "jee_adv",
                            examName = "JEE Advanced",
                            subjectId = "jeeadv_chem",
                            subjectName = "JEE Advanced Chemistry",
                            chapterId = "jeeadv_chem_coord_org",
                            chapterName = "Coordination & Organic",
                            difficulty = "Hard",
                            durationMinutes = 15,
                            questions = listOf(
                                Question(
                                    id = 5003,
                                    text = """Q1. Which of the following Coordination Complexes exhibits geometrical (cis-trans) isomerism?""",
                                    options = listOf(
                                        "[Pt(NH₃)₂Cl₂] (Square Planar)",
                                        "[Ni(CO)₄] (Tetrahedral)",
                                        "[Pt(NH₃)₃Cl]⁺",
                                        "[Co(NH₃)₆]³⁺"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Square planar complexes of type [MA₂B₂] such as Cisplatin [Pt(NH₃)₂Cl₂] exhibit cis and trans geometrical isomerism.",
                                    difficulty = "Medium"
                                )
                            )
                        )
                    )
                )
            )
        ),
        Subject(
            id = "jeeadv_math",
            name = "JEE Advanced Mathematics",
            examId = "jee_adv",
            subtitle = "Functional Calculus, Complex Numbers, Conics, Matrices & Combinatorics",
            chapters = listOf(
                Chapter(
                    id = "jeeadv_math_calc_alg",
                    name = "Unit 1: Functional Equations, Definite Integrals, Complex Analysis & Combinatorics",
                    subjectId = "jeeadv_math",
                    description = "Real Roots Analysis, Monotonicity, Definite Integral Inequalities & Matrix Eigen Properties",
                    sessions = listOf(
                        PracticeSession(
                            id = "ja_m_set1",
                            title = "JEE Advanced Mathematics Set 01",
                            examId = "jee_adv",
                            examName = "JEE Advanced",
                            subjectId = "jeeadv_math",
                            subjectName = "JEE Advanced Mathematics",
                            chapterId = "jeeadv_math_calc_alg",
                            chapterName = "Advanced Calculus & Algebra",
                            difficulty = "Hard",
                            durationMinutes = 15,
                            questions = listOf(
                                Question(
                                    id = 5002,
                                    text = """Q1. How many real solutions does the equation e^x = x + 1 have?""",
                                    options = listOf(
                                        "1 (only x = 0)",
                                        "2",
                                        "0",
                                        "Infinitely many"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Let f(x) = e^x - x - 1. Then f'(x) = e^x - 1, which is 0 only at x = 0. Since f''(x) = e^x > 0, x = 0 is the global minimum with f(0) = 0.",
                                    difficulty = "Medium"
                                )
                            )
                        )
                    )
                )
            )
        )
    )

    // 6. NEET UG: Biology (Botany & Zoology), Physics, Chemistry
    val neetSubjects: List<Subject> = listOf(
        Subject(
            id = "neet_bio",
            name = "NEET Biology (Botany & Zoology - All 10 NCERT Units)",
            examId = "neet",
            subtitle = "Complete Class 11 & 12 NCERT Units: Diversity, Cell, Plant Physiology, Human Physiology, Reproduction, Genetics, Biotechnology & Ecology",
            chapters = listOf(
                Chapter(
                    id = "neet_bio_diversity_org",
                    name = "Unit 1 & 2: Diversity in the Living World & Structural Organisation in Plants/Animals",
                    subjectId = "neet_bio",
                    description = "Biological Classification, Plant & Animal Kingdoms, Morphology/Anatomy of Flowering Plants & Animal Tissues",
                    sessions = listOf(
                        PracticeSession(
                            id = "neet_b_div_set1",
                            title = "NEET Biology Set 01: Diversity & Structural Organisation",
                            examId = "neet",
                            examName = "NEET UG",
                            subjectId = "neet_bio",
                            subjectName = "NEET Biology",
                            chapterId = "neet_bio_diversity_org",
                            chapterName = "Diversity & Morphology",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 6011,
                                    text = """Q1. R.H. Whittaker (1969) proposed the Five-Kingdom Classification based on cell structure, body organization, and mode of nutrition. Which kingdom includes unicellular eukaryotes?""",
                                    options = listOf(
                                        "Kingdom Protista",
                                        "Kingdom Monera (Prokaryotes)",
                                        "Kingdom Fungi",
                                        "Kingdom Plantae"
                                    ),
                                    answerIndex = 0,
                                    explanation = "All single-celled eukaryotes (Chrysophytes, Dinoflagellates, Euglenoids, Slime moulds, Protozoans) are placed under Kingdom Protista.",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 6012,
                                    text = """Q2. Which plant group is called 'Amphibians of the Plant Kingdom' because they live in soil but depend on water for sexual reproduction?""",
                                    options = listOf(
                                        "Bryophytes (Mosses & Liverworts)",
                                        "Pteridophytes",
                                        "Gymnosperms",
                                        "Angiosperms"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Bryophytes require water for the swimming of flagellated antherozoids to the archegonium and are thus termed amphibians of the plant kingdom.",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "neet_bio_cell_plant",
                    name = "Unit 3 & 4: Cell Structure & Division, Biomolecules & Plant Physiology",
                    subjectId = "neet_bio",
                    description = "Cell Organelles, Mitosis & Meiosis, Enzymes, Photosynthesis (C3/C4), Cellular Respiration & Plant Growth Regulators",
                    sessions = listOf(
                        PracticeSession(
                            id = "neet_b_cell_set1",
                            title = "NEET Biology Set 01: Cell Biology & Plant Physiology",
                            examId = "neet",
                            examName = "NEET UG",
                            subjectId = "neet_bio",
                            subjectName = "NEET Biology",
                            chapterId = "neet_bio_cell_plant",
                            chapterName = "Cell & Plant Physiology",
                            difficulty = "Medium",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 6001,
                                    text = """Q1. Which cell organelle is known as the 'Powerhouse of the Cell' and contains its own circular dsDNA and 70S ribosomes?""",
                                    options = listOf(
                                        "Mitochondria",
                                        "Golgi Apparatus",
                                        "Lysosome",
                                        "Endoplasmic Reticulum"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Mitochondria (and plastids) are semi-autonomous organelles containing circular double-stranded DNA and 70S ribosomes, producing cellular ATP.",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 6004,
                                    text = """Q2. In C₄ plants (such as Maize and Sugarcane), the primary CO₂ acceptor in mesophyll cells is:""",
                                    options = listOf(
                                        "Phosphoenolpyruvate (PEP)",
                                        "RuBP (Ribulose bisphosphate)",
                                        "PGA (Phosphoglyceric acid)",
                                        "Oxaloacetic acid (OAA)"
                                    ),
                                    answerIndex = 0,
                                    explanation = "In C₄ plants, PEP (a 3-carbon molecule) accepts CO₂ in the presence of PEPcase enzyme to form the 4-carbon Oxaloacetic acid (OAA).",
                                    difficulty = "Medium"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "neet_bio_human_phys",
                    name = "Unit 5: Human Physiology — Breathing, Circulation, Excretion, Locomotion, Neural & Endocrine",
                    subjectId = "neet_bio",
                    description = "Gas Exchange, Cardiac Cycle & ECG, Nephron Function, Sarcomere Contraction, Brain & Hormones",
                    sessions = listOf(
                        PracticeSession(
                            id = "neet_b_human_set1",
                            title = "NEET Biology Set 01: Human Physiology",
                            examId = "neet",
                            examName = "NEET UG",
                            subjectId = "neet_bio",
                            subjectName = "NEET Biology",
                            chapterId = "neet_bio_human_phys",
                            chapterName = "Human Physiology",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 6003,
                                    text = """Q1. The pacemaker of the human heart that initiates the action potential for cardiac contraction is:""",
                                    options = listOf(
                                        "Sino-Atrial Node (SA Node)",
                                        "Atrio-Ventricular Node (AV Node)",
                                        "Bundle of His",
                                        "Purkinje Fibers"
                                    ),
                                    answerIndex = 0,
                                    explanation = "The SA node located in the right upper corner of the right atrium generates 70–75 action potentials per minute and acts as the natural pacemaker.",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 6013,
                                    text = """Q2. In a standard Electrocardiogram (ECG), the QRS complex represents:""",
                                    options = listOf(
                                        "Depolarisation of the ventricles (initiating ventricular systole)",
                                        "Depolarisation of the atria",
                                        "Repolarisation of the ventricles",
                                        "Joint diastole"
                                    ),
                                    answerIndex = 0,
                                    explanation = "In ECG: P-wave = atrial depolarisation, QRS complex = ventricular depolarisation, and T-wave = ventricular repolarisation.",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "neet_bio_cell_gen",
                    name = "Unit 6 & 7: Reproduction, Mendelian Genetics, Molecular Inheritance & Evolution",
                    subjectId = "neet_bio",
                    description = "Plant & Human Reproduction, Mendelian Ratios, DNA Replication, Transcription, Genetic Code & Evolution",
                    sessions = listOf(
                        PracticeSession(
                            id = "neet_b_set1",
                            title = "NEET NCERT Booster Set 01: Genetics & Reproduction",
                            examId = "neet",
                            examName = "NEET UG",
                            subjectId = "neet_bio",
                            subjectName = "NEET Biology",
                            chapterId = "neet_bio_cell_gen",
                            chapterName = "Reproduction & Genetics",
                            difficulty = "Medium",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 6002,
                                    text = """Q1. During DNA replication, Okazaki fragments on the lagging strand are joined together by the enzyme:""",
                                    options = listOf(
                                        "DNA Ligase",
                                        "DNA Helicase",
                                        "DNA Polymerase I",
                                        "Topoisomerase"
                                    ),
                                    answerIndex = 0,
                                    explanation = "DNA Ligase catalyzes the formation of phosphodiester bonds to seal nicks and join discontinuous Okazaki fragments.",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 6014,
                                    text = """Q2. Which corpus luteum hormone is essential for maintaining the endometrium of the uterus during pregnancy?""",
                                    options = listOf(
                                        "Progesterone",
                                        "FSH",
                                        "Oxytocin",
                                        "Prolactin"
                                    ),
                                    answerIndex = 0,
                                    explanation = "After ovulation, the ruptured Graafian follicle transforms into the corpus luteum, which secretes large amounts of Progesterone to maintain the endometrium.",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "neet_bio_biotech_eco",
                    name = "Unit 8, 9 & 10: Human Health & Welfare, Biotechnology & Ecology",
                    subjectId = "neet_bio",
                    description = "Immunity, AIDS/Cancer, Microbes, rDNA Technology, PCR, GM Crops, Population Interactions, Ecosystems & Biodiversity",
                    sessions = listOf(
                        PracticeSession(
                            id = "neet_b_eco_set1",
                            title = "NEET Biology Set 01: Biotechnology & Ecology",
                            examId = "neet",
                            examName = "NEET UG",
                            subjectId = "neet_bio",
                            subjectName = "NEET Biology",
                            chapterId = "neet_bio_biotech_eco",
                            chapterName = "Biotechnology & Ecology",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 6015,
                                    text = """Q1. The thermostable DNA polymerase (Taq Polymerase) used in Polymerase Chain Reaction (PCR) is isolated from which bacterium?""",
                                    options = listOf(
                                        "Thermus aquaticus",
                                        "Escherichia coli",
                                        "Bacillus thuringiensis",
                                        "Agrobacterium tumefaciens"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Taq polymerase is isolated from the thermophilic bacterium Thermus aquaticus and remains active during the high-temperature denaturation step (~94°C) of PCR.",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                )
            )
        ),
        Subject(
            id = "neet_phys",
            name = "NEET Physics",
            examId = "neet",
            subtitle = "Mechanics, Thermodynamics, Electrostatics & Current, Magnetism, Optics & Modern Physics",
            chapters = listOf(
                Chapter(
                    id = "neet_phys_all",
                    name = "High-Yield NEET Physics: Mechanics, Electrodynamics, Optics & Modern Physics",
                    subjectId = "neet_phys",
                    description = "Formula-based & Concept-focused Physics MCQs for Medical Entrance",
                    sessions = listOf(
                        PracticeSession(
                            id = "neet_p_set1",
                            title = "NEET Physics Booster Set 01",
                            examId = "neet",
                            examName = "NEET UG",
                            subjectId = "neet_phys",
                            subjectName = "NEET Physics",
                            chapterId = "neet_phys_all",
                            chapterName = "NEET Physics Core",
                            difficulty = "Medium",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 6101,
                                    text = """Q1. A convex lens of focal length +20 cm is placed in contact with a concave lens of focal length -40 cm.
What is the power of the combination in Dioptres (D)?""",
                                    options = listOf(
                                        "+2.5 D",
                                        "-2.5 D",
                                        "+5.0 D",
                                        "+7.5 D"
                                    ),
                                    answerIndex = 0,
                                    explanation = "P₁ = 100 / 20 = +5 D; P₂ = 100 / (-40) = -2.5 D. Total Power P = P₁ + P₂ = +2.5 D.",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 6102,
                                    text = """Q2. A radioactive isotope has a half-life of 5 days. What fraction of the original sample remains undecayed after 15 days?""",
                                    options = listOf(
                                        "1 / 8 (12.5%)",
                                        "1 / 4 (25%)",
                                        "1 / 16 (6.25%)",
                                        "1 / 3"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Number of half-lives n = 15 / 5 = 3. Remaining fraction N / N₀ = (1/2)ⁿ = (1/2)³ = 1/8.",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                )
            )
        ),
        Subject(
            id = "neet_chem",
            name = "NEET Chemistry",
            examId = "neet",
            subtitle = "Physical, Inorganic & Organic Chemistry based on NCERT Syllabus",
            chapters = listOf(
                Chapter(
                    id = "neet_chem_all",
                    name = "High-Yield NEET Chemistry: Physical, Inorganic & Organic NCERT Core",
                    subjectId = "neet_chem",
                    description = "Chemical Bonding, Equilibrium, Coordination Compounds & Named Organic Reactions",
                    sessions = listOf(
                        PracticeSession(
                            id = "neet_c_set1",
                            title = "NEET Chemistry Booster Set 01",
                            examId = "neet",
                            examName = "NEET UG",
                            subjectId = "neet_chem",
                            subjectName = "NEET Chemistry",
                            chapterId = "neet_chem_all",
                            chapterName = "NEET Chemistry Core",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 6201,
                                    text = """Q1. Which of the following species has a linear shape (bond angle = 180°)?""",
                                    options = listOf(
                                        "CO₂ and XeF₂",
                                        "H₂O and SO₂",
                                        "NH₃ and PH₃",
                                        "BF₃"
                                    ),
                                    answerIndex = 0,
                                    explanation = "CO₂ (sp hybridized) and XeF₂ (sp³d hybridized with 2 bond pairs and 3 equatorial lone pairs) both have a linear molecular geometry (180°).",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                )
            )
        )
    )

    // 7. BITSAT: Physics, Chemistry, Mathematics, English Proficiency & Logical Reasoning
    val bitsatSubjects: List<Subject> = listOf(
        Subject(
            id = "bitsat_apt",
            name = "BITSAT English Proficiency & Logical Reasoning",
            examId = "bitsat",
            subtitle = "Verbal Ability, Vocabulary, Grammar, Series Completion & Non-Verbal Reasoning",
            chapters = listOf(
                Chapter(
                    id = "bitsat_lr_math",
                    name = "Unit 1: Logical Reasoning — Series, Coding-Decoding, Analogies & Deductions",
                    subjectId = "bitsat_apt",
                    description = "Number/Letter Series, Logical Deduction, Blood Relations & Non-Verbal Figure Matrix",
                    sessions = listOf(
                        PracticeSession(
                            id = "bitsat_set1",
                            title = "BITSAT High-Speed Set 01: Logical Reasoning",
                            examId = "bitsat",
                            examName = "BITSAT",
                            subjectId = "bitsat_apt",
                            subjectName = "BITSAT Reasoning & English",
                            chapterId = "bitsat_lr_math",
                            chapterName = "Logical Reasoning",
                            difficulty = "Medium",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 7001,
                                    text = """Q1. Find the missing number in the series:
2, 6, 12, 20, 30, 42, ?""",
                                    options = listOf(
                                        "56",
                                        "54",
                                        "60",
                                        "48"
                                    ),
                                    answerIndex = 0,
                                    explanation = "The pattern is n(n+1): 1×2=2, 2×3=6, 3×4=12, 4×5=20, 5×6=30, 6×7=42, 7×8=56.",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "bitsat_eng_prof",
                    name = "Unit 2: English Proficiency — Vocabulary, Synonyms/Antonyms, Grammar & Rearrangement",
                    subjectId = "bitsat_apt",
                    description = "High-frequency Synonyms, Antonyms, Idioms, Prepositions & Error Spotting",
                    sessions = listOf(
                        PracticeSession(
                            id = "bitsat_eng_set1",
                            title = "BITSAT High-Speed Set 01: English Proficiency",
                            examId = "bitsat",
                            examName = "BITSAT",
                            subjectId = "bitsat_apt",
                            subjectName = "BITSAT Reasoning & English",
                            chapterId = "bitsat_eng_prof",
                            chapterName = "English Proficiency",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 7002,
                                    text = """Q1. Choose the word most nearly OPPOSITE in meaning (Antonym) to 'EPHEMERAL':""",
                                    options = listOf(
                                        "Permanent / Eternal",
                                        "Transient",
                                        "Fragile",
                                        "Fleeting"
                                    ),
                                    answerIndex = 0,
                                    explanation = "'Ephemeral' means lasting for a very short time. Its antonym is Permanent or Eternal.",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                )
            )
        ),
        Subject(
            id = "bitsat_pcm",
            name = "BITSAT Speed Mathematics, Physics & Chemistry",
            examId = "bitsat",
            subtitle = "Fast-Solving Calculus, Conics, Electrodynamics & Physical Chemistry",
            chapters = listOf(
                Chapter(
                    id = "bitsat_pcm_core",
                    name = "Unit 1: Speed Calculus, Coordinate Geometry & Modern Physics",
                    subjectId = "bitsat_pcm",
                    description = "Short-trick Conics, Definite Integrals, Vectors & Atomic Physics",
                    sessions = listOf(
                        PracticeSession(
                            id = "bitsat_pcm_set1",
                            title = "BITSAT Speed PCM Set 01",
                            examId = "bitsat",
                            examName = "BITSAT",
                            subjectId = "bitsat_pcm",
                            subjectName = "BITSAT Speed PCM",
                            chapterId = "bitsat_pcm_core",
                            chapterName = "Speed Math & Physics",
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
                                )
                            )
                        )
                    )
                )
            )
        )
    )

    // 8. OTHER EXAMS & SKILLS
    val otherExamsSubjects: List<Subject> = listOf(
        Subject(
            id = "other_aptitude",
            name = "General Aptitude, Computer Skills & Competitive GK",
            examId = "other_exams",
            subtitle = "All 3 Units: Computer Science & Coding Skills, Quantitative Aptitude & General Science/GK",
            chapters = listOf(
                Chapter(
                    id = "other_cs_quant",
                    name = "Unit 1: Computer Fundamentals, Data Structures & Coding Skills",
                    subjectId = "other_aptitude",
                    description = "Number Systems (Binary/Hex), Time Complexity, Sorting/Searching & OS/DBMS Basics",
                    sessions = listOf(
                        PracticeSession(
                            id = "other_set1",
                            title = "Skills Practice Set 01: Computer Science & Algorithms",
                            examId = "other_exams",
                            examName = "Other Exams & Skills",
                            subjectId = "other_aptitude",
                            subjectName = "Aptitude & Coding Skills",
                            chapterId = "other_cs_quant",
                            chapterName = "Computer & Coding Skills",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 8001,
                                    text = """Q1. What is the binary representation of the decimal number 25?""",
                                    options = listOf(
                                        "11001₂",
                                        "10101₂",
                                        "11010₂",
                                        "11101₂"
                                    ),
                                    answerIndex = 0,
                                    explanation = "25 = 16 + 8 + 1 = 1×2⁴ + 1×2³ + 0×2² + 0×2¹ + 1×2⁰ = 11001₂.",
                                    difficulty = "Easy"
                                ),
                                Question(
                                    id = 8002,
                                    text = """Q2. What is the average time complexity of Binary Search on a sorted array of n elements?""",
                                    options = listOf(
                                        "O(log n)",
                                        "O(n)",
                                        "O(n log n)",
                                        "O(1)"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Binary search halves the search space at each step, resulting in logarithmic time complexity O(log₂ n).",
                                    difficulty = "Easy"
                                )
                            )
                        )
                    )
                ),
                Chapter(
                    id = "other_quant_apt",
                    name = "Unit 2: Quantitative Aptitude — Time & Work, Percentages, Profit & Loss, Speed-Distance",
                    subjectId = "other_aptitude",
                    description = "Arithmetic Shortcuts for Competitive Exams & Placement Tests",
                    sessions = listOf(
                        PracticeSession(
                            id = "other_quant_set1",
                            title = "Skills Practice Set 01: Quantitative Aptitude",
                            examId = "other_exams",
                            examName = "Other Exams & Skills",
                            subjectId = "other_aptitude",
                            subjectName = "Aptitude & Coding Skills",
                            chapterId = "other_quant_apt",
                            chapterName = "Quantitative Aptitude",
                            difficulty = "Easy",
                            durationMinutes = 10,
                            questions = listOf(
                                Question(
                                    id = 8003,
                                    text = """Q1. A can complete a piece of work in 12 days and B can complete it in 24 days.
If they work together, in how many days will they finish the work?""",
                                    options = listOf(
                                        "8 days",
                                        "9 days",
                                        "6 days",
                                        "10 days"
                                    ),
                                    answerIndex = 0,
                                    explanation = "Combined 1-day work = 1/12 + 1/24 = 3/24 = 1/8. Hence they finish the work in 8 days.",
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
