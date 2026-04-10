CREATE TABLE categories (
    id      UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name    VARCHAR(100) NOT NULL,
    type    VARCHAR(10)  NOT NULL CHECK (type IN ('INCOME', 'EXPENSE')),
    user_id UUID NOT NULL,

    CONSTRAINT fk_category_user FOREIGN KEY (user_id) REFERENCES users(id)
);