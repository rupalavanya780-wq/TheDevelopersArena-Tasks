# System Architecture

```mermaid
flowchart TD
    U[User] --> UI[EmployeeManagementSystem - Console UI]
    UI --> M[EmployeeManager - Business Logic]
    M --> L[ArrayList - Ordered Employee Collection]
    M --> H[HashMap - Employee ID Index]
    M --> F[EmployeeFileHandler]
    F <--> CSV[(data/employees.csv)]
    M --> E[Employee - Domain Model]
```

## Operation flow
1. User chooses a menu option.
2. Console layer reads and validates primitive input.
3. `EmployeeManager` performs the requested business operation.
4. Both the `ArrayList` and `HashMap` are kept synchronized.
5. Create/update/delete operations request a file save.
6. `EmployeeFileHandler` reads/writes CSV using try-with-resources.
7. Errors are caught and reported without exposing stack traces to the user.

## Responsibilities
- **Model:** `Employee` represents and validates employee data.
- **Service:** `EmployeeManager` maintains collections and implements CRUD/search/report calculations.
- **I/O:** `EmployeeFileHandler` handles CSV serialization/deserialization.
- **Application:** `EmployeeManagementSystem` provides the menu and user interaction.
