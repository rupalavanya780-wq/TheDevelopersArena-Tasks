# UML Class Diagram

```mermaid
classDiagram
    class Employee {
      -String id
      -String name
      -String department
      -String position
      -double salary
      -LocalDate joinDate
      +Employee(id, name, department, position, salary)
      +getId() String
      +getSalary() double
      +setSalary(salary) void
      +getJoinDate() LocalDate
    }
    class EmployeeManager {
      -List~Employee~ employees
      -Map~String,Employee~ employeeMap
      +addEmployee(employee) boolean
      +findById(id) Employee
      +getAllEmployees() List~Employee~
      +updateEmployee(...) boolean
      +deleteEmployee(id) boolean
      +searchByName(name) List~Employee~
      +searchByDepartment(department) List~Employee~
      +saveToFile(path) void
      +loadFromFile(path) int
    }
    class EmployeeFileHandler {
      +load(path) List~Employee~
      +save(path, employees) void
    }
    class EmployeeManagementSystem {
      -EmployeeManager manager
      -Scanner scanner
      +main(args) void
    }
    EmployeeManager "1" o-- "0..*" Employee : manages
    EmployeeManagementSystem --> EmployeeManager : uses
    EmployeeManager --> EmployeeFileHandler : persists through
    EmployeeFileHandler ..> Employee : reads/writes
```
