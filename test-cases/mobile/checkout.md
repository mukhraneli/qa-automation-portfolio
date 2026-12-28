# Mobile: Checkout test cases

**Application:** Sauce Labs "My Demo App" for Android (`com.saucelabs.mydemoapp.android`), version 2.3.0

**Environment:** Android emulator, Pixel 8

**Preconditions for all cases:** User is logged in as `bod@example.com`, one "Sauce Labs Backpack" is in the cart, and the user is on the cart page

**Shipping test data:** Full name `Giorgi Test`, address line 1 `1 Test Street`, city `Tbilisi`, zip code `0100`, country `Georgia`

**Payment test data (dummy card):** Full name `Giorgi Test`, card number `4111 1111 1111 1111`, expiration date `12/30`, security code `123`

### MOB-CHECKOUT-01: Complete an order successfully
- **Priority:** High
- **Type:** Positive
- **Preconditions:** None beyond the common ones
- **Test data:** Shipping and payment test data
- **Steps:**
  1. Tap "Proceed To Checkout"
  2. Fill in the shipping form and tap "To Payment"
  3. Fill in the payment form and tap "Review Order"
  4. Check the order and tap "Place Order"
  5. Tap "Continue Shopping" and open the cart
- **Expected result:** The review shows the backpack, the entered address and card, delivery $5.99 and total $35.98. "Checkout Complete" with "Thank you for your order" is displayed. The cart is empty
- **Actual result:** As expected. The cart badge still showed "1" on the "Checkout Complete" screen and disappeared after "Continue Shopping"
- **Status:** Passed
- **Automation:** Automated (CheckoutTest.validDataCompletesOrder)

### MOB-CHECKOUT-02: Checkout with empty required fields
- **Priority:** High
- **Type:** Negative
- **Preconditions:** None beyond the common ones
- **Test data:** All fields empty (the grey text in the fields is only a placeholder)
- **Steps:**
  1. Tap "Proceed To Checkout"
  2. Leave the shipping form empty and tap "To Payment"
  3. Fill in the shipping form and tap "To Payment"
  4. Leave the payment form empty and tap "Review Order"
- **Expected result:** On each form the user stays on the same page and the empty required fields are marked with an error. The error messages are readable and not cut off
- **Actual result:** Both forms blocked the user and marked the required fields. The zip code and country messages were cut off ("Please provide your zip", "Please provide your"). "Card Number" was marked but had no error text
- **Status:** Failed - BUG-013
- **Automation:** Disabled, known bug BUG-013 (CheckoutTest.emptyRequiredFieldsShowReadableErrors)

### MOB-CHECKOUT-03: Double-tap on "Place Order" creates only one order
- **Priority:** High
- **Type:** Edge case
- **Preconditions:** None beyond the common ones
- **Test data:** Shipping and payment test data
- **Steps:**
  1. Tap "Proceed To Checkout", fill in both forms and tap "Review Order"
  2. Double-tap "Place Order" quickly
- **Expected result:** Only one order confirmation is displayed
- **Actual result:** One "Checkout Complete" screen was displayed. The number of orders cannot be verified from the UI
- **Status:** Passed
- **Automation:** Automated (CheckoutTest.doubleTapOnPlaceOrderShowsOneConfirmation)

### MOB-CHECKOUT-04: Back from "Checkout Complete" does not allow placing the order again
- **Priority:** High
- **Type:** Edge case
- **Preconditions:** None beyond the common ones
- **Test data:** Shipping and payment test data
- **Steps:**
  1. Tap "Proceed To Checkout", fill in both forms and tap "Review Order"
  2. Tap "Place Order"
  3. On "Checkout Complete", press the system Back button once
  4. If "Place Order" is displayed, tap it
- **Expected result:** Back does not return to an order that can be placed again
- **Actual result:** Back returned to "Review your order" with "Place Order" active, and tapping it displayed "Checkout Complete" a second time. The number of orders cannot be verified from the UI
- **Status:** Failed - BUG-011
- **Automation:** Disabled, known bug BUG-011 (CheckoutTest.backFromCompleteDoesNotAllowPlacingOrderAgain)
