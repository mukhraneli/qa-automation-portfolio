# Mobile: Catalog test cases

**Application:** Sauce Labs "My Demo App" for Android (`com.saucelabs.mydemoapp.android`), version 2.3.0

**Environment:** Android emulator, Pixel 8

**Preconditions for all cases:** App data is cleared or the app is freshly started, and the user is on the Products page

### MOB-CATALOG-01: Sort products by name
- **Priority:** Medium
- **Type:** Positive
- **Preconditions:** Default sort order is "Name - Ascending"
- **Test data:** All products in the catalog
- **Steps:**
  1. Scroll through the whole product list and note the order
  2. Scroll back to the top and tap the sort icon
  3. Tap "Name - Descending"
  4. Scroll through the whole product list again
- **Expected result:** By default products are sorted by name from A to Z. After step 3 they are sorted from Z to A and the sort icon shows the descending order. No product is missing or duplicated
- **Actual result:** Both orders were correct across all 24 products. The sort icon changed accordingly
- **Status:** Passed
- **Automation:** Automated (CatalogTest.productsCanBeSortedByName)

### MOB-CATALOG-02: Sort products by price
- **Priority:** Medium
- **Type:** Positive
- **Preconditions:** None beyond the common ones
- **Test data:** All products in the catalog
- **Steps:**
  1. Tap the sort icon and tap "Price - Ascending"
  2. Scroll through the whole product list
  3. Scroll back to the top, tap the sort icon and tap "Price - Descending"
  4. Scroll through the whole product list
- **Expected result:** Ascending order goes from $7.99 to $49.99, descending order from $49.99 to $7.99
- **Actual result:** Ascending order was $7.99, $9.99, $15.99, $29.99, $49.99. Descending order was the reverse
- **Status:** Passed
- **Automation:** Automated (CatalogTest.productsCanBeSortedByPrice)

### MOB-CATALOG-03: Open product details
- **Priority:** High
- **Type:** Positive
- **Preconditions:** Default sort order
- **Test data:** Products "Sauce Labs Backpack" and "Sauce Labs Backpack (green)"
- **Steps:**
  1. Tap the image of "Sauce Labs Backpack"
  2. Check the details page and scroll down
  3. Restart the app
  4. Tap the image of "Sauce Labs Backpack (green)"
- **Expected result:** Each product opens its details page with name, image, price, rating, color options, quantity selector, "Add to cart" button and "Product Highlights"
- **Actual result:** "Sauce Labs Backpack" opened with all the elements and price $29.99. Tapping "Sauce Labs Backpack (green)" crashed the app with `java.lang.NullPointerException` in `ProductCatalogFragment.java:156`
- **Status:** Failed - BUG-010
- **Automation:** Disabled, known bug BUG-010 (CatalogTest.productDetailsCanBeOpened)

### MOB-CATALOG-04: Select color and quantity and add to cart
- **Priority:** High
- **Type:** Positive
- **Preconditions:** The cart is empty
- **Test data:** Product "Sauce Labs Backpack", color Blue, quantity 2
- **Steps:**
  1. Open "Sauce Labs Backpack"
  2. Tap "-" once and check the "Add to cart" button
  3. Tap "+" twice
  4. Tap the blue color
  5. Tap "Add to cart"
  6. Tap the cart icon
- **Expected result:** At quantity 0 the "Add to cart" button is disabled. The selected color is marked. The cart badge shows "2". The cart lists the backpack with color blue, quantity 2 and total $59.98
- **Actual result:** As expected. The product image stayed black after blue was selected, both on the details page and in the cart
- **Status:** Passed
- **Automation:** Automated (CatalogTest.selectedColorAndQuantityAreAddedToCart)
