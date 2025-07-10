Feature: Price Management
  As an admin
  I want to manage the pricing of charging stations
  So that I can update and view the price for each charger

  Scenario: Set price for a charger
    Given a charger exists with an initial price of "0.20 EUR per kWh"
    When I set a new price of "0.25 EUR per kWh" for the charger
    Then the charger should have the updated price of "0.25 EUR per kWh"

  Scenario: View price list for chargers
    Given multiple chargers exist with the following prices:
      | ChargerID   | Price           |
      | Charger123  | 0.20 EUR per kWh |
      | Charger456  | 0.25 EUR per kWh |
      | Charger789  | 0.30 EUR per kWh |
    When I request the list of chargers
    Then the prices should be displayed next to each charger

  Scenario: Set a price reduction for a specific charger
    Given a charger "Charger123" exists with a price of "0.25 EUR per kWh"
    When I apply a price reduction of 20% for the charger
    Then the new price for "Charger123" should be "0.20 EUR per kWh"

  Scenario: Apply an invalid negative discount
    Given a charger "Charger123" exists with a price of "0.25 EUR per kWh"
    When I attempt to apply a price reduction of -10%
    Then the system should return an error message saying "Discount must be a positive percentage"

  Scenario: Apply an invalid discount exceeding 100%
    Given a charger "Charger123" exists with a price of "0.25 EUR per kWh"
    When I attempt to apply a price reduction of 120%
    Then the system should return an error message saying "Discount cannot exceed 100%"

  Scenario: Admin receives statistics of all charging sessions
    Given the system has recorded the following charging sessions:
      | SessionID  | ChargerID   | EnergyConsumed (kWh) | Revenue (EUR) |
      | S001       | Charger123  | 50                   | 12.50         |
      | S002       | Charger456  | 30                   | 7.50          |
      | S003       | Charger789  | 20                   | 6.00          |
    When I request statistics for all charging sessions
    Then the system should display:
      | TotalSessions | TotalEnergyConsumed (kWh) | TotalRevenue (EUR) |
      | 3             | 100                       | 26.00              |

  Scenario: No charging sessions available
    Given there are no recorded charging sessions in the system
    When I request statistics for all charging sessions
    Then the system should return a message saying "No charging sessions available"
