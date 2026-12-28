\# Web: Checkout test cases



\*\*Application:\*\* https://www.saucedemo.com

\*\*Preconditions for all cases:\*\* User is logged in as `standard\_user`, "Sauce Labs Backpack" is in the cart, and the user is on the cart page



\### WEB-CHECKOUT-01: Complete an order successfully

\- \*\*Priority:\*\* High

\- \*\*Type:\*\* Positive

\- \*\*Test data:\*\* First name `Giorgi`, last name `Test`, postal code `0100`

\- \*\*Steps:\*\*

&#x20; 1. Click "Checkout"

&#x20; 2. Fill in first name, last name and postal code

&#x20; 3. Click "Continue"

&#x20; 4. Check the order overview and click "Finish"

\- \*\*Expected result:\*\* The overview shows "Sauce Labs Backpack" and the total price. After "Finish", the page "Checkout: Complete!" is displayed with the message "Thank you for your order!". The cart is empty

\- \*\*Automation:\*\* Planned



\### WEB-CHECKOUT-02: Checkout with empty first name

\- \*\*Priority:\*\* High

\- \*\*Type:\*\* Negative

\- \*\*Test data:\*\* First name empty, last name `Test`, postal code `0100`

\- \*\*Steps:\*\*

&#x20; 1. Click "Checkout"

&#x20; 2. Leave first name empty, fill in last name and postal code

&#x20; 3. Click "Continue"

\- \*\*Expected result:\*\* User stays on the "Checkout: Your Information" page. Error message is displayed: "Error: First Name is required"

\- \*\*Automation:\*\* Planned



\### WEB-CHECKOUT-03: Double-click on "Finish" creates only one order

\- \*\*Priority:\*\* High

\- \*\*Type:\*\* Edge case

\- \*\*Test data:\*\* First name `Giorgi`, last name `Test`, postal code `0100`

\- \*\*Steps:\*\*

&#x20; 1. Click "Checkout", fill in the form and click "Continue"

&#x20; 2. Double-click "Finish" quickly

\- \*\*Expected result:\*\* Only one order confirmation page is displayed. The order is not placed twice and the cart is empty

\- \*\*Automation:\*\* Planned

