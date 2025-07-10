
import java.time.LocalDateTime;

public class Invoice {
    private static int nextID = 10000000;
    private final String type = "Invoice";
    private String invoiceID;
    private LocalDateTime date;
    private int duration; // in minutes
    private double energyConsumed; // in kWh
    private Client client;
    private Charger charger;
    private double energyPrice;
    private double durationPrice;

    // Constructor
    public Invoice(Client client, LocalDateTime date, Charger charger, int duration) {
        if ("AC".equals(charger.getType())) {
            this.energyPrice = charger.getSite().getEnergyPriceAC(date); // Aufruf auf einer Site-Instanz
            this.durationPrice = charger.getSite().getDurationPriceAC(date);
            this.energyConsumed = (7.0 / 60) * duration; // Berechnung des Energieverbrauchs für AC
        } else if ("DC".equals(charger.getType())) {
            this.energyPrice = charger.getSite().getEnergyPriceDC(date); // Aufruf auf einer Site-Instanz
            this.durationPrice = charger.getSite().getDurationPriceDC(date);
            this.energyConsumed = (50.0 / 60) * duration; // Berechnung des Energieverbrauchs für DC
        } else {
            throw new IllegalArgumentException("Unknown charger type: " + charger.getType());
        }
    }

        // Method to generate a unique 8-digit invoice ID
    private String generateInvoiceItemID() {
        String newId = String.format("%08d", nextID);
        nextID++;
        return newId;
    }

    // Method to calculate the total price of the invoice
    public double calculateInvoiceItemPrice() {

        return (durationPrice * duration) + (energyPrice * energyConsumed);
    }

    // Getters and Setters
    public String getInvoiceID() {
        return invoiceID;
    }

    public void setInvoiceID(String invoiceID) {
        this.invoiceID = invoiceID;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public double getEnergyConsumed() {
        return energyConsumed;
    }

    public void setEnergyConsumed(double energyConsumed) {
        this.energyConsumed = energyConsumed;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Charger getCharger() {
        return charger;
    }

    public void setCharger(Charger charger) {
        this.charger = charger;
    }

    public double getEnergyPrice() {
        return energyPrice;
    }

    public void setEnergyPrice(double energyPrice) {
        this.energyPrice = energyPrice;
    }

    public double getDurationPrice() {
        return durationPrice;
    }

    public void setDurationPrice(double durationPrice) {
        this.durationPrice = durationPrice;
    }

    public String getType() {
        return type;
    }

    // Override toString to display invoice details
    @Override
    public String toString() {
        return "InvoiceItem{" +
                "type=" + type +
                ", invoiceID=" + invoiceID +
                ", date=" + date +
                ", client=" + client.getClass() +
                ", charger=" + charger.getId() +
                ", duration=" + duration + " minutes" +
                ", energyConsumed=" + energyConsumed + " kWh" +
                ", energyPrice=" + energyPrice +
                ", durationPrice=" + durationPrice +
                ", totalPrice=" + calculateInvoiceItemPrice() +
                '}';
    }
}
