# Project Documentation

## 1. Overview
The Employee Management System is a Java console application for maintaining employee records. It demonstrates collections, CRUD operations, text-file persistence, exception handling, date handling, search, and salary reporting.

## 2. Objectives
- Store employee objects in an `ArrayList`.
- Use a `HashMap` for efficient employee lookup by ID.
- Implement create, read, update, and delete operations.
- Persist employee data in a CSV text file.
- Validate input and handle file, numeric, and date errors.
- Generate salary and department reports.

## 3. Features and scope
Included: employee creation, listing, update, deletion, ID/name/department search, CSV save/load, salary statistics, department summaries, and a menu interface.

Not included: authentication, database integration, payroll deductions, leave management, and a graphical interface.

## 4. OOP and Java concepts
- `Employee` encapsulates private employee fields and validates values through setters.
- `EmployeeManager` uses `ArrayList<Employee>` to preserve the employee collection and `HashMap<String, Employee>` for ID lookup.
- `EmployeeFileHandler` isolates CSV file operations from business logic.
- `EmployeeManagementSystem` handles console input/output.
- `LocalDate` stores join dates without legacy mutable `Date` objects.
- Try-with-resources closes file readers/writers safely.
- Exceptions such as `IOException`, `NumberFormatException`, `DateTimeParseException`, and `IllegalArgumentException` are handled at appropriate boundaries.

## 5. CRUD workflow
1. **Create:** validate fields and unique ID, add to list and map, then save.
2. **Read:** display all employees or find one by ID; name and department searches scan the list.
3. **Update:** locate by ID, validate replacement details, update the object, then save.
4. **Delete:** locate by ID, remove the same object from list and map, then save.

## 6. Data structures and complexity
- `ArrayList`: ordered employee storage; iteration O(n), removal O(n).
- `HashMap`: normalized ID key to employee; average lookup/insert/remove O(1).
- Name and department searches: O(n) comparisons.
- Reports: O(n) for salary totals and department grouping, excluding map overhead.

## 7. File handling
The file `data/employees.csv` stores a header and one employee per row. Salary is numeric and join date uses ISO `yyyy-MM-dd`. Fields containing commas or quotes are escaped using CSV quoting. See `DATA_FORMAT.md`.

## 8. Validation and exception handling
- Text fields must not be blank.
- Salary must be finite and non-negative.
- Employee IDs must be unique (case-insensitive).
- Invalid menu and salary input is reprompted.
- File read/write errors are caught and shown to the user.
- Invalid dates or malformed CSV rows produce a descriptive load error.

## 9. Setup and execution
Install JDK 17 or later. Run the compile/run commands in the root `README.md` from the project root. The included CSV contains sample employees.

## 10. Testing
Use `../tests/TEST_CASES.md` and record actual outcomes. Capture genuine screenshots using `SCREENSHOT_GUIDE.md`.

## 11. Future enhancements
Add JUnit tests, sorting, pagination, exportable PDF reports, database persistence, user authentication, and payroll features.
