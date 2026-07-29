# Notes App (Android)

A note-taking Android application built in Java with a local Room database. Create, view, and delete notes — each with a title, subtitle, text, color, optional image, and web link. Notes persist on the device between sessions.

## Features

- Create, edit, and delete notes
- Rich notes: title, subtitle, body text, color tag, image, and web link
- Notes list with search, shown in a RecyclerView
- Local persistence with a Room (SQLite) database
- Splash screen and simple multi-screen navigation

## Architecture

Standard Android local-data pattern — **Room + RecyclerView**:

- **Entity** (`Note`) — the note data model / database table
- **DAO** (`NoteDAO`) — insert, delete, and query operations
- **Database** (`NotesDataBase`) — Room database as a singleton
- **Adapter** (`NotesAdapter`) — renders each note as a card in the list
- **Listener** (`NotesListener`) — callback interface for note taps
- **Activities** — Splash, Home, NotePad (list), and CreateNote (editor)

## Tech stack

Java, Android SDK, Room (SQLite), RecyclerView, Material Components, ConstraintLayout.

## Getting started

1. Open the project folder in **Android Studio** and let Gradle sync.
2. Run on an emulator or a physical device with the **Run** button.

## Author

Ibrahim Fahmawi — Computer Engineering student, Ruppin Academic Center.
