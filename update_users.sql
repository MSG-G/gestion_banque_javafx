-- Delete existing test users
DELETE FROM users WHERE username IN ('admin', 'manager', 'user1');

-- Insert users with correct bcrypt hashes
INSERT INTO users (username, password) VALUES 
('admin', '$2a$10$Q4QM9S.Hi0D8mBO.rJAnW..oiQY6o7vQQiDY4s9WkbFbiclxBwRsi'),
('manager', '$2a$10$Uwab/FBdhv1KZpUbDoVKmerBzz9AHeeXdPsSltntRwZ8UqB/Ckdqm'),
('user1', '$2a$10$J3rUqyRH9W34GaP5mr5sz.QXe1eNdUYhS92czNnzD7X6zbMWWeJAm');

-- Verify insertion
SELECT id, username, LENGTH(password) as hash_length FROM users WHERE username IN ('admin', 'manager', 'user1');
