

import java.time.LocalDateTime;

public class ChargeItem {
    private Client client;
    private Site site;
    private Charger charger;
    private LocalDateTime dateTime;
    private int duration; // in minutes
    private double kWh;
    private double pricePerkWh;
    private double pricePerMinute;

    public ChargeItem(Client client, Site site, Charger charger, LocalDateTime dateTime, int duration, double kWh, double pricePerkWh, double pricePerMinute) {
        this.client = client;
        this.site = site;
        this.charger = charger;
        this.dateTime = dateTime;
        this.duration = duration;
        this.kWh = kWh;
        this.pricePerkWh = pricePerkWh;
        this.pricePerMinute = pricePerMinute;
    }

    // Getter und Setter
    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Site getSite() {
        return site;
    }

    public void setSite(Site site) {
        this.site = site;
    }

    public Charger getCharger() {
        return charger;
    }

    public void setCharger(Charger charger) {
        this.charger = charger;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public double getKWh() {
        return kWh;
    }

    public void setKWh(double kWh) {
        this.kWh = kWh;
    }

    public double getPricePerkWh() {
        return pricePerkWh;
    }

    public void setPricePerkWh(double pricePerkWh) {
        this.pricePerkWh = pricePerkWh;
    }

    public double getPricePerMinute() {
        return pricePerMinute;
    }

    public void setPricePerMinute(double pricePerMinute) {
        this.pricePerMinute = pricePerMinute;
    }

    @Override
    public String toString() {
        return "ChargeItem{" +
                "client=" + client +
                ", site=" + site +
                ", charger=" + charger +
                ", dateTime=" + dateTime +
                ", duration=" + duration +
                ", kWh=" + kWh +
                ", pricePerkWh=" + pricePerkWh +
                ", pricePerMinute=" + pricePerMinute +
                '}';
    }
}
