-- Script SQL pour cr‚er les tables 
 
-- Table des burgers 
CREATE TABLE IF NOT EXISTS burgers ( 
    id SERIAL PRIMARY KEY, 
    nom VARCHAR(100) NOT NULL, 
    prix DECIMAL(10,2) NOT NULL, 
    image_url VARCHAR(255), 
    description TEXT, 
    est_archive BOOLEAN DEFAULT FALSE 
); 
 
-- Table des compl‚ments 
CREATE TABLE IF NOT EXISTS complements ( 
    id SERIAL PRIMARY KEY, 
    nom VARCHAR(100) NOT NULL, 
    prix DECIMAL(10,2), 
    image_url VARCHAR(255), 
    est_archive BOOLEAN DEFAULT FALSE 
); 
 
-- Table des menus 
CREATE TABLE IF NOT EXISTS menus ( 
    id SERIAL PRIMARY KEY, 
    nom VARCHAR(100) NOT NULL, 
    image_url VARCHAR(255), 
    est_archive BOOLEAN DEFAULT FALSE 
); 
 
-- Table de liaison menu_burgers 
CREATE TABLE IF NOT EXISTS menu_burgers ( 
    menu_id INT REFERENCES menus(id) ON DELETE CASCADE, 
    burger_id INT REFERENCES burgers(id) ON DELETE CASCADE, 
    PRIMARY KEY (menu_id, burger_id) 
); 
 
-- Table de liaison menu_complements 
CREATE TABLE IF NOT EXISTS menu_complements ( 
    menu_id INT REFERENCES menus(id) ON DELETE CASCADE, 
    complement_id INT REFERENCES complements(id) ON DELETE CASCADE, 
    PRIMARY KEY (menu_id, complement_id) 
); 
