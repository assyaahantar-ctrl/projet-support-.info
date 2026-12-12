
package controller;

import java.io.IOException;
import java.util.List;

import factory.ServiceFactory;
import model.Ticket;
import model.Utilisateur;
import service.TicketService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/tickets")
public class TicketServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private TicketService ticketService;

    @Override
    public void init() throws ServletException {
        ticketService = ServiceFactory.getTicketService();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("utilisateur") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp"
            );
            return;
        }

        Utilisateur utilisateur =
                (Utilisateur) session.getAttribute("utilisateur");

        String role = utilisateur.getRole();

        String titre = request.getParameter("titre");
        String statut = request.getParameter("statut");
        String priorite = request.getParameter("priorite");

        if (statut == null || statut.trim().isEmpty()) {
            statut = "TOUS";
        }

        if (priorite == null || priorite.trim().isEmpty()) {
            priorite = "TOUTES";
        }

        List<Ticket> tickets;

        if ("ADMIN".equalsIgnoreCase(role)) {

            if (rechercheDemandee(titre, statut, priorite)) {
                tickets = ticketService.rechercherTickets(
                        titre, statut, priorite
                );
            } else {
                tickets = ticketService.afficherTousLesTickets();
            }

        } else if ("TECHNICIEN".equalsIgnoreCase(role)) {

            // Le technicien voit uniquement ses tickets.
            tickets = ticketService.afficherTicketsTechnicien(
                    utilisateur.getIdUtilisateur()
            );

            // Les filtres seront appliqués dans cette liste.
            if (rechercheDemandee(titre, statut, priorite)) {

                String recherche = titre == null ? "" :
                        titre.trim().toLowerCase();

                final String statutFinal = statut;
                final String prioriteFinal = priorite;

                tickets = tickets.stream()
                        .filter(t -> recherche.isEmpty()
                                || (t.getTitre() != null
                                && t.getTitre().toLowerCase()
                                .contains(recherche)))
                        .filter(t -> "TOUS".equals(statutFinal)
                                || statutFinal.equals(t.getStatut()))
                        .filter(t -> "TOUTES".equals(prioriteFinal)
                                || prioriteFinal.equals(t.getPriorite()))
                        .collect(java.util.stream.Collectors.toList());
            }

        } else {

            response.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "Acces refuse"
            );
            return;
        }

        request.setAttribute("tickets", tickets);
        request.setAttribute("role", role);

        request.setAttribute("titreRecherche",
                titre == null ? "" : titre);

        request.setAttribute("statutRecherche", statut);
        request.setAttribute("prioriteRecherche", priorite);

        request.getRequestDispatcher(
                "/WEB-INF/tickets.jsp"
        ).forward(request, response);
    }

    private boolean rechercheDemandee(
            String titre, String statut, String priorite) {

        return (titre != null && !titre.trim().isEmpty())
                || !"TOUS".equals(statut)
                || !"TOUTES".equals(priorite);
    }
}
