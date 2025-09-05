CREATE TABLE credit_applications (
    id BIGSERIAL PRIMARY KEY,
    amount NUMERIC(19,2) NOT NULL,
    term INTEGER NOT NULL,
    income NUMERIC(19,2) NOT NULL,
    current_debt NUMERIC(19,2) NOT NULL,
    credit_rating INTEGER NOT NULL,
    status VARCHAR(20) DEFAULT 'IN_PROCESS'
);