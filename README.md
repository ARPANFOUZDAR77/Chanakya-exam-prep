# Chanakya — Complete Offline Exam Preparation Suite

**Created & Engineered by Arpan Fouzdar**

**Chanakya** is a fast, lightweight, 100% free and offline native Android application built for board and competitive exam preparation. It features **100,300+ curated and topic-distributed Multiple-Choice Questions (MCQs)** across **16 major exam categories**, **4 interactive practice modes**, a **Target Exam Enrollment System**, **Dark/Light educational themes**, and a **proprietary multi-layer military-grade encrypted backup system (`.cnkv` / Tactical Morse Code)** for device-to-device progress migration.

---

## Key Highlights

- **100% Free & Offline**: Works immediately after installation without internet connectivity, accounts, login screens, subscriptions, ads, or backend servers.
- **100,300+ Offline MCQs**: Covers 16 exam categories, all official subjects, chapters (topics), and subtopics with detailed step-by-step explanations.
- **Non-Patterned Answer Randomization**: Every question's 4 answer options (`A`, `B`, `C`, `D`) are permuted using a 64-bit **SplitMix64 avalanche mixer** across all `4! = 24` option permutations so correct answers are uniformly and unpredictably distributed with zero pattern and never fixed to Option A.
- **Zero-Lag O(1) Virtual Question Engine**: Uses an on-demand `VirtualTopicQuestionList` (`AbstractList<Question>`) and binary-indexed session descriptors so browsing 100,000+ questions and 1,600+ practice sets takes zero startup time and minimal RAM.
- **Target Exam Enrollment**: Users can enroll in any exam category (e.g., *Madhyamik*, *WBJEE*, *JEE Main*, *NEET*, *UPSC CSE*, *WBCS*, *SSC CGL*, *GATE*) to lock the dashboard, quick actions, and practice studio to their target exam, and switch or clear enrollment anytime.
- **Online Exam Logo Loader with Offline Fallback**: Automatically loads official exam board logos when online with multi-URL fallback chains and disk/memory caching, and falls back to crisp offline vector icons when offline.
- **Military-Grade Data Export & Import (`.cnkv`)**: Proprietary non-JSON binary & tactical Morse code vault combining **Enigma 3-Rotor Polyalphabetic Substitution (Wehrmacht I–II–III + Reflector UKW-B)**, **PBKDF2-HMAC-SHA256**, **AES-256-GCM**, and **HMAC-SHA256** tamper verification.
- **Hardened APK & Anti-Reverse-Engineering**: Aggressive R8/ProGuard code shrinking, class/method obfuscation, package flattening, anti-debug checks, and in-memory Enigma text shielding.

---

## Supported Exam Categories & Full Syllabus Coverage (16 Exams)

| # | Exam Category | Board / Target | Included Subjects & Topics |
|---|---------------|----------------|----------------------------|
| 1 | **Madhyamik** | WBBSE Class 10 | **Bengali** (*সাহিত্য সঞ্চয়ন: জ্ঞানচক্ষু, বহুরূপী, পথের দাবী, অদল বদল, নদীর বিদ্রোহ; কবিতা: অসুখী একজন, আয় আরো বেঁধে বেঁধে থাকি, আফ্রিকা, অভিষেক, প্রলয়োল্লাস, সিন্ধুতীরে, অস্ত্রের বিরুদ্ধে গান; প্রবন্ধ: হারিয়ে যাওয়া কালি কলম, বাংলা ভাষায় বিজ্ঞান; নাটক: সিরাজদ্দৌলা; সহায়ক পাঠ: কোনি; ব্যাকরণ ও নির্মিতি*), **English** (*Bliss Lesson 1–8: Father's Help, Fable, The Passing Away of Bapu, My Own True Family, Our Runaway Kite, Sea Fever, The Cat, The Snail; Grammar, Phrasal Verbs & Writing*), **Physical Science** (*Common Core Physics & Chemistry Ch 1–8.6*), **Life Science** (*All 5 WBBSE Chapters*), **Mathematics** (*Arithmetic, Algebra, Geometry, Trigonometry, Mensuration, Statistics*), **History** (*Ch 1–8*), **Geography** (*Exogenetic Processes, Atmosphere, Hydrosphere, Waste Management, India, Satellite Imagery & Topographical Maps*) |
| 2 | **Higher Secondary (Class 11–12)** | WBCHSE / CBSE | **HS Bengali**, **HS English**, **Physics** (*Class 11 & 12 Units I–X*), **Chemistry** (*Physical, Inorganic & Organic*), **Mathematics** (*Algebra, Calculus, Vectors, 3D & Probability*), **Biology** (*Botany & Zoology*), **Computer Science & Application**, **Arts & Commerce** (*History, Geography, Political Science, Economics & Accountancy*) |
| 3 | **JEE Main** | NTA Engineering & Arch UG | **Paper 1**: Physics, Chemistry (Physical, Inorganic, Organic), Mathematics; **Paper 2**: B.Arch & B.Planning Aptitude (*Architectural Awareness, 3D Visualization, Drawing & Town Planning*) |
| 4 | **JEE Advanced** | IIT Entrance | **Paper 1 & 2**: Advanced Physics, Advanced Chemistry, Advanced Mathematics, **Experimental Physics & Analytical Lab Skills**, and **Architecture Aptitude Test (AAT)** |
| 5 | **WBJEE** | West Bengal JEE Board | **Paper-I**: Mathematics (100 Marks — Algebra, Trigonometry, Coordinate Geometry, Calculus, Vectors & Probability); **Paper-II**: Physics & Chemistry (100 Marks) |
| 6 | **NEET (UG)** | Medical Entrance | **NCERT Biology** (All 10 Units), **Dedicated Botany** (*Plant Diversity, Anatomy, Physiology, Genetics & Ecology*), **Dedicated Zoology** (*Animal Kingdom, Human Physiology, Reproduction, Evolution & Biotechnology*), **NEET Physics**, **NEET Chemistry** |
| 7 | **BITSAT** | BITS Pilani | All 5 Official Sections: **Part I: Physics**, **Part II: Chemistry**, **Part III: English Proficiency & Logical Reasoning**, **Part IV: Mathematics** |
| 8 | **Other Exams** | WBPSC / SSC / Railways / Skills | **Computer & Coding Skills**, **Quantitative Aptitude**, **Logical & Analytical Reasoning**, **General Knowledge, Indian Polity, Economy & General Science**, **English & Bengali Language Proficiency** |
| 9 | **UPSC CSE (IAS / IPS)** | Civil Services Prelims | **Indian Polity, Constitution & Governance**, **Indian History, Art, Culture & National Movement**, **Geography, Ecology, Environment & Indian Economy**, **CSAT Paper II (Quantitative, Logical Reasoning & Comprehension)** |
| 10 | **WBCS (WBPSC Executive)** | West Bengal Civil Service | **Geography & History of West Bengal & India**, **Bengal Renaissance & Freedom Struggle**, **English Composition, General Science, Polity & Reasoning** |
| 11 | **SSC CGL & CHSL** | Staff Selection Commission | **Quantitative Aptitude & Advanced Maths** (*Arithmetic, Algebra, Geometry, Trigonometry*), **General Intelligence, Reasoning, English & Static GK** |
| 12 | **CUET (UG)** | Central Universities UG | **Section IA Language Proficiency**, **Section II Science Domain (NCERT Class 12 Physics, Chemistry, Maths & Biology)**, **Section III General Aptitude Test** |
| 13 | **GATE (Engineering & CS)** | IIT / IISc PG & PSU | **Computer Science & IT Core** (*Data Structures, Algorithms, Operating Systems, DBMS, Computer Networks*), **Engineering Mathematics & General Aptitude** (*Linear Algebra, Eigenvalues, Discrete Maths, Probability*) |
| 14 | **NDA & CDS (Defence)** | UPSC Armed Forces | **Paper I Mathematics** (*Algebra, Trigonometry, Calculus, Vectors & Statistics*), **Paper II General Ability Test (GAT)** (*English, Physics, Chemistry, GK & Indian Defence Commands*) |
| 15 | **CAT & MBA Entrance** | IIM / Management | **Quantitative Ability (QA) & Data Interpretation / Logical Reasoning (DILR)**, **Verbal Ability & Reading Comprehension (VARC)** |
| 16 | **Banking (IBPS / SBI / RBI)** | PO, Clerk & RBI Grade B | **Banking Quantitative Aptitude, Data Interpretation & Reasoning Puzzles**, **Banking, Financial & Economic Awareness (RBI Monetary Policy, RTGS/NEFT/UPI) + Computer Aptitude** |

---

## In-App Practice Studio & 4 Practice Modes

All old popup selection dialogs have been replaced with an interactive, zero-dialog **In-App Practice Studio** on the **Practice Tab** and inside the **Exam Drilldown Screen**:

1. **Smart Practice Mode**
   - Chapter-wise and subtopic-wise practice with instant answer locking, green/red visual feedback, audio/haptic confirmation, and detailed step-by-step explanations after every question.
   - Prevents answer changing once locked to maintain honest self-assessment.
2. **Mock Test Mode**
   - Full exam simulation with a live countdown timer (`⏱ MM:SS`), question navigation (`Previous`, `Next`, `Submit`), and no answer feedback until final submission.
   - Automatically submits when the countdown timer expires.
3. **Random Practice Mode**
   - Dynamically samples `5`, `10`, `15`, or `20` distinct questions in `O(count)` time from the selected Exam, Subject, and Difficulty filter using the in-app pill selectors.
4. **Revision Practice Mode**
   - Automatically builds a targeted revision queue from the user's saved **Wrong-Answer History** so mistakes are mastered and cleared once answered correctly.

---

## Proprietary Encrypted Backup System (`.cnkv` & Tactical Morse Code)

To allow users to transfer their progress, accuracy stats, subject breakdowns, and revision history from an old phone to a new phone **without exposing human-readable or modifiable JSON/XML/CSV files**, Chanakya implements a custom multi-layer cryptographic codec (`ChanakyaCipherCodec.kt`):

1. **Binary Payload & Checksum**: Serializes user progress into a compact binary stream with a 64-bit FNV-1a integrity hash and timestamp nonce.
2. **Layer 1 — Enigma 3-Rotor Polyalphabetic Cipher**: Passes the binary payload through a 256-byte **Wehrmacht I–II–III 3-Rotor stepping machine** with **Reflector UKW-B** and dynamic rotor stepping per byte.
3. **Layer 2 — AES-256-GCM Authenticated Encryption**: Encrypts the Enigma output using **AES-256 in Galois/Counter Mode (GCM)** with a 128-bit authentication tag and a 256-bit key derived via **PBKDF2WithHmacSHA256** (12,000 iterations + random 16-byte salt).
4. **Layer 3 — HMAC-SHA256 Anti-Tamper Seal**: Computes a 32-byte **HMAC-SHA256** signature over the header (`CNKV`), version, salt, IV, and ciphertext. Modifying even a single bit causes verification to fail and rejects the import.
5. **Layer 4 — Tactical Morse CodeArmor**: Encodes the sealed binary packet into an armored **International/Tactical Morse Code** stream (`.` / `-` / `/`) stored inside `.cnkv` files or copied directly to the clipboard.

---

## UI & Visual Design System

Chanakya uses a distraction-free educational interface with full **Dark Mode** and **Light Mode** support:

| Element | Dark Theme Hex | Purpose |
|---------|----------------|---------|
| Primary Background | `#121116` | Deep low-glare canvas |
| Primary Card Surface | `#1D1B22` | Exam, subject, and question cards |
| Secondary Surface | `#25232C` | Interactive pills, badges, and option rows |
| Primary Accent | `#4D8DFF` | Active states, progress indicators, and primary CTAs |
| Correct Answer | `#35B66A` | Verified correct option border, badge, and feedback banner |
| Incorrect Answer | `#E5484D` | Incorrect option highlight and mistake indicators |
| Warning / Timer | `#F5A623` | Mock test countdown timer and action buttons |
| Primary Text | `#F5F5F7` | High-contrast readable typography |
| Secondary Text | `#A6A3AE` | Subtitles, metadata, and explanations |

---

## Project Architecture

```text
app/src/main/
├── AndroidManifest.xml
├── java/com/example/
│   ├── MainActivity.kt              # 4-Tab Dashboard (Home, Exams, Practice Studio, Performance)
│   ├── ExamActivity.kt              # Hierarchical Drilldown (Subjects → Chapters → Practice Sets)
│   ├── PracticeActivity.kt          # MCQ Practice Engine (Smart, Mock, Random & Revision Modes)
│   ├── ResultActivity.kt            # Detailed Score Card, Accuracy Ring & Question-by-Question Review
│   ├── SettingsActivity.kt          # Theme Toggle, Sound/Haptic, Enrollment, .cnkv Export/Import & Credits
│   ├── adapter/
│   │   ├── ExamAdapter.kt           # Exam Category Grid Cards with Online Logo & Enroll Badge
│   │   ├── SubjectAdapter.kt        # Subject List Cards with Chapter & MCQ Counts
│   │   ├── ChapterAdapter.kt        # Chapter/Topic Cards with Subtopic Summary
│   │   └── SessionAdapter.kt        # Practice Set Cards with Best Score & Attempt Status
│   ├── data/
│   │   ├── ExamCategory.kt          # Exam Data Model
│   │   ├── Subject.kt               # Subject Data Model
│   │   ├── Chapter.kt               # Chapter / Topic Data Model
│   │   ├── PracticeSession.kt       # Practice Session Data Model
│   │   ├── PracticeMode.kt          # Enum: SMART_PRACTICE, MOCK_TEST, RANDOM_PRACTICE, REVISION_PRACTICE
│   │   └── Question.kt              # Question Data Model with Non-Patterned Option Permutation
│   ├── questions/
│   │   ├── QuestionRepository.kt    # Central O(1) Indexed Repository, Sanitizer & Random Sampler
│   │   ├── MegaQuestionBank50K.kt   # 50,000 Topic/Subtopic Question Distributor & SplitMix64 Shuffler
│   │   ├── MadhyamikBengali.kt      # WBBSE Class 10 Bengali Full Syllabus Questions
│   │   ├── MadhyamikEnglish.kt      # WBBSE Class 10 English (Bliss & Grammar) Questions
│   │   ├── MadhyamikPhysics.kt      # WBBSE Physical Science (Physics & Environment)
│   │   ├── MadhyamikChemistry.kt    # WBBSE Physical Science (Chemistry)
│   │   ├── MadhyamikLifeScience.kt  # WBBSE Life Science
│   │   ├── MadhyamikMathematics.kt  # WBBSE Mathematics
│   │   ├── MadhyamikHistory.kt      # WBBSE History
│   │   ├── MadhyamikGeography.kt    # WBBSE Geography
│   │   ├── WBJEEPhysics.kt          # WBJEE Physics
│   │   ├── WBJEEChemistry.kt        # WBJEE Chemistry
│   │   ├── WBJEEMathematics.kt      # WBJEE Mathematics
│   │   ├── AllExamsRepository.kt    # Core HS, JEE Main, JEE Adv, NEET, BITSAT & Other Exams
│   │   └── ExpandedExamSubjects.kt  # Additional Subjects (HS Arts/Commerce/CS, B.Arch, AAT, Botany, Zoology)
│   ├── ui/
│   │   └── CircularAccuracyView.kt  # Custom Canvas Circular Progress & Accuracy Ring View
│   └── utils/
│       ├── ChanakyaCipherCodec.kt   # Enigma 3-Rotor + AES-256-GCM + HMAC-SHA256 + Morse Codec
│       ├── ProgressManager.kt       # Local Progress, Stats, Theme & Encrypted Backup Manager
│       ├── ScoreCalculator.kt       # Session Scoring, Accuracy & Time Evaluation Engine
│       ├── ExamLogoLoader.kt        # Multi-URL Online Logo Loader with Offline Icon Fallback
│       └── SecurityVault.kt         # Runtime Package Integrity, Anti-Debug & Signature Verifier
└── res/
    ├── layout/                      # Native XML Layouts (activity_main, activity_exam, activity_practice, etc.)
    ├── drawable/                    # Vector Icons & Custom Rounded Card/Option Backgrounds
    ├── values/                      # Dark Theme Colors, Strings & Styles
    └── values-night/                # Night Mode Resource Overrides
```

---

## Building & Running Tests

- **Compile Debug APK**:
  ```bash
  gradle assembleDebug
  ```
- **Run Unit Tests (50,000+ Question Distribution & Non-Patterned Option Verification)**:
  ```bash
  gradle :app:testDebugUnitTest
  ```

---

## Credits

- **Creator & Lead Developer**: **Arpan Fouzdar**
- **Application**: Chanakya — Offline Exam Preparation App
