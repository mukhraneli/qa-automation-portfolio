# QA Automation Portfolio

Manual test cases, bug reports and Java test automation for a web app and a mobile app. The web part is in this repository; the mobile part is being added.

I have 6 years of experience in manual QA and I am building my automation skills. This repository shows the full flow: test design, automation and bug reporting. I built the automation with the help of an AI assistant (Claude Code) while learning Java, Selenium and Appium, and I review and run all the code myself.

## Applications under test

Public demo apps that contain intentionally seeded defects:

- Web: https://www.saucedemo.com
- Mobile (Android): Sauce Labs "My Demo App"

## Status

| Area | Test cases | Automation |
|---|---|---|
| Web | 16 | Selenium + Java: 18 tests, 12 passing, 6 disabled because of known bugs |
| Mobile | 16 (11 passed, 5 failed) | Appium + Java (first tests written, being moved into this repo) |

Web test cases by area:

| Area | Test cases | Automated tests |
|---|---|---|
| [Login](test-cases/web/login.md) | 3 | 3 |
| [Products](test-cases/web/products.md) | 3 | 3 |
| [Cart](test-cases/web/cart.md) | 3 | 3 |
| [Checkout](test-cases/web/checkout.md) | 4 | 4 (1 disabled) |
| [UI](test-cases/web/ui.md) | 3 | 5 (all disabled) |

## Repository structure

```text
qa-automation-portfolio/
├── test-cases/
│   └── web/
│       ├── cart.md
│       ├── checkout.md
│       ├── login.md
│       ├── products.md
│       └── ui.md
├── bug-reports/
│   ├── BUG-001.md ... BUG-008.md
│   ├── TEMPLATE.md
│   └── screenshots/
└── automation/
    └── web/
        ├── pom.xml
        └── src/test/java/com/example/qa/web/
            ├── BaseTest.java
            ├── CartTest.java
            ├── CheckoutTest.java
            ├── LoginTest.java
            ├── ProductsTest.java
            ├── UiTest.java
            └── pages/
                ├── BasePage.java
                ├── CartPage.java
                ├── CheckoutPage.java
                ├── LoginPage.java
                └── ProductsPage.java
```

## How the pieces are connected

Every test case lists its automated test (or states that a check is manual only) and the bug ID if the test found a defect. Each bug report references its test case by ID.

Example: `WEB-CHECKOUT-04` → [BUG-007](bug-reports/BUG-007.md) → `CheckoutTest.problemUserCanEnterLastName` (disabled, with the bug ID in the reason).

## Bugs found

| ID | Title | Severity | User / area |
|---|---|---|---|
| [BUG-001](bug-reports/BUG-001.md) | "Sauce Labs Backpack" shows a dog photo instead of the product image | Medium | `visual_user` / Products |
| [BUG-002](bug-reports/BUG-002.md) | Product prices differ from the correct prices | High | `visual_user` / Products |
| [BUG-003](bug-reports/BUG-003.md) | Cart icon, "Add to cart" button and product titles are misaligned | Low | `visual_user` / Products |
| [BUG-004](bug-reports/BUG-004.md) | Products page loads about 5 seconds after login | Medium | `performance_glitch_user` / Login |
| [BUG-005](bug-reports/BUG-005.md) | "Checkout" button is displayed in the top right corner of the cart page | Low | `visual_user` / Cart |
| [BUG-006](bug-reports/BUG-006.md) | All products show the same dog photo | High | `problem_user` / Products |
| [BUG-007](bug-reports/BUG-007.md) | Last name is entered into the First Name field, order cannot be completed | High | `problem_user` / Checkout |
| [BUG-008](bug-reports/BUG-008.md) | Product prices change after every page refresh | High | `visual_user` / Products |
| [BUG-009](bug-reports/BUG-009.md) | User is logged in with invalid credentials | High | Android / Login |
| [BUG-010](bug-reports/BUG-010.md) | App crashes when "Sauce Labs Backpack (green)" is opened | High | Android / Catalog |
| [BUG-011](bug-reports/BUG-011.md) | Order can be placed again after Back on "Checkout Complete" | Medium | Android / Checkout |
| [BUG-012](bug-reports/BUG-012.md) | "1 Items" instead of "1 Item" in cart and order review | Low | Android / Cart |
| [BUG-013](bug-reports/BUG-013.md) | Zip code and country error messages are cut off | Low | Android / Checkout |

## Tech stack

- **Web:** Java 17, Maven, Selenium 4, JUnit 5, Page Object pattern, Chrome
- **Mobile:** Appium, Android emulator

## How to run the web tests

Prerequisites: JDK 17, Maven, Google Chrome.

```bash
cd automation/web
mvn test
```

To watch the browser step by step (slow motion, PowerShell):

```powershell
mvn test "-DslowMo=500"
```

## Notes

- Tests that reproduce a known bug assert the correct behaviour and are marked `@Disabled` with the bug ID, so the build stays green but the defects stay documented.
- Visual layout checks are manual only (this covers BUG-003 and BUG-005).
- Demo credentials are the public ones published on saucedemo.com.

## Roadmap

- Mobile test cases and Appium tests in this repo
- Run the web tests in CI (GitHub Actions)
