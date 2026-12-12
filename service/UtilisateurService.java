
package service;

import java.util.List;

import dao.UtilisateurDAO;
import model.Utilisateur;

public class UtilisateurService {

    private UtilisateurDAO utilisateurDAO;

    public UtilisateurService(UtilisateurDAO utilisateurDAO) {
        this.utilisateurDAO = utilisateurDAO;
    }

    // Ajouter
    public boolean ajouterUtilisateur(Utilisateur u) {
        return utilisateurDAO.ajouterUtilisateur(u);
    }

    // Connexion
    public Utilisateur seConnecter(String email, String motDePasse) {
        return utilisateurDAO.seConnecter(email, motDePasse);
    }

    // Afficher tous
    public List<Utilisateur> afficherTous() {
        return utilisateurDAO.afficherTous();
    }

    // Afficher techniciens
    public List<Utilisateur> afficherTechniciens() {
        return utilisateurDAO.afficherTechniciens();
    }

    // Modifier
    public boolean modifierUtilisateur(Utilisateur u) {
        return utilisateurDAO.modifierUtilisateur(u);
    }

    // Supprimer
    public boolean supprimerUtilisateur(int idUtilisateur) {
        return utilisateurDAO.supprimerUtilisateur(idUtilisateur);
    }
}
