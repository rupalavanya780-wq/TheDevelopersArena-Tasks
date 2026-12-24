# UML Class Diagram

The diagram below uses Mermaid class-diagram syntax. It can be previewed in GitHub Markdown.

```mermaid
classDiagram
    class Book {
      -String isbn
      -String title
      -String author
      -String genre
      -boolean available
      +Book(isbn, title, author, genre)
      +getIsbn() String
      +getTitle() String
      +getAuthor() String
      +getGenre() String
      +isAvailable() boolean
      +markBorrowed() boolean
      +markReturned() void
      +displayInfo() void
    }

    class Member {
      -String memberId
      -String name
      -String contact
      -List~Book~ borrowedBooks
      +Member(memberId, name, contact)
      +getBorrowedBooks() List~Book~
      +borrowBook(book) boolean
      +returnBook(book) boolean
      +displayInfo() void
    }

    class Library {
      -List~Book~ books
      -List~Member~ members
      +addBook(book) boolean
      +addMember(member) boolean
      +findBookByIsbn(isbn) Book
      +findMemberById(memberId) Member
      +searchBooks(keyword) List~Book~
      +borrowBook(memberId, isbn) boolean
      +returnBook(memberId, isbn) boolean
    }

    class LibrarySystem {
      -Library library
      -Scanner scanner
      +main(args) void
    }

    Library "1" o-- "0..*" Book : catalogues
    Library "1" o-- "0..*" Member : registers
    Member "0..1" --> "0..*" Book : borrows
    LibrarySystem --> Library : uses
```

## Relationship notes
- A `Library` aggregates many `Book` and `Member` objects.
- A `Member` may borrow zero or more `Book` objects.
- `LibrarySystem` depends on `Library` to perform application operations.
