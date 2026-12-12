
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import model.Ticket;
import util.Connexion;

public class TicketDAO implements ITicketDAO {

    @Override
    public boolean ajouterTicket(Ticket t) {

        String sql = "INSERT INTO ticket "
                + "(titre, description, statut, priorite, idCreateur, idTechnicien) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = Connexion.getConnection()) {

            if (con == null) return false;

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, t.getTitre());
                ps.setString(2, t.getDescription());
                ps.setString(3, t.getStatut());
                ps.setString(4, t.getPriorite());
                ps.setLong(5, t.getIdCreateur());

                if (t.getIdTechnicien() == null) {
                    ps.setNull(6, Types.BIGINT);
                } else {
                    ps.setLong(6, t.getIdTechnicien());
                }

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Ticket> afficherTousLesTickets() {

        List<Ticket> tickets = new ArrayList<>();

        String sql = "SELECT * FROM ticket ORDER BY dateCreation DESC";

        try (Connection con = Connexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Ticket t = new Ticket();

                t.setIdTicket(rs.getInt("idTicket"));
                t.setTitre(rs.getString("titre"));
                t.setDescription(rs.getString("description"));
                t.setDateCreation(rs.getTimestamp("dateCreation"));
                t.setStatut(rs.getString("statut"));
                t.setPriorite(rs.getString("priorite"));
                t.setIdCreateur(rs.getInt("idCreateur"));

                int idTech = rs.getInt("idTechnicien");

                if (rs.wasNull()) {
                    t.setIdTechnicien(null);
                } else {
                    t.setIdTechnicien(idTech);
                }

                tickets.add(t);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return tickets;
    }

    @Override
    public Ticket trouverParId(int idTicket) {

        String sql = "SELECT * FROM ticket WHERE idTicket = ?";

        try (Connection con = Connexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idTicket);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Ticket t = new Ticket();

                    t.setIdTicket(rs.getInt("idTicket"));
                    t.setTitre(rs.getString("titre"));
                    t.setDescription(rs.getString("description"));
                    t.setDateCreation(rs.getTimestamp("dateCreation"));
                    t.setStatut(rs.getString("statut"));
                    t.setPriorite(rs.getString("priorite"));
                    t.setIdCreateur(rs.getInt("idCreateur"));

                    int idTech = rs.getInt("idTechnicien");

                    if (rs.wasNull()) {
                        t.setIdTechnicien(null);
                    } else {
                        t.setIdTechnicien(idTech);
                    }

                    return t;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public boolean modifierTicket(Ticket t) {

        String sql = "UPDATE ticket SET titre = ?, description = ?, "
                + "statut = ?, priorite = ?, idTechnicien = ? "
                + "WHERE idTicket = ?";

        try (Connection con = Connexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, t.getTitre());
            ps.setString(2, t.getDescription());
            ps.setString(3, t.getStatut());
            ps.setString(4, t.getPriorite());

            if (t.getIdTechnicien() == null) {
                ps.setNull(5, Types.BIGINT);
            } else {
                ps.setLong(5, t.getIdTechnicien());
            }

            ps.setInt(6, t.getIdTicket());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean supprimerTicket(int idTicket) {

        String sql = "DELETE FROM ticket WHERE idTicket = ?";

        try (Connection con = Connexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idTicket);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

   
    // RECHERCHE ET FILTRAGE DES TICKETS
    

    @Override
    public List<Ticket> rechercherTickets(
            String titre,
            String statut,
            String priorite) {

        List<Ticket> tickets = new ArrayList<>();

        StringBuilder sql = new StringBuilder(
                "SELECT * FROM ticket WHERE 1=1"
        );

        if (titre != null && !titre.trim().isEmpty()) {
            sql.append(" AND titre LIKE ?");
        }

        if (statut != null && !statut.equals("TOUS")) {
            sql.append(" AND statut = ?");
        }

        if (priorite != null && !priorite.equals("TOUTES")) {
            sql.append(" AND priorite = ?");
        }

        sql.append(" ORDER BY dateCreation DESC");

        try (Connection con = Connexion.getConnection()) {

            if (con == null) return tickets;

            try (PreparedStatement ps =
                    con.prepareStatement(sql.toString())) {

                int index = 1;

                if (titre != null && !titre.trim().isEmpty()) {
                    ps.setString(index++, "%" + titre.trim() + "%");
                }

                if (statut != null && !statut.equals("TOUS")) {
                    ps.setString(index++, statut);
                }

                if (priorite != null && !priorite.equals("TOUTES")) {
                    ps.setString(index++, priorite);
                }

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        Ticket t = new Ticket();

                        t.setIdTicket(rs.getInt("idTicket"));
                        t.setTitre(rs.getString("titre"));
                        t.setDescription(rs.getString("description"));
                        t.setDateCreation(
                                rs.getTimestamp("dateCreation")
                        );
                        t.setStatut(rs.getString("statut"));
                        t.setPriorite(rs.getString("priorite"));
                        t.setIdCreateur(rs.getInt("idCreateur"));

                        int idTech = rs.getInt("idTechnicien");

                        if (rs.wasNull()) {
                            t.setIdTechnicien(null);
                        } else {
                            t.setIdTechnicien(idTech);
                        }

                        tickets.add(t);
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return tickets;
    }
}
