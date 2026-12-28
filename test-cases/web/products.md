\# Web: Products test cases



\*\*Application:\*\* https://www.saucedemo.com

\*\*Preconditions for all cases:\*\* User is logged in as `standard\_user` and is on the Products page



\### WEB-PROD-01: Sort products by price (low to high)

\- \*\*Priority:\*\* Medium

\- \*\*Type:\*\* Positive

\- \*\*Test data:\*\* Sort option "Price (low to high)"

\- \*\*Steps:\*\*

&#x20; 1. Open the sort dropdown

&#x20; 2. Select "Price (low to high)"

\- \*\*Expected result:\*\* Products are ordered by price ascending. First product is "Sauce Labs Onesie" ($7.99), last is "Sauce Labs Fleece Jacket" ($49.99)

\- \*\*Automation:\*\* Automated (ProductsTest.sortByPriceLowToHighOrdersProductsByPrice)



\### WEB-PROD-02: Sort products by name (Z to A)

\- \*\*Priority:\*\* Medium

\- \*\*Type:\*\* Positive

\- \*\*Test data:\*\* Sort option "Name (Z to A)"

\- \*\*Steps:\*\*

&#x20; 1. Open the sort dropdown

&#x20; 2. Select "Name (Z to A)"

\- \*\*Expected result:\*\* Products are ordered by name in reverse alphabetical order. First product is "Test.allTheThings() T-Shirt (Red)", last is "Sauce Labs Backpack"

\- \*\*Automation:\*\* Automated (ProductsTest.sortByNameZToAOrdersProductsInReverseAlphabeticalOrder)



\### WEB-PROD-03: Open product details

\- \*\*Priority:\*\* Medium

\- \*\*Type:\*\* Positive

\- \*\*Test data:\*\* Product "Sauce Labs Backpack"

\- \*\*Steps:\*\*

&#x20; 1. Click the product name "Sauce Labs Backpack"

\- \*\*Expected result:\*\* Product details page opens with the name, description, price ($29.99) and the "Add to cart" button

\- \*\*Automation:\*\* Automated (ProductsTest.clickingProductNameOpensProductDetails)

