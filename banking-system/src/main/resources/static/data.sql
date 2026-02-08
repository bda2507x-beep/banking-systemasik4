-- Очистка таблиц (опционально)
DELETE FROM accounts;
DELETE FROM customers;

-- Добавление клиентов
INSERT INTO customers (name, email, phone) VALUES
                                               ('Алексей Иванов', 'alex@email.com', '+7-912-345-67-89'),
                                               ('Мария Петрова', 'maria@email.com', '+7-923-456-78-90'),
                                               ('Иван Сидоров', 'ivan@email.com', '+7-934-567-89-01'),
                                               ('Елена Козлова', 'elena@email.com', '+7-945-678-90-12'),
                                               ('Дмитрий Смирнов', 'dmitry@email.com', '+7-956-789-01-23');

-- Добавление счетов
INSERT INTO accounts (account_number, balance, type, customer_id) VALUES
                                                                      ('ACC-1001', 15000.50, 'SAVINGS', 1),
                                                                      ('ACC-1002', 2500.00, 'CHECKING', 1),
                                                                      ('ACC-2001', 75000.75, 'SAVINGS', 2),
                                                                      ('ACC-3001', 1200.30, 'CHECKING', 3),
                                                                      ('ACC-3002', 50000.00, 'SAVINGS', 3),
                                                                      ('ACC-4001', 9800.25, 'CHECKING', 4),
                                                                      ('ACC-5001', 150000.00, 'SAVINGS', 5),
                                                                      ('ACC-5002', 3500.60, 'CHECKING', 5);