package com.flowforge.workflow.application.list;

import com.flowforge.common.enums.ErrorCode;
import com.flowforge.common.exception.ResourceNotFoundException;
import com.flowforge.workflow.infrastructure.entity.WorkflowNodeEntity;
import com.flowforge.workflow.infrastructure.repository.WorkflowNodeRepository;
import com.flowforge.workflow.infrastructure.repository.WorkflowVersionRepository;
import com.flowforge.workflow.presentation.response.WorkflowNodeResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListWorkflowNodesUseCase {

    private final WorkflowVersionRepository workflowVersionRepository;
    private final WorkflowNodeRepository workflowNodeRepository;

    @Transactional(readOnly = true)
    public List<WorkflowNodeResponse> execute(Long workflowId,
                                              Long versionId) {

        if (!workflowVersionRepository.existsByWorkflowDefinitionIdAndId(
                workflowId,
                versionId)) {

            throw new ResourceNotFoundException(
                    ErrorCode.VERSION_NOT_FOUND,
                    "Workflow Version not found with id : " + versionId
            );
        }

        return workflowNodeRepository
                .findByWorkflowVersionIdOrderById(versionId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private WorkflowNodeResponse mapToResponse(
            WorkflowNodeEntity entity) {

        return WorkflowNodeResponse.builder()
                .id(entity.getId())
                .nodeKey(entity.getNodeKey())
                .nodeName(entity.getNodeName())
                .nodeType(entity.getNodeType())
                .positionX(entity.getPositionX())
                .positionY(entity.getPositionY())
                .build();
    }
}