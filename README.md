# Produktapi — REST API with Automated Test Suite

A Spring Boot REST API for a product catalogue, built and tested as a final group project for the **Agile Test Automation** course (60 YHP) at **IT-Högskolan, Göteborg**.

The project combines a fully functional backend API with a comprehensive automated test suite covering unit tests, integration tests, and end-to-end browser tests using Selenium and Cucumber (BDD).

---

## Project Overview

The application exposes a product catalogue API backed by an in-memory H2 database. The focus of the project was on **test automation** — designing and implementing a multi-layer test strategy that exercises the API at the service layer, controller layer, and through a real browser against a deployed frontend.

**Live frontend under test:** https://webshop-agil-testautomatiserare.netlify.app

---

## Tech Stack

| Area | Technology |
|---|---|
| Language | Java 19 |
| Framework | Spring Boot 3.0 |
| Database | H2 (in-memory) |
| ORM | Spring Data JPA |
| Unit / Integration Tests | JUnit 5, Mockito |
| BDD / E2E Tests | Cucumber 7, Selenium 4 |
| Browser Management | WebDriverManager |
| Build Tool | Maven |

---

## Project Structure

```
src/
├── main/
│   └── java/com/example/produktapi/
│       ├── controller/        # REST endpoints
│       ├── service/           # Business logic
│       ├── repository/        # JPA repository
│       ├── model/             # Product entity
│       └── exception/         # Custom exceptions
│
└── test/
    ├── java/
    │   ├── com/example/produktapi/
    │   │   ├── controller/    # Controller integration tests
    │   │   └── service/       # Service unit tests
    │   ├── pages/             # Selenium Page Object Model
    │   ├── stepDefinitions/   # Cucumber step definitions
    │   ├── runners/           # Cucumber test runner
    │   └── utils/             # Driver manager & config reader
    └── resources/
        ├── features/          # Cucumber .feature files (BDD scenarios)
        └── config.properties  # Browser and base URL config
```

---

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/products` | Get all products |
| GET | `/products/{id}` | Get a product by ID |
| GET | `/products/categories` | Get all categories |
| GET | `/products/categories/{category}` | Get products by category |
| POST | `/products` | Add a new product |
| PUT | `/products/{id}` | Update a product |
| DELETE | `/products/{id}` | Delete a product |

---

## Test Strategy

The project applies a layered test approach:

### 1. Service Layer Unit Tests (`service/`)

Tests for the core business logic using a real H2 database (`@SpringBootTest`, `@DataJpaTest`):

- `AddProductServiceTest` — verifies adding a product with a new title saves correctly; verifies duplicate title throws `BadRequestException`
- `ProductServiceTest` — verifies `updateProduct` re-saves an existing product; verifies `EntityNotFoundException` is thrown for non-existent or invalid product IDs

### 2. Controller Integration Tests (`controller/`)

Tests that exercise the full Spring MVC stack:

- `ProductControllerTest` — verifies `GET /products/categories` returns HTTP 200 with all 4 expected categories; verifies category-filtered product results are correct
- `GetProductWithId` — verifies product retrieval by ID returns correct product data and HTTP status

### 3. End-to-End Browser Tests (Selenium + Cucumber BDD)

Automated browser tests against the live deployed frontend, using the **Page Object Model** pattern for maintainability.

**Feature: Landing Page** (`landingpage.feature`)
- Successfully reaching the landing page URL
- Clicking "All Products" button navigates to product listing
- Navigation tab links: Shop, About, Checkout

**Feature: Product Page** (`productpage.feature`)
- Adding the same product twice updates cart count correctly
- Adding a single product shows count of 1
- Adding multiple different products shows correct total count
- Search bar filters products by name and shows price

**Feature: Checkout Page** (`checkoutpage.feature`)
- Multiple added products all appear in the cart
- Single product appears in the cart
- Product names with special characters (apostrophes) are normalised correctly

---

## Running the Application

**Prerequisites:** Java 19+, Maven

```bash
# Clone the repository
git clone https://github.com/umagithub23/productAPI.git
cd productAPI

# Run the application
./mvnw spring-boot:run
```

The API will be available at `http://localhost:8080`.

---

## Running the Tests

```bash
# Run all tests
./mvnw test

# The E2E tests require Chrome to be installed.
# Browser and base URL are configured in:
# src/test/resources/config.properties
```

> **Note:** The E2E Selenium tests run against the live URL `https://webshop-agil-testautomatiserare.netlify.app`. Ensure you have an active internet connection when running them.

---

## Notable Design Decisions

- **Page Object Model** — all Selenium locators and interactions are encapsulated in `pages/` classes (`LandingPage`, `ProductPage`, `CheckoutPage`), keeping step definitions clean and readable
- **WebDriverManager** — browser driver binaries are managed automatically, no manual ChromeDriver setup required
- **`@DataJpaTest` vs `@SpringBootTest`** — lighter `@DataJpaTest` context is used where only the persistence layer needs testing, keeping the test suite fast
- **Custom exceptions** — `EntityNotFoundException` and `BadRequestException` give meaningful error responses rather than generic 500 errors

---

## Course Context

This project was developed as the final examination project for the **Agile Test Automation (60 YHP)** course at IT-Högskolan, Göteborg (Jan 2026). The assignment involved both contributing to the application code and designing a test strategy that demonstrated understanding of multiple test levels, BDD principles, and the Page Object Model.

---

## Authors

Group project — IT-Högskolan Agile Test Automation course, 2026.
Uma Maheswari Thiyagarajan