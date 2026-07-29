package com.flowforge.workflow.application.create;

import com.flowforge.common.enums.ErrorCode;
import com.flowforge.common.exception.ResourceNotFoundException;
import com.flowforge.workflow.domain.enums.WorkflowVersionStatus;
import com.flowforge.workflow.infrastructure.entity.WorkflowDefinitionEntity;
import com.flowforge.workflow.infrastructure.entity.WorkflowVersionEntity;
import com.flowforge.workflow.infrastructure.repository.WorkflowDefinitionRepository;
import com.flowforge.workflow.infrastructure.repository.WorkflowVersionRepository;
import com.flowforge.workflow.presentation.response.WorkflowVersionResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateWorkflowVersionUseCase {

    private final WorkflowDefinitionRepository workflowDefinitionRepository;
    private final WorkflowVersionRepository workflowVersionRepository;

    @Transactional
    public WorkflowVersionResponse execute(Long workflowId) {

        WorkflowDefinitionEntity workflow =
                workflowDefinitionRepository.findById(workflowId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        ErrorCode.WORKFLOW_NOT_FOUND,
                                        "Workflow not found with id : " + workflowId
                                )
                        );

        Integer nextVersion = workflowVersionRepository
                .findFirstByWorkflowDefinitionIdOrderByVersionNumberDesc(workflowId)
                .map(version -> version.getVersionNumber() + 1)
                .orElse(1);

        WorkflowVersionEntity version = WorkflowVersionEntity.builder()
                .workflowDefinition(workflow)
                .versionNumber(nextVersion)
                .status(WorkflowVersionStatus.DRAFT)
                .build();

        workflowVersionRepository.save(version);

        return WorkflowVersionResponse.builder()
                .id(version.getId())
                .versionNumber(version.getVersionNumber())
                .status(version.getStatus())
                .build();
    }
}