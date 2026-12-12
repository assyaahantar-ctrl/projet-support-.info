
package controller;

import java.io.IOException;

import factory.ServiceFactory;
import model.Ticket;
import model.Utilisateur;
import service.TicketService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/supprimerTicket")
public class SupprimerTicketServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private TicketService ticketService;

    @Override
    public void init() throws ServletException {
        ticketService = ServiceFactory.getTicketService();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // Vérifier la session
        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("utilisateur") == null) {

            response.sendRedirect(
                request.getContextPath() + "/login.jsp");
            return;
        }

        // Récupérer l'utilisateur connecté
        Utilisateur utilisateur =
            (Utilisateur) session.getAttribute("utilisateur");

        // Vérifier le rôle ADMIN
        if (!"ADMIN".equalsIgnoreCase(utilisateur.getRole())) {

            response.sendError(
                HttpServletResponse.SC_FORBIDDEN,
                "Accès refusé : seul l'administrateur peut supprimer un ticket."
            );

            return;
        }

        // Récupérer l'identifiant du ticket
        String id = request.getParameter("idTicket");

        try {

            int idTicket = Integer.parseInt(id);

            // Vérifier l'identifiant
            if (idTicket <= 0) {

                response.sendRedirect(
                    request.getContextPath() + "/tickets?error=id");

                return;
            }

            // Vérifier si le ticket existe
            Ticket ticket = ticketService.trouverParId(idTicket);

            if (ticket == null) {

                response.sendRedirect(
                    request.getContextPath()
                    + "/tickets?error=introuvable");

                return;
            }

            // Supprimer le ticket
            boolean resultat =
                ticketService.supprimerTicket(idTicket);

            if (resultat) {

                response.sendRedirect(
                    request.getContextPath()
                    + "/tickets?success=suppression");

            } else {

                response.sendRedirect(
                    request.getContextPath()
                    + "/tickets?error=suppression");
            }

        } catch (NumberFormatException e) {

            response.sendRedirect(
                request.getContextPath() + "/tickets?error=id");
        }
    }
}

