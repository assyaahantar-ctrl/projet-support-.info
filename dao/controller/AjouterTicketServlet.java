
package controller;

import java.io.IOException;

import factory.ServiceFactory;
import model.Ticket;
import model.Utilisateur;
import service.TicketService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class AjouterTicketServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private TicketService ticketService;

    @Override
    public void init() throws ServletException {
        ticketService = ServiceFactory.getTicketService();
    }

    // Afficher le formulaire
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

        request.getRequestDispatcher(
            "/WEB-INF/views/ajouterTicket.jsp"
        ).forward(request, response);
    }

    // Ajouter un ticket
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);

        // Vérifier la connexion
        if (session == null ||
            session.getAttribute("utilisateur") == null) {

            response.sendRedirect(
                request.getContextPath() + "/login.jsp"
            );
            return;
        }

        Utilisateur utilisateur =
            (Utilisateur) session.getAttribute("utilisateur");

        // Récupérer les données du formulaire
        String titre = request.getParameter("titre");
        String description = request.getParameter("description");
        String priorite = request.getParameter("priorite");

        // Vérifier les champs
        if (titre == null || titre.trim().isEmpty()
            || description == null || description.trim().isEmpty()
            || priorite == null) {

            request.setAttribute("erreur",
                "Veuillez remplir tous les champs.");

            request.getRequestDispatcher(
                "/WEB-INF/views/ajouterTicket.jsp"
            ).forward(request, response);

            return;
        }

        // Vérifier la priorité
        if (!"BASSE".equals(priorite)
            && !"NORMALE".equals(priorite)
            && !"HAUTE".equals(priorite)) {

            request.setAttribute("erreur",
                "Priorité invalide.");

            request.getRequestDispatcher(
                "/WEB-INF/views/ajouterTicket.jsp"
            ).forward(request, response);

            return;
        }

        // Créer le ticket
        Ticket ticket = new Ticket();

        ticket.setTitre(titre.trim());
        ticket.setDescription(description.trim());
        ticket.setPriorite(priorite);
        ticket.setStatut("OUVERT");

        // ID de l'utilisateur connecté
        ticket.setIdCreateur(
            utilisateur.getIdUtilisateur()
        );

        // Aucun technicien assigné
        ticket.setIdTechnicien(null);

        // Enregistrer dans la base de données
        boolean resultat =
            ticketService.ajouterTicket(ticket);

        if (resultat) {

            response.sendRedirect(
                request.getContextPath()
                + "/Accueil.jsp?success=ajout"
            );

        } else {

            request.setAttribute("erreur",
                "Erreur lors de l'ajout du ticket.");

            request.getRequestDispatcher(
                "/WEB-INF/views/ajouterTicket.jsp"
            ).forward(request, response);
        }
    }
}
