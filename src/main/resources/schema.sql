DROP TABLE IF EXISTS pets;

CREATE TABLE pets (
                      id       INT         NOT NULL AUTO_INCREMENT PRIMARY KEY,
                      name     VARCHAR(30) NOT NULL,
                      owner_id INT         NOT NULL,
                      type_id  INT         NOT NULL
);

DROP TABLE IF EXISTS owners;

CREATE TABLE owners (
                        id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
                        first_name VARCHAR(30) NOT NULL,
                        last_name VARCHAR(30) NOT NULL,
                        city VARCHAR(30) NOT NULL,
                        telephone VARCHAR(15) NOT NULL
);