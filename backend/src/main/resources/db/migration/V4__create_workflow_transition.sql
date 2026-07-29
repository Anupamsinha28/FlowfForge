CREATE TABLE workflow_transition (

                                     id BIGSERIAL PRIMARY KEY,

                                     workflow_version_id BIGINT NOT NULL,

                                     source_node_id BIGINT NOT NULL,

                                     target_node_id BIGINT NOT NULL,

                                     label VARCHAR(100),



                                     created_at TIMESTAMP NOT NULL,

                                     updated_at TIMESTAMP NOT NULL,

                                     CONSTRAINT fk_transition_version
                                         FOREIGN KEY (workflow_version_id)
                                             REFERENCES workflow_version(id),

                                     CONSTRAINT fk_transition_source
                                         FOREIGN KEY (source_node_id)
                                             REFERENCES workflow_node(id),

                                     CONSTRAINT fk_transition_target
                                         FOREIGN KEY (target_node_id)
                                             REFERENCES workflow_node(id),

                                     CONSTRAINT uk_workflow_version_transition
                                         UNIQUE (
                                                 workflow_version_id,
                                                 source_node_id,
                                                 target_node_id
                                             )
);