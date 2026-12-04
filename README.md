# HydraTrack – Daily Water Intake Tracker

## 1. Project Overview

HydraTrack is an Android mobile application designed to help users monitor their daily water intake. The application allows users to calculate their water consumption, track their progress towards a daily water intake target, and review previous intake records.

The application aims to encourage users to develop better hydration-tracking habits through a simple and user-friendly interface.

## 2. Problem Statement

Many people forget to monitor how much water they drink throughout the day. Without proper tracking, it can be difficult to know whether they have reached their personal daily water intake target.

HydraTrack provides a convenient way to record water consumption and monitor daily progress.

## 3. Project Objectives

- To help users calculate their daily water intake.
- To allow users to set their own daily water intake target.
- To display the remaining amount of water needed to reach the target.
- To save and retrieve previous water intake records.
- To provide a simple and user-friendly mobile application.

## 4. Main Features

- **Water Intake Calculator:** Calculates water consumption based on cup size and number of cups.
- **Daily Target Tracking:** Allows users to set a daily water intake target.
- **Progress Monitoring:** Displays total intake, remaining intake, progress percentage and progress status.
- **Intake History:** Saves and displays previous water intake records with their dates and times.
- **Reset Function:** Resets the current day's intake without deleting previous history records.
- **Share Progress:** Allows users to share their latest water intake summary using Android's sharing feature.
- **About Page:** Displays student information and the project's GitHub repository link.

## 5. Application Logic

### Inputs

1. Daily water intake target (ml).
2. Cup size (ml).
3. Number of cups consumed.

### Processing Rules

1. Calculate new water intake:

   `New Intake = Cup Size × Number of Cups`

2. Calculate total daily intake:

   `Total Intake = Previous Intake + New Intake`

3. Calculate remaining intake:

   `Remaining Intake = Maximum of (Target − Total Intake, 0)`

4. Calculate progress percentage:

   `Progress = (Total Intake ÷ Daily Target) × 100`

5. Determine progress status:
   - Below 50%: Low Progress
   - 50% to below 100%: In Progress
   - 100% or above: Target Achieved

### Outputs

- Total water intake (ml).
- Remaining water intake (ml).
- Progress percentage.
- Progress status.

## 6. Technologies Used

- Android Studio
- Kotlin
- XML Layouts
- SharedPreferences
- Android Intent
- Git and GitHub

## 7. Installation and Setup

1. Download or clone this repository.
2. Open Android Studio.
3. Select **Open** and choose the downloaded HydraTrack project folder.
4. Allow Gradle to sync.
5. Connect an Android device or start an emulator.
6. Run the application using Android Studio.

### Clone Repository

```bash
git clone https://github.com/Safiyyah2005/HydraTrack.git
```

## 8. Data Storage

HydraTrack uses SharedPreferences for local data storage.

It stores:
- Daily water intake target.
- Current total water intake.
- Latest intake summary.
- Previous intake history records.

The application stores data locally on the device and does not require an internet connection for its main tracking functions.

## 9. Input Validation

The application validates user inputs to prevent invalid calculations.

- Daily target must be between 1 and 10,000 ml.
- Number of cups must be between 1 and 50.
- Blank and invalid inputs are rejected.
- Total intake exceeding 100,000 ml is rejected.
- Invalid input displays an error message instead of performing the calculation.

## 10. Testing

The application is tested using normal, boundary and invalid input values.

A detailed test case table containing test inputs, expected results, actual results and pass/fail status is provided in the project's testing documentation.

## 11. Known Limitations

- The application uses local storage and does not synchronise records between devices.
- Intake history is stored on the device.
- The application does not provide medical advice or personalised medical recommendations.
- The daily intake target is determined by the user.

## 12. Developer Information

**Project Name:** HydraTrack – Daily Water Intake Tracker  
**Student Name:** Nur Safiyyah Hanum Binti Zakaria 
**Student ID:** 2025427406  
**Group:** CS2703B2  
**Programme Code:** CS270

## 13. Repository

GitHub: https://github.com/Safiyyah2005/HydraTrack

---

## Application Screenshots

### 1. Home Page
The Home Page allows users to enter their daily water intake target, select their cup size, calculate their water consumption, and view their progress.

![HydraTrack Home Page](screenshots/home.jpg)

### 2. History Page
The History Page displays previously saved water intake records so users can review their progress.

![HydraTrack History Page](screenshots/history.jpg)

### 3. About Page
The About Page displays the application and developer information, including the GitHub repository link.

![HydraTrack About Page](screenshots/about.jpg)

© 2026 HydraTrack. Developed for academic purposes.
