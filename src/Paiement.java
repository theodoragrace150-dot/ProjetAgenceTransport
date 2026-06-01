package transport;

public class Paiement {

    private String id;
    private String montant;
    private String methode;
    private String status;
    private Ticket ticket;
    private Client client;

    // Constructeur
    public Paiement(String id, String montant, String methode, Ticket ticket, Client client) {
        this.id = id;
        this.montant = montant;
        this.methode = methode;
        this.status = "en attente";
        this.ticket = ticket;
        this.client = client;
    }

    // Méthodes
    public void effectuerPaiement() {
        this.status = "payé";
        System.out.println("Paiement " + id + " effectué.");
        System.out.println("Montant  : " + montant + " FCFA");
        System.out.println("Méthode  : " + methode);
    }

    public void confirmer() {
        if (this.status.equals("payé")) {
            this.status = "confirmé";
            System.out.println("Paiement " + id + " confirmé.");
        } else {
            System.out.println("Impossible de confirmer — paiement non effectué.");
        }
    }

    public void rembourser() {
        if (this.status.equals("confirmé") || this.status.equals("payé")) {
            this.status = "remboursé";
            System.out.println("Paiement " + id + " remboursé.");
        } else {
            System.out.println("Impossible de rembourser.");
        }
    }

    public void afficherInfo() {
        System.out.println("=== PAIEMENT: " + id + " ===");
        System.out.println("Montant  : " + montant + " FCFA");
        System.out.println("Méthode  : " + methode);
        System.out.println("Status   : " + status);
        System.out.println("Ticket   : " + ticket.getId());
        System.out.println("Client   : " + client.getNom());
    }

    // Getters et Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getMontant() { return montant; }
    public void setMontant(String montant) { this.montant = montant; }

    public String getMethode() { return methode; }
    public void setMethode(String methode) { this.methode = methode; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Ticket getTicket() { return ticket; }
    public void setTicket(Ticket ticket) { this.ticket = ticket; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
}
