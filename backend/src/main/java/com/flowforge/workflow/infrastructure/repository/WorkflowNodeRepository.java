package com.flowforge.workflow.infrastructure.repository;

import com.flowforge.workflow.domain.enums.WorkflowNodeType;
import com.flowforge.workflow.infrastructure.entity.WorkflowNodeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WorkflowNodeRepository
        extends JpaRepository<WorkflowNodeEntity, Long> {

    List<WorkflowNodeEntity>
    findByWorkflowVersionIdOrderById(Long workflowVersionId);

    boolean existsByWorkflowVersionIdAndNodeKey(
            Long workflowVersionId,
            String nodeKey
    );

    boolean existsByWorkflowVersionIdAndNodeType(
            Long workflowVersionId,
            WorkflowNodeType nodeType
    );
    Optional<WorkflowNodeEntity> findByIdAndWorkflowVersionId(
            Long nodeId,
            Long workflowVersionId
    );

}