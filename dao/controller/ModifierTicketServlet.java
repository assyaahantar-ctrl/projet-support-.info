
package controller;

import java.io.IOException;
import java.util.List;

import factory.ServiceFactory;
import dao.UtilisateurDAO;
import model.Ticket;
import model.Utilisateur;
import service.TicketService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/modifierTicket")
public class ModifierTicketServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private TicketService ticketService;
    private UtilisateurDAO utilisateurDAO;

    @Override
    public void init() throws ServletException {
        ticketService = ServiceFactory.getTicketService();
        utilisateurDAO = new UtilisateurDAO();
    }

    private Utilisateur verifierConnexion(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("utilisateur") == null) {

            response.sendRedirect(
                request.getContextPath() + "/login.jsp"
            );
            return null;
        }

        return (Utilisateur) session.getAttribute("utilisateur");
    }

    private boolean peutModifier(
            Utilisateur utilisateur, Ticket ticket) {

        if ("ADMIN".equalsIgnoreCase(utilisateur.getRole())) {
            return true;
        }

        if ("TECHNICIEN".equalsIgnoreCase(utilisateur.getRole())) {
            return ticket.getIdTechnicien() != null
                && ticket.getIdTechnicien().intValue()
                == utilisateur.getIdUtilisateur();
        }

        return false;
    }

    private void chargerTechniciens(HttpServletRequest request) {

        List<Utilisateur> techniciens =
                utilisateurDAO.afficherTechniciens();

        request.setAttribute("techniciens", techniciens);
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        Utilisateur utilisateur =
                verifierConnexion(request, response);

        if (utilisateur == null) return;

        try {

            int idTicket = Integer.parseInt(
                request.getParameter("idTicket")
            );

            Ticket ticket = ticketService.trouverParId(idTicket);

            if (ticket == null) {
                response.sendRedirect(
                    request.getContextPath()
                    + "/tickets?error=introuvable"
                );
                return;
            }

            if (!peutModifier(utilisateur, ticket)) {
                response.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "Accès refusé."
                );
                return;
            }

            request.setAttribute("ticket", ticket);

            if ("ADMIN".equalsIgnoreCase(utilisateur.getRole())) {
                chargerTechniciens(request);
            }

            request.getRequestDispatcher("/WEB-INF/views/modifierTicket.jsp")
            .forward(request, response);
        } catch (NumberFormatException e) {

            response.sendRedirect(
                request.getContextPath() + "/tickets?error=id"
            );
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        Utilisateur utilisateur =
                verifierConnexion(request, response);

        if (utilisateur == null) return;

        try {

            int idTicket = Integer.parseInt(
                request.getParameter("idTicket")
            );

            Ticket ticket = ticketService.trouverParId(idTicket);

            if (ticket == null) {
                response.sendRedirect(
                    request.getContextPath()
                    + "/tickets?error=introuvable"
                );
                return;
            }

            if (!peutModifier(utilisateur, ticket)) {
                response.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "Accès refusé."
                );
                return;
            }

            String titre = request.getParameter("titre");
            String description = request.getParameter("description");
            String priorite = request.getParameter("priorite");
            String statut = request.getParameter("statut");

            if (titre == null || titre.trim().isEmpty()
                    || description == null
                    || description.trim().isEmpty()
                    || priorite == null
                    || statut == null
                    || !(priorite.equals("BASSE")
                        || priorite.equals("NORMALE")
                        || priorite.equals("HAUTE"))
                    || !(statut.equals("OUVERT")
                        || statut.equals("EN_COURS")
                        || statut.equals("FERME"))) {

                request.setAttribute(
                    "erreur",
                    "Veuillez vérifier les informations."
                );

                request.setAttribute("ticket", ticket);

                if ("ADMIN".equalsIgnoreCase(utilisateur.getRole())) {
                    chargerTechniciens(request);
                }

                request.getRequestDispatcher("/WEB-INF/views/modifierTicket.jsp")
                .forward(request, response);

                return;
            }

            ticket.setTitre(titre.trim());
            ticket.setDescription(description.trim());
            ticket.setPriorite(priorite);
            ticket.setStatut(statut);

            // Affectation du technicien uniquement par ADMIN
            if ("ADMIN".equalsIgnoreCase(utilisateur.getRole())) {

                String idTech =
                    request.getParameter("idTechnicien");

                if (idTech == null || idTech.trim().isEmpty()) {
                    ticket.setIdTechnicien(null);
                } else {
                    ticket.setIdTechnicien(
                        Integer.parseInt(idTech)
                    );
                }
            }

            boolean resultat =
                    ticketService.modifierTicket(ticket);

            if (resultat) {

                response.sendRedirect(
                    request.getContextPath()
                    + "/tickets?success=modification"
                );

            } else {

                request.setAttribute(
                    "erreur",
                    "Erreur lors de la modification."
                );

                request.setAttribute("ticket", ticket);

                if ("ADMIN".equalsIgnoreCase(utilisateur.getRole())) {
                    chargerTechniciens(request);
                }

                request.getRequestDispatcher("/WEB-INF/views/modifierTicket.jsp")
                .forward(request, response);
            }

        } catch (NumberFormatException e) {

            response.sendRedirect(
                request.getContextPath() + "/tickets?error=id"
            );
        }
    }
}
