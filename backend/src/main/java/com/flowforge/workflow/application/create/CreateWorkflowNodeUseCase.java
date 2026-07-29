package com.flowforge.workflow.application.create;

import com.flowforge.common.enums.ErrorCode;
import com.flowforge.common.exception.ResourceNotFoundException;
import com.flowforge.common.exception.ValidationException;
import com.flowforge.workflow.domain.enums.WorkflowNodeType;
import com.flowforge.workflow.infrastructure.entity.WorkflowNodeEntity;
import com.flowforge.workflow.infrastructure.entity.WorkflowVersionEntity;
import com.flowforge.workflow.infrastructure.repository.WorkflowNodeRepository;
import com.flowforge.workflow.infrastructure.repository.WorkflowVersionRepository;
import com.flowforge.workflow.presentation.request.CreateWorkflowNodeRequest;
import com.flowforge.workflow.presentation.response.WorkflowNodeResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateWorkflowNodeUseCase {

    private final WorkflowVersionRepository workflowVersionRepository;
    private final WorkflowNodeRepository workflowNodeRepository;

    @Transactional
    public WorkflowNodeResponse execute(Long workflowId,
                                        Long versionId,
                                        CreateWorkflowNodeRequest request) {

        WorkflowVersionEntity workflowVersion =
                workflowVersionRepository
                        .findByWorkflowDefinitionIdAndId(workflowId, versionId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        ErrorCode.VERSION_NOT_FOUND,
                                        "Workflow Version not found with id : " + versionId
                                ));

        if (workflowNodeRepository.existsByWorkflowVersionIdAndNodeKey(
                versionId,
                request.nodeKey())) {

            throw new ValidationException(
                    ErrorCode.NODE_KEY_ALREADY_EXISTS,
                    "Node key already exists."
            );
        }

        if (request.nodeType() == WorkflowNodeType.START &&
                workflowNodeRepository.existsByWorkflowVersionIdAndNodeType(
                        versionId,
                        WorkflowNodeType.START)) {

            throw new ValidationException(
                    ErrorCode.START_NODE_ALREADY_EXISTS,
                    "A workflow version can have only one START node."
            );
        }

        if (request.nodeType() == WorkflowNodeType.END &&
                workflowNodeRepository.existsByWorkflowVersionIdAndNodeType(
                        versionId,
                        WorkflowNodeType.END)) {

            throw new ValidationException(
                    ErrorCode.END_NODE_ALREADY_EXISTS,
                    "A workflow version can have only one END node."
            );
        }

        WorkflowNodeEntity node = WorkflowNodeEntity.builder()
                .workflowVersion(workflowVersion)
                .nodeKey(request.nodeKey())
                .nodeName(request.nodeName())
                .nodeType(request.nodeType())
                .positionX(request.positionX())
                .positionY(request.positionY())
                .build();

        workflowNodeRepository.save(node);

        return mapToResponse(node);
    }

    private WorkflowNodeResponse mapToResponse(WorkflowNodeEntity entity) {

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
