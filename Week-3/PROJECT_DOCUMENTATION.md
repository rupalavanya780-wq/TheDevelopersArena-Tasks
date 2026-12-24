# Project Documentation

## 1. Project overview
The Library Management System is a Java console application that models a small library. It allows a librarian to maintain a book catalogue and member list, search for books, and record borrowing and returning.

## 2. Goals and objectives
- Apply object-oriented programming to a practical problem.
- Protect object state through encapsulation.
- Represent relationships between books, members, and the library.
- Validate input and prevent invalid borrowing/returning operations.
- Use Java collections to manage records in memory.

## 3. Scope
Included: book/member registration, catalogue display, available-book listing, keyword search, borrowing, returning, duplicate checks, and a menu interface.

Not included in this standard version: persistent database storage, authentication, due dates, fines, reservations, and a graphical interface.

## 4. OOP concepts used
- **Class and object:** `Book`, `Member`, and `Library` define blueprints; each created book/member is an object.
- **Constructor:** initializes required fields and default book availability.
- **Encapsulation:** fields are private and accessed through public methods.
- **Data hiding:** internal borrowed-book and catalogue lists are exposed as unmodifiable views.
- **Access modifiers:** model state is private; application-facing operations are public; helper methods are private.
- **Method overloading:** `Library.searchBooks(String)` and `Library.searchBooks(String, boolean)` provide different search forms; `searchBooksByIsbn` is a separate ISBN lookup.
- **Object relationships:** a library contains books and members; a member maintains references to borrowed book objects.

## 5. Class responsibilities
| Class | Responsibility |
|---|---|
| `Book` | Stores book details and controls availability state |
| `Member` | Stores member details and manages that member's borrowed books |
| `Library` | Maintains collections, searches records, and coordinates borrow/return operations |
| `LibrarySystem` | Reads console input, displays menus, and calls library operations |

## 6. Data structures and algorithms
- `ArrayList` stores books, members, and borrowed books.
- ISBN/member lookup uses a linear search: O(n).
- Keyword search checks title, author, and genre for each book: O(n × k), where k is the average text-check cost.
- Adding to an `ArrayList` is amortized O(1); duplicate validation performs a lookup first, so O(n).
- Borrowing and returning perform member and book lookup, then update the member's list and book availability.

## 7. Validation and error handling
- Required text fields cannot be null or blank.
- Duplicate ISBNs and member IDs are rejected.
- A book can be borrowed only when available.
- A member can return only a book currently in their borrowed-book list.
- Invalid menu input is reprompted; unsupported menu choices show an error.

## 8. Setup and execution
Install JDK 17 or later, open a terminal at the project root, and follow the compile/run commands in the root `README.md`. The application loads a small sample catalogue and two sample members at startup.

## 9. Testing
Use the manual test cases in `../tests/TEST_CASES.md`. Confirm successful and rejected borrow/return paths, duplicate checks, search behavior, and invalid menu input.

## 10. Future enhancements
- Store records in MySQL or a file so data persists after exit.
- Add due dates, overdue fine calculation, and reports.
- Add role-based login and a graphical/web interface.
- Add automated JUnit tests and logging.

## 11. Screenshots
The `screenshots/` folder is reserved for genuine screenshots captured while running the application. Follow `SCREENSHOT_GUIDE.md` to capture and add them before final submission.
