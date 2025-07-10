import java.util.ArrayList;

public class Charger {
    private String id;
    private String type; // e.g., "AC" or "DC"
    private String status; // e.g., "in operation free", "occupied", "out of order"
    private Site site;

    public Charger(String id, String type, String status) {
        this.id = id;
        this.type = type;
        this.status = status;
    }

    public Charger() {

    }

    // Getter und Setter
    public String getId() {
        return id;
    }

    public Site getSite() {
        return site;
    }

    public void setSite(Site site) {
        this.site = site;
    }
    public void removeCharger(String chargerID) {
        ArrayList<Object> chargers = null;
        chargers.removeIf(charger -> false);
    }
    public void setId(String id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    public void addCharger(Charger charger) {
        if (charger == null) charger = new Charger();
        charger.addCharger(charger);
    }
    @Override
    public String toString() {
        return "Charger{" +
                "id='" + id + '\'' +
                ", type='" + type + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
