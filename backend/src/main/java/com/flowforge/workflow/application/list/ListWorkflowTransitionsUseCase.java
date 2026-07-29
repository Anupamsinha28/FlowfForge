package com.flowforge.workflow.application.list;

import com.flowforge.common.enums.ErrorCode;
import com.flowforge.common.exception.ResourceNotFoundException;
import com.flowforge.workflow.infrastructure.entity.WorkflowTransitionEntity;
import com.flowforge.workflow.infrastructure.entity.WorkflowVersionEntity;
import com.flowforge.workflow.infrastructure.repository.WorkflowTransitionRepository;
import com.flowforge.workflow.infrastructure.repository.WorkflowVersionRepository;
import com.flowforge.workflow.presentation.response.WorkflowTransitionResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListWorkflowTransitionsUseCase {

    private final WorkflowVersionRepository workflowVersionRepository;
    private final WorkflowTransitionRepository workflowTransitionRepository;

    public List<WorkflowTransitionResponse> execute(
            Long workflowId,
            Long versionId) {

        WorkflowVersionEntity workflowVersion =
                workflowVersionRepository
                        .findByWorkflowDefinitionIdAndId(workflowId, versionId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        ErrorCode.VERSION_NOT_FOUND,
                                        "Workflow Version not found with id : " + versionId
                                ));

        return workflowTransitionRepository
                .findByWorkflowVersionId(workflowVersion.getId())
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private WorkflowTransitionResponse mapToResponse(
            WorkflowTransitionEntity entity) {

        return WorkflowTransitionResponse.builder()
                .id(entity.getId())
                .sourceNodeId(entity.getSourceNode().getId())
                .targetNodeId(entity.getTargetNode().getId())
                .label(entity.getLabel())
                .build();
    }
}