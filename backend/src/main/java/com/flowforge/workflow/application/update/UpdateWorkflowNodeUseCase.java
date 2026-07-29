package com.flowforge.workflow.application.update;

import com.flowforge.common.enums.ErrorCode;
import com.flowforge.common.exception.ResourceNotFoundException;
import com.flowforge.workflow.infrastructure.entity.WorkflowNodeEntity;
import com.flowforge.workflow.infrastructure.repository.WorkflowNodeRepository;
import com.flowforge.workflow.infrastructure.repository.WorkflowVersionRepository;
import com.flowforge.workflow.presentation.request.UpdateWorkflowNodeRequest;
import com.flowforge.workflow.presentation.response.WorkflowNodeResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UpdateWorkflowNodeUseCase {

    private final WorkflowVersionRepository workflowVersionRepository;
    private final WorkflowNodeRepository workflowNodeRepository;

    @Transactional
    public WorkflowNodeResponse execute(Long workflowId,
                                        Long versionId,
                                        Long nodeId,
                                        UpdateWorkflowNodeRequest request) {

        if (!workflowVersionRepository.existsByWorkflowDefinitionIdAndId(
                workflowId,
                versionId)) {

            throw new ResourceNotFoundException(
                    ErrorCode.VERSION_NOT_FOUND,
                    "Workflow Version not found with id : " + versionId
            );
        }

        WorkflowNodeEntity node = workflowNodeRepository
                .findByIdAndWorkflowVersionId(nodeId, versionId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                ErrorCode.NODE_NOT_FOUND,
                                "Workflow Node not found with id : " + nodeId
                        ));

        node.setNodeName(request.nodeName());
        node.setPositionX(request.positionX());
        node.setPositionY(request.positionY());

        WorkflowNodeEntity updatedNode =
                workflowNodeRepository.save(node);

        return mapToResponse(updatedNode);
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