<div align="center">

# Clarity

### OCD Support App

**CS02310** · Mobile Application Development · The University of Lahore

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Android Studio](https://img.shields.io/badge/Android_Studio-3DDC84?style=for-the-badge&logo=androidstudio&logoColor=white)
![Firebase](https://img.shields.io/badge/Firebase-FFCA28?style=for-the-badge&logo=firebase&logoColor=black)
![Status](https://img.shields.io/badge/Status-Completed-success?style=for-the-badge)

</div>

---

## About

Clarity is a calm, simple mobile companion for people with OCD. After a short 6-question check-in it picks a profile (Checking, Contamination or Overthinking) and shows exercises for that profile. Users can write a private journal, do a daily mood check-in, and reach a support screen with helplines. Colours and logo come from the original Clarity Figma design.

> Clarity is a self-help tool. It is not a medical diagnosis and does not replace a therapist.

| | |
|---|---|
| **Student** | Somia Khan |
| **SAP ID** | 70151016 |
| **Section** | S |
| **Course** | CS02310 Mobile Application Development |
| **Repository** | [Mobile-Application-Development-Course-Tasks](https://github.com/SomiaKhan-eng/Mobile-Application-Development-Course-Tasks) |

---

## Main Features

- **Account:** splash screen with logo animation, sign up, login and logout (Firebase Authentication)
- **Assessment:** short quiz, one question per screen, that decides the user's profile
- **Home:** daily mood check-in saved in Firebase Realtime Database, recent check-ins and a daily insight
- **Journal:** full CRUD on Firebase Firestore (add, view, edit, delete with confirmation) plus search
- **Tools:** exercise list filtered by profile, with a timer and a big "done" confirmation
- **Profile:** preferences in SharedPreferences, update name, retake assessment, logout
- **SOS:** grounding steps and Pakistan helplines

---

## Screens (13)

Splash, Login, Sign Up, Quiz, Result, Main (Home / Journal / Tools / Profile fragments), Add/Edit Journal, Journal Detail, Exercise Detail, SOS.

---

## Lab Coverage (Lab 1 to Lab 12)

| Lab | Where it is used |
|---|---|
| 1 & 2 Java | Model classes with constructors, getters/setters (`models/`), `ArrayList`, `HashMap`, lambdas, static helpers |
| 3 First app | XML layouts, `findViewById`, `setOnClickListener`, `Toast` everywhere |
| 4 ImageView, Intent, Lifecycle, Wave UI | Logo `ImageView`, wave PNG backgrounds (Splash, Login, Sign Up, Result), Glide online image on Home, lifecycle callbacks (`onStart/onStop/onResume/onPause`) |
| 5 Splash, icon, Intent data, SignUp/SignIn | `SplashActivity` (animation + `Handler`), custom `ic_launcher`, `putExtra()` / `getStringExtra()`, validation with `setError()` |
| 6 Bottom Nav & Fragments | `MainActivity` + `BottomNavigationView` + 4 fragments via `FragmentManager`, vector icons |
| 7 RecyclerView, ScrollView | Journal, Exercises and Check-ins in `RecyclerView` with `CardView`; `ScrollView` on forms and SOS |
| 8 Intent data & SharedPreferences | Selected journal/exercise sent with Intent; session, name, profile and settings in SharedPreferences |
| 9 Realtime Database | Daily check-ins (`checkins/<uid>`) with `ValueEventListener` |
| 10 Firestore | Data from `EditText` saved to Firestore, live updates with `addSnapshotListener()` |
| 11 Authentication | Register + login with email/password, auth-state check, logout, user profile stored in Firestore |
| 12 Firestore CRUD | Journal create / read / update / delete, `AlertDialog` before delete, search filter, sort |

---

## Database Design

**Cloud Firestore**

- `users/{uid}`: name, email, country, subtype, createdAt
- `journals/{autoId}`: uid, title, content, mood, suds (0-10), date

**Realtime Database**

- `checkins/{uid}/{pushId}`: mood, note, timestamp

---

## Tech Stack

- **Language:** Java 8
- **UI:** XML layouts, Material Components, CardView, RecyclerView
- **Backend:** Firebase Authentication, Cloud Firestore, Realtime Database
- **Images:** Glide 4.16
- **IDE:** Android Studio
- **Version control:** Git & GitHub

---

## How to Run

1. Open the `Clarity` folder in **Android Studio** and let Gradle sync.
2. In the Firebase Console, create a project and add an Android app with the package `com.clarity.app`. Put the downloaded `google-services.json` inside the `app/` folder (never commit it if the repo is shared).
3. Enable **Authentication > Email/Password**, then create a **Firestore** database and a **Realtime Database**.
4. Paste the rules from `firebase_rules.txt`.
5. Run on an emulator or a phone (Android 7.0 / API 24 or higher). Internet is required.

---

<div align="center">

*Part of the Mobile Application Development course tasks.*

</div>
