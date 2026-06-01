package transport;

public class Main {

	public static void main(String[] args) {
		
		System.out.println("=== SYSTEME DE TRANSPORT - NGAOUNDERE ===\n");
		
		Agence agence = new Agence(1, "Touristique Express", "Rue du marche central, Ngaoundere", "+237 222 25 10 10", "touristique@express.cm");
		agence.afficherInfo();
		System.out.println();
		
		Bus bus1 = new Bus(1, "LT-1234-CM", 70, "Mercedes Sprinter");
		Bus bus2 = new Bus(2, "LT-5678-CM", 50, "Toyota Coaster");
		agence.ajouterBus(bus1);
		agence.ajouterBus(bus2);
		
		Ligne ligne1 = new Ligne(1, "L01", "Ngaoundere", "Yaounde", 8000, 350, "06:00");
		Ligne ligne2 = new Ligne(2, "L02", "Ngaoundere", "Garoua", 3500, 150, "08:00");
		Ligne ligne3 = new Ligne(3, "L03", "Ngaoundere", "Douala", 10000, 500, "05:00");
		agence.ajouterLigne(ligne1);
		agence.ajouterLigne(ligne2);
		agence.ajouterLigne(ligne3);
		
		System.out.println("=== LIGNES DISPONIBLES ===");
		for (Ligne l : agence.getLignes()) {
			l.afficherInfo();
		}
		System.out.println();
		
		Client client = new Client(1, "SALMADA", "Ebenezer Kla", "ebenezer@email.cm", "pass123", "+237 690 00 00 01");
		
		System.out.println("=== ACHAT DE TICKETS ===");
		client.acheterTicket(ligne1, "15/06/2025");
		client.acheterTicket(ligne2, "20/06/2025");
		System.out.println();
		
		client.afficherMesTickets();
	}

}
