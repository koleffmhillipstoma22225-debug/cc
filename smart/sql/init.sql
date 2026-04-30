
CREATE DATABASE IF NOT EXISTS drug_db;
USE drug_db;

CREATE TABLE drug (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(255),
  symptom VARCHAR(255),
  contraindication VARCHAR(255)
);

INSERT INTO drug(name, symptom, contraindication) VALUES
('感冒灵', '发烧', '孕妇'),
('止咳糖浆', '咳嗽', '老人'),
('布洛芬', '发烧', '胃病');
