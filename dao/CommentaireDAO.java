
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Commentaire;
import util.Connexion;

public class CommentaireDAO implements ICommentaireDAO {

    @Override
    public boolean ajouter(Commentaire commentaire) {

        String sql = "INSERT INTO commentaire "
                   + "(contenu, idTicket, idAuteur) "
                   + "VALUES (?, ?, ?)";

        try (Connection con = Connexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, commentaire.getContenu());
            ps.setLong(2, commentaire.getIdTicket());
            ps.setLong(3, commentaire.getIdAuteur());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Commentaire> trouverParTicket(long idTicket) {

        List<Commentaire> commentaires = new ArrayList<>();

        String sql = "SELECT c.*, u.nom, u.prenom "
                   + "FROM commentaire c "
                   + "JOIN utilisateur u "
                   + "ON c.idAuteur = u.idUtilisateur "
                   + "WHERE c.idTicket = ? "
                   + "ORDER BY c.dateCreation ASC";

        try (Connection con = Connexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, idTicket);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Commentaire c = new Commentaire();

                    c.setIdCommentaire(rs.getLong("idCommentaire"));
                    c.setContenu(rs.getString("contenu"));
                    c.setDateCreation(rs.getTimestamp("dateCreation"));
                    c.setIdTicket(rs.getLong("idTicket"));
                    c.setIdAuteur(rs.getLong("idAuteur"));

                    String nom = rs.getString("nom");
                    String prenom = rs.getString("prenom");

                    c.setNomAuteur(
                        (prenom != null ? prenom : "") + " "
                        + (nom != null ? nom : "")
                    );

                    commentaires.add(c);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return commentaires;
    }

    @Override
    public boolean modifier(Commentaire commentaire) {

        String sql = "UPDATE commentaire "
                   + "SET contenu = ? "
                   + "WHERE idCommentaire = ?";

        try (Connection con = Connexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, commentaire.getContenu());
            ps.setLong(2, commentaire.getIdCommentaire());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean supprimer(long idCommentaire) {

        String sql = "DELETE FROM commentaire "
                   + "WHERE idCommentaire = ?";

        try (Connection con = Connexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, idCommentaire);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
