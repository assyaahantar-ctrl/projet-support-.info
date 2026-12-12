
package model;

import java.sql.Timestamp;

public class Commentaire {

    private long idCommentaire;
    private String contenu;
    private Timestamp dateCreation;
    private long idTicket;
    private long idAuteur;

    // Nom de l'utilisateur qui a écrit le commentaire
    private String nomAuteur;

    public Commentaire() {
    }

    public Commentaire(String contenu, long idTicket, long idAuteur) {
        this.contenu = contenu;
        this.idTicket = idTicket;
        this.idAuteur = idAuteur;
    }

    public long getIdCommentaire() {
        return idCommentaire;
    }

    public void setIdCommentaire(long idCommentaire) {
        this.idCommentaire = idCommentaire;
    }

    public String getContenu() {
        return contenu;
    }

    public void setContenu(String contenu) {
        this.contenu = contenu;
    }

    public Timestamp getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(Timestamp dateCreation) {
        this.dateCreation = dateCreation;
    }

    public long getIdTicket() {
        return idTicket;
    }

    public void setIdTicket(long idTicket) {
        this.idTicket = idTicket;
    }

    public long getIdAuteur() {
        return idAuteur;
    }

    public void setIdAuteur(long idAuteur) {
        this.idAuteur = idAuteur;
    }

    public String getNomAuteur() {
        return nomAuteur;
    }

    public void setNomAuteur(String nomAuteur) {
        this.nomAuteur = nomAuteur;
    }
}