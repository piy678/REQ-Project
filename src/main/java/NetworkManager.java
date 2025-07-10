import java.util.ArrayList;
import java.util.List;

public class NetworkManager {
    private List<Site> sites;
    private List<Charger> chargers;
    private List<Client> clients;
    private List<Invoice> invoiceItems;
    private List<TopUpItem> topUpItems;

    public NetworkManager() {
        this.sites = new ArrayList<>();
        this.chargers = new ArrayList<>();
        this.clients = new ArrayList<>();
        this.invoiceItems = new ArrayList<>();
        this.topUpItems = new ArrayList<>();
    }

    // Methoden zum Hinzufügen von Elementen zu den Listen
    public void addSite(Site site) {
        sites.add(site);
        System.out.println("Site added: " + site);
    }

    public void addCharger(Charger charger) {
        chargers.add(charger);
        System.out.println("Charger added: " + charger);
    }

    public void addClient(Client client) {
        clients.add(client);
        System.out.println("Client added: " + client);
    }

    public void addInvoiceItem(Invoice invoiceItem) {
        invoiceItems.add(invoiceItem);
        System.out.println("Invoice item added: " + invoiceItem);
    }

    public void addTopUpItem(TopUpItem topUpItem) {
        topUpItems.add(topUpItem);
        System.out.println("Top-up item added: " + topUpItem);
    }

    // Getter-Methoden für die Listen
    public List<Site> getSites() {
        return sites;
    }

    public List<Charger> getChargers() {
        return chargers;
    }

    public List<Client> getClients() {
        return clients;
    }

    public List<Invoice> getInvoiceItems() {
        return invoiceItems;
    }

    public List<TopUpItem> getTopUpItems() {
        return topUpItems;
    }
}
