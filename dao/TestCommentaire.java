
package dao;

import model.Commentaire;

public class TestCommentaire {

    public static void main(String[] args) {

        Commentaire c = new Commentaire();

        c.setContenu("Le probleme est en cours de traitement.");
        c.setIdTicket(4);
        c.setIdAuteur(2);

        CommentaireDAO dao = new CommentaireDAO();

        boolean resultat = dao.ajouter(c);

        if (resultat) {
            System.out.println("Commentaire ajouté avec succès !");
        } else {
            System.out.println("Échec de l'ajout du commentaire !");
        }
    }
}
