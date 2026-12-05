package com.example.questions

import com.example.data.Chapter
import com.example.data.PracticeSession
import com.example.data.Question
import com.example.data.Subject

object WBJEEPhysics {

    val subject: Subject = Subject(
        id = "wbjee_phys",
        name = "Physics (WBJEE Paper-II)",
        examId = "wbjee",
        subtitle = "All 7 WBJEE Physics Units: Mechanics, Gravitation/Fluids, Heat & Thermodynamics, Waves, Electrostatics & Current, Magnetism/EMI, Optics & Modern Physics",
        chapters = listOf(
            Chapter(
                id = "wbjee_phys_mech",
                name = "Unit 1: Kinematics, Laws of Motion, Work-Energy & Rotational Dynamics",
                subjectId = "wbjee_phys",
                description = "Dimensions, Projectile Motion, Friction, Collisions, Center of Mass, Torque & Moment of Inertia",
                sessions = listOf(
                    PracticeSession(
                        id = "wp_mech_set1",
                        title = "Important Questions Set 01: Mechanics & Rotation",
                        examId = "wbjee",
                        examName = "WBJEE",
                        subjectId = "wbjee_phys",
                        subjectName = "Physics",
                        chapterId = "wbjee_phys_mech",
                        chapterName = "Mechanics & Rotational Motion",
                        difficulty = "Medium",
                        durationMinutes = 12,
                        questions = listOf(
                            Question(
                                id = 2101,
                                text = """Q1. A projectile is fired at an angle of 45° with the horizontal with kinetic energy K.
At the highest point of its trajectory, its kinetic energy will be:""",
                                options = listOf(
                                    "K / 2",
                                    "K / √2",
                                    "K",
                                    "Zero"
                                ),
                                answerIndex = 0,
                                explanation = "At highest point, velocity is v = u cos 45° = u / √2. Therefore, K_top = ½ m (u/√2)² = K / 2.",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 2104,
                                text = """Q2. What is the dimensional formula of Planck's constant (h)?""",
                                options = listOf(
                                    "[M L² T⁻¹]",
                                    "[M L² T⁻²]",
                                    "[M L T⁻¹]",
                                    "[M L² T⁻³]"
                                ),
                                answerIndex = 0,
                                explanation = "Since E = hν, h = E / ν = [M L² T⁻²] / [T⁻¹] = [M L² T⁻¹], which is the same as angular momentum.",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 2111,
                                text = """Q3. What is the moment of inertia of a uniform solid sphere of mass M and radius R about its diameter?""",
                                options = listOf(
                                    "(2 / 5) M R²",
                                    "(2 / 3) M R²",
                                    "(1 / 2) M R²",
                                    "(7 / 5) M R²"
                                ),
                                answerIndex = 0,
                                explanation = "For a uniform solid sphere about its central diameter, I = (2/5) MR²; for a hollow thin spherical shell, I = (2/3) MR².",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "wbjee_phys_grav_fluids",
                name = "Unit 2: Gravitation, Elasticity & Properties of Bulk Matter (Fluids)",
                subjectId = "wbjee_phys",
                description = "Kepler's Laws, Escape Velocity, Satellites, Young's Modulus, Surface Tension, Viscosity & Bernoulli's Principle",
                sessions = listOf(
                    PracticeSession(
                        id = "wp_grav_set1",
                        title = "Important Questions Set 01: Gravitation & Fluid Mechanics",
                        examId = "wbjee",
                        examName = "WBJEE",
                        subjectId = "wbjee_phys",
                        subjectName = "Physics",
                        chapterId = "wbjee_phys_grav_fluids",
                        chapterName = "Gravitation & Bulk Matter",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 2121,
                                text = """Q1. The ratio of escape velocity (v_e) to orbital velocity (v_o) for a satellite orbiting close to the Earth's surface is:""",
                                options = listOf(
                                    "√2 : 1",
                                    "2 : 1",
                                    "1 : √2",
                                    "1 : 1"
                                ),
                                answerIndex = 0,
                                explanation = "v_e = √(2gR) and v_o = √(gR), so v_e / v_o = √2.",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 2122,
                                text = """Q2. According to Stokes' Law, the terminal velocity of a small spherical raindrop of radius r falling through a viscous fluid is proportional to:""",
                                options = listOf(
                                    "r²",
                                    "r",
                                    "1 / r",
                                    "r³"
                                ),
                                answerIndex = 0,
                                explanation = "Terminal velocity v_t = [2 r² (ρ - σ) g] / (9 η), hence v_t ∝ r².",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "wbjee_phys_thermo",
                name = "Unit 3: Heat, Thermodynamics & Kinetic Theory of Gases (KTG)",
                subjectId = "wbjee_phys",
                description = "First & Second Laws of Thermodynamics, Isothermal/Adiabatic Processes, Carnot Cycle, RMS Speed & Equipartition of Energy",
                sessions = listOf(
                    PracticeSession(
                        id = "wp_thermo_set1",
                        title = "Important Questions Set 01: Thermodynamics & KTG",
                        examId = "wbjee",
                        examName = "WBJEE",
                        subjectId = "wbjee_phys",
                        subjectName = "Physics",
                        chapterId = "wbjee_phys_thermo",
                        chapterName = "Thermodynamics & KTG",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 2131,
                                text = """Q1. What is the ratio of specific heats (γ = C_p / C_v) for an ideal monoatomic gas and a rigid diatomic gas respectively?""",
                                options = listOf(
                                    "Monoatomic: 5/3 (1.67); Diatomic: 7/5 (1.4)",
                                    "Monoatomic: 7/5; Diatomic: 5/3",
                                    "Monoatomic: 4/3; Diatomic: 5/3",
                                    "Both are 1.4"
                                ),
                                answerIndex = 0,
                                explanation = "γ = 1 + 2/f. For monoatomic gas f = 3 ⇒ γ = 5/3; for rigid diatomic gas f = 5 ⇒ γ = 7/5.",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 2132,
                                text = """Q2. Root Mean Square (RMS) speed of gas molecules at absolute temperature T is given by:""",
                                options = listOf(
                                    "v_rms = √(3RT / M)",
                                    "v_rms = √(2RT / M)",
                                    "v_rms = √(8RT / πM)",
                                    "v_rms = 3RT / M"
                                ),
                                answerIndex = 0,
                                explanation = "v_rms = √(3RT/M), most probable speed v_mp = √(2RT/M), and average speed v_avg = √(8RT/πM).",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "wbjee_phys_waves",
                name = "Unit 4: Oscillations (SHM) & Waves (Acoustics)",
                subjectId = "wbjee_phys",
                description = "Simple Harmonic Motion, Spring-Mass & Simple Pendulum, Standing Waves in Organ Pipes, Beats & Doppler Effect",
                sessions = listOf(
                    PracticeSession(
                        id = "wp_waves_set1",
                        title = "Important Questions Set 01: SHM & Wave Motion",
                        examId = "wbjee",
                        examName = "WBJEE",
                        subjectId = "wbjee_phys",
                        subjectName = "Physics",
                        chapterId = "wbjee_phys_waves",
                        chapterName = "Oscillations & Waves",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 2141,
                                text = """Q1. In Simple Harmonic Motion (SHM) with amplitude A and angular frequency ω, what is the maximum velocity and maximum acceleration?""",
                                options = listOf(
                                    "v_max = ωA and a_max = ω²A",
                                    "v_max = ω²A and a_max = ωA",
                                    "v_max = A / ω and a_max = A / ω²",
                                    "v_max = ½ ωA²"
                                ),
                                answerIndex = 0,
                                explanation = "In SHM x = A sin(ωt), velocity v = ω√(A² - x²) has max value ωA at x = 0, and |a| = ω²|x| has max value ω²A at x = ±A.",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 2142,
                                text = """Q2. In a closed organ pipe of length L, the fundamental frequency of vibration (v = speed of sound) is:""",
                                options = listOf(
                                    "v / (4L)",
                                    "v / (2L)",
                                    "v / L",
                                    "2v / L"
                                ),
                                answerIndex = 0,
                                explanation = "A closed organ pipe has a node at the closed end and an antinode at the open end, so L = λ/4 ⇒ f₁ = v / (4L).",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "wbjee_phys_electro_curr",
                name = "Unit 5: Electrostatics, Capacitance & Current Electricity",
                subjectId = "wbjee_phys",
                description = "Gauss's Law, Electric Dipole, Capacitors & Dielectrics, Kirchhoff's Laws, Wheatstone Bridge & Potentiometer",
                sessions = listOf(
                    PracticeSession(
                        id = "wp_electro_set1",
                        title = "Important Questions Set 01: Electrostatics & Circuits",
                        examId = "wbjee",
                        examName = "WBJEE",
                        subjectId = "wbjee_phys",
                        subjectName = "Physics",
                        chapterId = "wbjee_phys_electro_curr",
                        chapterName = "Electrostatics & Current",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 2102,
                                text = """Q1. Two capacitors of capacitances 3 μF and 6 μF are connected in series across a 12 V battery.
What is the equivalent capacitance of the combination?""",
                                options = listOf(
                                    "2 μF",
                                    "9 μF",
                                    "4.5 μF",
                                    "18 μF"
                                ),
                                answerIndex = 0,
                                explanation = "In series: C_eq = (C₁ × C₂) / (C₁ + C₂) = (3 × 6) / (3 + 6) = 18 / 9 = 2 μF.",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 2151,
                                text = """Q2. What is the electric flux Φ passing through a closed surface enclosing an electric dipole of dipole moment p?""",
                                options = listOf(
                                    "Zero",
                                    "q / ε₀",
                                    "2q / ε₀",
                                    "p / ε₀"
                                ),
                                answerIndex = 0,
                                explanation = "An electric dipole consists of charges +q and -q, so net enclosed charge Q_enc = 0. By Gauss's Law, Φ = Q_enc / ε₀ = 0.",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "wbjee_phys_mag_emi",
                name = "Unit 6: Magnetic Effects of Current, EMI & Alternating Current (AC)",
                subjectId = "wbjee_phys",
                description = "Biot-Savart Law, Ampere's Law, Lorentz Force, Cyclotron, Faraday's Laws, LCR Resonance & Transformers",
                sessions = listOf(
                    PracticeSession(
                        id = "wp_mag_set1",
                        title = "Important Questions Set 01: Magnetism, EMI & AC",
                        examId = "wbjee",
                        examName = "WBJEE",
                        subjectId = "wbjee_phys",
                        subjectName = "Physics",
                        chapterId = "wbjee_phys_mag_emi",
                        chapterName = "Magnetism, EMI & AC",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 2161,
                                text = """Q1. At resonance in a series LCR alternating current circuit, the power factor (cos φ) and phase difference φ between voltage and current are:""",
                                options = listOf(
                                    "Power factor = 1 and Phase difference φ = 0°",
                                    "Power factor = 0 and Phase difference φ = 90°",
                                    "Power factor = 0.5 and φ = 60°",
                                    "Power factor = 1/√2 and φ = 45°"
                                ),
                                answerIndex = 0,
                                explanation = "At resonance X_L = X_C, impedance Z = R (purely resistive), so current and voltage are in phase (φ = 0°, cos φ = 1).",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 2162,
                                text = """Q2. The magnetic field B at the center of a circular coil of radius R carrying current I (with N turns) is:""",
                                options = listOf(
                                    "μ₀ N I / (2R)",
                                    "μ₀ N I / (2πR)",
                                    "μ₀ N I / R",
                                    "μ₀ I / (4πR)"
                                ),
                                answerIndex = 0,
                                explanation = "By Biot-Savart law, B_center = μ₀ N I / (2R).",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "wbjee_phys_optics_modern",
                name = "Unit 7: Ray & Wave Optics, Modern Physics & Semiconductors",
                subjectId = "wbjee_phys",
                description = "Lens Maker's Formula, YDSE Interference, Photoelectric Effect, de Broglie Wavelength, Bohr Atom, Nuclear Physics & Logic Gates",
                sessions = listOf(
                    PracticeSession(
                        id = "wp_modern_set1",
                        title = "Important Questions Set 01: Optics, Modern Physics & Logic Gates",
                        examId = "wbjee",
                        examName = "WBJEE",
                        subjectId = "wbjee_phys",
                        subjectName = "Physics",
                        chapterId = "wbjee_phys_optics_modern",
                        chapterName = "Optics & Modern Physics",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 2103,
                                text = """Q1. The de Broglie wavelength λ associated with an electron accelerated through a potential difference V volts is approximately:""",
                                options = listOf(
                                    "12.27 / √V  Å",
                                    "122.7 / V  Å",
                                    "1.227 / √V  nm",
                                    "6.63 / √V  Å"
                                ),
                                answerIndex = 0,
                                explanation = "λ = h / √(2 m e V). Substituting standard constants gives λ ≈ 12.27 / √V Å (Angstroms).",
                                difficulty = "Medium"
                            ),
                            Question(
                                id = 2171,
                                text = """Q2. Which two logic gates are known as 'Universal Logic Gates'?""",
                                options = listOf(
                                    "NAND and NOR gates",
                                    "AND and OR gates",
                                    "XOR and XNOR gates",
                                    "NOT and AND gates"
                                ),
                                answerIndex = 0,
                                explanation = "Any Boolean function or basic logic gate (AND, OR, NOT) can be implemented using only NAND gates or only NOR gates.",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            )
        )
    )
}
