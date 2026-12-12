
package service;

import java.util.List;
import java.util.stream.Collectors;

import dao.ITicketDAO;
import model.Ticket;

public class TicketService {

    private ITicketDAO ticketDAO;

    public TicketService(ITicketDAO ticketDAO) {
        this.ticketDAO = ticketDAO;
    }

    public boolean ajouterTicket(Ticket ticket) {

        if (ticket == null) return false;

        if (ticket.getTitre() == null
                || ticket.getTitre().trim().isEmpty()) {
            return false;
        }

        if (ticket.getDescription() == null
                || ticket.getDescription().trim().isEmpty()) {
            return false;
        }

        if (ticket.getIdCreateur() <= 0) return false;

        if (!prioriteValide(ticket.getPriorite())) return false;

        if (!"OUVERT".equals(ticket.getStatut())) return false;

        return ticketDAO.ajouterTicket(ticket);
    }

    public List<Ticket> afficherTousLesTickets() {
        return ticketDAO.afficherTousLesTickets();
    }

    // Tickets assignés à un technicien
    public List<Ticket> afficherTicketsTechnicien(int idTechnicien) {

        return ticketDAO.afficherTousLesTickets()
                .stream()
                .filter(t -> t.getIdTechnicien() != null
                        && t.getIdTechnicien() == idTechnicien)
                .collect(Collectors.toList());
    }

    public Ticket trouverParId(int idTicket) {
        if (idTicket <= 0) return null;

        return ticketDAO.trouverParId(idTicket);
    }

    public boolean modifierTicket(Ticket ticket) {

        if (ticket == null || ticket.getIdTicket() <= 0) {
            return false;
        }

        if (ticket.getTitre() == null
                || ticket.getTitre().trim().isEmpty()) {
            return false;
        }

        if (ticket.getDescription() == null
                || ticket.getDescription().trim().isEmpty()) {
            return false;
        }

        if (!prioriteValide(ticket.getPriorite())) return false;

        if (!statutValide(ticket.getStatut())) return false;

        return ticketDAO.modifierTicket(ticket);
    }

    public boolean supprimerTicket(int idTicket) {

        if (idTicket <= 0) return false;

        return ticketDAO.supprimerTicket(idTicket);
    }

    // Recherche et filtrage des tickets
    public List<Ticket> rechercherTickets(
            String titre,
            String statut,
            String priorite) {

        if (titre == null) {
            titre = "";
        }

        if (statut == null || statut.trim().isEmpty()) {
            statut = "TOUS";
        }

        if (priorite == null || priorite.trim().isEmpty()) {
            priorite = "TOUTES";
        }

        return ticketDAO.rechercherTickets(
                titre.trim(),
                statut,
                priorite
        );
    }

    private boolean prioriteValide(String priorite) {

        return "BASSE".equals(priorite)
                || "NORMALE".equals(priorite)
                || "HAUTE".equals(priorite);
    }

    private boolean statutValide(String statut) {

        return "OUVERT".equals(statut)
                || "EN_COURS".equals(statut)
                || "FERME".equals(statut);
    }
}
