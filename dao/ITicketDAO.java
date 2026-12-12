package dao;

import java.util.List;
import model.Ticket;

public interface ITicketDAO {

    boolean ajouterTicket(Ticket t);

    List<Ticket> afficherTousLesTickets();

    Ticket trouverParId(int idTicket);

    boolean modifierTicket(Ticket t);

    boolean supprimerTicket(int idTicket);

    List<Ticket> rechercherTickets(
            String titre,
            String statut,
            String priorite
    );
}