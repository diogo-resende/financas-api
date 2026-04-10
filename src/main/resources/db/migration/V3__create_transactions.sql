CREATE TABLE transactions (
    id          UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    description VARCHAR(255) NOT NULL,
    amount      NUMERIC(19, 2) NOT NULL,
    type        VARCHAR(10)   NOT NULL CHECK (type IN ('INCOME', 'EXPENSE')),
    date        DATE NOT NULL,
    category_id UUID NOT NULL,
    user_id     UUID NOT NULL,

    CONSTRAINT fk_transaction_category FOREIGN KEY (category_id) REFERENCES categories(id),
    CONSTRAINT fk_transaction_user     FOREIGN KEY (user_id)     REFERENCES users(id)
);

CREATE INDEX idx_transactions_user_id ON transactions(user_id);
CREATE INDEX idx_transactions_date    ON transactions(date);