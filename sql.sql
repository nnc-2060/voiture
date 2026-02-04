CREATE DATABASE reserver;

USE reserver;

/*
    Hotel, lieu de la fin du ditance
*/
CREATE TABLE Hotel (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(50) NOT NULL,
    distance_du_aeroport INT NOT NULL,
    lieu VARCHAR(100) NOT NULL
);
INSERT INTO Hotel (nom, distance_du_aeroport, lieu) VALUES
('Hotel A', 5, 'Lieu A'),
('Hotel B', 10, 'Lieu B'),
('Hotel C', 15, 'Lieu C'),
('TNR', 0, 'TNR');

/*
    Resservation du client aveec son nom et le nombre, de passager avec l'hotel ou il va
*/
CREATE TABLE Reservation(
    id INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(50) NOT NULL,
    prenom VARCHAR(50) NOT NULL,
    nb_passager INT NOT NULL,
    date_et_heure_arrivee DATETIME NOT NULL,
    id_Hotel INT NOT NULL,

    FOREIGN KEY (id_Hotel) REFERENCES Hotel(id)
);
INSERT INTO Reservation (nom, prenom, nb_passager, date_et_heure_arrivee, id_Hotel) VALUES
('Doe', 'John', 2, '2025-12-17 10:00:00', 1),
('Smith', 'Jane', 1, '2025-12-17 12:00:00', 2),
('Brown', 'Charlie', 3, '2025-12-19 14:00:00', 3),
('Billie', 'Bob', 3, '2025-12-19 14:00:00', 3),
('Nexer', 'Newer', 3, '025-12-20 14:00:00', 2),
('Brows', 'Lee', 3, '2025-12-19 14:00:00', 3);

/*
    Vehicule, carburant = gasoil(1)et petrol(2) et si mm, le petit nb_place
*/
CREATE TABLE Vehicule(
    id INT PRIMARY KEY AUTO_INCREMENT,
    numero INT NOT NULL,
    nb_place iNT NOT NULL,
    carburant INT NOT NULL 
);
INSERT INTO Vehicule(numero,  nb_place, carburant) VALUES
(1,  16, 1),
(2, 20, 1);

/*
    distance from lieu que le voiture a pris et to ou l hotel va etre, distance la longueur du chemin
*/
CREATE TABLE distance(
    id INT PRIMARY KEY AUTO_INCREMENT,
    from_location INT NOT NULL,
    to_Hotel INT NOT NULL,
    distance INT NOT NULL,

    FOREIGN KEY (to_Hotel) REFERENCES Hotel(id)
);
INSERT INTO distance(from_location, to_Hotel, distance) VALUES
(4, 1, 30),
(4, 2, 25),
(4, 3, 75),
(1, 2, 25),
(1, 3, 30),
(2, 3, 75);

/*
    Vehicule qui a pris un passager, avec sa distance et sa reservation et la date de l'entrer si il y a des meme donner
*/
CREATE TABLE Vehicule_pris(
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_reservation INT NOT NULL,
    id_Vehicule INT NOT NULL,
    id_distance INT NOT NULL,
    date_pris DATETIME,

    FOREIGN KEY (id_reservation) REFERENCES Reservation(id),
    FOREIGN KEY (id_Vehicule) REFERENCES Vehicule(id),
    FOREIGN KEY (id_distance) REFERENCES distance(id)
);
INSERT INTO Vehicule_pris(id_reservation, id_Vehicule, id_distance, date_pris) VALUES
(1, 1, 1, "2025-12-17 10:00:00"),
(2, 1, 2, "2025-12-17 10:00:00"),
(3, 1, 3, "2025-12-17 10:30:00"),
(4, 2, 4, "2025-12-17 10:20:00");

/*
    le chemin ou va un vehicule
*/
CREATE TABLE Chemin_Vehicule(
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_Vehicule INT NOT NULL,
    id_Vehicule_pris INT NOT NULL,

    FOREIGN KEY (id_Vehicule) REFERENCES Vehicule(id),
    FOREIGN KEY (id_Vehicule_pris) REFERENCES Vehicule_pris(id)
);
INSERT INTO Chemin_Vehicule(id_Vehicule, id_Vehicule_pris) VALUES
(1, 2),
(1, 1),
(1, 3),
(2, 4);

