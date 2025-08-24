-- Insert initial users with BCrypt encoded passwords
-- All passwords are encoded version of "password123"
INSERT INTO users (name, uid, password, role, created_at, updated_at) VALUES
('Admin User', 'admin123', '$2a$10$TKh8H1.PfQx37YgCzwiKb.KjNyWgaHb9cbcoQgdIVFlYg7B77UdFm', 'ADMIN', NOW(), NOW()),
('John Doe', 'john456', '$2a$10$TKh8H1.PfQx37YgCzwiKb.KjNyWgaHb9cbcoQgdIVFlYg7B77UdFm', 'USER', NOW(), NOW()),
('Jane Smith', 'jane789', '$2a$10$TKh8H1.PfQx37YgCzwiKb.KjNyWgaHb9cbcoQgdIVFlYg7B77UdFm', 'USER', NOW(), NOW());

-- Insert initial entries
INSERT INTO entries (uid, creation_date, update_date, is_active, notes, user_uid) VALUES
('entry-001', NOW(), NOW(), true, 'First sample entry for John', 'john456'),
('entry-002', NOW(), NOW(), true, 'Second sample entry for John', 'john456'),
('entry-003', NOW(), NOW(), false, 'Inactive entry for Jane', 'jane789'),
('entry-004', NOW(), NOW(), true, 'Active entry for Jane', 'jane789'),
('entry-005', NOW(), NOW(), true, 'Admin test entry', 'admin123');