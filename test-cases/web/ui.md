# Web: UI test cases

**Application:** https://www.saucedemo.com

**Note:** These cases use the special demo users that the application provides (the demo app contains intentionally seeded defects). Password for all users: `secret_sauce`

### WEB-UI-01: Every product shows its own image
- **Priority:** Medium
- **Type:** UI
- **Test data:** `problem_user`
- **Steps:**
  1. Log in as `problem_user`
  2. Look at the product images on the Products page
- **Expected result:** Every product displays its own image that matches the product name
- **Actual result:** All six products display the same photo of a dog
- **Status:** Failed (BUG-006)
- **Automation:** Disabled, known bug BUG-006 (UiTest.problemUserSeesSameImagesAndPricesAsStandardUser)

### WEB-UI-02: Page layout and prices match the standard user
- **Priority:** Medium
- **Type:** UI
- **Test data:** `visual_user`
- **Steps:**
  1. Log in as `visual_user`
  2. Compare the Products page with the page of `standard_user` (images, prices, alignment)
  3. Refresh the page and check the prices again
  4. Add a product to the cart and open the cart page
- **Expected result:** Images, prices and layout are the same as for `standard_user`, prices do not change after a refresh, and the "Checkout" button is below the cart items
- **Actual result:** "Sauce Labs Backpack" shows a dog photo. Prices differ from `standard_user` and change after every page refresh. The cart icon is shifted, one "Add to cart" button is outside its card and two titles are shifted. On the cart page the "Checkout" button is in the top right corner
- **Status:** Failed (BUG-001, BUG-002, BUG-003, BUG-005, BUG-008)
- **Automation:** Disabled, known bug BUG-001 (UiTest.visualUserSeesSameImagesAsStandardUser); Disabled, known bug BUG-002 (UiTest.visualUserSeesSamePricesAsStandardUser); Disabled, known bug BUG-008 (UiTest.visualUserPricesDoNotChangeAfterRefresh); layout checks: Manual only

### WEB-UI-03: Login completes in a reasonable time
- **Priority:** Medium
- **Type:** Performance
- **Test data:** `performance_glitch_user`
- **Steps:**
  1. Enter credentials of `performance_glitch_user`
  2. Click "Login" and measure the time until the Products page is displayed
- **Expected result:** Products page is displayed within 3 seconds
- **Actual result:** Products page is displayed after about 5 seconds (browser DevTools shows the main thread blocked by scripts for about 5 seconds)
- **Status:** Failed (BUG-004)
- **Automation:** Disabled, known bug BUG-004 (UiTest.performanceGlitchUserSeesProductsPageWithinThreeSeconds)
