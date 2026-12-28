# Mobile: Login test cases

**Application:** Sauce Labs "My Demo App" for Android (`com.saucelabs.mydemoapp.android`), version 2.3.0

**Environment:** Android emulator, Pixel 8

**Preconditions for all cases:** User is logged out and is on the Login page (menu > "Log In")

### MOB-LOGIN-01: Log in with valid credentials
- **Priority:** High
- **Type:** Positive
- **Preconditions:** None beyond the common ones
- **Test data:** Username `bod@example.com`, password `10203040` (public demo credentials shown on the Login page)
- **Steps:**
  1. Tap the username `bod@example.com` in the list to fill in both fields
  2. Tap "Login"
  3. Open the menu
- **Expected result:** The Products page is displayed and the menu shows "Log Out"
- **Actual result:** As expected
- **Status:** Passed
- **Automation:** Automated (LoginTest.validCredentialsLogIn)

### MOB-LOGIN-02: Log in with invalid credentials
- **Priority:** High
- **Type:** Negative
- **Preconditions:** None beyond the common ones
- **Test data:** (a) username `wrong@example.com`, password `wrongpass`; (b) username `bod@example.com`, password `wrongpass`
- **Steps:**
  1. Enter the username and password from (a) and tap "Login"
  2. Log out and repeat with (b)
- **Expected result:** In both cases the user stays on the Login page and an error message says the credentials do not match
- **Actual result:** In both cases the user was logged in and the Products page was displayed. After (a) the menu showed "Log Out"
- **Status:** Failed - BUG-009
- **Automation:** Disabled, known bug BUG-009 (LoginTest.invalidCredentialsAreRejected)

### MOB-LOGIN-03: Log in with a locked out user
- **Priority:** High
- **Type:** Negative
- **Preconditions:** None beyond the common ones
- **Test data:** User "alice@example.com (locked out)" from the list on the Login page
- **Steps:**
  1. Tap "alice@example.com (locked out)" in the list to fill in both fields
  2. Tap "Login"
- **Expected result:** User stays on the Login page. Error message is displayed: "Sorry this user has been locked out."
- **Actual result:** As expected. The "Username" field was filled with the whole list label, including "(locked out)"
- **Status:** Passed
- **Automation:** Automated (LoginTest.lockedOutUserSeesError)
