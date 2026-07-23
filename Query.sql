CREATE TABLE marque (
    id_marque SERIAL PRIMARY KEY,
    libelle   VARCHAR(255)
);

CREATE TABLE modele (
    id_modele SERIAL PRIMARY KEY,
    libelle   VARCHAR(255),
    id_marque INT,
    reference VARCHAR(255) DEFAULT NULL,
    FOREIGN KEY (id_marque) REFERENCES marque(id_marque)
);

CREATE TABLE ordinateur (
    id_ordinateur SERIAL PRIMARY KEY,
    id_modele     INT,
    ram           INT,
    processeur    VARCHAR(255),
    stockage      VARCHAR(255),
    FOREIGN KEY (id_modele) REFERENCES modele(id_modele)
);

INSERT INTO marque (libelle)
VALUES ('Dell'), ('HP'), ('Lenovo'), ('Acer');

INSERT INTO modele(libelle, id_marque)
VALUES
    ('Optiplex', 1),
    ('Prodesk', 2),
    ('ThinkCentre', 3),
    ('ProBook', 2),
    ('Latitude', 1),
    ('Precision', 1),
    ('Veriton',4);

CREATE TABLE utilisateur (
    id_utilisateur SERIAL PRIMARY KEY,
    nom            VARCHAR(255) NOT NULL,
    prenom         VARCHAR(255) NULL,
    username       VARCHAR(255) NOT NULL UNIQUE,
    password       VARCHAR(255) NOT NULL,
    role           VARCHAR(255) DEFAULT 'User',
    CONSTRAINT verif_statut_paiement CHECK (role IN ('Administrateur', 'User'))
);

INSERT INTO utilisateur(nom, prenom, username, password, role)
VALUES ('RAVELOMANANTSOA', 'Tony Mahefa', 'dahimatsu', 'admin123', 'Administrateur'),
       ('John', 'Doe', 'johndoe', 'johndoe123', 'User');

SELECT * from utilisateur;

CREATE TABLE etat (
    id_etat SERIAL PRIMARY KEY,
    libelle VARCHAR(255)
);

INSERT INTO etat(libelle)
VALUES ('Fonctionnel'),
       ('Dysfonctionnel');

CREATE TABLE etat_panne(
    id_etat_panne SERIAL PRIMARY KEY,
    libelle   TEXT NOT NULL
);

INSERT INTO etat_panne(libelle)
VALUES ('Alimentation'),
       ('Carte Mere'),
       ('Disque Dur');

DROP TABLE etat_ordinateur;
DROP TABLE etat_panne;

CREATE TABLE etat_ordinateur (
    id_etat_ordinateur SERIAL PRIMARY KEY,
    id_ordinateur      INT NOT NULL,
    id_etat            INT NOT NULL,
    date_etat          TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    id_observation     INT NOT NULL,
    FOREIGN KEY (id_ordinateur) REFERENCES ordinateur(id_ordinateur),
    FOREIGN KEY (id_etat) REFERENCES etat(id_etat),
    FOREIGN KEY (id_observation) REFERENCES etat_panne(id_etat_panne)
);

SELECT * from etat_ordinateur;

SELECT DISTINCT ON (id_ordinateur) id_ordinateur, id_etat
FROM etat_ordinateur
WHERE date_etat <= '2026-07-26'
ORDER BY id_ordinateur, date_etat DESC, id_etat_ordinateur DESC;

SELECT COUNT(*) AS nb_ordi FROM
(SELECT DISTINCT ON (id_ordinateur) id_ordinateur, id_etat
FROM etat_ordinateur
WHERE date_etat <= '2026-07-26'
ORDER BY id_ordinateur, date_etat DESC, id_etat_ordinateur DESC) dernier_etat
WHERE id_etat = 1;


