\# Web: Cart test cases



\*\*Application:\*\* https://www.saucedemo.com

\*\*Preconditions for all cases:\*\* User is logged in as `standard\_user` and is on the Products page



\### WEB-CART-01: Add one product to the cart

\- \*\*Priority:\*\* High

\- \*\*Type:\*\* Positive

\- \*\*Test data:\*\* Product "Sauce Labs Backpack"

\- \*\*Steps:\*\*

&#x20; 1. Click "Add to cart" under "Sauce Labs Backpack"

&#x20; 2. Click the cart icon

\- \*\*Expected result:\*\* The button changes to "Remove". The cart badge shows "1". The cart page lists only "Sauce Labs Backpack" with quantity 1

\- \*\*Automation:\*\* Automated (CartTest.addedProductIsListedInCart)



\### WEB-CART-02: Remove a product from the cart

\- \*\*Priority:\*\* High

\- \*\*Type:\*\* Positive

\- \*\*Test data:\*\* Product "Sauce Labs Backpack" already added to the cart

\- \*\*Steps:\*\*

&#x20; 1. Click the cart icon

&#x20; 2. Click "Remove" next to "Sauce Labs Backpack"

\- \*\*Expected result:\*\* The product disappears from the cart. The cart badge is no longer displayed

\- \*\*Automation:\*\* Automated (CartTest.removedProductDisappearsFromCart)



\### WEB-CART-03: Add all products and scroll to Checkout

\- \*\*Priority:\*\* Medium

\- \*\*Type:\*\* Positive

\- \*\*Test data:\*\* All 6 products

\- \*\*Steps:\*\*

&#x20; 1. Click "Add to cart" for every product

&#x20; 2. Click the cart icon

&#x20; 3. Scroll down the cart page

\- \*\*Expected result:\*\* The cart badge shows "6". All 6 products are listed. The "Checkout" button is reachable by scrolling and is clickable

\- \*\*Automation:\*\* Automated (CartTest.allProductsAreListedAndCheckoutIsReachable)

