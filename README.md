# NVQ L4 Prep – Encore

An offline Sinhala multiple-choice question practice app designed to help students prepare for the **Sri Lankan NVQ Level 4 Preschool Teacher Examination**.

NVQ L4 Prep provides Practice and Exam modes, multiple question pools, answer feedback, session tracking, and result reviews in a simple mobile interface.

## Screenshots

### Home Screen

| Home Screen | Home Screen |
|---|---|
| ![Home Screen](screenshots/home.1.jpg) | ![Home Screen](screenshots/home.2.jpg) |

### Practice Mode

| Practice Mode | Practice Questions |
|---|---|
| ![Practice Mode](screenshots/practice.mode.jpg) | ![Practice Questions](screenshots/practice.mode.questions.1.jpg) |

| Practice Questions |
|---|
| ![Practice Questions](screenshots/practice.mode.questions.2.jpg) |

### Exam Mode

| Exam Mode | Exam Questions |
|---|---|
| ![Exam Mode](screenshots/exam.mode.jpg) | ![Exam Questions](screenshots/exam.mode.questions.jpg) |

### Exam Results and Review

| Exam Results | Results Details |
|---|---|
| ![Exam Results](screenshots/exam.mode.results.jpg) | ![Results Details](screenshots/exam.mode.results.details.1.jpg) |

| Results Details |
|---|
| ![Results Details](screenshots/exam.mode.results.details.2.jpg) |

## Features

- Sinhala user interface.
- Multiple question pools.
- Option to practise individual question pools or combine them.
- Practice Mode with answer feedback.
- Exam Mode for a test-like experience.
- Randomized answer option positions.
- Select and confirm answers before revealing the result.
- Session progress tracking.
- Save and resume unfinished sessions.
- Option to end an exam session early.
- Final results and incorrect-answer review.
- Optional PDF study resources, where available.
- Offline-first functionality.

## Technologies Used

- **Language:** Kotlin
- **UI Framework:** Jetpack Compose
- **IDE:** Android Studio
- **Build System:** Gradle (Kotlin DSL)
- **Version Control:** Git and GitHub

## Project Structure

The project follows an organized Android application structure, separating the user interface, data, and application logic.

```text
NVQL4Prep/
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           │   └── ... application source code
│           └── assets/
│               └── ... application resources
├── screenshots/
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── .gitignore
└── README.md
```

## Getting Started

### Requirements

- Android Studio
- Android 7.0 (API 24) or higher
- An Android device or emulator

### Setup

1. Clone this repository:

   ```bash
   git clone https://github.com/Mathisha-bandara/NVQ-L4-Preschool-Teacher-Exam-Prep-Encore.git
   ```

2. Open the project in Android Studio.
3. Allow Gradle to sync.
4. Connect an Android device or start an emulator.
5. Build and run the application.

## Study Resources

The application supports optional PDF study resources for question pools.

Original study PDFs are not included in this public repository because permission to redistribute them has not been established. The application can still operate without these PDF files.

## Project Status

**Version:** 1.0.0  
**Status:** Initial release (V1.0)

Future development may include additional question pools, interface improvements, and further enhancements.

## About

NVQ L4 Prep – Encore is a personal Android development project created to provide a convenient offline study and practice tool for NVQ Level 4 Preschool Teacher examination preparation.

---

**Learn. Practise. Improve.**