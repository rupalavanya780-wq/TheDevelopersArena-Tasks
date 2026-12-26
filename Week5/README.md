# Week 5 – E-commerce System (Java)

A beginner-friendly console project demonstrating **inheritance, abstraction, method overriding, runtime polymorphism, interfaces, encapsulation, static members, and packages**.

## Requirements
- JDK 17 or later (tested design is compatible with Java 21)
- Terminal / Command Prompt, or VS Code with Java extensions

## Folder structure
```text
Week5_ECommerceSystem/
├── src/
│   └── com/ecommerce/
│       ├── Main.java
│       ├── products/
│       │   ├── Product.java
│       │   ├── ElectronicsProduct.java
│       │   ├── ClothingProduct.java
│       │   └── BookProduct.java
│       ├── cart/
│       │   ├── CartItem.java
│       │   └── ShoppingCart.java
│       ├── orders/
│       │   ├── Order.java
│       │   └── OrderManager.java
│       ├── customers/
│       │   └── Customer.java
│       └── payments/
│           ├── PaymentMethod.java
│           ├── UpiPayment.java
│           └── CardPayment.java
├── data/
│   └── products.csv
├── docs/
│   ├── architecture.md
│   ├── class-diagram.puml
│   └── test-cases.md
└── README.md
```

## Compile and run

Open a terminal in this project folder.

**Windows PowerShell**
```powershell
javac -d out (Get-ChildItem -Recurse src -Filter *.java | ForEach-Object FullName)
java -cp out com.ecommerce.Main
```

**macOS / Linux**
```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out com.ecommerce.Main
```

## Try the application
1. Choose `1` to list products.
2. Choose `2`, enter a product ID (for example `E001`) and quantity.
3. Choose `3` to view the cart.
4. Choose `4` to remove a product from the cart.
5. Choose `5` to checkout and create an order.
6. Choose `6` to exit.

The sample customer and product catalog are initialized in `Main.java`. The CSV in `data/` is reference data; the application currently loads its sample products from Java code.

## OOP concepts demonstrated
- `Product` is an abstract superclass; the three product classes extend it.
- Each subclass overrides `calculateDiscount()` and `getCategory()`.
- A `List<Product>` stores different subclasses. Calling overridden methods through a `Product` reference demonstrates runtime polymorphism.
- `ShoppingCart` **has** `CartItem` objects, and each cart item **has** a `Product`.
- `PaymentMethod` is an interface implemented by UPI and card payment classes.
- `Order.orderCounter` is static and shared by all orders.

## Notes / limitations
- This is an educational console project, not a production payment or e-commerce system.
- GST is a configurable example rate (18%) in `Order`; verify applicable tax rules before using real prices.
- Payment classes simulate payment only. Do not enter real card or banking details.
- Stock is reduced after a successful checkout.
