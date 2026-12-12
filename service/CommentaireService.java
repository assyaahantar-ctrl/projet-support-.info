
package service;

import java.util.List;

import dao.ICommentaireDAO;
import model.Commentaire;

public class CommentaireService {

    private ICommentaireDAO commentaireDAO;

    public CommentaireService(ICommentaireDAO commentaireDAO) {
        this.commentaireDAO = commentaireDAO;
    }

    // Ajouter un commentaire
    public boolean ajouter(Commentaire commentaire) {

        if (commentaire == null ||
            commentaire.getContenu() == null ||
            commentaire.getContenu().trim().isEmpty()) {
            return false;
        }

        return commentaireDAO.ajouter(commentaire);
    }

    // Afficher les commentaires
    public List<Commentaire> trouverParTicket(long idTicket) {
        return commentaireDAO.trouverParTicket(idTicket);
    }

    // Modifier un commentaire
    public boolean modifier(Commentaire commentaire) {

        if (commentaire == null ||
            commentaire.getContenu() == null ||
            commentaire.getContenu().trim().isEmpty()) {
            return false;
        }

        commentaire.setContenu(commentaire.getContenu().trim());

        return commentaireDAO.modifier(commentaire);
    }

    // Supprimer un commentaire
    public boolean supprimer(long idCommentaire) {

        if (idCommentaire <= 0) {
            return false;
        }

        return commentaireDAO.supprimer(idCommentaire);
    }
}
