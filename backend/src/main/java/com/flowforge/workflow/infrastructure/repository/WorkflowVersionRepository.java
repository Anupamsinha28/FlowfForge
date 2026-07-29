package com.flowforge.workflow.infrastructure.repository;

import com.flowforge.workflow.infrastructure.entity.WorkflowVersionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WorkflowVersionRepository
        extends JpaRepository<WorkflowVersionEntity, Long> {

    List<WorkflowVersionEntity> findByWorkflowDefinitionIdOrderByVersionNumberDesc(
            Long workflowDefinitionId
    );

    Optional<WorkflowVersionEntity> findFirstByWorkflowDefinitionIdOrderByVersionNumberDesc(
            Long workflowDefinitionId
    );

    Optional<WorkflowVersionEntity> findByWorkflowDefinitionIdAndId(
            Long workflowDefinitionId,
            Long versionId
    );
    boolean existsByWorkflowDefinitionIdAndId(
            Long workflowDefinitionId,
            Long workflowVersionId
    );

}