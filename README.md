# Shopping Cart

A small Java shopping cart that retrieves product prices from the Equal Experts
Price API and calculates subtotal, 12.5% tax, and total payable.

## Features

- Add products by name and quantity; repeated additions increase the quantity.
- Retrieve prices from the Equal Experts API.
- Calculate subtotal, tax, and total using `BigDecimal`.
- Round calculated amounts to two decimal places using `HALF_UP`.
- Validate product prices and cart inputs.
- Handle missing products and pricing API failures with dedicated exceptions.
- Test cart logic and pricing client HTTP responses.

## Project Structure

```text
shopping-cart/
├── src/main/java/com/ecart/
│   ├── Main.java
│   ├── client/
│   │   ├── EEPriceClient.java
│   │   └── PriceClient.java
│   ├── exception/
│   │   ├── PriceApiException.java
│   │   └── PriceNotFoundException.java
│   ├── model/
│   │   ├── CartItem.java
│   │   └── Product.java
│   └── service/ShoppingCart.java
└── src/test/java/com/ecart/
    ├── client/EEPriceClientTest.java
    ├── exception/PricingExceptionsTest.java
    ├── model/
    │   ├── CartItemTest.java
    │   └── ProductTest.java
    └── service/ShoppingCartTest.java
```

## Requirements and Dependencies

- Java 17 or later (the project uses Java records).
- Gradle Wrapper (included).
- Jackson Databind for parsing pricing API responses.
- JUnit 5 for tests.
- Java's built-in HTTP client and `HttpServer`.

## Build and Test

Run these commands from the repository root:

```bash
# Build the shopping-cart module
./gradlew :shopping-cart:build

# Run its tests
./gradlew :shopping-cart:test

# Clean and build
./gradlew :shopping-cart:clean :shopping-cart:build
```

From inside the `shopping-cart` directory, prefix the wrapper path with `../`,
for example: `../gradlew :shopping-cart:test`.

## Usage

`ShoppingCart` uses the Equal Experts pricing client by default. Adding a product
therefore makes an HTTP request to retrieve its price.

```java
ShoppingCart cart = new ShoppingCart();

cart.addToCart("cornflakes", 1);
cart.addToCart("cornflakes", 1); // Adds to the existing quantity
cart.addToCart("weetabix", 1);

BigDecimal subtotal = cart.getSubTotal();      // 15.02
BigDecimal tax = cart.getTaxPayable();         // 1.88
BigDecimal total = cart.getTotalPayable();     // 16.90
```

The example uses the API prices of 2.52 for cornflakes and 9.98 for weetabix.
The API currently lists `cheerios`, `cornflakes`, `frosties`, `shreddies`, and
`weetabix`.

## Cart and Pricing API

### `ShoppingCart`

- `addToCart(String productName, int quantity)` adds a product. The name must
  not be null or blank, and the quantity must be greater than zero. Adding an
  existing product increases its quantity; its price is fetched when first
  added.
- `getSubTotal()` returns the sum of item totals, rounded to two decimal places.
- `getTaxPayable()` returns tax at 12.5% of the subtotal, rounded to two decimal
  places.
- `getTotalPayable()` returns subtotal plus tax, rounded to two decimal places.

Invalid cart inputs throw `IllegalArgumentException`.

### Pricing client

`PriceClient` defines `getPrice(String productName)`. `EEPriceClient` implements
it with a GET request to
`https://equalexperts.github.io/backend-take-home-test-data/{product}.json`.

- A 404 response throws `PriceNotFoundException`.
- Other non-200 responses, network failures, and malformed JSON throw
  `PriceApiException`.
- `Product` rejects a null or negative price.

## Tests

`EEPriceClientTest` uses a local JDK `HttpServer` to exercise successful
responses, HTTP errors, malformed data, and network failures. The cart tests
exercise cart calculations and input validation; they use the default pricing
client, so running those tests requires access to the pricing API.

## Design Notes and Limitations

- `BigDecimal` is used for monetary values to avoid binary floating-point
  rounding errors.
- Cart state is held in memory and is not persisted.
- The tax rate is fixed at 12.5%.
- Prices are fetched from the API when a product is first added to a cart.

## AI Tool Usage

The assignment requests disclosure of AI assistance. Before submission, record
the tools and tasks assisted, an honest estimate of AI-generated application
code, and how any generated code was reviewed and verified.
