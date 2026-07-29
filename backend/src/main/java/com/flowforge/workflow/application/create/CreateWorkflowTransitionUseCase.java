package com.flowforge.workflow.application.create;

import com.flowforge.common.enums.ErrorCode;
import com.flowforge.common.exception.ResourceNotFoundException;
import com.flowforge.common.exception.ValidationException;
import com.flowforge.workflow.domain.enums.WorkflowNodeType;
import com.flowforge.workflow.infrastructure.entity.WorkflowNodeEntity;
import com.flowforge.workflow.infrastructure.entity.WorkflowTransitionEntity;
import com.flowforge.workflow.infrastructure.entity.WorkflowVersionEntity;
import com.flowforge.workflow.infrastructure.repository.WorkflowNodeRepository;
import com.flowforge.workflow.infrastructure.repository.WorkflowTransitionRepository;
import com.flowforge.workflow.infrastructure.repository.WorkflowVersionRepository;
import com.flowforge.workflow.presentation.request.CreateWorkflowTransitionRequest;
import com.flowforge.workflow.presentation.response.WorkflowTransitionResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateWorkflowTransitionUseCase {

    private final WorkflowVersionRepository workflowVersionRepository;
    private final WorkflowNodeRepository workflowNodeRepository;
    private final WorkflowTransitionRepository workflowTransitionRepository;

    @Transactional
    public WorkflowTransitionResponse execute(
            Long workflowId,
            Long versionId,
            CreateWorkflowTransitionRequest request) {

        WorkflowVersionEntity workflowVersion =
                workflowVersionRepository
                        .findByWorkflowDefinitionIdAndId(workflowId, versionId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        ErrorCode.VERSION_NOT_FOUND,
                                        "Workflow Version not found with id : " + versionId
                                ));

        WorkflowNodeEntity sourceNode =
                workflowNodeRepository
                        .findByIdAndWorkflowVersionId(
                                request.sourceNodeId(),
                                versionId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        ErrorCode.NODE_NOT_FOUND,
                                        "Source Node not found with id : "
                                                + request.sourceNodeId()
                                ));

        WorkflowNodeEntity targetNode =
                workflowNodeRepository
                        .findByIdAndWorkflowVersionId(
                                request.targetNodeId(),
                                versionId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        ErrorCode.NODE_NOT_FOUND,
                                        "Target Node not found with id : "
                                                + request.targetNodeId()
                                ));

        if (sourceNode.getId().equals(targetNode.getId())) {

            throw new ValidationException(
                    ErrorCode.INVALID_TRANSITION,
                    "Source and Target node cannot be same."
            );
        }

        if (workflowTransitionRepository
                .existsByWorkflowVersionIdAndSourceNodeIdAndTargetNodeId(
                        versionId,
                        sourceNode.getId(),
                        targetNode.getId())) {

            throw new ValidationException(
                    ErrorCode.TRANSITION_ALREADY_EXISTS,
                    "Transition already exists."
            );
        }

        if (targetNode.getNodeType() == WorkflowNodeType.START) {

            throw new ValidationException(
                    ErrorCode.INVALID_TRANSITION,
                    "START node cannot have incoming transitions."
            );
        }

        if (sourceNode.getNodeType() == WorkflowNodeType.END) {

            throw new ValidationException(
                    ErrorCode.INVALID_TRANSITION,
                    "END node cannot have outgoing transitions."
            );
        }

        if (workflowTransitionRepository.existsByWorkflowVersionIdAndSourceNodeId(versionId,sourceNode.getId())) {
            throw new ValidationException(
                    ErrorCode.INVALID_TRANSITION,
                    "A node can have only one outgoing transition."
            );
        }

        WorkflowTransitionEntity transition =
                WorkflowTransitionEntity.builder()
                        .workflowVersion(workflowVersion)
                        .sourceNode(sourceNode)
                        .targetNode(targetNode)
                        .label(request.label())
                        .build();

        workflowTransitionRepository.save(transition);

        return mapToResponse(transition);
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