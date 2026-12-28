\# Web: Checkout test cases



\*\*Application:\*\* https://www.saucedemo.com

\*\*Preconditions (unless stated otherwise):\*\* User is logged in as `standard\_user`, "Sauce Labs Backpack" is in the cart, and the user is on the cart page



\### WEB-CHECKOUT-01: Complete an order successfully

\- \*\*Priority:\*\* High

\- \*\*Type:\*\* Positive

\- \*\*Test data:\*\* First name `Giorgi`, last name `Test`, postal code `0100`

\- \*\*Steps:\*\*

&#x20; 1. Click "Checkout"

&#x20; 2. Fill in first name, last name and postal code

&#x20; 3. Click "Continue"

&#x20; 4. Check the order overview and click "Finish"

\- \*\*Expected result:\*\* The overview shows "Sauce Labs Backpack", item total $29.99, tax $2.40 and total $32.39. After "Finish", the page "Checkout: Complete!" is displayed with the message "Thank you for your order!". The cart is empty

\- \*\*Automation:\*\* Automated (CheckoutTest.validInformationCompletesOrder)



\### WEB-CHECKOUT-02: Checkout with empty first name

\- \*\*Priority:\*\* High

\- \*\*Type:\*\* Negative

\- \*\*Test data:\*\* First name empty, last name `Test`, postal code `0100`

\- \*\*Steps:\*\*

&#x20; 1. Click "Checkout"

&#x20; 2. Leave first name empty, fill in last name and postal code

&#x20; 3. Click "Continue"

\- \*\*Expected result:\*\* User stays on the "Checkout: Your Information" page. Error message is displayed: "Error: First Name is required"

\- \*\*Automation:\*\* Automated (CheckoutTest.emptyFirstNameShowsError)



\### WEB-CHECKOUT-03: Double-click on "Finish" creates only one order

\- \*\*Priority:\*\* High

\- \*\*Type:\*\* Edge case

\- \*\*Test data:\*\* First name `Giorgi`, last name `Test`, postal code `0100`

\- \*\*Steps:\*\*

&#x20; 1. Click "Checkout", fill in the form and click "Continue"

&#x20; 2. Double-click "Finish" quickly

\- \*\*Expected result:\*\* Only one order confirmation page is displayed and the cart is empty

\- \*\*Actual result:\*\* One order confirmation page was displayed and the cart was empty. The application processes the order in the browser and sends no order request to a server, so the number of orders cannot be verified at network level

\- \*\*Status:\*\* Passed

\- \*\*Automation:\*\* Automated (CheckoutTest.doubleClickOnFinishShowsOneConfirmation)



\### WEB-CHECKOUT-04: Last name can be entered in the checkout form

\- \*\*Priority:\*\* High

\- \*\*Type:\*\* Functional

\- \*\*Preconditions:\*\* User is logged in as `problem\_user`, "Sauce Labs Backpack" is in the cart, and the user is on the cart page

\- \*\*Test data:\*\* First name `Giorgi`, last name `Test`, postal code `0100`

\- \*\*Steps:\*\*

&#x20; 1. Click "Checkout"

&#x20; 2. Enter the first name

&#x20; 3. Click the "Last Name" field and enter the last name

&#x20; 4. Enter the postal code and click "Continue"

\- \*\*Expected result:\*\* The last name is entered in the "Last Name" field and the user proceeds to "Checkout: Overview"

\- \*\*Actual result:\*\* The text typed in "Last Name" is written into the "First Name" field. "Last Name" stays empty and the error "Error: Last Name is required" is displayed. The order cannot be completed

\- \*\*Status:\*\* Failed (BUG-007)

\- \*\*Automation:\*\* Disabled, known bug BUG-007 (CheckoutTest.problemUserCanEnterLastName)

