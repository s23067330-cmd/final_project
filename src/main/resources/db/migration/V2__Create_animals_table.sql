CREATE TABLE IF NOT EXISTS animals (
                                       id BIGSERIAL PRIMARY KEY,
                                       name VARCHAR(255) NOT NULL,
                                       species VARCHAR(100),
                                       breed VARCHAR(100),
                                       birth_date VARCHAR(50)
    );