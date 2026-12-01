CREATE TABLE koku_research (
    user_id UUID PRIMARY KEY REFERENCES users(id) ON DELETE CASCADE,
    occupation_code VARCHAR(100) NOT NULL,
    occupation_other_text VARCHAR(1000),
    money_challenge_code VARCHAR(100) NOT NULL,
    money_challenge_other_text VARCHAR(1000),
    monthly_goal_code VARCHAR(100) NOT NULL,
    monthly_goal_other_text VARCHAR(1000),
    opening_balance NUMERIC(15, 2) NOT NULL CHECK (opening_balance >= 0),
    opening_savings NUMERIC(15, 2) NOT NULL CHECK (opening_savings >= 0)
);
