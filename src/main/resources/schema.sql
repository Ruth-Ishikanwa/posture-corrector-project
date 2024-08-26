

DROP TABLE IF EXISTS users CASCADE;
DROP TABLE IF EXISTS measurements CASCADE;

CREATE TABLE users
(
    id       SERIAL PRIMARY KEY,
    name     VARCHAR(20),
    password VARCHAR(200),
    role     VARCHAR(20)
);

CREATE TABLE measurements
(
    id        SERIAL PRIMARY KEY,
    userId    INT,
    flexValue INT NOT NULL,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (userId) REFERENCES users (id)
);