import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import java.time.LocalDateTime;
import java.util.Map;

public class Site {
    private String name;
    private String address;
    private List<Charger> chargers;
    private TreeMap<LocalDateTime, Double> energyPriceAC;
    private TreeMap<LocalDateTime, Double> energyPriceDC;
    private TreeMap<LocalDateTime, Double> durationPriceAC;
    private TreeMap<LocalDateTime, Double> durationPriceDC;

    public Site(String name, String address, double v, double v1, double v2, double v3) {
        this.name = name;
        this.address = address;
        this.chargers = new ArrayList<>();
        this.energyPriceAC = new TreeMap<>();
        this.energyPriceDC = new TreeMap<>();
        this.durationPriceAC = new TreeMap<>();
        this.durationPriceDC = new TreeMap<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Charger> getChargers() {
        return chargers;
    }

    public void addCharger(Charger charger) {
        this.chargers.add(charger);
    }

    // Method to get energy price for AC at a specific date
    public double getEnergyPriceAC(LocalDateTime date) {
        Map.Entry<LocalDateTime, Double> entry = energyPriceAC.floorEntry(date);
        if (entry != null) {
            return entry.getValue();
        } else {
            throw new IllegalArgumentException("No energy price data available for AC before this date.");
        }
    }

    // Method to get energy price for DC at a specific date
    public double getEnergyPriceDC(LocalDateTime date) {
        Map.Entry<LocalDateTime, Double> entry = energyPriceDC.floorEntry(date);
        if (entry != null) {
            return entry.getValue();
        } else {
            throw new IllegalArgumentException("No energy price data available for DC before this date.");
        }
    }

    // Method to get duration price for AC at a specific date
    public double getDurationPriceAC(LocalDateTime date) {
        Map.Entry<LocalDateTime, Double> entry = durationPriceAC.floorEntry(date);
        if (entry != null) {
            return entry.getValue();
        } else {
            throw new IllegalArgumentException("No duration price data available for AC before this date.");
        }
    }

    // Method to get duration price for DC at a specific date
    public double getDurationPriceDC(LocalDateTime date) {
        Map.Entry<LocalDateTime, Double> entry = durationPriceDC.floorEntry(date);
        if (entry != null) {
            return entry.getValue();
        } else {
            throw new IllegalArgumentException("No duration price data available for DC before this date.");
        }
    }
    public void removeCharger(String chargerId) {
        if (chargers != null) {
            chargers.removeIf(charger -> charger.getId().equals(chargerId));
        }
    }

    // Methods to set prices
    public void setEnergyPriceAC(LocalDateTime date, double price) {
        energyPriceAC.put(date, price);
    }

    public void setEnergyPriceDC(LocalDateTime date, double price) {
        energyPriceDC.put(date, price);
    }

    public void setDurationPriceAC(LocalDateTime date, double price) {
        durationPriceAC.put(date, price);
    }

    public void setDurationPriceDC(LocalDateTime date, double price) {
        durationPriceDC.put(date, price);
    }

    @Override
    public String toString() {
        return "Site{" +
                "name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", chargers=" + chargers +
                '}';
    }
}
