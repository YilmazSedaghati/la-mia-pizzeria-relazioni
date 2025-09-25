CREATE TABLE pizza (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255),
    description VARCHAR(500),
    photo VARCHAR(500),
    price DECIMAL(5,2)
);

INSERT INTO pizza (name, description, photo, price) VALUES
('Margherita', 'Classica pizza con pomodoro e mozzarella', 'https://picsum.photos/300/200?1', 5.00),
('Diavola', 'Salame piccante e mozzarella', 'https://picsum.photos/300/200?2', 7.50),
('Quattro Formaggi', 'Pizza con mozzarella, gorgonzola, fontina e parmigiano', 'https://picsum.photos/300/200?3', 8.00),
('Capricciosa', 'Pomodoro, mozzarella, prosciutto cotto, funghi e carciofi', 'https://picsum.photos/300/200?4', 8.50);

CREATE TABLE ingrediente (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255)
);

INSERT INTO ingrediente (nome) VALUES
('Pomodoro'),
('Mozzarella'),
('Basilico'),
('Prosciutto Cotto'),
('Funghi'),
('Salame Piccante'),
('Gorgonzola'),
('Carciofi'),
('Olive'),
('Peperoni');
