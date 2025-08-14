-- Создание таблицы в схеме (если не существует)
CREATE TABLE IF NOT EXISTS wallets (
    id UUID PRIMARY KEY,
    balance DECIMAL(19, 2) NOT NULL
    );
