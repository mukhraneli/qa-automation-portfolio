\# Web: UI test cases



\*\*Application:\*\* https://www.saucedemo.com

\*\*Note:\*\* These cases use the special demo users that the application provides (the demo app contains intentionally seeded defects). Password for all users: `secret\_sauce`



\### WEB-UI-01: Product images, prices and layout are correct

\- \*\*Priority:\*\* Medium

\- \*\*Type:\*\* UI

\- \*\*Test data:\*\* `problem\_user`

\- \*\*Steps:\*\*

&#x20; 1. Log in as `problem\_user`

&#x20; 2. Look at the product images, prices and layout on the Products page

&#x20; 3. Compare them with the Products page of `standard\_user`

\- \*\*Expected result:\*\* Every product displays its own image that matches the product name. Prices and layout are the same as for `standard\_user`

\- \*\*Actual result:\*\* "Sauce Labs Backpack" displays a photo of a dog instead of a backpack. Product prices differ from `standard\_user` (for example, $13.53 instead of $29.99) and some have one decimal digit (`$38.2`). The "Add to cart" button of the last product is displayed outside of its card, and two product titles are shifted to the right

\- \*\*Status:\*\* Failed (BUG-001)

\- \*\*Automation:\*\* Planned



\### WEB-UI-02: Page layout and prices match the standard user

\- \*\*Priority:\*\* Medium

\- \*\*Type:\*\* UI

\- \*\*Test data:\*\* `visual\_user`

\- \*\*Steps:\*\*

&#x20; 1. Log in as `visual\_user`

&#x20; 2. Compare the Products page with the page of `standard\_user` (images, prices, alignment)

&#x20; 3. Refresh the page and check the prices again

&#x20; 4. Add a product to the cart and open the cart page

\- \*\*Expected result:\*\* Images, prices and layout are the same as for `standard\_user`, prices do not change after a refresh, and the "Checkout" button is below the cart items

\- \*\*Actual result:\*\* "Sauce Labs Backpack" shows a dog photo. Prices differ from `standard\_user` and change after every page refresh. One "Add to cart" button is outside its card and two titles are shifted. On the cart page the "Checkout" button is in the top right corner

\- \*\*Status:\*\* Failed (BUG-001, BUG-002, BUG-003, BUG-005, BUG-008)

\- \*\*Automation:\*\* Planned for prices, manual for visual layout

