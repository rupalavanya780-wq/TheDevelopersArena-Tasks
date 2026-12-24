# Manual Test Cases

Run the application from the project root. Four sample employees are provided in `data/employees.csv`.

| ID | Test | Input / steps | Expected result |
|---|---|---|---|
| TC-01 | Load sample file | Start application | Four records load |
| TC-02 | View all | Choose `2` | All employees are displayed |
| TC-03 | Search by ID | Choose `3`, then `1`, enter `E001` | Alice Johnson is displayed |
| TC-04 | Search by name | Choose `3`, then `2`, enter `Alice` | Matching employee appears |
| TC-05 | Search by department | Choose `3`, then `3`, enter `Engineering` | Two employees appear |
| TC-06 | Add employee | Choose `1`, enter unique ID and valid details | Employee is added and saved |
| TC-07 | Duplicate ID | Add existing ID `E001` | Duplicate is rejected |
| TC-08 | Invalid salary | At salary prompt enter `abc`, then `-5`, then `50000` | Invalid values rejected; valid value accepted |
| TC-09 | Update employee | Choose `4`, enter existing ID and valid new details | Record is updated and saved |
| TC-10 | Delete employee | Choose `5`, enter existing ID | Record is removed from list/map and saved |
| TC-11 | Unknown ID | Search/update/delete `E999` | Not-found message |
| TC-12 | Salary report | Choose `6` | Count, total, average, min/max and department summary appear |
| TC-13 | Manual save | Choose `7` | CSV is written |
| TC-14 | Reload file | Choose `8` | Saved records load |
| TC-15 | Persistence | Add record, exit, restart | Record remains in CSV and loads |
| TC-16 | Invalid menu input | Enter `hello` at menu | Reprompt for numeric input |

## Test evidence
Execute each test and record actual outcome/date. Add genuine screenshots to `docs/screenshots/`.
