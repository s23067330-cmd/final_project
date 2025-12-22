CREATE TABLE IF NOT EXISTS t_skill (
                                       id BIGSERIAL PRIMARY KEY,
                                       name VARCHAR(255) NOT NULL,
                                       description TEXT,
                                       category VARCHAR(100)
    );