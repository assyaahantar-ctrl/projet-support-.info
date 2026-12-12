
CREATE DATABASE support_informatique
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE support_informatique;

CREATE TABLE utilisateur (
    idUtilisateur BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(60) NOT NULL,
    prenom VARCHAR(60) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE,
    motDePasse VARCHAR(255) NOT NULL,
    role ENUM('ADMIN', 'UTILISATEUR', 'TECHNICIEN') NOT NULL
);

CREATE TABLE ticket (
    idTicket BIGINT AUTO_INCREMENT PRIMARY KEY,
    titre VARCHAR(150) NOT NULL,
    description TEXT NOT NULL,
    dateCreation DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    statut ENUM('OUVERT', 'EN_COURS', 'FERME')
        NOT NULL DEFAULT 'OUVERT',
    priorite ENUM('BASSE', 'NORMALE', 'HAUTE')
        NOT NULL DEFAULT 'NORMALE',

    idCreateur BIGINT NOT NULL,
    idTechnicien BIGINT NULL,

    CONSTRAINT fk_ticket_createur
        FOREIGN KEY (idCreateur)
        REFERENCES utilisateur(idUtilisateur),

    CONSTRAINT fk_ticket_technicien
        FOREIGN KEY (idTechnicien)
        REFERENCES utilisateur(idUtilisateur)
);

CREATE TABLE commentaire (
    idCommentaire BIGINT AUTO_INCREMENT PRIMARY KEY,
    contenu TEXT NOT NULL,
    dateCreation DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    idTicket BIGINT NOT NULL,
    idAuteur BIGINT NOT NULL,

    CONSTRAINT fk_commentaire_ticket
        FOREIGN KEY (idTicket)
        REFERENCES ticket(idTicket),

    CONSTRAINT fk_commentaire_auteur
        FOREIGN KEY (idAuteur)
        REFERENCES utilisateur(idUtilisateur)
);
USE support_informatique;

SHOW TABLES;
DESCRIBE utilisateur;
DESCRIBE ticket;
DESCRIBE commentaire;
DESCRIBE utilisateur;
DESCRIBE ticket;
SELECT * FROM utilisateur;
SELECT * FROM ticket;
SELECT * FROM commentaire;
SHOW CREATE TABLE ticket;
INSERT INTO utilisateur
(idUtilisateur, nom, prenom, email, motDePasse, role)
VALUES
(1, 'Admin', 'Ahmed', 'admin@test.com', 'Test123!', 'ADMIN'),
(2, 'User', 'Sara', 'sara@test.com', 'Test123!', 'UTILISATEUR'),
(3, 'Tech', 'Youssef', 'tech@test.com', 'Test123!', 'TECHNICIEN');
SELECT * FROM utilisateur;
INSERT INTO ticket
(titre, description, statut, priorite, idCreateur, idTechnicien)
VALUES
('Probleme connexion', 'Impossible de se connecter au systeme', 'OUVERT', 'HAUTE', 2, 3),
('Erreur application', 'L application affiche une erreur', 'EN_COURS', 'NORMALE', 2, 3),
('Demande assistance', 'Besoin d aide technique', 'OUVERT', 'BASSE', 2, NULL);
SELECT * FROM ticket;
INSERT INTO commentaire
(contenu, dateCreation, idTicket, idAuteur)
VALUES
('J ai un probleme de connexion', NOW(), 1, 2),
('Le probleme est en cours de traitement', NOW(), 2, 3),
('Merci de traiter ma demande', NOW(), 3, 2);
SELECT * FROM commentaire;
SHOW CREATE TABLE commentaire;
SHOW INDEX FROM commentaire;
SHOW CREATE TABLE commentaire;
SELECT
    CONSTRAINT_NAME,
    COLUMN_NAME,
    REFERENCED_TABLE_NAME,
    REFERENCED_COLUMN_NAME
FROM INFORMATION_SCHEMA.KEY_COLUMN_USAGE
WHERE TABLE_SCHEMA = DATABASE()
AND TABLE_NAME = 'commentaire'
AND REFERENCED_TABLE_NAME IS NOT NULL;
SHOW CREATE TABLE ticket;
SELECT
    CONSTRAINT_NAME,
    COLUMN_NAME,
    REFERENCED_TABLE_NAME,
    REFERENCED_COLUMN_NAME
FROM INFORMATION_SCHEMA.KEY_COLUMN_USAGE
WHERE TABLE_SCHEMA = DATABASE()
AND TABLE_NAME = 'ticket'
AND REFERENCED_TABLE_NAME IS NOT NULL;
SHOW CREATE TABLE utilisateur;
SELECT
    k.CONSTRAINT_NAME,
    k.COLUMN_NAME,
    t.CONSTRAINT_TYPE
FROM INFORMATION_SCHEMA.KEY_COLUMN_USAGE k
JOIN INFORMATION_SCHEMA.TABLE_CONSTRAINTS t
ON k.CONSTRAINT_NAME = t.CONSTRAINT_NAME
AND k.TABLE_SCHEMA = t.TABLE_SCHEMA
AND k.TABLE_NAME = t.TABLE_NAME
WHERE k.TABLE_SCHEMA = DATABASE()
AND k.TABLE_NAME = 'utilisateur';
SHOW INDEX FROM utilisateur;
SHOW CREATE TABLE commentaire;
SELECT DATABASE();