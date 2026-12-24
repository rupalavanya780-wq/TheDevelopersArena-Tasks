# Employee Data Format

## File location
`data/employees.csv` (UTF-8 text).

## Header and columns
```text
id,name,department,position,salary,joinDate
```

| Column | Type | Required | Description |
|---|---|---|---|
| id | String | Yes | Unique employee identifier |
| name | String | Yes | Employee full name |
| department | String | Yes | Department/team |
| position | String | Yes | Job title |
| salary | Decimal number | Yes | Non-negative salary |
| joinDate | ISO date | Yes | `yyyy-MM-dd` |

## CSV escaping
Fields containing commas, double quotes, or line breaks are wrapped in double quotes. A double quote inside a quoted field is represented by two double quotes. The file handler supports quoted commas and escaped quotes.

## Example
```csv
id,name,department,position,salary,joinDate
E001,Alice Johnson,Engineering,Software Developer,85000.0,2024-01-15
E002,Bob Wilson,Marketing,Manager,95000.0,2024-01-10
```

## Save/load procedure
- The program attempts to load this file at startup.
- Create, update, and delete operations automatically save the current collection.
- Menu option 7 explicitly saves; option 8 reloads the file.
- If the file is missing, the program starts with an empty collection.
- Malformed rows or invalid salary/date values are reported as an I/O load error.
