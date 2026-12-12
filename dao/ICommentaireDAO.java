
package dao;

import java.util.List;
import model.Commentaire;

public interface ICommentaireDAO {

    // Ajouter un commentaire
    boolean ajouter(Commentaire commentaire);

    // Afficher les commentaires d'un ticket
    List<Commentaire> trouverParTicket(long idTicket);

    // Modifier un commentaire
    boolean modifier(Commentaire commentaire);

    // Supprimer un commentaire
    boolean supprimer(long idCommentaire);
}
