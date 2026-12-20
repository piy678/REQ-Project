# REQ-Project

A Java application for managing an electric vehicle charging network, developed as a group project (Group 6).

## Features

- **Sites & chargers:** add and remove chargers at a location, update charger status (e.g. free, occupied, out of order)
- **Pricing:** energy and duration prices per site for AC (7 kW) and DC (50 kW) chargers, with time-dependent price lookup and discounts
- **Customers:** registration, account top-up, outstanding-payment reminders, account deletion
- **Charging & invoicing:** charging sessions, invoices per customer, admin overviews and statistics
- **Behaviour-driven tests:** requirements written as Cucumber scenarios and automated with JUnit 5

## Tech stack

- Java, Maven
- Cucumber (BDD), JUnit 5

## Project structure

- `src/main/java/` – domain model (`Site`, `Charger`, `Client`, `Invoice`, `TopUpItem`, `NetworkManager`)
- `src/test/resources/org/example/*.feature` – Gherkin specifications
- `src/test/java/` – Cucumber step definitions

## Running the tests

```bash
mvn test
```

## Team
Group 6, Fh Technikum Wien, 3rd Semster
