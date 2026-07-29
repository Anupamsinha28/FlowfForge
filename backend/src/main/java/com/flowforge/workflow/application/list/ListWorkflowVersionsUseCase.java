package com.flowforge.workflow.application.list;

import com.flowforge.common.enums.ErrorCode;
import com.flowforge.common.exception.ResourceNotFoundException;
import com.flowforge.workflow.infrastructure.entity.WorkflowVersionEntity;
import com.flowforge.workflow.infrastructure.repository.WorkflowDefinitionRepository;
import com.flowforge.workflow.infrastructure.repository.WorkflowVersionRepository;
import com.flowforge.workflow.presentation.response.WorkflowVersionResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListWorkflowVersionsUseCase {

    private final WorkflowDefinitionRepository workflowDefinitionRepository;
    private final WorkflowVersionRepository workflowVersionRepository;

    public List<WorkflowVersionResponse> execute(Long workflowId) {

        if (!workflowDefinitionRepository.existsById(workflowId)) {
            throw new ResourceNotFoundException(
                    ErrorCode.WORKFLOW_NOT_FOUND,
                    "Workflow not found with id : " + workflowId
            );
        }

        List<WorkflowVersionEntity> versions =
                workflowVersionRepository
                        .findByWorkflowDefinitionIdOrderByVersionNumberDesc(workflowId);

        return versions.stream()
                .map(this::mapToResponse)
                .toList();
    }

    private WorkflowVersionResponse mapToResponse(WorkflowVersionEntity entity) {
        return WorkflowVersionResponse.builder()
                .id(entity.getId())
                .versionNumber(entity.getVersionNumber())
                .status(entity.getStatus())
                .build();
    }
}