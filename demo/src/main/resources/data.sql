INSERT INTO categories (name) SELECT 'Điện thoại' WHERE NOT EXISTS (SELECT 1 FROM categories WHERE name = 'Điện thoại');
INSERT INTO categories (name) SELECT 'Laptop' WHERE NOT EXISTS (SELECT 1 FROM categories WHERE name = 'Laptop');
INSERT INTO categories (name) SELECT 'Tablet' WHERE NOT EXISTS (SELECT 1 FROM categories WHERE name = 'Tablet');
INSERT INTO categories (name) SELECT 'Phụ kiện' WHERE NOT EXISTS (SELECT 1 FROM categories WHERE name = 'Phụ kiện');

-- Roles
INSERT INTO role (name) SELECT 'ROLE_ADMIN' WHERE NOT EXISTS (SELECT 1 FROM role WHERE name = 'ROLE_ADMIN');
INSERT INTO role (name) SELECT 'ROLE_USER' WHERE NOT EXISTS (SELECT 1 FROM role WHERE name = 'ROLE_USER');


-- admin password: admin123
INSERT INTO account (login_name, password) SELECT 'admin', '$2b$12$QyRvQf69bvbDjODCLI0mReuS.hEIMyGrnuirS3.7cdEoutlJUWyGq' WHERE NOT EXISTS (SELECT 1 FROM account WHERE login_name = 'admin');
-- user1 password: 123456
INSERT INTO account (login_name, password) SELECT 'user1', '$2b$12$jdPdtRJ0Uy4gKLGGQWORZOpsA5gra0dUthvqenosbcKVXLmFQMI6u' WHERE NOT EXISTS (SELECT 1 FROM account WHERE login_name = 'user1');
