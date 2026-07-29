CREATE TABLE workflow_version
(
    id BIGSERIAL PRIMARY KEY,

    workflow_definition_id BIGINT NOT NULL,

    version_number INTEGER NOT NULL,

    status VARCHAR(20) NOT NULL,

    published_at TIMESTAMP,

    created_at TIMESTAMP NOT NULL,

    updated_at TIMESTAMP NOT NULL,

    CONSTRAINT fk_workflow_version_definition
        FOREIGN KEY (workflow_definition_id)
            REFERENCES workflow_definition(id),

    CONSTRAINT uk_workflow_definition_version
        UNIQUE(workflow_definition_id, version_number)
);