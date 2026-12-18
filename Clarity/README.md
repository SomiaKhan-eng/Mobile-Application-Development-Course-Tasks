# Clarity - OCD Support App (Android, Java + XML + Firebase)

**Course:** CS02310 Mobile Application Development - The University of Lahore
**Author:** <YOUR NAME> (SAP ID: <YOUR SAP ID>) - Section <YOUR SECTION>
**GitHub:** <PASTE REPOSITORY LINK HERE>

Clarity is a calm, simple mobile companion for people with OCD. After a short 6-question
check-in it picks a profile (Checking, Contamination or Overthinking) and shows exercises
for that profile. Users can write a private journal, do a daily mood check-in, and reach a
support screen with helplines. Colours and logo come from the original Clarity Figma design.

> Clarity is a self-help tool. It is not a medical diagnosis and does not replace a therapist.

## Main features
- Splash screen with logo animation, sign up, login and logout (Firebase Authentication)
- Short assessment (one question per screen) that decides the user's profile
- Home: daily mood check-in saved in Firebase Realtime Database, recent check-ins, daily insight
- Journal: full CRUD on Firebase Firestore (add, view, edit, delete with confirmation) + search
- Tools: exercise list filtered by profile, exercise screen with timer and big "done" confirmation
- Profile: preferences in SharedPreferences, update name, retake assessment, logout
- SOS: grounding steps and Pakistan helplines

## Screens (13)
Splash, Login, Sign Up, Quiz, Result, Main (Home / Journal / Tools / Profile fragments),
Add/Edit Journal, Journal Detail, Exercise Detail, SOS.

## Lab coverage (Lab 1 to Lab 12)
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

## Database design
**Firestore**
- `users/{uid}`: name, email, country, subtype, createdAt
- `journals/{autoId}`: uid, title, content, mood, suds (0-10), date

**Realtime Database**
- `checkins/{uid}/{pushId}`: mood, note, timestamp

## Tools
Android Studio, Java 8, Firebase (Auth, Firestore, Realtime Database), Glide 4.16, Material Components, GitHub.

## How to run
1. Open the `Clarity` folder in Android Studio and let Gradle sync.
2. In the Firebase Console create a project, add an Android app with package `com.clarity.app`,
   and put the downloaded `google-services.json` inside the `app/` folder (never commit it if the repo is shared).
3. Enable **Authentication > Email/Password**, create a **Firestore** database and a **Realtime Database**.
4. Paste the rules from `firebase_rules.txt`.
5. Run on an emulator or a phone (Android 7.0 / API 24 or higher). Internet is required.
