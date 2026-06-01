package transport;

import java.util.ArrayList;
import java.util.List;

public class Reservation {

    private String id;
    private String dateReservation;
    private String status;
    private String nombrePlaces;
    private Ligne ligne;
    private Client client;
    private List<Ticket> tickets;

    // Constructeur
    public Reservation(String id, String dateReservation, String status,
                       String nombrePlaces, Ligne ligne, Client client) {
        this.id = id;
        this.dateReservation = dateReservation;
        this.status = status;
        this.nombrePlaces = nombrePlaces;
        this.ligne = ligne;
        this.client = client;
        this.tickets = new ArrayList<>();
    }

    // Méthodes
    public boolean confirmer() {
        if (this.status.equals("en attente")) {
            this.status = "confirmée";
            System.out.println("Réservation " + id + " confirmée.");
            return true;
        }
        return false;
    }

    public void annuler() {
        this.status = "annulée";
        System.out.println("Réservation " + id + " annulée.");
    }

    public void modifier(String nouvellDate, String nouveauNombrePlaces) {
        this.dateReservation = nouvellDate;
        this.nombrePlaces = nouveauNombrePlaces;
        System.out.println("Réservation " + id + " modifiée.");
    }

    public void ajouterTicket(Ticket ticket) {
        this.tickets.add(ticket);
    }

    public void afficherInfo() {
        System.out.println("=== RESERVATION: " + id + " ===");
        System.out.println("Date       : " + dateReservation);
        System.out.println("Status     : " + status);
        System.out.println("Places     : " + nombrePlaces);
        System.out.println("Ligne      : " + ligne.getVilleDepart() + " → " + ligne.getVilleArrivee());
        System.out.println("Client     : " + client.getNom());
    }

    // Getters et Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getDateReservation() { return dateReservation; }
    public void setDateReservation(String dateReservation) { this.dateReservation = dateReservation; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getNombrePlaces() { return nombrePlaces; }
    public void setNombrePlaces(String nombrePlaces) { this.nombrePlaces = nombrePlaces; }

    public Ligne getLigne() { return ligne; }
    public void setLigne(Ligne ligne) { this.ligne = ligne; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    public List<Ticket> getTickets() { return tickets; }
}
