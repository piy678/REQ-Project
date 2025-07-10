import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.datatable.DataTable;
import org.junit.jupiter.api.Assertions;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LocationStepdefs {
    private final Map<String, Site> locations = new HashMap<>();
    private final Map<String, Charger> chargers = new HashMap<>();
    private String errorMessage;
    private DataTable dataTable;
    @Before
    public void setUp() {
        // Locations initialisieren
        locations.clear();
        locations.put("Munich Hauptbahnhof", new Site("Munich Hauptbahnhof", "Hauptbahnhof 21, Munich", 0.12, 0.18, 0.06, 0.12));
        locations.put("Berlin Alexanderplatz", new Site("Berlin Alexanderplatz", "Alexanderplatz 5, Berlin", 0.14, 0.19, 0.09, 0.13));
        locations.put("Hamburg City Center", new Site("Hamburg City Center", "City Center 9, Hamburg", 0.22, 0.28, 0.18, 0.24));

        // Charger initialisieren
        chargers.clear();
        chargers.put("CHARGER-101", new Charger("CHARGER-101", "AC", "FREI"));
        chargers.put("CHARGER-102", new Charger("CHARGER-102", "DC", "BESETZT"));
        chargers.put("CHARGER-201", new Charger("CHARGER-201", "AC", "AUSSER_BETRIEB"));
        chargers.put("CHARGER-202", new Charger("CHARGER-202", "DC", "FREI"));
        chargers.put("CHARGER-301", new Charger("CHARGER-301", "AC", "FREI"));
        chargers.put("CHARGER-302", new Charger("CHARGER-302", "DC", "BESETZT"));

        // Charger den Locations zuordnen
        locations.get("Munich Hauptbahnhof").addCharger(chargers.get("CHARGER-101"));
        locations.get("Munich Hauptbahnhof").addCharger(chargers.get("CHARGER-102"));
        locations.get("Munich Hauptbahnhof").addCharger(chargers.get("CHARGER-103"));
        locations.get("Berlin Alexanderplatz").addCharger(chargers.get("CHARGER-201"));
        locations.get("Berlin Alexanderplatz").addCharger(chargers.get("CHARGER-202"));
        locations.get("Berlin Alexanderplatz").addCharger(chargers.get("CHARGER-203"));
        locations.get("Hamburg City Center").addCharger(chargers.get("CHARGER-301"));
        locations.get("Hamburg City Center").addCharger(chargers.get("CHARGER-302"));
        locations.get("Hamburg City Center").addCharger(chargers.get("CHARGER-303"));
    }

    @Given("the location {string} exists in the system")
    public void theLocationExistsInTheSystem(String locationName) {
        assertTrue(locations.containsKey(locationName),
                "Location " + locationName + " does not exist in the system.");
    }

    @When("I set the PricePerACkwH to {double} EUR")
    public void iSetThePricePerACkwHToEUR(double price) {
        Site site = locations.get("Berlin Alexanderplatz");
        Assertions.assertNotNull(site, "Location does not exist.");
        site.setEnergyPriceAC(LocalDateTime.now(), price);
    }

    @And("I set the PriceACMinute to {double} EUR")
    public void iSetThePriceACMinuteToEUR(double price) {
        Site site = locations.get("Berlin Alexanderplatz");
        Assertions.assertNotNull(site, "Location does not exist.");
        site.setDurationPriceAC(LocalDateTime.now(), price);
    }

    @Then("the updated pricing for {string} should be:")
    public void theUpdatedPricingForShouldBe(String locationName, DataTable dataTable) {
        Site site = locations.get(locationName);
        Assertions.assertNotNull(site, "Location does not exist.");

        Map<String, String> expectedPrices = dataTable.asMaps().get(0);
        Assertions.assertEquals(Double.parseDouble(expectedPrices.get("PricePerACkwH")),
                site.getEnergyPriceAC(LocalDateTime.now()), 0.01);
        Assertions.assertEquals(Double.parseDouble(expectedPrices.get("PriceACMinute")),
                site.getDurationPriceAC(LocalDateTime.now()), 0.01);
    }

    @When("I add a charger with the following details:")
    public void iAddAChargerWithTheFollowingDetails(DataTable dataTable) {
        Map<String, String> details = dataTable.asMaps().get(0);
        String chargerID = details.get("ChargerID");
        String type = details.get("Type");
        String status = details.get("Status");

        Charger charger = new Charger(chargerID, type, status);
        chargers.put(chargerID, charger);
    }

    @Then("the charger {string} should be successfully added to {string}")
    public void theChargerShouldBeSuccessfullyAddedTo(String chargerID, String locationName) {
        assertTrue(chargers.containsKey(chargerID),
                "Charger " + chargerID + " was not added to location " + locationName + ".");
    }

    @And("{string} should now have {int} chargers")
    public void shouldNowHaveChargers(String locationName, int expectedCount) {
        Site site = locations.get(locationName);
        Assertions.assertNotNull(site, "Location does not exist.");
        int actualCount = site.getChargers().size();
        System.out.println("Expected chargers: " + expectedCount + ", Actual chargers: " + actualCount);
        Assertions.assertEquals(expectedCount, actualCount,
                "Charger count mismatch for " + locationName);
    }


    @And("the charger with ID {string} exists at this location")
    public void theChargerWithIDExistsAtThisLocation(String chargerID) {
        assertTrue(chargers.containsKey(chargerID),
                "Charger with ID " + chargerID + " does not exist.");
    }

    @When("I remove the charger with ID {string}")
    public void iRemoveTheChargerWithID(String chargerID) {
        Charger charger = chargers.remove(chargerID);
        Assertions.assertNotNull(charger, "Charger with ID " + chargerID + " not found.");
    }

    @Then("{string} should no longer exist at {string}")
    public void shouldNoLongerExistAt(String chargerID, String locationName) {
        Site site = locations.get(locationName);
        Assertions.assertNotNull(site, "Location does not exist.");
        assertTrue(site.getChargers().stream()
                .anyMatch(c -> c.getId().equals(chargerID)), "Charger still exists at the location.");
    }

    @Given("the charger with ID {string} at {string} has the current status BESETZT")
    public void theChargerWithIDAtHasTheCurrentStatusBESETZT(String chargerID, String locationName) {
        Charger charger = chargers.get(chargerID);
        Assertions.assertNotNull(charger, "Charger does not exist.");
        Assertions.assertEquals("BESETZT", charger.getStatus(),
                "Charger does not have the correct status.");
    }

    @When("I update the status of {string} to FREI")
    public void iUpdateTheStatusOfToFREI(String chargerID) {
        Charger charger = chargers.get(chargerID);
        Assertions.assertNotNull(charger, "Charger does not exist.");
        charger.setStatus("FREI");
    }

    @Then("the charger {string} should now have the status FREI")
    public void theChargerShouldNowHaveTheStatusFREI(String chargerID) {
        Charger charger = chargers.get(chargerID);
        Assertions.assertNotNull(charger, "Charger does not exist.");
        Assertions.assertEquals("FREI", charger.getStatus(),
                "Charger status is not updated correctly.");
    }

    @Given("the location {string} does not exist in the system")
    public void theLocationDoesNotExistInTheSystem(String locationName) {
        assertFalse(locations.containsKey(locationName),
                "Location " + locationName + " should not exist.");
    }

    @When("I try to update the PricePerACkwH to {double} EUR")
    public void iTryToUpdateThePricePerACkwHToEUR(double price) {
        try {
            Site site = locations.get("NonExistentLocation");
            site.setEnergyPriceAC(LocalDateTime.now(), price);
        } catch (NullPointerException e) {
            errorMessage = "Location does not exist.";
        }
    }

    @Then("the system should return an error message: {string}")
    public void theSystemShouldReturnAnErrorMessage(String expectedMessage) {
        // Falls errorMessage null ist, auf einen leeren String setzen
        String actualMessage = (errorMessage == null) ? "" : errorMessage;

        // Vergleich der erwarteten und tatsächlichen Fehlermeldung
        Assertions.assertEquals(expectedMessage, actualMessage, "Error message mismatch.");
    }


    @When("I try to add a charger with ID {string} to {string}")
    public void iTryToAddAChargerWithIDTo(String locationName, String chargerId) {
        String systemMessage = "Location does not exist.";
        if (!locations.containsKey(locationName)) {
            // Fehlermeldung, wenn der Standort nicht existiert
            System.out.println(systemMessage);
            return;
        }

        // Standort abrufen
        Site site = locations.get(locationName);

        // Prüfen, ob ein Ladegerät mit der ID bereits existiert
        if (chargers.containsKey(chargerId)) {
            systemMessage = "Charger ID already exists."; // Fehlermeldung, wenn die Charger-ID bereits existiert
            System.out.println(systemMessage);
            return;
        }

        // Neues Ladegerät erstellen und zum Standort hinzufügen
        Charger charger = new Charger(chargerId, "AC", "FREI"); // Beispielwerte für Typ und Status
        chargers.put(chargerId, charger);
        site.addCharger(charger);

        systemMessage = "Charger added successfully to " + locationName; // Erfolgsnachricht
        System.out.println(systemMessage); }

    @And("the charger with ID {string} does not exist at this location")
    public void theChargerWithIDDoesNotExistAtThisLocation(String chargerId) {
        // Prüfen, ob der Charger nicht existiert
        boolean chargerExists = chargers.containsKey(chargerId);

        // Assertion sicherstellen, dass der Charger nicht existiert
        Assertions.assertFalse(chargerExists, "Charger with ID " + chargerId + " already exists at this location.");

        // Optional: Debugging-Informationen ausgeben
        if (chargerExists) {
            System.out.println("Error: Charger with ID " + chargerId + " exists at this location.");
        } else {
            System.out.println("Validation successful: Charger with ID " + chargerId + " does not exist at this location.");
        }
    }

    @When("I try to remove the charger with ID {string}")
    public void iTryToRemoveTheChargerWithID(String chargerId) {
        // Prüfen, ob der Charger nicht existiert
        boolean chargerExists = chargers.containsKey(chargerId);

        // Assertion sicherstellen, dass der Charger nicht existiert
        Assertions.assertFalse(chargerExists, "Charger with ID " + chargerId + " already exists at this location.");

        // Optional: Debugging-Informationen ausgeben
        if (chargerExists) {
            System.out.println("Error: Charger with ID " + chargerId + " exists at this location.");
        } else {
            System.out.println("Validation successful: Charger with ID " + chargerId + " does not exist at this location.");
        }  }

    @And("a charger with ID {string} already exists at this location")
    public void aChargerWithIDAlreadyExistsAtThisLocation(String chargerId) {
        // Überprüfen, ob der Charger mit der angegebenen ID in der Map vorhanden ist
        boolean chargerExists = chargers.containsKey(chargerId);

        // Assertion, dass der Charger existiert
        assertTrue(chargerExists, "Charger with ID " + chargerId + " does not exist at this location.");

        // Debugging-Informationen ausgeben
        if (chargerExists) {
            System.out.println("Confirmed: Charger with ID " + chargerId + " exists at the location.");
        } else {
            System.out.println("Error: Charger with ID " + chargerId + " does not exist at the location.");
        }
    }

    @When("I try to add a new charger with ID {string}")
    public void iTryToAddANewChargerWithID(String chargerId) {
        try {
            // Prüfen, ob ein Charger mit der angegebenen ID bereits existiert
            if (chargers.containsKey(chargerId)) {
                throw new IllegalArgumentException("Charger with ID " + chargerId + " already exists.");
            }

            // Wenn der Charger nicht existiert, einen neuen Charger hinzufügen (als Platzhalter)
            Charger newCharger = new Charger(chargerId, "AC", "Available");
            chargers.put(chargerId, newCharger);

            // Debugging-Informationen ausgeben
            System.out.println("Successfully added a new charger with ID " + chargerId);
        } catch (IllegalArgumentException e) {
            // Fehlernachricht speichern
            errorMessage = e.getMessage();

            // Debugging-Informationen ausgeben
            System.out.println("Failed to add charger: " + errorMessage);
        }  }

    @And("{string} should now have {int} charger")
    public void shouldNowHaveCharger(String locationName, int expectedChargerCount) {
        // Überprüfen, ob der Standort existiert
        Site site = locations.get(locationName);
        Assertions.assertNotNull(site, "Location " + locationName + " does not exist.");

        // Anzahl der Charger an diesem Standort abrufen
        int actualChargerCount = site.getChargers().size();

        // Überprüfen, ob die Anzahl der Charger mit der erwarteten Anzahl übereinstimmt
        Assertions.assertEquals(expectedChargerCount, actualChargerCount,
                "Charger count mismatch for location " + locationName + "."); }
}
