<div align="center">

# UOL Internship Tracker

### Lab Task 4: Firebase Authentication & Realtime Database CRUD

**CS02310** · Mobile Application Development · The University of Lahore

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Firebase](https://img.shields.io/badge/Firebase-FFCA28?style=for-the-badge&logo=firebase&logoColor=black)
![Android Studio](https://img.shields.io/badge/Android_Studio-3DDC84?style=for-the-badge&logo=androidstudio&logoColor=white)

</div>

---

## About

In the 7th semester, students apply to many companies at once and lose track of their applications. **UOL Internship Tracker** lets each student sign in with their own account and keep a **private list** of internship applications in the Firebase Realtime Database.

| | |
|---|---|
| **Student** | Somia Khan |
| **SAP ID** | 70151016 |
| **Section** | S |
| **Semester** | 7th, Fall 2026 |

---

## Features

- **Sign in / Create account** with Firebase Authentication (Email/Password)
- Input checks with `setError()` for an empty email or a password shorter than 6 characters
- **Remember my email** using SharedPreferences
- Already signed-in students skip the login screen
- **Create** an application (company, role, status, applied-on date, notes)
- **Read** all applications in a live list that updates by itself, newest first
- **Update** an application by tapping its card; only the edited fields are changed
- **Delete** an application by long-pressing its card, with a confirmation dialog
- **UNDO** the delete from a Snackbar
- **Logout** from the app bar
- Coloured status labels: Applied, Interview, Offer, Rejected

---

## CRUD Operations

| Operation | Code | What it does |
|---|---|---|
| **Create** | `push().getKey()` + `child(id).setValue(app)` | Makes a new unique id and writes the application under it |
| **Read** | `addValueEventListener()` | Delivers all applications now and after every change |
| **Update** | `child(id).updateChildren(map)` | Changes only the edited fields; the id stays the same |
| **Delete** | `child(id).removeValue()` | Removes the whole application |
| **Undo** | `child(id).setValue(app)` | Writes the same object back under the same id |

Data is stored under the signed-in student's own uid:

```
users
 └── <uid>
      └── applications
           └── <push key>
                ├── id
                ├── company
                ├── role
                ├── status
                ├── appliedOn
                └── notes
```

---

## Security Rules

Each signed-in student can read and write **only their own node**:

```json
{
  "rules": {
    "users": {
      "$uid": {
        ".read": "auth != null && auth.uid === $uid",
        ".write": "auth != null && auth.uid === $uid"
      }
    }
  }
}
```

---

## Project Structure

```
app/src/main/
├── java/com/example/uolinternshiptracker/
│   ├── LoginActivity.java          Login, create account, remember email
│   ├── MainActivity.java           Live list, delete with UNDO, logout
│   ├── AddEditActivity.java        Add screen and Edit screen (Create / Update)
│   ├── ApplicationAdapter.java     RecyclerView adapter with static ViewHolder
│   └── InternshipApplication.java  Model class
└── res/
    ├── layout/                     activity_login, activity_main,
    │                               activity_add_edit, item_application
    ├── menu/menu_main.xml          Logout action
    └── values/                     colors, themes (pastel blue theme)
```

---

## How to Run

`google-services.json` is **not included** for security reasons. To run this project:

1. Create a Firebase project at [console.firebase.google.com](https://console.firebase.google.com).
2. Register an Android app with the package name `com.example.uolinternshiptracker`.
3. In **Authentication**, enable the **Email/Password** sign-in method.
4. Create a **Realtime Database**, then open the **Rules** tab, paste the rules from the section above, and click **Publish**.
5. Download `google-services.json` **after** creating the database, so that it contains the database URL, and place it in the `app/` folder.
6. Open the project in **Android Studio**, wait for the Gradle sync to finish, and run it on an emulator or a phone.

---

## Tech Stack

- **Language:** Java
- **Authentication:** Firebase Authentication (Email/Password)
- **Database:** Firebase Realtime Database
- **UI:** RecyclerView, MaterialCardView, Snackbar, AlertDialog, DatePickerDialog, Spinner
- **Local storage:** SharedPreferences
- **Build system:** Gradle (Kotlin DSL), Firebase BoM 34.18.0
- **IDE:** Android Studio

---

<div align="center">

*Lab Task 4 · CLO-5 · Fall 2026*

</div>
