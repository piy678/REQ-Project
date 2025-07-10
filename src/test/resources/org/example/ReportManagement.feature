Feature: Report Management
  As a customer,
  I want to view my invoice
  So that I can review my charging sessions and costs.

  Scenario: View customer invoice
    Given the customer "Sophie Turner" has completed charging sessions
    When "Sophie Turner" requests to view her invoice
    Then the system should display:
      | Date       | Location Name      | Charger ID | Charging Mode | Duration (min) | Energy (kWh) | Cost (EUR) |
      | 2024-11-01 | Green Plaza Station| CHG-201    | DC            | 45             | 20           | 9.00       |
    And the total invoice amount should be shown

