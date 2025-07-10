

import java.time.LocalDateTime;

public class TopUpItem {
    private static int nextID = 10000000;
    private final String type = "TopUp";
    private String topUpID;
    private double amount;
    private LocalDateTime date;
    private Client client;

    // Constructor
    public TopUpItem(Client client, double amount, LocalDateTime date) {
        this.topUpID = generateTopUpItemID();
        this.client = client;
        this.amount = amount;
        this.date = date;
    }

    // Method to generate a unique 8-digit top-up ID
    private String generateTopUpItemID() {
        String newId = String.format("%08d", nextID); // Ensures the ID is always 8 digits
        nextID++; // Increment for the next top-up item
        return newId;
    }

    // Getters and Setters
    public String getTopUpID() {
        return topUpID;
    }

    public void setTopUpID(String topUpID) {
        this.topUpID = topUpID;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public String getType() {
        return type;
    }

    // Override toString to display top-up details
    @Override
    public String toString() {
        if (client != null) {
            return "TopUpItem{" +
                    "type=" + type +
                    ", topUpID='" + topUpID + '\'' +
                    ", client=" + client.getClass() +
                    ", amount=" + amount +
                    ", date=" + date +
                    '}';
        } else {
            return "TopUpItem{" +
                    "type=" + type +
                    ", topUpID='" + topUpID + '\'' +
                    ", client= null" +
                    ", amount=" + amount +
                    ", date=" + date +
                    '}';
        }
    }
}
