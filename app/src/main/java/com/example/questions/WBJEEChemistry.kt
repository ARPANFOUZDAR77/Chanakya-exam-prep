package com.example.questions

import com.example.data.Chapter
import com.example.data.PracticeSession
import com.example.data.Question
import com.example.data.Subject

object WBJEEChemistry {

    val subject: Subject = Subject(
        id = "wbjee_chem",
        name = "Chemistry (WBJEE Paper-II)",
        examId = "wbjee",
        subtitle = "All 6 WBJEE Chemistry Units: Atomic Structure & Bonding, Thermodynamics & Equilibrium, Kinetics & Electrochemistry, Inorganic (s/p/d/f & Coordination), Organic GOC/Hydrocarbons, Functional Organic & Biomolecules",
        chapters = listOf(
            Chapter(
                id = "wbjee_chem_atomic_bond",
                name = "Unit 1: Mole Concept, Atomic Structure, Periodicity & Chemical Bonding",
                subjectId = "wbjee_chem",
                description = "Stoichiometry, Quantum Numbers, VSEPR Theory, Hybridization & Molecular Orbital Theory (MOT)",
                sessions = listOf(
                    PracticeSession(
                        id = "wc_bond_set1",
                        title = "Important Questions Set 01: Atomic Structure & Bonding",
                        examId = "wbjee",
                        examName = "WBJEE",
                        subjectId = "wbjee_chem",
                        subjectName = "Chemistry",
                        chapterId = "wbjee_chem_atomic_bond",
                        chapterName = "Atomic Structure & Bonding",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 2201,
                                text = """Q1. What is the hybridization and geometry of the central Xenon atom in XeF₄?""",
                                options = listOf(
                                    "sp³d² and Square Planar",
                                    "sp³ and Tetrahedral",
                                    "sp³d and See-Saw",
                                    "sp³d² and Octahedral"
                                ),
                                answerIndex = 0,
                                explanation = "Xe has 8 valence electrons. In XeF₄, there are 4 bond pairs and 2 lone pairs (steric number 6 = sp³d²), resulting in a square planar molecular geometry.",
                                difficulty = "Medium"
                            ),
                            Question(
                                id = 2211,
                                text = """Q2. According to Molecular Orbital Theory (MOT), what is the bond order and magnetic nature of O₂ molecule?""",
                                options = listOf(
                                    "Bond Order = 2.0 and Paramagnetic (2 unpaired electrons in π* orbitals)",
                                    "Bond Order = 2.0 and Diamagnetic",
                                    "Bond Order = 3.0 and Diamagnetic",
                                    "Bond Order = 1.5 and Paramagnetic"
                                ),
                                answerIndex = 0,
                                explanation = "O₂ has 10 bonding and 6 antibonding electrons, so Bond Order = (10 - 6)/2 = 2.0, with two unpaired electrons in π*2p orbitals making it paramagnetic.",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "wbjee_chem_thermo_eq",
                name = "Unit 2: Chemical Thermodynamics, Solutions & Ionic Equilibrium",
                subjectId = "wbjee_chem",
                description = "Enthalpy, Entropy, Gibbs Free Energy (ΔG), Colligative Properties, pH, Buffers & Solubility Product (K_sp)",
                sessions = listOf(
                    PracticeSession(
                        id = "wc_thermo_set1",
                        title = "Important Questions Set 01: Thermodynamics & Equilibrium",
                        examId = "wbjee",
                        examName = "WBJEE",
                        subjectId = "wbjee_chem",
                        subjectName = "Chemistry",
                        chapterId = "wbjee_chem_thermo_eq",
                        chapterName = "Thermodynamics & Equilibrium",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 2204,
                                text = """Q1. Which among the following aqueous solutions has the highest pH value at 25°C?""",
                                options = listOf(
                                    "0.1 M Na₂CO₃",
                                    "0.1 M NaCl",
                                    "0.1 M NH₄Cl",
                                    "0.1 M CH₃COOH"
                                ),
                                answerIndex = 0,
                                explanation = "Na₂CO₃ is a salt of a strong base (NaOH) and weak acid (H₂CO₃). Anionic hydrolysis produces OH⁻ ions, making the solution strongly alkaline (pH > 11).",
                                difficulty = "Medium"
                            ),
                            Question(
                                id = 2221,
                                text = """Q2. For a chemical reaction to be spontaneous at all temperatures, what must be the signs of ΔH and ΔS?""",
                                options = listOf(
                                    "ΔH < 0 (Exothermic) and ΔS > 0",
                                    "ΔH > 0 and ΔS < 0",
                                    "ΔH > 0 and ΔS > 0",
                                    "ΔH < 0 and ΔS < 0"
                                ),
                                answerIndex = 0,
                                explanation = "Since ΔG = ΔH - TΔS, when ΔH < 0 and ΔS > 0, ΔG is always negative at any absolute temperature T.",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "wbjee_chem_kin_electro",
                name = "Unit 3: Electrochemistry, Redox & Chemical Kinetics",
                subjectId = "wbjee_chem",
                description = "Nernst Equation, Faraday's Laws, Kohlrausch's Law, Rate Law, Order of Reaction, Half-Life & Arrhenius Equation",
                sessions = listOf(
                    PracticeSession(
                        id = "wc_kin_set1",
                        title = "Important Questions Set 01: Kinetics & Electrochemistry",
                        examId = "wbjee",
                        examName = "WBJEE",
                        subjectId = "wbjee_chem",
                        subjectName = "Chemistry",
                        chapterId = "wbjee_chem_kin_electro",
                        chapterName = "Kinetics & Electrochemistry",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 2202,
                                text = """Q1. For a first-order chemical reaction with rate constant k = 0.693 min⁻¹,
what is the half-life (t₁/₂) of the reaction?""",
                                options = listOf(
                                    "1.0 minute",
                                    "2.0 minutes",
                                    "0.5 minute",
                                    "1.44 minutes"
                                ),
                                answerIndex = 0,
                                explanation = "For a first-order reaction, t₁/₂ = 0.693 / k = 0.693 / 0.693 min⁻¹ = 1.0 minute.",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 2231,
                                text = """Q2. How many Faradays of electricity are required to deposit 1 mole of Aluminum (Al) from molten Al₂O₃?""",
                                options = listOf(
                                    "3 Faradays (3 × 96500 C)",
                                    "1 Faraday",
                                    "2 Faradays",
                                    "6 Faradays"
                                ),
                                answerIndex = 0,
                                explanation = "Reduction half-reaction is Al³⁺ + 3e⁻ → Al(s), so 3 moles of electrons (3 Faradays) are required per mole of Al.",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "wbjee_chem_inorganic",
                name = "Unit 4: Inorganic Chemistry — p-Block, d & f-Block & Coordination Compounds",
                subjectId = "wbjee_chem",
                description = "Transition Elements, Lanthanide Contraction, KMnO₄/K₂Cr₂O₇, Coordination Nomenclature, CFT & Isomerism",
                sessions = listOf(
                    PracticeSession(
                        id = "wc_inorg_set1",
                        title = "Important Questions Set 01: Coordination & Transition Elements",
                        examId = "wbjee",
                        examName = "WBJEE",
                        subjectId = "wbjee_chem",
                        subjectName = "Chemistry",
                        chapterId = "wbjee_chem_inorganic",
                        chapterName = "Inorganic & Coordination",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 2241,
                                text = """Q1. What is the oxidation state and coordination number of Cobalt in [Co(en)₂Cl₂]Cl (where en = ethylenediamine)?""",
                                options = listOf(
                                    "Oxidation State = +3, Coordination Number = 6",
                                    "Oxidation State = +2, Coordination Number = 4",
                                    "Oxidation State = +3, Coordination Number = 4",
                                    "Oxidation State = +2, Coordination Number = 6"
                                ),
                                answerIndex = 0,
                                explanation = "Since 'en' is a neutral bidentate ligand and there are 3 Cl⁻ ions total, oxidation state of Co is +3 and coordination number is 2×2 + 2 = 6.",
                                difficulty = "Medium"
                            ),
                            Question(
                                id = 2242,
                                text = """Q2. Why do Zr (Zirconium, 4d) and Hf (Hafnium, 5d) have almost identical atomic and ionic radii?""",
                                options = listOf(
                                    "Due to Lanthanide Contraction (poor shielding by 4f electrons)",
                                    "Due to Inert Pair Effect",
                                    "Due to same principal quantum number",
                                    "Due to diagonal relationship"
                                ),
                                answerIndex = 0,
                                explanation = "Poor shielding of nuclear charge by 4f electrons causes Lanthanide Contraction, making 4d and 5d transition elements have nearly identical radii.",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "wbjee_chem_org_goc",
                name = "Unit 5: General Organic Chemistry (GOC), Isomerism & Hydrocarbons",
                subjectId = "wbjee_chem",
                description = "IUPAC Nomenclature, Inductive/Resonance/Hyperconjugation, Carbocations, Optical Isomerism, Alkanes, Alkenes, Alkynes & Benzene",
                sessions = listOf(
                    PracticeSession(
                        id = "wc_goc_set1",
                        title = "Important Questions Set 01: GOC & Hydrocarbons",
                        examId = "wbjee",
                        examName = "WBJEE",
                        subjectId = "wbjee_chem",
                        subjectName = "Chemistry",
                        chapterId = "wbjee_chem_org_goc",
                        chapterName = "GOC & Hydrocarbons",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 2251,
                                text = """Q1. What is the correct order of stability of carbocations?""",
                                options = listOf(
                                    "Tertiary (3°) > Secondary (2°) > Primary (1°) > CH₃⁺",
                                    "Primary (1°) > Secondary (2°) > Tertiary (3°)",
                                    "CH₃⁺ > 1° > 2° > 3°",
                                    "2° > 3° > 1°"
                                ),
                                answerIndex = 0,
                                explanation = "Due to +I effect and hyperconjugation (9 α-hydrogens in (CH₃)₃C⁺), tertiary (3°) carbocations are most stable.",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 2252,
                                text = """Q2. According to Hückel's Rule, an aromatic cyclic conjugated planar species must possess how many π (pi) electrons?""",
                                options = listOf(
                                    "(4n + 2) π electrons (where n = 0, 1, 2, ...)",
                                    "4n π electrons",
                                    "2n π electrons",
                                    "(2n + 1) π electrons"
                                ),
                                answerIndex = 0,
                                explanation = "Hückel's rule states that planar cyclic conjugated systems with (4n + 2) π electrons (e.g., 6 π electrons in Benzene for n=1) are aromatic.",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "wbjee_chem_phys_org",
                name = "Unit 6: Haloalkanes, Alcohols/Phenols, Carbonyls, Amines & Biomolecules",
                subjectId = "wbjee_chem",
                description = "SN1/SN2 Mechanisms, Reimer-Tiemann, Aldol, Cannizzaro, Diazonium Salts, Carbohydrates, Proteins & Nucleic Acids",
                sessions = listOf(
                    PracticeSession(
                        id = "wc_chem_set1",
                        title = "Important Questions Set 01: Named Reactions & Biomolecules",
                        examId = "wbjee",
                        examName = "WBJEE",
                        subjectId = "wbjee_chem",
                        subjectName = "Chemistry",
                        chapterId = "wbjee_chem_phys_org",
                        chapterName = "Functional Organic & Biomolecules",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 2203,
                                text = """Q1. Phenol on treatment with chloroform (CHCl₃) and aqueous NaOH at 340 K followed by acidification yields Salicylaldehyde.
This reaction is known as:""",
                                options = listOf(
                                    "Reimer-Tiemann Reaction",
                                    "Kolbe's Reaction",
                                    "Cannizzaro Reaction",
                                    "Aldol Condensation"
                                ),
                                answerIndex = 0,
                                explanation = "Reimer-Tiemann reaction introduces an ortho-formyl (-CHO) group onto the phenol ring using CHCl₃ + aq. NaOH via a dichlorocarbene (:CCl₂) intermediate.",
                                difficulty = "Medium"
                            ),
                            Question(
                                id = 2261,
                                text = """Q2. Which nitrogenous base is present in RNA but NOT in DNA?""",
                                options = listOf(
                                    "Uracil (U) — replaces Thymine (T)",
                                    "Adenine (A)",
                                    "Guanine (G)",
                                    "Cytosine (C)"
                                ),
                                answerIndex = 0,
                                explanation = "RNA contains Adenine, Guanine, Cytosine, and Uracil (U), whereas DNA contains Thymine (T) instead of Uracil.",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            )
        )
    )
}
