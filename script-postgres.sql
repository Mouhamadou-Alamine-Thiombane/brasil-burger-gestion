-- Script SQL PostgreSQL pour Brasil Burger 
 
-- Cr‚ation de la base de donn‚es 
CREATE DATABASE brasil_burger; 
\c brasil_burger; 
 
-- Table des burgers 
CREATE TABLE burgers ( 
    id SERIAL PRIMARY KEY, 
    nom VARCHAR(100) NOT NULL, 
    prix DECIMAL(10,2) NOT NULL, 
    image_url VARCHAR(255), 
    description TEXT, 
    est_archive BOOLEAN DEFAULT FALSE 
); 
 
-- Table des compl‚ments 
CREATE TABLE complements ( 
    id SERIAL PRIMARY KEY, 
    nom VARCHAR(100) NOT NULL, 
    prix DECIMAL(10,2), 
    image_url VARCHAR(255), 
    est_archive BOOLEAN DEFAULT FALSE 
); 
 
-- Table des menus 
CREATE TABLE menus ( 
    id SERIAL PRIMARY KEY, 
    nom VARCHAR(100) NOT NULL, 
    image_url VARCHAR(255), 
    est_archive BOOLEAN DEFAULT FALSE 
); 
 
-- Table de liaison menu_burgers 
CREATE TABLE menu_burgers ( 
    menu_id INT REFERENCES menus(id) ON DELETE CASCADE, 
    burger_id INT REFERENCES burgers(id) ON DELETE CASCADE, 
    PRIMARY KEY (menu_id, burger_id) 
); 
 
-- Table de liaison menu_complements 
CREATE TABLE menu_complements ( 
    menu_id INT REFERENCES menus(id) ON DELETE CASCADE, 
    complement_id INT REFERENCES complements(id) ON DELETE CASCADE, 
    PRIMARY KEY (menu_id, complement_id) 
); 
 
-- Table des clients 
CREATE TABLE clients ( 
    id SERIAL PRIMARY KEY, 
    nom VARCHAR(100) NOT NULL, 
    prenom VARCHAR(100) NOT NULL, 
    telephone VARCHAR(20) NOT NULL UNIQUE, 
    email VARCHAR(255) UNIQUE, 
    mot_de_passe VARCHAR(255), 
    adresse TEXT, 
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP 
); 
 
-- Table des commandes 
CREATE TABLE commandes ( 
    id SERIAL PRIMARY KEY, 
    client_id INT NOT NULL REFERENCES clients(id), 
    date_commande TIMESTAMP DEFAULT CURRENT_TIMESTAMP, 
    type_commande VARCHAR(20) CHECK (type_commande IN ('SUR_PLACE', 'A_EMPORTER', 'LIVRAISON')), 
    statut VARCHAR(20) DEFAULT 'EN_ATTENTE' CHECK (statut IN ('EN_ATTENTE', 'EN_COURS', 'TERMINEE', 'ANNULEE')), 
    montant_total DECIMAL(10,2) DEFAULT 0.00 
); 
 
-- Donn‚es de test 
INSERT INTO burgers (nom, prix, description) VALUES 
    ('Classic Burger', 2500.00, 'Burger classique avec steak hach‚, fromage, salade, tomate'), 
    ('Cheese Burger', 2800.00, 'Burger avec double fromage'), 
    ('Bacon Burger', 3200.00, 'Burger avec bacon croustillant'), 
    ('Veggie Burger', 2300.00, 'Burger v‚g‚tarien'); 
 
INSERT INTO complements (nom, prix) VALUES 
    ('Frites', 1000.00), 
    ('Coca-Cola', 800.00), 
    ('Eau min‚rale', 500.00), 
    ('Salade C‚sar', 1500.00); 
