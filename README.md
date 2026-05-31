# Krishi Prasar

Production-ready Kotlin Android starter for agriculture students, exam aspirants and rural learners. The app includes live agriculture news, daily MCQs, concise notes, tappable glossary definitions, analytics and a Firebase-backed admin panel.

## Project Structure

```text
KrishiPrasar/
  app/src/main/java/com/krishiprasar/
    data/local/          Room entities, DAOs and offline cache
    data/model/          News, quiz, summary, glossary and performance models
    data/network/        Retrofit NewsAPI client
    data/repository/     Firestore + API + Room repositories
    ui/home/             Landing dashboard
    ui/news/             Category news feed and read-more dialog
    ui/quiz/             Daily MCQ engine with feedback and score
    ui/summary/          Daily notes with offline bookmark
    ui/glossary/         Searchable glossary
    ui/analytics/        MPAndroidChart score analytics
    ui/admin/            Firebase Auth login and CRUD panel
  app/src/main/res/
    layout/              XML screens and list items
    navigation/          Jetpack Navigation graph
    drawable/            Logo, icons, backgrounds and quiz states
```

## Implemented Features

- MVVM with ViewModel, LiveData, repositories and Jetpack Navigation.
- Retrofit integration for NewsAPI agriculture queries by category.
- Firestore-backed admin content for `news`, `quizzes`, `summaries` and `glossary`.
- Room offline caching for news, quiz, summaries, glossary and performance.
- Daily 10-question quiz with instant feedback, score calculation and saved attempts.
- Analytics with MPAndroidChart for recent quiz performance.
- Tappable glossary spans inside news details and summary notes.
- Searchable glossary screen with Hindi term support.
- Firebase Auth admin login and CRUD dashboard.
- Firebase Messaging service for daily quiz/news push notifications.
- Material 3 UI, splash screen, dark-mode theme resources and agriculture color palette.

## Firebase Setup

1. Create a Firebase project named `Krishi Prasar`.
2. Add an Android app with package name `com.krishiprasar`.
3. Download the real `google-services.json` and replace `app/google-services.json`.
4. Enable Authentication > Email/Password.
5. Create your first admin user in Firebase Authentication.
6. Enable Firestore Database.
7. Suggested Firestore collections:

```text
news/{id}
  id, title, description, content, imageUrl, sourceUrl, category, publishedAt, sourceName

quizzes/{id}
  id, question, options, correctIndex, explanation, dateKey, sourceNewsId

summaries/{id}
  id, title, bullets, dateKey, bookmarked, updatedAt

glossary/{id}
  id, term, definition, hindi, category

performance/{id}
  id, dateKey, score, total, durationSeconds, completedAt
```

8. Recommended Firestore rules for a first controlled admin release:

```text
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    match /news/{doc} { allow read: if true; allow write: if request.auth != null; }
    match /quizzes/{doc} { allow read: if true; allow write: if request.auth != null; }
    match /summaries/{doc} { allow read: if true; allow write: if request.auth != null; }
    match /glossary/{doc} { allow read: if true; allow write: if request.auth != null; }
    match /performance/{doc} { allow read, write: if request.auth != null; }
  }
}
```

For stricter production security, add custom admin claims and allow writes only when `request.auth.token.admin == true`.

## NewsAPI Setup

1. Create a NewsAPI key at `https://newsapi.org/`.
2. Open `gradle.properties`.
3. Replace:

```properties
NEWS_API_KEY=demo
```

with your real key. When the key is `demo`, the app uses bundled sample news so development screens still work.

## Admin Panel Usage

- Open the app > Home > Admin.
- Log in with the Firebase admin email/password.
- Choose content type: News, Quiz, Summary or Glossary.
- Use Document ID to edit/delete an existing document, or leave it blank to create a new one.
- For quiz options, enter choices separated by `|`. The first option is treated as correct in this beginner-friendly dashboard. For advanced editing, update `correctIndex` directly in Firestore or extend the admin form.

## Logo Concept

The logo uses a seedling inside a yellow hexagonal sun/field mark:

- Green background: trust, growth and agriculture.
- Yellow center: harvest, learning and optimism.
- Seedling: knowledge spreading from field to classroom.
- Brown stem: connection to soil and rural roots.

The vector is implemented at `app/src/main/res/drawable/ic_krishi_logo.xml` and used for launcher and splash.

## Splash Screen Design

- Background: deep crop green.
- Center mark: Krishi Prasar seedling logo.
- Post-splash transition: Material 3 home dashboard with field-inspired gradient.

## Navigation Flow

```mermaid
flowchart TD
    Home["Home Dashboard"] --> News["Agriculture News"]
    Home --> Quiz["Daily Quiz"]
    Home --> Notes["Daily Summary Notes"]
    Home --> Glossary["Interactive Glossary"]
    Home --> AdminLogin["Admin Login"]
    Quiz --> Analytics["Performance Analytics"]
    News --> NewsDetail["Read More Dialog with Glossary Popups"]
    Notes --> GlossaryPopup["Tappable Terms and Definitions"]
    AdminLogin --> AdminPanel["Admin CRUD Panel"]
    AdminPanel --> Firestore["Firestore Collections"]
    News --> Room["Room Offline Cache"]
    Notes --> Room
    Quiz --> Room
    Glossary --> Room
```

## Build

Open the `KrishiPrasar` folder in Android Studio, let Gradle sync, then run the `app` configuration.

Command line build:

```powershell
.\gradlew.bat :app:assembleDebug
```

If Gradle wrapper files are not generated by your Android Studio version, use Android Studio's Gradle sync once or run `gradle wrapper` from an installed Gradle distribution.
