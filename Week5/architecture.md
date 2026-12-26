# Project architecture and OOP notes

## Main flow
1. `Main` creates a product catalog, customer, cart, and order manager.
2. A customer selects a product. `ShoppingCart` stores a `CartItem` containing a `Product` reference and quantity.
3. At checkout, the chosen `PaymentMethod` implementation is passed to `Order`.
4. `Order` calculates subtotal, example GST, and final amount; it records the order and clears the cart after successful payment simulation.

## Inheritance hierarchy
```text
                 Product (abstract)
                /        |         \
 ElectronicsProduct ClothingProduct BookProduct
```

`Product` contains shared fields and behavior. Each subclass supplies its own discount rule and category.

## Polymorphism example
```java
List<Product> products = new ArrayList<>();
products.add(new ElectronicsProduct(...));
products.add(new ClothingProduct(...));

for (Product product : products) {
    System.out.println(product.calculateDiscount());
}
```
The JVM selects the overridden method according to the actual object type at runtime.

## Interface example
`PaymentMethod` defines `pay()` and `getMethodName()`. `UpiPayment` and `CardPayment` implement that contract. `Order` can work with either implementation without depending on a specific payment class.

## Relationships
- `ElectronicsProduct`, `ClothingProduct`, and `BookProduct` **are-a** `Product`.
- `ShoppingCart` **has-a** list of `CartItem`.
- `CartItem` **has-a** `Product`.
- `Order` **has-a** `Customer` and a snapshot list of purchased cart items.
- `OrderManager` **has-a** list of `Order`.

## Static vs instance
`Order.orderCounter` is static, so it is shared by all orders. Fields such as `orderId`, `customer`, and `finalAmount` belong to each individual order.
