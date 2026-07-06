CREATE DATABASE IF NOT EXISTS calculator_db;

USE calculator_db;

CREATE TABLE IF NOT EXISTS calculation_records (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_number DECIMAL(30, 10) NOT NULL,
    second_number DECIMAL(30, 10) NOT NULL,
    operator VARCHAR(20) NOT NULL,
    result DECIMAL(30, 10) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
