CREATE TABLE workflow_definition (
                                     id BIGSERIAL PRIMARY KEY,

                                     workflow_key VARCHAR(100) NOT NULL UNIQUE,

                                     name VARCHAR(255) NOT NULL,

                                     description TEXT,

                                     status VARCHAR(20) NOT NULL,

                                     active BOOLEAN NOT NULL DEFAULT TRUE,

                                     created_at TIMESTAMP NOT NULL,

                                     updated_at TIMESTAMP,

                                     version BIGINT
);