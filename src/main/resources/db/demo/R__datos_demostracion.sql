-- Datos ficticios de demostración: solo con el perfil demo (application-demo.properties).
-- Migración repetible: se vuelve a ejecutar cuando cambia su contenido, por eso es idempotente.
INSERT INTO customers (name, email)
VALUES ('Lucía Méndez', 'lucia.mendez@example.com'),
       ('Carlos Pérez', 'carlos.perez@example.com')
ON CONFLICT (email) DO NOTHING;

INSERT INTO accounts (customer_id, account_type, balance)
SELECT c.id, d.account_type, d.balance
FROM (VALUES ('lucia.mendez@example.com', 'SAVINGS',  1500.00),
             ('lucia.mendez@example.com', 'CHECKING',  250.00),
             ('carlos.perez@example.com', 'SAVINGS',   500.00)) AS d (email, account_type, balance)
JOIN customers c ON c.email = d.email
WHERE NOT EXISTS (SELECT 1 FROM accounts a
                  WHERE a.customer_id = c.id AND a.account_type = d.account_type);
