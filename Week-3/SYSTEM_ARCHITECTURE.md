# System Architecture

## Layered overview

```mermaid
flowchart TD
    U[User] --> UI[LibrarySystem - Console UI]
    UI --> S[Library - Service Layer]
    S --> B[Book - Domain Model]
    S --> M[Member - Domain Model]
    S --> C[(In-memory ArrayLists)]
```

## Request flow
1. The user selects an operation from the console menu.
2. `LibrarySystem` reads and trims the required values.
3. `LibrarySystem` calls the corresponding public method on `Library`.
4. `Library` finds the target objects and applies business rules.
5. `Book` and `Member` update their encapsulated state.
6. The UI prints a success or failure message.

## Design choices
- The UI is separate from business logic.
- Domain classes own their state and enforce their own basic invariants.
- The service class coordinates operations involving more than one object.
- Collections are private; read access is provided through unmodifiable views.
- The application uses in-memory storage to keep the learning project dependency-free.
