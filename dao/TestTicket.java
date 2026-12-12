
package dao;

import model.Ticket;

public class TestTicket {

    public static void main(String[] args) {

        Ticket t = new Ticket();

        t.setTitre("Probleme de connexion");
        t.setDescription("Je n'arrive pas a me connecter au reseau.");
        t.setStatut("OUVERT");
        t.setPriorite("HAUTE");
        t.setIdCreateur(2);
        t.setIdTechnicien(null);

        TicketDAO dao = new TicketDAO();

        boolean resultat = dao.ajouterTicket(t);

        if (resultat) {
            System.out.println("Ticket ajouté avec succès !");
        } else {
            System.out.println("Échec de l'ajout du ticket !");
        }
    }
}
