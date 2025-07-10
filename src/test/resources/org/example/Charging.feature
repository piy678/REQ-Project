Feature: Charging Management
  As an admin
  I want to manage customer charging sessions
  So that I can register customers, start charging sessions, and manage accounts

  Scenario: Register a new customer
    Given I am on the customer registration page
    When I register a new customer with name "John Doe" and email "john@example.com"
    Then the customer "John Doe" should be successfully registered

  Scenario: Charge a vehicle
    Given the customer "John Doe" has a registered account
    When the customer starts a charging session
    Then the vehicle should begin charging
    And the charging session should be logged with a start time

  Scenario: Top up customer account
    Given the customer "John Doe" wants to top up their account
    When I add "50 EUR" to the customer’s account
    Then the customer’s account balance should be updated by "50 EUR"

  Scenario: Customer receives a reminder for outstanding payment
    Given the customer "John Doe" has an outstanding payment of 50 EUR
    When I check for outstanding payments for "John Doe"
    Then the system should send a reminder saying "Outstanding payment of 50 EUR for customer John Doe"

  Scenario: Customer has no outstanding payment
    Given the customer "John Doe" has no outstanding payment
    When I check for outstanding payments for "John Doe"
    Then the system should display "Error"

  Scenario: Admin views overview of all charging processes
    Given I am logged in as an admin
    When I view the overview of charging processes
    Then I should see a list of all active and completed charging sessions

  Scenario: No charging sessions available
    Given I am logged in as an admin
    When I view the overview of charging processes
    Then the system should display this "No active or completed charging sessions available"

  Scenario: Admin deletes a customer account
    Given the customer "John Doe" exists
    When I delete the account for customer "John Doe"
    Then the customer "John Doe" should no longer exist in the system

  Scenario: Attempt to delete a non-existent customer
    Given the customer "John Doe" does not exist
    When I attempt to delete the account for customer "John Doe"
    Then the system should display an error message saying "Error"

  Scenario: Admin receives a notification when charging starts and ends
    Given the customer "John Doe" starts a charging session
    When the charging session starts
    Then the system should send a notification saying "Charging session started for John Doe"
    When the charging session ends
    Then the system should send a notification saying "Charging session ended for John Doe"

  Scenario: Charging session not found
    Given the customer "John Doe" has not started a charging session
    When I attempt to get a notification for charging session status
    Then the system should display this "No active charging session found for John Doe"
