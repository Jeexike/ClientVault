CREATE TABLE clients (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    sex VARCHAR(10) NOT NULL,
    age INTEGER NOT NULL,
    aov INTEGER NOT NULL
);

COMMENT ON COLUMN public.clients.id IS 'Идентификатор клиента';
COMMENT ON COLUMN public.clients.name IS 'Имя клиента';
COMMENT ON COLUMN public.clients.sex IS 'Пол клиента';
COMMENT ON COLUMN public.clients.age IS 'Возраст клиента';
COMMENT ON COLUMN public.clients.aov IS 'Средний чек';

ALTER TABLE clients ADD CONSTRAINT clients_age_check CHECK (age >= 0 AND age <= 150);
ALTER TABLE clients ADD CONSTRAINT clients_aov_check CHECK (aov >= 0);
ALTER TABLE clients ADD CONSTRAINT clients_sex_check CHECK (sex IN ('м', 'ж'));

CREATE INDEX idx_clients_id ON clients(id);
CREATE INDEX idx_clients_name ON clients(name);
CREATE INDEX idx_clients_age ON clients(age);