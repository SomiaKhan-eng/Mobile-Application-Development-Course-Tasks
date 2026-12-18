<div align="center">

# Mobile Application Development

### Course Tasks, Lab Work & Assignments

**CS02310** · BS Software Engineering · The University of Lahore

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Android Studio](https://img.shields.io/badge/Android_Studio-3DDC84?style=for-the-badge&logo=androidstudio&logoColor=white)
![Status](https://img.shields.io/badge/Status-Ongoing-blueviolet?style=for-the-badge)

</div>

---

## About

This repository contains all my projects, lab tasks and assignments for **Mobile Application Development**. Each folder is a complete Android Studio project with its own README.

| | |
|---|---|
| **Student** | Somia Khan |
| **SAP ID** | 70151016 |
| **Section** | S |
| **Semester** | 7th, Fall 2026 |

---

## Projects

| Project | Description | Concepts |
|---|---|---|
| [LabTask_ImplicitIntents_70151016](LabTask_ImplicitIntents_70151016) | UOL Help Desk app that opens the browser, dialer and maps | Implicit & explicit Intents, input validation |
| [SeminarApp_70151016](SeminarApp_70151016) | Seminar registration with a confirmation screen | Activities, Intents, validation |
| [Fragment_Lab_Task](Fragment_Lab_Task) | Bottom navigation with Home, Profile and Settings | Fragments, BottomNavigationView |
| [LabTask2_RecyclerView_70151016](LabTask2_RecyclerView_70151016) | UOL Course Catalogue app with a scrollable course list and a details screen | RecyclerView, Adapter & ViewHolder, CardView, Intents |
| [LabTask3_Firebase_70151016](LabTask3_Firebase_70151016) | UOL Lost & Found Board where students post lost or found items and see a live shared board | Firebase Realtime Database, push() & setValue(), addValueEventListener(), RecyclerView, CardView, Model class |
| [LabTask4_FirebaseCRUD_70151016](LabTask4_FirebaseCRUD_70151016) | UOL Internship Tracker where each student signs in and keeps a private list of internship applications with full CRUD | Firebase Authentication, Realtime Database CRUD (push, updateChildren, removeValue), per-user security rules, SharedPreferences, Intent extras, RecyclerView, MaterialCardView, Snackbar UNDO |
| [Clarity](Clarity) | Clarity, an OCD support app with a short assessment, daily mood check-ins, a private journal, exercises and an SOS screen | Firebase Authentication, Firestore CRUD, Realtime Database, Fragments & BottomNavigationView, RecyclerView, SharedPreferences, Intent extras, Glide |

---

## How to Run Any Project

1. Clone the repository:
   `git clone https://github.com/SomiaKhan-eng/Mobile-Application-Development-Course-Tasks.git`
2. Open the project folder you want in **Android Studio**.
3. Wait for **Gradle sync** to finish.
4. Run on an emulator or a connected Android phone.

> **Note for LabTask3, LabTask4 and Clarity:** `google-services.json` is not included for security reasons. To run them, create your own Firebase project and place your own `google-services.json` in the `app/` folder.
>
> - **LabTask3:** register the package `com.example.labtask2` and create a Realtime Database in test mode.
> - **LabTask4:** register the package `com.example.uolinternshiptracker`, enable **Email/Password** sign-in in Authentication, create a Realtime Database, and publish the per-user security rules given in that project's README. Download `google-services.json` **after** creating the database so it contains the database URL.
> - **Clarity:** register the package `com.clarity.app`, enable **Email/Password** sign-in in Authentication, create both a **Firestore** database and a **Realtime Database**, and paste the rules from `firebase_rules.txt` in the Clarity folder.

---

## Tech Stack

- **Language:** Java
- **Backend:** Firebase Realtime Database (Lab Tasks 3 and 4, Clarity) and Cloud Firestore (Clarity)
- **Authentication:** Firebase Authentication, Email/Password (Lab Task 4, Clarity)
- **IDE:** Android Studio
- **Build system:** Gradle
- **Version control:** Git & GitHub

---

<div align="center">

*More tasks will be added throughout the semester.*

</div>
