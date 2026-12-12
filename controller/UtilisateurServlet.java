
package controller;

import java.io.IOException;
import java.util.List;

import factory.ServiceFactory;
import model.Utilisateur;
import service.UtilisateurService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/utilisateurs")
public class UtilisateurServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UtilisateurService utilisateurService;

    @Override
    public void init() {
        utilisateurService = ServiceFactory.getUtilisateurService();
    }

    // Vérifier si l'utilisateur est ADMIN
    private boolean estAdmin(HttpServletRequest request) {

        HttpSession session = request.getSession(false);

        if (session == null) {
            return false;
        }

        Utilisateur utilisateur =
            (Utilisateur) session.getAttribute("utilisateur");

        return utilisateur != null &&
               "ADMIN".equalsIgnoreCase(utilisateur.getRole());
    }

    // Afficher tous les utilisateurs
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        if (!estAdmin(request)) {
            response.sendRedirect(
                request.getContextPath() + "/login"
            );
            return;
        }

        List<Utilisateur> utilisateurs =
            utilisateurService.afficherTous();

        request.setAttribute("utilisateurs", utilisateurs);

        request.getRequestDispatcher("/utilisateurs.jsp")
               .forward(request, response);
    }

    // Ajouter, modifier et supprimer
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        if (!estAdmin(request)) {
            response.sendRedirect(
                request.getContextPath() + "/login"
            );
            return;
        }

        String action = request.getParameter("action");

        String destination =
            request.getContextPath() + "/utilisateurs";

        try {

            if ("ajouter".equals(action)) {

                Utilisateur u = new Utilisateur();

                u.setNom(request.getParameter("nom"));
                u.setPrenom(request.getParameter("prenom"));
                u.setEmail(request.getParameter("email"));
                u.setPassword(request.getParameter("motDePasse"));
                u.setRole(request.getParameter("role"));

                boolean resultat =
                    utilisateurService.ajouterUtilisateur(u);

                response.sendRedirect(destination +
                    (resultat ? "?message=ajoute" : "?erreur=ajout"));

            }

            else if ("modifier".equals(action)) {

                int id = Integer.parseInt(
                    request.getParameter("idUtilisateur")
                );

                Utilisateur u = new Utilisateur();

                u.setIdUtilisateur(id);
                u.setNom(request.getParameter("nom"));
                u.setPrenom(request.getParameter("prenom"));
                u.setEmail(request.getParameter("email"));
                u.setRole(request.getParameter("role"));

                boolean resultat =
                    utilisateurService.modifierUtilisateur(u);

                response.sendRedirect(destination +
                    (resultat ? "?message=modifie" : "?erreur=modification"));

            }

            else if ("supprimer".equals(action)) {

                int id = Integer.parseInt(
                    request.getParameter("idUtilisateur")
                );

                HttpSession session = request.getSession(false);

                Utilisateur connecte =
                    (Utilisateur) session.getAttribute("utilisateur");

                if (connecte.getIdUtilisateur() == id) {

                    response.sendRedirect(
                        destination + "?erreur=propreCompte"
                    );
                    return;
                }

                boolean resultat =
                    utilisateurService.supprimerUtilisateur(id);

                response.sendRedirect(destination +
                    (resultat ? "?message=supprime" : "?erreur=suppression"));

            }

            else {

                response.sendRedirect(destination + "?erreur=action");

            }

        } catch (NumberFormatException e) {

            response.sendRedirect(destination + "?erreur=id");

        }
    }
}

