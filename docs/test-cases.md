# ShopGuard Test Cases

| Test Case ID | Module | Test Scenario | Preconditions | Test Steps | Test Data | Expected Result | Testing Type | Automation Status |
|--------------|--------|---------------|---------------|------------|-----------|-----------------|--------------|------------------|
| TC_UI_001 | Login | Valid login | SauceDemo is reachable | Enter valid credentials and click login | standard_user / secret_sauce | Products page loads | Positive | Automated |
| TC_UI_002 | Login | Invalid password | Login page displayed | Enter valid user and invalid password | standard_user / wrong_password | Error "Username and password do not match" | Negative | Automated |
| TC_UI_003 | Login | Empty username | Login page displayed | Submit empty username | "" / secret_sauce | Error "Username is required" | Negative | Automated |
| TC_UI_004 | Login | Empty password | Login page displayed | Submit empty password | standard_user / "" | Error "Password is required" | Negative | Automated |
| TC_UI_005 | Login | Locked-out user | Login page displayed | Login with locked user | locked_out_user / secret_sauce | Error "locked out" | Negative | Automated |
| TC_UI_006 | Products | Verify products displayed | Successful login | Check product list visibility | N/A | Products are visible | Positive | Automated |
| TC_UI_007 | Products | Add product to cart | Successful login | Click add to cart on first product | N/A | Cart badge shows 1 | Positive | Automated |
| TC_UI_008 | Products | Cart badge updates | Successful login | Add product to cart | N/A | Cart badge updates | Positive | Automated |
| TC_UI_009 | Products | Sort low to high | Successful login | Sort products low to high | sort value lohi | Prices ordered ascending | Positive | Automated |
| TC_UI_010 | Products | Sort high to low | Successful login | Sort products high to low | sort value hilo | Prices ordered descending | Positive | Automated |
| TC_UI_011 | Cart | Add product and verify cart | Product added to cart | Open cart | N/A | Cart has item | Positive | Automated |
| TC_UI_012 | Cart | Remove product from cart | Product added to cart | Remove item | N/A | Cart is empty | Negative / Positive | Automated |
| TC_UI_013 | Cart | Add multiple products | Successful login | Add 2 products | N/A | Cart count 2 | Positive | Automated |
| TC_UI_014 | Cart | Verify cart item count | Successful login | Add 3 products | N/A | Cart count 3 | Positive | Automated |
| TC_UI_015 | Checkout | Successful checkout | Products in cart | Complete checkout form | Jane / Doe / 12345 | Order confirmation shown | Positive | Automated |
| TC_UI_016 | Checkout | Missing first name | Checkout page open | Leave first name empty | "" / Doe / 12345 | Error "First Name is required" | Negative | Automated |
| TC_UI_017 | Checkout | Missing last name | Checkout page open | Leave last name empty | Jane / "" / 12345 | Error "Last Name is required" | Negative | Automated |
| TC_UI_018 | Checkout | Missing postal code | Checkout page open | Leave postal code empty | Jane / Doe / "" | Error "Postal Code is required" | Negative | Automated |
| TC_UI_019 | Checkout | Verify checkout overview | Checkout info complete | Continue to overview | Jane / Doe / 12345 | Overview page shown | Positive | Automated |
| TC_UI_020 | Checkout | Order confirmation | Checkout flow complete | Finish checkout | Jane / Doe / 12345 | Order complete | Positive | Automated |
| TC_API_001 | API | GET resource successfully | API base reachable | GET /posts/1 | N/A | HTTP 200, JSON body contains id=1 | Positive | Automated |
| TC_API_002 | API | Verify response body | API base reachable | GET /posts/1 | N/A | Response body contains title and body | Positive | Automated |
| TC_API_003 | API | POST valid data | API base reachable | POST /posts | JSON payload | HTTP 201, created resource response | Positive | Automated |
| TC_API_004 | API | Request invalid resource | API base reachable | GET /posts/999999 | N/A | HTTP 404 | Negative | Automated |
| TC_API_005 | API | Validate JSON fields | API base reachable | GET /users/1 | N/A | JSON fields match expected values | Positive | Automated |
| TC_API_006 | API | Validate headers and response time | API base reachable | GET /posts | N/A | Content-Type JSON and response time < 2000ms | Positive | Automated |

## Test Design Techniques

- Equivalence Partitioning: Discount rate values are partitioned into valid rates [0, 1] and invalid rates outside that range.
- Boundary Value Analysis: Shipping threshold tests use values at 49.99 and 50.00 to verify free shipping behavior.
- Positive Testing: Valid login, product sorting, checkout success, API GET and POST validations.
- Negative Testing: Invalid password, missing login fields, locked-out user, invalid checkout fields, invalid API resource.
