SELECT idUtilisateur, nom, prenom, email, role
FROM utilisateur;
USE support_informatique;

SELECT idUtilisateur, nom, prenom, email, role
FROM utilisateur;
USE support_informatique;

DESCRIBE utilisateur;
SELECT idUtilisateur, email, LENGTH(motDePasse) AS longueur_mot_de_passe
FROM utilisateur;
USE support_informatique;

UPDATE utilisateur
SET motDePasse = 'admin1234'
WHERE email = 'admin@test.com';
USE support_informatique;

DESCRIBE ticket;
USE support_informatique;

SELECT * FROM ticket;

USE support_informatique;

SELECT idUtilisateur, nom, prenom, email, role
FROM utilisateur;
