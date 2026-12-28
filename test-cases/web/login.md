# Web: Login test cases

**Application:** https://www.saucedemo.com

**Test data:** `standard_user`, `locked_out_user` / password `secret_sauce`

### WEB-LOGIN-01: Login with valid credentials
- **Priority:** High
- **Type:** Positive
- **Preconditions:** User is on the login page
- **Test data:** `standard_user` / `secret_sauce`
- **Steps:**
  1. Enter the username
  2. Enter the password
  3. Click "Login"
- **Expected result:** Products page is displayed with the title "Products"
- **Automation:** Automated (LoginTest.validLoginOpensProductsPage)

### WEB-LOGIN-02: Login with wrong password
- **Priority:** High
- **Type:** Negative
- **Preconditions:** User is on the login page
- **Test data:** `standard_user` / `wrong_password`
- **Steps:**
  1. Enter the username
  2. Enter the wrong password
  3. Click "Login"
- **Expected result:** User stays on the login page. Error message is displayed: "Epic sadface: Username and password do not match any user in this service"
- **Automation:** Automated (LoginTest.wrongPasswordShowsError)

### WEB-LOGIN-03: Login with locked-out user
- **Priority:** Medium
- **Type:** Negative
- **Preconditions:** User is on the login page
- **Test data:** `locked_out_user` / `secret_sauce`
- **Steps:**
  1. Enter the username
  2. Enter the password
  3. Click "Login"
- **Expected result:** User stays on the login page. Error message is displayed: "Epic sadface: Sorry, this user has been locked out."
- **Automation:** Automated (LoginTest.lockedOutUserShowsError)
