package com.flowforge.workflow.application.delete;

import com.flowforge.common.enums.ErrorCode;
import com.flowforge.common.exception.ResourceNotFoundException;
import com.flowforge.workflow.infrastructure.entity.WorkflowNodeEntity;
import com.flowforge.workflow.infrastructure.repository.WorkflowNodeRepository;
import com.flowforge.workflow.infrastructure.repository.WorkflowVersionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DeleteWorkflowNodeUseCase {

    private final WorkflowVersionRepository workflowVersionRepository;
    private final WorkflowNodeRepository workflowNodeRepository;

    @Transactional
    public void execute(Long workflowId,
                        Long versionId,
                        Long nodeId) {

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

        workflowNodeRepository.delete(node);
    }
}