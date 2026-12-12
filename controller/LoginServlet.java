
package controller;

import java.io.IOException;

import dao.UtilisateurDAO;
import model.Utilisateur;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UtilisateurDAO utilisateurDAO;

    @Override
    public void init() {
        utilisateurDAO = new UtilisateurDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/login.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String motDePasse = request.getParameter("motDePasse");

        Utilisateur utilisateur =
                utilisateurDAO.seConnecter(email, motDePasse);

        if (utilisateur != null) {

            HttpSession ancienneSession = request.getSession(false);

            if (ancienneSession != null) {
                ancienneSession.invalidate();
            }

            HttpSession session = request.getSession(true);

            session.setAttribute("utilisateur", utilisateur);
            session.setAttribute("role", utilisateur.getRole());

            response.sendRedirect(
                request.getContextPath() + "/Accueil.jsp"
            );

        } else {

            request.setAttribute("erreur",
                    "Email ou mot de passe incorrect !");

            request.getRequestDispatcher("/login.jsp")
                   .forward(request, response);
        }
    }
}
