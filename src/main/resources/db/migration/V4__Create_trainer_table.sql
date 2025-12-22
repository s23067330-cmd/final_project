CREATE TABLE t_trainer(
                          trainer_id BIGSERIAL PRIMARY KEY,
                          full_name VARCHAR(255) NOT NULL,
                          specialization VARCHAR(255),
                          license_number VARCHAR(100)
);
