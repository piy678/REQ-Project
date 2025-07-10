import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PriceStepdefs {
    private final Map<String, Double> chargers = new HashMap<>();
    private String errorMessage = "";
    private int totalSessions = 0;
    private double totalEnergyConsumed = 0.0;
    private double totalRevenue = 0.0;
    @Given("a charger exists with an initial price of {string}")
    public void aChargerExistsWithAnInitialPriceOf(String arg0) {
        chargers.put("DefaultCharger", Double.parseDouble(arg0.replace(" EUR per kWh", "")));
    }

    @When("I set a new price of {string} for the charger")
    public void iSetANewPriceOfForTheCharger(String arg0) {
        chargers.put("DefaultCharger", Double.parseDouble(arg0.replace(" EUR per kWh", "")));
    }

    @Then("the charger should have the updated price of {string}")
    public void theChargerShouldHaveTheUpdatedPriceOf(String arg0) {
        double expected = Double.parseDouble(arg0.replace(" EUR per kWh", ""));
        Assertions.assertEquals(expected, chargers.get("DefaultCharger"), 0.01,
                "The charger price was not updated correctly."); }

    @Given("multiple chargers exist with the following prices:")
    public void multipleChargersExistWithTheFollowingPrices(List<Map<String, String>> chargerData) {
        for (Map<String, String> row : chargerData) {
            String chargerID = row.get("ChargerID");
            double price = Double.parseDouble(row.get("Price").replace(" EUR per kWh", ""));
            chargers.put(chargerID, price);
        }}

    @When("I request the list of chargers")
    public void iRequestTheListOfChargers() {
        chargers.forEach((id, price) -> System.out.println(id + " -> " + price + " EUR per kWh"));}

    @Then("the prices should be displayed next to each charger")
    public void thePricesShouldBeDisplayedNextToEachCharger() {
        Assertions.assertFalse(chargers.isEmpty(), "No chargers found.");
        chargers.forEach((id, price) -> System.out.println(id + " -> " + price + " EUR per kWh"));  }

    @Given("a charger {string} exists with a price of {string}")
    public void aChargerExistsWithAPriceOf(String arg0, String arg1) {
        chargers.put(arg0, Double.parseDouble(arg1.replace(" EUR per kWh", ""))); }

    @When("I apply a price reduction of {int}% for the charger")
    public void iApplyAPriceReductionOfForTheCharger(int arg0) {
        chargers.replaceAll((id, price) -> price * (1 - arg0 / 100.0));}

    @Then("the new price for {string} should be {string}")
    public void theNewPriceForShouldBe(String chargerID, String expectedPrice) {
        // Parse the expected price from the input string
        double expected = Double.parseDouble(expectedPrice.replace(" EUR per kWh", ""));

        // Fetch the actual price from the chargers map
        Double actual = chargers.get(chargerID);

        // Check if the charger exists
        if (actual == null) {
            throw new IllegalStateException("Charger " + chargerID + " not found.");
        }

        // Assert that the actual price matches the expected price
        Assertions.assertEquals(expected, actual, 0.01,
                "The price for charger " + chargerID + " was not updated correctly.");
    }


    @When("I attempt to apply a price reduction of {int}%")
    public void iAttemptToApplyAPriceReductionOf(int arg0) {
        if (arg0 < 0) {
            errorMessage = "Discount must be a positive percentage";
        } else if (arg0 > 100) {
            errorMessage = "Discount cannot exceed 100%";
        } else {
            chargers.replaceAll((id, price) -> price * (1 - arg0 / 100.0));
        } }

    @Then("the system should return an error message saying {string}")
    public void theSystemShouldReturnAnErrorMessageSaying(String arg0) {
        Assertions.assertEquals(arg0, errorMessage, "Error message mismatch.");}

    @Given("the system has recorded the following charging sessions:")
    public void theSystemHasRecordedTheFollowingChargingSessions(List<Map<String, String>> chargingSessions) {
        for (Map<String, String> session : chargingSessions) {
            totalSessions++;
            totalEnergyConsumed += Double.parseDouble(session.get("EnergyConsumed (kWh)"));
            totalRevenue += Double.parseDouble(session.get("Revenue (EUR)"));
        }  }

    @When("I request statistics for all charging sessions")
    public void iRequestStatisticsForAllChargingSessions() {
        if (totalSessions > 0) {
            System.out.println("Total Sessions: " + totalSessions);
            System.out.println("Total Energy Consumed: " + totalEnergyConsumed + " kWh");
            System.out.println("Total Revenue: " + totalRevenue + " EUR");
        } else {
            errorMessage = "No charging sessions available";
        }}

    @Given("there are no recorded charging sessions in the system")
    public void thereAreNoRecordedChargingSessionsInTheSystem() {
        totalSessions = 0;
        totalEnergyConsumed = 0.0;
        totalRevenue = 0.0;
    }

    @Then("the system should return a message saying {string}")
    public void theSystemShouldReturnAMessageSaying(String arg0) {
        String actualMessage = totalSessions == 0 ? "No charging sessions available" : "";
        Assertions.assertEquals(arg0, actualMessage, "Message mismatch.");}
}
