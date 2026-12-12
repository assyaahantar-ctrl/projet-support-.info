package dao;

import model.Utilisateur;

public class TestUtilisateur {
	
	 public static void main(String[] args) {

	        Utilisateur u = new Utilisateur();

	        u.setNom("Test");
	        u.setPrenom("Utilisateur");
	        u.setEmail("test@example.com");
	        u.setPassword("Test123");
	        u.setRole("UTILISATEUR");

	        UtilisateurDAO dao = new UtilisateurDAO();

	        boolean resultat = dao.ajouterUtilisateur(u);

	        if (resultat) {
	            System.out.println("Utilisateur ajouté avec succès !");
	        } else {
	            System.out.println("Échec de l'ajout !");
	        }
	    }
}
