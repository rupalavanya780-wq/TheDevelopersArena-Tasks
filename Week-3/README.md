# Library Management System (Java OOP)

A console-based library application demonstrating classes and objects, constructors, method overloading, access modifiers, encapsulation, `ArrayList`, validation, and object relationships.

## Features
- Add books and register members
- List all books and available books
- Search by title, author, or genre (case-insensitive)
- Borrow and return books with availability checks
- View a member's borrowed books
- Prevent duplicate ISBNs and member IDs
- Menu-driven console interface

**Implementation level:** Standard version (borrowing and returning included). Due dates, fines, database persistence, and GUI are intentionally outside this version.

## Requirements
- Java JDK 17 or later
- A terminal / command prompt

Check Java:
```bash
java -version
javac -version
```

## Project structure
```text
LibraryManagementSystem/
├── README.md
├── src/
│   └── com/library/
│       ├── app/LibrarySystem.java
│       ├── model/Book.java
│       ├── model/Member.java
│       └── service/Library.java
├── docs/
│   ├── PROJECT_DOCUMENTATION.md
│   ├── CLASS_DIAGRAM.md
│   ├── SYSTEM_ARCHITECTURE.md
│   └── screenshots/
├── sample_data/
│   ├── books.csv
│   └── members.csv
└── tests/
    └── TEST_CASES.md
```

## Compile and run
Run these commands from the project root.

### Windows (PowerShell)
```powershell
javac -d out src/com/library/model/*.java src/com/library/service/*.java src/com/library/app/*.java
java -cp out com.library.app.LibrarySystem
```

### macOS / Linux
```bash
mkdir -p out
javac -d out src/com/library/model/*.java src/com/library/service/*.java src/com/library/app/*.java
java -cp out com.library.app.LibrarySystem
```

## Quick start
Choose `1` to add a book, `2` to register a member, then choose `6` to borrow a book. Sample ISBNs and member IDs are listed in `sample_data/`; the program starts with an empty in-memory library, so enter records through the menu.

## Data and limitations
- Data is stored in memory and resets when the program exits.
- ISBN and member ID comparisons are exact; book search is case-insensitive and matches partial title, author, or genre.
- A member can borrow multiple books. A book can be borrowed by only one member at a time.
- The program uses object identity for a book's borrow/return relationship within one running session.

## Documentation
See `docs/PROJECT_DOCUMENTATION.md` for objectives, design decisions, algorithms, and setup; `docs/CLASS_DIAGRAM.md` for the UML class diagram; and `tests/TEST_CASES.md` for manual test coverage.
