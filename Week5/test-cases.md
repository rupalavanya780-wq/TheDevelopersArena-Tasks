# Manual test cases

| ID | Scenario | Steps / input | Expected result |
|---|---|---|---|
| TC01 | List catalog | Choose menu option 1 | Three sample products are displayed |
| TC02 | Add valid item | Add E001, quantity 1 | Item is added |
| TC03 | Unknown product | Add X999 | Product ID not found |
| TC04 | Invalid quantity | Add C001, quantity 0 | Item is rejected |
| TC05 | Exceed stock | Add E001, quantity 99 | Item is rejected |
| TC06 | View cart | Add a product, choose option 3 | Item, quantity, and subtotal are displayed |
| TC07 | Remove item | Remove E001 | Item is removed |
| TC08 | Empty checkout | Checkout with empty cart | Checkout is stopped |
| TC09 | Successful checkout | Add item and select UPI or Card | Payment simulation, order ID, GST, and final amount are displayed |
| TC10 | Order history | Complete an order, choose option 6 | The placed order is displayed |

## Evidence to add before submission
Run the application in your IDE and capture screenshots of:
1. Product listing (showing all three subclasses).
2. Cart containing at least two product types.
3. Successful checkout and order summary.
4. Order history.

Place your own screenshots in this `docs/` folder. Do not submit placeholder screenshots as test evidence.
