-- ================================
-- Definición de esquema en H2
-- ================================

DROP TABLE IF EXISTS phones;
DROP TABLE IF EXISTS users;

CREATE TABLE users (
  id VARCHAR(36)  PRIMARY KEY,
  name VARCHAR(255),
  email VARCHAR(255) UNIQUE,
  password VARCHAR(255),
  created TIMESTAMP,
  modified TIMESTAMP,
  last_login TIMESTAMP,
  token VARCHAR(2000),
  is_active BOOLEAN
);

CREATE TABLE phones (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    number VARCHAR(20) NOT NULL,
    citycode VARCHAR(10) NOT NULL,
    contrycode VARCHAR(10) NOT NULL,
    user_id UUID,
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id)
);

-- ================================
-- Datos iniciales para H2
-- ================================

-- Usuario de ejemplo
INSERT INTO users (id, name, email, password, created, modified, last_login, token, is_active)
VALUES (
    '123e4567-e89b-12d3-a456-426614174000',
    'Juan Rodriguez',
    'juan@rodriguez.org',
    'hunter2',
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP,
    'fake-jwt-token-123',
    TRUE
);

-- Teléfonos asociados al usuario anterior
INSERT INTO phones (number, citycode, contrycode, user_id)
VALUES ('1234567', '1', '57', '123e4567-e89b-12d3-a456-426614174000');

INSERT INTO phones (number, citycode, contrycode, user_id)
VALUES ('7654321', '2', '57', '123e4567-e89b-12d3-a456-426614174000');
