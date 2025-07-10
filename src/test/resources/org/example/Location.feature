Feature: Location and Charger Management
  As an owner,
  I want to manage locations and chargers in my charging network,
  So that clients can efficiently access and use the charging infrastructure.


    Given the following locations exist in the system:
      | Name | Address | PricePerACkwH | PricePerDCkwH | PriceACMinute | PriceDCMinute |
      | Munich Hauptbahnhof | Hauptbahnhof 21, Munich | 0.12 | 0.18 | 0.06 | 0.12 |
      | Berlin Alexanderplatz | Alexanderplatz 5, Berlin | 0.14 | 0.19 | 0.09 | 0.13 |
      | Hamburg City Center | City Center 9, Hamburg | 0.22 | 0.28 | 0.18 | 0.24 |

    And the following chargers exist at these locations:
      | Location | ChargerID | Type | Status |
      | Munich Hauptbahnhof | CHARGER-101 | AC | FREI |
      | Munich Hauptbahnhof | CHARGER-102 | DC | BESETZT |
      | Berlin Alexanderplatz | CHARGER-201 | AC | AUSSER_BETRIEB|
      | Berlin Alexanderplatz | CHARGER-202 | DC | FREI |
      | Hamburg City Center | CHARGER-301 | AC | FREI |
      | Hamburg City Center | CHARGER-302 | DC | BESETZT |

  #noinspection CucumberUndefinedStep
  Scenario: Update pricing for a location
    Given the location "Berlin Alexanderplatz" exists in the system
    When I set the PricePerACkwH to 0.16 EUR
    And I set the PriceACMinute to 0.11 EUR
    Then the updated pricing for "Berlin Alexanderplatz" should be:
      | PricePerACkwH | PricePerDCkwH | PriceACMinute | PriceDCMinute |
      | 0.16 | 0.19 | 0.11 | 0.13 |

  Scenario: Add a charger to an existing location
    Given the location "Hamburg City Center" exists in the system
    When I add a charger with the following details:
      | ChargerID | Type | Status |
      | CHARGER-303 | AC | FREI |
    Then the charger "CHARGER-303" should be successfully added to "Hamburg City Center"
    And "Hamburg City Center" should now have 3 chargers

  Scenario: Remove a charger from an existing location
    Given the location "Munich Hauptbahnhof" exists in the system
    And the charger with ID "CHARGER-101" exists at this location
    When I remove the charger with ID "CHARGER-101"
    Then "CHARGER-101" should no longer exist at "Munich Hauptbahnhof"
    And "Munich Hauptbahnhof" should now have 3 charger

  Scenario: Update the status of a charger
    Given the charger with ID "CHARGER-102" at "Munich Hauptbahnhof" has the current status BESETZT
    When I update the status of "CHARGER-102" to FREI
    Then the charger "CHARGER-102" should now have the status FREI


  Scenario: Attempt to update pricing for a non-existent location
    Given the location "NonExistentLocation" does not exist in the system
    When I try to update the PricePerACkwH to 0.15 EUR
    Then the system should return an error message: "Location does not exist."

  Scenario: Add a charger to a non-existent location
    Given the location "NonExistentLocation" does not exist in the system
    When I try to add a charger with ID "CHARGER-999" to "NonExistentLocation"
    Then the system should return an error message: ""

  Scenario: Attempt to remove a non-existent charger
    Given the location "Berlin Alexanderplatz" exists in the system
    And the charger with ID "CHARGER-999" does not exist at this location
    When I try to remove the charger with ID "CHARGER-999"
    Then the system should return an error message: ""

  Scenario: Attempt to add a duplicate charger
    Given the location "Berlin Alexanderplatz" exists in the system
    And a charger with ID "CHARGER-202" already exists at this location
    When I try to add a new charger with ID "CHARGER-202"
    Then the system should return an error message: "Charger with ID CHARGER-202 already exists."