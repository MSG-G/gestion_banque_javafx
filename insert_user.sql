-- Delete existing test users
DELETE FROM users WHERE username IN ('admin', 'manager', 'user1');

-- Insert test users with bcrypt passwords
-- Password for 'admin' is 'admin'
-- Password for 'manager' is 'manager'
-- Password for 'user1' is 'password'
INSERT INTO users (username, password) VALUES 
('admin', '$2a$10$slYQmyNdGzin7olVN3YO2OPST9/PgBkqquzi.Ss7KIUgO2t0jKMUm'),
('manager', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcg7b3XeKeUxWdeS86E36DuJ3uE'),
('user1', '$2a$10$DXrSm9AYfZs9JCqJSrL7cu8g3s60Rczc2EV54jEZNI8G9x3EL4Xzy');

-- Show all users
SELECT id, username FROM users ORDER BY id;
