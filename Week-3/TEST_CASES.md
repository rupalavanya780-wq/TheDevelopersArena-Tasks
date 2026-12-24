# Manual Test Cases

Start the application using the commands in `README.md`. Sample members `M001` and `M002`, and four sample books, are loaded at startup.

| ID | Test | Steps / input | Expected result |
|---|---|---|---|
| TC-01 | List catalogue | Select `3` | Four sample books are displayed |
| TC-02 | List available books | Select `4` | All unborrowed books are displayed |
| TC-03 | Search by title | Select `5`, enter `Java` | Java Programming Guide and Effective Java appear |
| TC-04 | Search by author | Select `5`, enter `Cormen` | Introduction to Algorithms appears |
| TC-05 | Successful borrow | Select `6`, enter `M001`, then `978-3-16-148410-0` | Success message; book status becomes Borrowed |
| TC-06 | Borrow unavailable book | Repeat TC-05 for the same ISBN | Borrow is rejected |
| TC-07 | Successful return | Select `7`, enter `M001`, then same ISBN | Success message; book becomes Available |
| TC-08 | Return not borrowed by member | Select `7`, enter `M002`, then that ISBN | Return is rejected |
| TC-09 | Unknown member | Select `6`, enter `M999` and a valid ISBN | Borrow is rejected |
| TC-10 | Unknown ISBN | Select `6`, enter `M001` and `BAD-ISBN` | Borrow is rejected |
| TC-11 | Duplicate ISBN | Select `1`, enter an existing ISBN | Duplicate is rejected |
| TC-12 | Blank required field | Select `1`, submit an empty title | Validation message is displayed |
| TC-13 | Invalid menu value | Enter `abc` at menu prompt | User is asked to enter a valid number |
| TC-14 | Exit | Select `9` | Goodbye message is displayed |

## Test evidence
Record the actual result and date when you execute each test. Add screenshots to `docs/screenshots/` following `docs/SCREENSHOT_GUIDE.md`.
