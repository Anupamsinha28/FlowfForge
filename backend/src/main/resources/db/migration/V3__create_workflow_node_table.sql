CREATE TABLE workflow_node
(
    id BIGSERIAL PRIMARY KEY,

    workflow_version_id BIGINT NOT NULL,

    node_key VARCHAR(100) NOT NULL,

    node_name VARCHAR(255) NOT NULL,

    node_type VARCHAR(50) NOT NULL,

    position_x INTEGER NOT NULL,

    position_y INTEGER NOT NULL,

    created_at TIMESTAMP NOT NULL,

    updated_at TIMESTAMP NOT NULL,

    CONSTRAINT fk_workflow_node_version
        FOREIGN KEY(workflow_version_id)
            REFERENCES workflow_version(id),

    CONSTRAINT uk_workflow_version_node_key
        UNIQUE(workflow_version_id, node_key)
);