package com.flowforge.workflow.infrastructure.repository;

import com.flowforge.workflow.infrastructure.entity.WorkflowTransitionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WorkflowTransitionRepository
        extends JpaRepository<WorkflowTransitionEntity, Long> {

    List<WorkflowTransitionEntity> findByWorkflowVersionId(Long workflowVersionId);

    Optional<WorkflowTransitionEntity>
    findByIdAndWorkflowVersionId(
            Long transitionId,
            Long workflowVersionId
    );

    boolean existsByWorkflowVersionIdAndSourceNodeIdAndTargetNodeId(
            Long workflowVersionId,
            Long sourceNodeId,
            Long targetNodeId
    );
    boolean existsByWorkflowVersionIdAndSourceNodeId(
            Long workflowVersionId,
            Long sourceNodeId
    );

}