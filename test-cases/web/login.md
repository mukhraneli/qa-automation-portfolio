\# Web: Login test cases



\*\*Application:\*\* https://www.saucedemo.com

\*\*Test data:\*\* `standard\_user`, `locked\_out\_user` / password `secret\_sauce`



\### WEB-LOGIN-01: Login with valid credentials

\- \*\*Priority:\*\* High

\- \*\*Type:\*\* Positive

\- \*\*Preconditions:\*\* User is on the login page

\- \*\*Test data:\*\* `standard\_user` / `secret\_sauce`

\- \*\*Steps:\*\*

&#x20; 1. Enter the username

&#x20; 2. Enter the password

&#x20; 3. Click "Login"

\- \*\*Expected result:\*\* Products page is displayed with the title "Products"

\- \*\*Automation:\*\* Automated (LoginTest.validLoginOpensProductsPage)



\### WEB-LOGIN-02: Login with wrong password

\- \*\*Priority:\*\* High

\- \*\*Type:\*\* Negative

\- \*\*Preconditions:\*\* User is on the login page

\- \*\*Test data:\*\* `standard\_user` / `wrong\_password`

\- \*\*Steps:\*\*

&#x20; 1. Enter the username

&#x20; 2. Enter the wrong password

&#x20; 3. Click "Login"

\- \*\*Expected result:\*\* User stays on the login page. Error message is displayed: "Epic sadface: Username and password do not match any user in this service"

\- \*\*Automation:\*\* Automated (LoginTest.wrongPasswordShowsError)



\### WEB-LOGIN-03: Login with locked-out user

\- \*\*Priority:\*\* Medium

\- \*\*Type:\*\* Negative

\- \*\*Preconditions:\*\* User is on the login page

\- \*\*Test data:\*\* `locked\_out\_user` / `secret\_sauce`

\- \*\*Steps:\*\*

&#x20; 1. Enter the username

&#x20; 2. Enter the password

&#x20; 3. Click "Login"

\- \*\*Expected result:\*\* User stays on the login page. Error message is displayed: "Epic sadface: Sorry, this user has been locked out."

\- \*\*Automation:\*\* Automated (LoginTest.lockedOutUserShowsError)

