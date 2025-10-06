CREATE DATABASE mk_project;
USE mk_project;

CREATE TABLE aldea (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    url_imagen VARCHAR(255)
);

CREATE TABLE hablities (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    tipo VARCHAR(50),
    attack INT,
    url_imagen VARCHAR(255)
);

CREATE TABLE pj (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    vida INT NOT NULL,
    ataque INT NOT NULL,
    resistencia INT NOT NULL,
    ataques_elementales VARCHAR(100),
    url_imagen VARCHAR(255),
    aldea_id BIGINT,
    habilidad_id BIGINT UNIQUE,
    CONSTRAINT fk_aldea FOREIGN KEY (aldea_id) REFERENCES aldea(id),
    CONSTRAINT fk_habilidad FOREIGN KEY (habilidad_id) REFERENCES hablities(id)
);

INSERT INTO aldea (nombre, url_imagen) VALUES
('Netherrealm', 'netherrealm.png'),
('Earthrealm', 'earthrealm.png'),
('Outworld', 'outworld.png');

INSERT INTO hablities (nombre, tipo, attack, url_imagen) VALUES
('Ice Ball', 'Hielo', 250, 'ice_ball.png'),
('Spear', 'Fuego', 220, 'spear.png'),
('Ice Blast', 'Hielo', 230, 'ice_blast.png'),
('Blade of Olympus', 'Divino', 350, 'blade.png'),
('Shadow Slide', 'Sombra', 270, 'shadow.png'),
('Smoke Cloud', 'Humo', 180, 'smoke.png'),
('Hat Toss', 'Cuchilla', 240, 'hat_toss.png'),
('Electric Fly', 'Electrico', 260, 'fly.png'),
('Blade Spark', 'Fuerza', 210, 'blade_spark.png'),
('Fireball', 'Fuego', 235, 'fireball.png');

INSERT INTO pj (nombre, vida, ataque, resistencia, ataques_elementales, url_imagen, aldea_id, habilidad_id) VALUES
('Sub-Zero', 91356, 850, 90111, 'Hielo', 'subzero.jpg', 2, 1),
('Scorpion', 90678, 880, 85111, 'Fuego', 'scorpion.jpg', 1, 2),
('Cyber Sub-Zero', 88735, 800, 84111, 'Hielo', 'cybersubzero.jpg', 3, 3),
('Kratos', 100000, 950, 90111, 'Fuego', 'kratos.jpg', 3, 4),
('Noob Saibot', 95988, 1000, 90111, 'Teletransportación', 'noobsaibot.jpg', 1, 5),
('Smoke', 87632, 800, 82111, 'Humo', 'smoke.jpg', 2, 6),
('Kung Lao', 90000, 980, 95111, 'Agilidad', 'kunglao.jpg', 2, 7),
('Raiden', 92000, 900, 94111, 'Electricidad', 'raiden.jpg', 2, 8),
('Baraka', 89533, 806, 85111, 'Fuerza', 'baraka.jpg', 3, 9),
('Liu Kang', 93256, 808, 87111, 'Fuego', 'liukang.jpg', 2, 10);