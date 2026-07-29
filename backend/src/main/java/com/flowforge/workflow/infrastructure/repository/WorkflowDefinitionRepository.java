package com.flowforge.workflow.infrastructure.repository;

import com.flowforge.workflow.infrastructure.entity.WorkflowDefinitionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WorkflowDefinitionRepository
        extends JpaRepository<WorkflowDefinitionEntity, Long> {

    Optional<WorkflowDefinitionEntity> findByWorkflowKey(String workflowKey);
    List<WorkflowDefinitionEntity> findAllByOrderByNameAsc();

    boolean existsByWorkflowKey(String workflowKey);
}