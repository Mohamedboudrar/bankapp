-- ============================================================
--  Banque DB - Schema & Sample Data
-- ============================================================
CREATE DATABASE IF NOT EXISTS banque_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE banque_db;

-- ------------------------------------------------------------
--  Table: Client
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS Client (
    CodeClient    VARCHAR(10)  NOT NULL,
    NomClient     VARCHAR(50)  NOT NULL,
    AdresseClient VARCHAR(50),
    PRIMARY KEY (CodeClient)
) ENGINE=InnoDB;

-- ------------------------------------------------------------
--  Table: Compte
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS Compte (
    Num_Compte    INT          NOT NULL AUTO_INCREMENT,
    Code_Client   VARCHAR(10)  NOT NULL,
    Date_Creation DATE         NOT NULL,
    Solde         DOUBLE       NOT NULL DEFAULT 0.0,
    PRIMARY KEY (Num_Compte),
    CONSTRAINT fk_compte_client
        FOREIGN KEY (Code_Client) REFERENCES Client(CodeClient)
        ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB;

-- ------------------------------------------------------------
--  Table: Operation
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS Operation (
    Num_operation     INT          NOT NULL AUTO_INCREMENT,
    Num_Compte        INT          NOT NULL,
    Date_Operation    DATE         NOT NULL,
    Montant_mouvement DOUBLE       NOT NULL,
    Type_mouvement    VARCHAR(1)   NOT NULL COMMENT 'D=Depot R=Retrait',
    PRIMARY KEY (Num_operation),
    CONSTRAINT fk_operation_compte
        FOREIGN KEY (Num_Compte) REFERENCES Compte(Num_Compte)
        ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB;

-- ------------------------------------------------------------
--  Sample Data
-- ------------------------------------------------------------
INSERT INTO Client VALUES
    ('C001', 'Ahmed Benali',   'Agadir, Maroc'),
    ('C002', 'Fatima Zahra',   'Casablanca, Maroc'),
    ('C003', 'Youssef Alaoui', 'Rabat, Maroc');

INSERT INTO Compte (Code_Client, Date_Creation, Solde) VALUES
    ('C001', '2024-01-10', 15000.00),
    ('C001', '2024-03-05',  8500.00),
    ('C002', '2024-02-20', 22000.00),
    ('C003', '2023-11-15',  5000.00);

INSERT INTO Operation (Num_Compte, Date_Operation, Montant_mouvement, Type_mouvement) VALUES
    (1, '2024-04-01', 5000.00, 'D'),
    (1, '2024-04-10', 1200.00, 'R'),
    (1, '2024-05-01', 3000.00, 'D'),
    (2, '2024-04-15', 2000.00, 'D'),
    (3, '2024-04-20', 8000.00, 'D'),
    (3, '2024-05-05', 1500.00, 'R'),
    (4, '2024-03-10', 1000.00, 'D');
