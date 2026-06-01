package transport;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ticket {

	public enum Statut {
		VALIDE, UTILISE, ANNULE
	}

	private int id;
	private String code;
	private Ligne ligne;
	private Client client;
	private String dateVoyage;
	private double prix;
	private Statut statut;
	private String dateAchat;

	public Ticket(int id, Ligne ligne, Client client, String dateVoyage, double prix) {
		this.id = id;
		this.ligne = ligne;
		this.client = client;
		this.dateVoyage = dateVoyage;
		this.prix = prix;
		this.statut = Statut.VALIDE;
		
		LocalDateTime now = LocalDateTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		this.dateAchat = now.format(formatter);

		this.code = genererCode();
	}

	private String genererCode() {
		long num = System.currentTimeMillis() % 10000;
		String c = "TKT-" + ligne.getNumero() + "-" + id + "-" + num;
		return c;
	}

	public void annuler() {
		if (statut == Statut.VALIDE) {
			statut = Statut.ANNULE;
			System.out.println("Ticket " + code + " annule.");
		} else {
			System.out.println("Ce ticket ne peut pas etre annule.");
		}
	}

	public void utiliser() {
		if (statut == Statut.VALIDE) {
			statut = Statut.UTILISE;
		}
	}

	public void afficherInfo() {
		System.out.println("---- TICKET ----");
		System.out.println("Code    : " + code);
		System.out.println("Trajet  : " + ligne.getVilleDepart() + " -> " + ligne.getVilleArrivee());
		System.out.println("Depart  : " + ligne.getHeureDepart() + " le " + dateVoyage);
		System.out.println("Prix    : " + prix + " FCFA");
		System.out.println("Statut  : " + statut);
		System.out.println("Achat   : " + dateAchat);
		System.out.println("----------------");
	}

	public int getId() {
		return id;
	}

	public String getCode() {
		return code;
	}

	public Ligne getLigne() {
		return ligne;
	}

	public void setLigne(Ligne ligne) {
		this.ligne = ligne;
	}

	public Client getClient() {
		return client;
	}

	public void setClient(Client client) {
		this.client = client;
	}

	public String getDateVoyage() {
		return dateVoyage;
	}

	public void setDateVoyage(String dateVoyage) {
		this.dateVoyage = dateVoyage;
	}

	public double getPrix() {
		return prix;
	}

	public void setPrix(double prix) {
		this.prix = prix;
	}

	public Statut getStatut() {
		return statut;
	}

	public void setStatut(Statut statut) {
		this.statut = statut;
	}

	public String getDateAchat() {
		return dateAchat;
	}

}
