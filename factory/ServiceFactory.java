
package factory;

import dao.TicketDAO;
import dao.CommentaireDAO;
import dao.UtilisateurDAO;

import service.TicketService;
import service.CommentaireService;
import service.UtilisateurService;

public class ServiceFactory {

    private static final TicketService ticketService =
            new TicketService(new TicketDAO());

    private static final CommentaireService commentaireService =
            new CommentaireService(new CommentaireDAO());

    private static final UtilisateurService utilisateurService =
            new UtilisateurService(new UtilisateurDAO());

    public static TicketService getTicketService() {
        return ticketService;
    }

    public static CommentaireService getCommentaireService() {
        return commentaireService;
    }

    public static UtilisateurService getUtilisateurService() {
        return utilisateurService;
    }
}
