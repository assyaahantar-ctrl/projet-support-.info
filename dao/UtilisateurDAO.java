
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Utilisateur;
import util.Connexion;

public class UtilisateurDAO {

    // Ajouter un utilisateur
    public boolean ajouterUtilisateur(Utilisateur u) {

        String sql = "INSERT INTO utilisateur "
                   + "(nom, prenom, email, motDePasse, role) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = Connexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getNom());
            ps.setString(2, u.getPrenom());
            ps.setString(3, u.getEmail());
            ps.setString(4, u.getPassword());
            ps.setString(5, u.getRole());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Connexion utilisateur
    public Utilisateur seConnecter(String email, String motDePasse) {

        String sql = "SELECT * FROM utilisateur WHERE email = ?";

        try (Connection con = Connexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    String passwordBD = rs.getString("motDePasse");

                    if (passwordBD != null &&
                        passwordBD.equals(motDePasse)) {

                        Utilisateur u = new Utilisateur();

                        u.setIdUtilisateur(rs.getInt("idUtilisateur"));
                        u.setNom(rs.getString("nom"));
                        u.setPrenom(rs.getString("prenom"));
                        u.setEmail(rs.getString("email"));
                        u.setPassword(passwordBD);
                        u.setRole(rs.getString("role"));

                        return u;
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Afficher tous les utilisateurs
    public List<Utilisateur> afficherTous() {

        List<Utilisateur> utilisateurs = new ArrayList<>();

        String sql = "SELECT * FROM utilisateur ORDER BY nom ASC";

        try (Connection con = Connexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Utilisateur u = new Utilisateur();

                u.setIdUtilisateur(rs.getInt("idUtilisateur"));
                u.setNom(rs.getString("nom"));
                u.setPrenom(rs.getString("prenom"));
                u.setEmail(rs.getString("email"));
                u.setRole(rs.getString("role"));

                utilisateurs.add(u);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return utilisateurs;
    }

    // Récupérer tous les techniciens
    public List<Utilisateur> afficherTechniciens() {

        List<Utilisateur> techniciens = new ArrayList<>();

        String sql = "SELECT * FROM utilisateur "
                   + "WHERE role = 'TECHNICIEN' "
                   + "ORDER BY nom ASC";

        try (Connection con = Connexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Utilisateur u = new Utilisateur();

                u.setIdUtilisateur(rs.getInt("idUtilisateur"));
                u.setNom(rs.getString("nom"));
                u.setPrenom(rs.getString("prenom"));
                u.setEmail(rs.getString("email"));
                u.setRole(rs.getString("role"));

                techniciens.add(u);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return techniciens;
    }

    // Modifier un utilisateur
    public boolean modifierUtilisateur(Utilisateur u) {

        String sql = "UPDATE utilisateur SET nom = ?, "
                   + "prenom = ?, email = ?, role = ? "
                   + "WHERE idUtilisateur = ?";

        try (Connection con = Connexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getNom());
            ps.setString(2, u.getPrenom());
            ps.setString(3, u.getEmail());
            ps.setString(4, u.getRole());
            ps.setInt(5, u.getIdUtilisateur());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Supprimer un utilisateur
    public boolean supprimerUtilisateur(int idUtilisateur) {

        String sql = "DELETE FROM utilisateur "
                   + "WHERE idUtilisateur = ?";

        try (Connection con = Connexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idUtilisateur);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
