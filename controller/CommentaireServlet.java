
package controller;

import java.io.IOException;
import java.util.List;

import factory.ServiceFactory;
import model.Commentaire;
import model.Ticket;
import model.Utilisateur;
import service.CommentaireService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/commentaires")
public class CommentaireServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CommentaireService commentaireService =
            ServiceFactory.getCommentaireService();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("idTicket");

        try {
            int idTicket = Integer.parseInt(id);

            Ticket ticket = ServiceFactory.getTicketService()
                    .trouverParId(idTicket);

            if (ticket == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }

            List<Commentaire> commentaires =
                    commentaireService.trouverParTicket(idTicket);

            request.setAttribute("ticket", ticket);
            request.setAttribute("commentaires", commentaires);
            request.setAttribute("erreur", request.getParameter("erreur"));

            request.getRequestDispatcher(
                    "/WEB-INF/commentaires.jsp")
                    .forward(request, response);

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("utilisateur") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        Utilisateur utilisateur =
                (Utilisateur) session.getAttribute("utilisateur");

        String id = request.getParameter("idTicket");
        String action = request.getParameter("action");

        try {
            int idTicket = Integer.parseInt(id);

            Ticket ticket = ServiceFactory.getTicketService()
                    .trouverParId(idTicket);

            if (ticket == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }

            // AJOUTER UN COMMENTAIRE
            if (action == null || action.equals("ajouter")) {

                if ("FERME".equalsIgnoreCase(ticket.getStatut())) {
                    response.sendRedirect(
                            request.getContextPath()
                            + "/commentaires?idTicket=" + idTicket
                            + "&erreur=ticketFerme");
                    return;
                }

                String contenu = request.getParameter("contenu");

                if (contenu == null || contenu.trim().isEmpty()) {
                    response.sendRedirect(
                            request.getContextPath()
                            + "/commentaires?idTicket=" + idTicket
                            + "&erreur=contenuVide");
                    return;
                }

                Commentaire commentaire = new Commentaire(
                        contenu.trim(),
                        idTicket,
                        utilisateur.getIdUtilisateur()
                );

                boolean resultat =
                        commentaireService.ajouter(commentaire);

                response.sendRedirect(
                        request.getContextPath()
                        + "/commentaires?idTicket=" + idTicket
                        + (resultat ? "" : "&erreur=ajoutImpossible"));

                return;
            }

            // TROUVER LE COMMENTAIRE
            String idCommentaireParam =
                    request.getParameter("idCommentaire");

            long idCommentaire =
                    Long.parseLong(idCommentaireParam);

            List<Commentaire> commentaires =
                    commentaireService.trouverParTicket(idTicket);

            Commentaire commentaireExiste = null;

            for (Commentaire c : commentaires) {
                if (c.getIdCommentaire() == idCommentaire) {
                    commentaireExiste = c;
                    break;
                }
            }

            if (commentaireExiste == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }

            // AUTORISATION : auteur du commentaire ou ADMIN
            boolean estAdmin =
                    "ADMIN".equalsIgnoreCase(utilisateur.getRole());

            boolean estAuteur =
                    commentaireExiste.getIdAuteur()
                    == utilisateur.getIdUtilisateur();

            if (!estAdmin && !estAuteur) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN);
                return;
            }

            // MODIFIER UN COMMENTAIRE
            if (action.equals("modifier")) {

                String contenu = request.getParameter("contenu");

                if (contenu == null || contenu.trim().isEmpty()) {
                    response.sendRedirect(
                            request.getContextPath()
                            + "/commentaires?idTicket=" + idTicket
                            + "&erreur=contenuVide");
                    return;
                }

                commentaireExiste.setContenu(contenu.trim());

                boolean resultat =
                        commentaireService.modifier(commentaireExiste);

                response.sendRedirect(
                        request.getContextPath()
                        + "/commentaires?idTicket=" + idTicket
                        + (resultat ? "" : "&erreur=modificationImpossible"));

                return;
            }

            // SUPPRIMER UN COMMENTAIRE
            if (action.equals("supprimer")) {

                boolean resultat =
                        commentaireService.supprimer(idCommentaire);

                response.sendRedirect(
                        request.getContextPath()
                        + "/commentaires?idTicket=" + idTicket
                        + (resultat ? "" : "&erreur=suppressionImpossible"));

                return;
            }

            response.sendError(HttpServletResponse.SC_BAD_REQUEST);

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }
    }
}
