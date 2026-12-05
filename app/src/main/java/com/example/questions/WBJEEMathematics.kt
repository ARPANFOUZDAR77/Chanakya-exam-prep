package com.example.questions

import com.example.data.Chapter
import com.example.data.PracticeSession
import com.example.data.Question
import com.example.data.Subject

object WBJEEMathematics {

    val subject: Subject = Subject(
        id = "wbjee_math",
        name = "Mathematics (WBJEE Paper-I)",
        examId = "wbjee",
        subtitle = "All 7 WBJEE Paper-I Units: Algebra, Trigonometry, Coordinate Geometry, Differential Calculus, Integral Calculus, Differential Equations & Vectors/Probability",
        chapters = listOf(
            Chapter(
                id = "wbjee_math_algebra",
                name = "Unit 1: Algebra — Complex Numbers, Quadratic, Matrices, P&C & Binomial",
                subjectId = "wbjee_math",
                description = "Sets, Relations, Complex Numbers, Matrices & Determinants, Permutations & Combinations, Binomial Theorem & AP/GP/HP",
                sessions = listOf(
                    PracticeSession(
                        id = "wm_alg_set1",
                        title = "Important Questions Set 01: Algebra",
                        examId = "wbjee",
                        examName = "WBJEE",
                        subjectId = "wbjee_math",
                        subjectName = "Mathematics",
                        chapterId = "wbjee_math_algebra",
                        chapterName = "Algebra",
                        difficulty = "Hard",
                        durationMinutes = 15,
                        questions = listOf(
                            Question(
                                id = 2001,
                                text = """Q1. Let ω (omega) be an imaginary cube root of unity (ω ≠ 1).
What is the value of:
(1 + ω - ω²)⁷ ?""",
                                options = listOf(
                                    "-128 ω²",
                                    "128 ω",
                                    "-128 ω",
                                    "64 ω²"
                                ),
                                answerIndex = 0,
                                explanation = "Since 1 + ω + ω² = 0, we have 1 + ω = -ω². Therefore, (1 + ω - ω²)⁷ = (-2ω²)⁷ = -128 ω¹⁴ = -128 (ω³)⁴ ω² = -128 ω².",
                                difficulty = "Medium"
                            ),
                            Question(
                                id = 2002,
                                text = """Q2. If A is a 3 × 3 non-singular matrix such that det(A) = 5,
then what is the value of det(adj A)?""",
                                options = listOf(
                                    "25",
                                    "125",
                                    "5",
                                    "15"
                                ),
                                answerIndex = 0,
                                explanation = "For an n × n matrix A, det(adj A) = |A|^(n - 1). Here n = 3 and |A| = 5, so det(adj A) = 5^(3 - 1) = 5² = 25.",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 2004,
                                text = """Q3. If the roots of x² - bx + c = 0 are two consecutive integers,
then what is the value of b² - 4c?""",
                                options = listOf(
                                    "1",
                                    "0",
                                    "2",
                                    "4"
                                ),
                                answerIndex = 0,
                                explanation = "Let the roots be α and α + 1. Difference of roots |α - β| = √(b² - 4c) / 1 = 1. Squaring both sides gives b² - 4c = 1.",
                                difficulty = "Medium"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "wbjee_math_trig",
                name = "Unit 2: Trigonometry — Ratios, Inverse Trig Functions & Properties of Triangles",
                subjectId = "wbjee_math",
                description = "Compound & Multiple Angles, Trigonometric Equations, Inverse Trigonometric Identities & Sine/Cosine Rules",
                sessions = listOf(
                    PracticeSession(
                        id = "wm_trig_set1",
                        title = "Important Questions Set 01: Trigonometry & ITF",
                        examId = "wbjee",
                        examName = "WBJEE",
                        subjectId = "wbjee_math",
                        subjectName = "Mathematics",
                        chapterId = "wbjee_math_trig",
                        chapterName = "Trigonometry",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 2011,
                                text = """Q1. What is the principal value of:
tan⁻¹(1) + cos⁻¹(-1/2) + sin⁻¹(-1/2) ?""",
                                options = listOf(
                                    "3π / 4",
                                    "π / 2",
                                    "π / 4",
                                    "5π / 6"
                                ),
                                answerIndex = 0,
                                explanation = "tan⁻¹(1) = π/4, and cos⁻¹(x) + sin⁻¹(x) = π/2 for any x ∈ [-1, 1]. Thus π/4 + π/2 = 3π/4.",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 2012,
                                text = """Q2. What is the maximum value of f(θ) = 3 sin θ + 4 cos θ + 5?""",
                                options = listOf(
                                    "10",
                                    "5",
                                    "12",
                                    "7"
                                ),
                                answerIndex = 0,
                                explanation = "Maximum value of a sin θ + b cos θ is √(a² + b²) = √(3² + 4²) = 5. Hence maximum value of f(θ) is 5 + 5 = 10.",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "wbjee_math_coord",
                name = "Unit 3: Coordinate Geometry (2D) — Straight Lines, Circles & Conic Sections",
                subjectId = "wbjee_math",
                description = "Locus, Straight Lines, Pair of Lines, Circles, Parabola, Ellipse & Hyperbola",
                sessions = listOf(
                    PracticeSession(
                        id = "wm_coord_set1",
                        title = "Important Questions Set 01: Straight Lines & Conics",
                        examId = "wbjee",
                        examName = "WBJEE",
                        subjectId = "wbjee_math",
                        subjectName = "Mathematics",
                        chapterId = "wbjee_math_coord",
                        chapterName = "Coordinate Geometry (2D)",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 2021,
                                text = """Q1. What is the length of the latus rectum and focus of the parabola y² = 12x?""",
                                options = listOf(
                                    "Latus Rectum = 12, Focus = (3, 0)",
                                    "Latus Rectum = 6, Focus = (3, 0)",
                                    "Latus Rectum = 12, Focus = (0, 3)",
                                    "Latus Rectum = 4, Focus = (4, 0)"
                                ),
                                answerIndex = 0,
                                explanation = "Comparing y² = 12x with y² = 4ax gives 4a = 12 (length of latus rectum) and a = 3, so focus is (a, 0) = (3, 0).",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 2022,
                                text = """Q2. What is the eccentricity e of the ellipse x² / 25 + y² / 16 = 1?""",
                                options = listOf(
                                    "3 / 5",
                                    "4 / 5",
                                    "9 / 25",
                                    "5 / 3"
                                ),
                                answerIndex = 0,
                                explanation = "Here a² = 25, b² = 16. Eccentricity e = √(1 - b²/a²) = √(1 - 16/25) = √(9/25) = 3/5.",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "wbjee_math_diff_calc",
                name = "Unit 4: Differential Calculus — Limits, Continuity, Derivatives & AOD",
                subjectId = "wbjee_math",
                description = "Functions, Limits, Continuity, Differentiability, Tangents & Normals, Maxima & Minima, Rolle's & LMVT",
                sessions = listOf(
                    PracticeSession(
                        id = "wm_diff_set1",
                        title = "Important Questions Set 01: Differential Calculus",
                        examId = "wbjee",
                        examName = "WBJEE",
                        subjectId = "wbjee_math",
                        subjectName = "Mathematics",
                        chapterId = "wbjee_math_diff_calc",
                        chapterName = "Differential Calculus",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 2005,
                                text = """Q1. What is the value of lim (x → 0) [ (sin 5x) / (tan 3x) ] ?""",
                                options = listOf(
                                    "5 / 3",
                                    "3 / 5",
                                    "1",
                                    "15"
                                ),
                                answerIndex = 0,
                                explanation = "Since lim(x→0) (sin kx)/(kx) = 1 and lim(x→0) (tan mx)/(mx) = 1, the ratio simplifies to 5x / 3x = 5/3.",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 2031,
                                text = """Q2. What is the minimum value of f(x) = x^x for x > 0?""",
                                options = listOf(
                                    "e^(-1/e) at x = 1/e",
                                    "e^(1/e) at x = e",
                                    "1 at x = 1",
                                    "0"
                                ),
                                answerIndex = 0,
                                explanation = "f'(x) = x^x (1 + ln x) = 0 gives ln x = -1 ⇒ x = 1/e. Thus minimum value is (1/e)^(1/e) = e^(-1/e).",
                                difficulty = "Medium"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "wbjee_math_int_calc",
                name = "Unit 5: Integral Calculus — Indefinite, Definite Integrals & Area Under Curves",
                subjectId = "wbjee_math",
                description = "Integration by Substitution & Parts, Properties of Definite Integrals, Area Bounded by Curves",
                sessions = listOf(
                    PracticeSession(
                        id = "wm_int_set1",
                        title = "Important Questions Set 01: Integral Calculus",
                        examId = "wbjee",
                        examName = "WBJEE",
                        subjectId = "wbjee_math",
                        subjectName = "Mathematics",
                        chapterId = "wbjee_math_int_calc",
                        chapterName = "Integral Calculus",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 2003,
                                text = """Q1. What is the value of the definite integral:
I = ∫₀^(π/2) [ √(sin x) / (√(sin x) + √(cos x)) ] dx ?""",
                                options = listOf(
                                    "π / 4",
                                    "π / 2",
                                    "1",
                                    "0"
                                ),
                                answerIndex = 0,
                                explanation = "Using the King's property ∫₀^a f(x)dx = ∫₀^a f(a - x)dx, adding I + I gives ∫₀^(π/2) 1 dx = π/2. Hence I = π/4.",
                                difficulty = "Medium"
                            ),
                            Question(
                                id = 2041,
                                text = """Q2. What is the value of ∫ e^x [ f(x) + f'(x) ] dx ?""",
                                options = listOf(
                                    "e^x f(x) + C",
                                    "e^x f'(x) + C",
                                    "f(x) + C",
                                    "e^x + f(x) + C"
                                ),
                                answerIndex = 0,
                                explanation = "By integration by parts, d/dx [e^x f(x)] = e^x f(x) + e^x f'(x), so the integral is e^x f(x) + C.",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "wbjee_math_diff_eq",
                name = "Unit 6: Differential Equations — Order, Degree, Linear & Homogeneous ODEs",
                subjectId = "wbjee_math",
                description = "Order and Degree, Variable Separable, Homogeneous & First-Order Linear Differential Equations (Integrating Factor)",
                sessions = listOf(
                    PracticeSession(
                        id = "wm_ode_set1",
                        title = "Important Questions Set 01: Differential Equations",
                        examId = "wbjee",
                        examName = "WBJEE",
                        subjectId = "wbjee_math",
                        subjectName = "Mathematics",
                        chapterId = "wbjee_math_diff_eq",
                        chapterName = "Differential Equations",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 2051,
                                text = """Q1. What is the Integrating Factor (I.F.) of the linear differential equation:
dy/dx + (y / x) = x² ?""",
                                options = listOf(
                                    "x",
                                    "e^x",
                                    "1 / x",
                                    "ln x"
                                ),
                                answerIndex = 0,
                                explanation = "Here P(x) = 1/x. Therefore I.F. = e^(∫ (1/x) dx) = e^(ln x) = x.",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 2052,
                                text = """Q2. The general solution of dy/dx = e^(x - y) is:""",
                                options = listOf(
                                    "e^y = e^x + C",
                                    "e^(-y) = e^x + C",
                                    "y = x + C",
                                    "e^(x+y) = C"
                                ),
                                answerIndex = 0,
                                explanation = "Separating variables: e^y dy = e^x dx. Integrating both sides gives e^y = e^x + C.",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            ),
            Chapter(
                id = "wbjee_math_vec_prob",
                name = "Unit 7: Vectors, 3D Geometry & Probability",
                subjectId = "wbjee_math",
                description = "Dot & Cross Product, Lines & Planes in 3D, Conditional Probability, Bayes' Theorem & Binomial Distribution",
                sessions = listOf(
                    PracticeSession(
                        id = "wm_vec_set1",
                        title = "Important Questions Set 01: Vectors, 3D & Probability",
                        examId = "wbjee",
                        examName = "WBJEE",
                        subjectId = "wbjee_math",
                        subjectName = "Mathematics",
                        chapterId = "wbjee_math_vec_prob",
                        chapterName = "Vectors, 3D & Probability",
                        difficulty = "Medium",
                        durationMinutes = 10,
                        questions = listOf(
                            Question(
                                id = 2061,
                                text = """Q1. For what value of λ are the vectors a = 2i + λj + k and b = i - 2j + 3k perpendicular to each other?""",
                                options = listOf(
                                    "λ = 5 / 2",
                                    "λ = -5 / 2",
                                    "λ = 2",
                                    "λ = 1"
                                ),
                                answerIndex = 0,
                                explanation = "For perpendicular vectors, a · b = 0 ⇒ (2)(1) + (λ)(-2) + (1)(3) = 0 ⇒ 5 - 2λ = 0 ⇒ λ = 5/2.",
                                difficulty = "Easy"
                            ),
                            Question(
                                id = 2062,
                                text = """Q2. Two fair dice are rolled simultaneously. What is the probability of getting a sum equal to 7?""",
                                options = listOf(
                                    "1 / 6",
                                    "1 / 12",
                                    "5 / 36",
                                    "7 / 36"
                                ),
                                answerIndex = 0,
                                explanation = "Favorable outcomes for sum 7 are (1,6), (2,5), (3,4), (4,3), (5,2), (6,1) = 6 outcomes out of 36. Probability = 6/36 = 1/6.",
                                difficulty = "Easy"
                            )
                        )
                    )
                )
            )
        )
    )
}
