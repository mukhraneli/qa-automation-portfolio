# Mobile: Cart test cases

**Application:** Sauce Labs "My Demo App" for Android (`com.saucelabs.mydemoapp.android`), version 2.3.0

**Environment:** Android emulator, Pixel 8

**Preconditions for all cases:** App is started and the user is on the Products page

### MOB-CART-01: Add one product to the cart
- **Priority:** High
- **Type:** Positive
- **Preconditions:** The cart is empty
- **Test data:** Product "Sauce Labs Backpack", default color (black), quantity 1
- **Steps:**
  1. Open "Sauce Labs Backpack"
  2. Tap "Add to cart"
  3. Tap the cart icon
- **Expected result:** The cart badge shows "1". The cart lists only "Sauce Labs Backpack" with color black, quantity 1 and total $29.99
- **Actual result:** As expected
- **Status:** Passed
- **Automation:** Automated (CartTest.addedProductIsShownInCart)

### MOB-CART-02: Remove a product from the cart
- **Priority:** High
- **Type:** Positive
- **Preconditions:** Only "Sauce Labs Backpack" is in the cart, and the user is on the cart page
- **Test data:** Product "Sauce Labs Backpack"
- **Steps:**
  1. Tap "Remove Item"
- **Expected result:** The product disappears from the cart. The cart badge is no longer displayed. The "No Items" message and the "Go Shopping" button are displayed
- **Actual result:** As expected, but the screen updated only about 3 to 5 seconds after the tap
- **Status:** Passed
- **Automation:** Automated (CartTest.removedProductDisappearsFromCart)

### MOB-CART-03: Change quantity with plus and minus
- **Priority:** High
- **Type:** Functional
- **Preconditions:** "Sauce Labs Backpack" with quantity 2 is in the cart, and the user is on the cart page
- **Test data:** Unit price $29.99
- **Steps:**
  1. Tap "+" once
  2. Tap "-" twice
  3. Tap "-" once more
- **Expected result:** After step 1 the quantity is 3, the badge shows "3" and the total is $89.97. After step 2 the quantity is 1, the badge shows "1" and the total is $29.99. After step 3 the product is removed and the empty cart is displayed
- **Actual result:** As expected
- **Status:** Passed
- **Automation:** Automated (CartTest.quantityCanBeChangedWithPlusAndMinus)

### MOB-CART-04: Item count uses correct grammar for one item
- **Priority:** Low
- **Type:** UI
- **Preconditions:** The cart is empty
- **Test data:** Product "Sauce Labs Backpack", quantity 1
- **Steps:**
  1. Open "Sauce Labs Backpack" and tap "Add to cart"
  2. Tap the cart icon
  3. Check the text next to "Total:"
- **Expected result:** The text is "1 Item"
- **Actual result:** The text is "1 Items"
- **Status:** Failed - BUG-012
- **Automation:** Disabled, known bug BUG-012 (CartTest.oneItemIsWrittenInSingular)

### MOB-CART-05: Many items, scrolling and totals
- **Priority:** Medium
- **Type:** Positive
- **Preconditions:** The cart is empty
- **Test data:** "Sauce Labs Backpack", "Sauce Labs Backpack (orange)" and "Sauce Labs Backpack (red)", $29.99 each
- **Steps:**
  1. Open each product and tap "Add to cart", returning to the catalog with the system Back button
  2. Tap the cart icon
  3. Scroll to the bottom of the cart
- **Expected result:** The badge shows "3". All 3 products are listed and can be reached by scrolling. The total shows "3 Items" and $89.97. "Proceed To Checkout" stays visible while scrolling
- **Actual result:** As expected. The orange and red backpacks were listed with color gray although no color was chosen
- **Status:** Passed
- **Automation:** Automated (CartTest.manyItemsCanBeScrolledAndAreTotalled)
