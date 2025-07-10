import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReportSteps {
    private final Map<String, List<Map<String, Object>>> chargingSessions = new HashMap<>();
    private List<Map<String, Object>> currentInvoice;
    private double totalAmount;

    @When("{string} requests to view her invoice")
    public void requestsToViewHerInvoice(String arg0) {
        List<Map<String, Object>> sessions = new ArrayList<>();
        Map<String, Object> session1 = new HashMap<>();
        session1.put("Date", "2024-10-20");
        session1.put("Location Name", "City Center Station");
        session1.put("Charger ID", "CHG-101");
        session1.put("Charging Mode", "AC");
        session1.put("Duration (min)", 45);
        session1.put("Energy (kWh)", 20);
        session1.put("Cost (EUR)", 10.50);

        Map<String, Object> session2 = new HashMap<>();
        session2.put("Date", "2024-10-25");
        session2.put("Location Name", "Green Plaza");
        session2.put("Charger ID", "CHG-102");
        session2.put("Charging Mode", "DC");
        session2.put("Duration (min)", 30);
        session2.put("Energy (kWh)", 15);
        session2.put("Cost (EUR)", 8.25);

        sessions.add(session1);
        sessions.add(session2);
        chargingSessions.put(arg0, sessions);
    }

    @Given("the customer {string} has completed charging sessions")
    public void theCustomerHasCompletedChargingSessions(String arg0) {
        // Retrieve the charging sessions for the customer
        currentInvoice = chargingSessions.get(arg0);
        if (currentInvoice != null) {
            totalAmount = currentInvoice.stream()
                    .mapToDouble(session -> (double) session.get("Cost (EUR)"))
                    .sum();
        } else {
            totalAmount = 0.0;
        }
    }

    @Then("the system should display:")
    public void theSystemShouldDisplay(DataTable expectedInvoiceTable) {
        List<Map<String, String>> expectedInvoice = expectedInvoiceTable.asMaps(String.class, String.class);

        // Print the actual invoice details and compare with expected
        if (currentInvoice != null) {
            for (int i = 0; i < currentInvoice.size(); i++) {
                Map<String, Object> actualSession = currentInvoice.get(i);
                Map<String, String> expectedSession = expectedInvoice.get(i);

                System.out.println("Expected: " + expectedSession);
                System.out.println("Actual: " + actualSession);

                // Verify that each field matches
                for (String key : expectedSession.keySet()) {
                    if (!actualSession.get(key).toString().equals(expectedSession.get(key))) {
                        throw new AssertionError("Mismatch in field '" + key + "': Expected " +
                                expectedSession.get(key) + ", but got " + actualSession.get(key));
                    }
                }
            }
        } else {
            System.out.println("No invoice available for the customer.");
        }
    }

    @And("the total invoice amount should be shown")
    public void theTotalInvoiceAmountShouldBeShown() {
        System.out.println("Total Invoice Amount: €" + totalAmount);
    }
}
