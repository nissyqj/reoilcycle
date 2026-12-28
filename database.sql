CREATE DATABASE reoilcycle;
USE reoilcycle;

CREATE TABLE users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) NOT NULL UNIQUE,
  password_hash VARCHAR(64) NOT NULL,
  full_name VARCHAR(100) NOT NULL,
  phone VARCHAR(20),
  role ENUM('CUSTOMER','ADMIN') NOT NULL DEFAULT 'CUSTOMER',
  point_balance INT NOT NULL DEFAULT 0,
  cash_balance DECIMAL(10,2) NOT NULL DEFAULT 0
);

CREATE TABLE oil_submissions (
  id INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT NOT NULL,
  submitted_kg DECIMAL(8,2) NOT NULL,
  verified_kg DECIMAL(8,2),
  points_earned INT NOT NULL DEFAULT 0,
  status VARCHAR(30) NOT NULL DEFAULT 'Pending Verification',
  submitted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE point_conversions (
  id INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT NOT NULL,
  points INT NOT NULL,
  amount_rm DECIMAL(10,2) NOT NULL,
  converted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE withdrawals (
  id INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT NOT NULL,
  amount_rm DECIMAL(10,2) NOT NULL,
  status VARCHAR(30) NOT NULL DEFAULT 'Pending Approval',
  requested_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES users(id)
);

INSERT INTO users (username, password_hash, full_name, phone, role) VALUES
('admin', SHA2('admin123', 256), 'Admin reOILcycle', '0120000000', 'ADMIN'),
('ali', SHA2('ali123', 256), 'Ali Test', '0130000000', 'CUSTOMER');