package com.flowforge.workflow.application.delete;

import com.flowforge.common.enums.ErrorCode;
import com.flowforge.common.exception.ResourceNotFoundException;
import com.flowforge.workflow.infrastructure.entity.WorkflowTransitionEntity;
import com.flowforge.workflow.infrastructure.repository.WorkflowTransitionRepository;
import com.flowforge.workflow.infrastructure.repository.WorkflowVersionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DeleteWorkflowTransitionUseCase {

    private final WorkflowVersionRepository workflowVersionRepository;
    private final WorkflowTransitionRepository workflowTransitionRepository;

    @Transactional
    public void execute(
            Long workflowId,
            Long versionId,
            Long transitionId) {

        workflowVersionRepository
                .findByWorkflowDefinitionIdAndId(workflowId, versionId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                ErrorCode.VERSION_NOT_FOUND,
                                "Workflow Version not found with id : " + versionId
                        ));

        WorkflowTransitionEntity transition =
                workflowTransitionRepository
                        .findByIdAndWorkflowVersionId(
                                transitionId,
                                versionId
                        )
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        ErrorCode.TRANSITION_NOT_FOUND,
                                        "Workflow Transition not found with id : " + transitionId
                                ));

        workflowTransitionRepository.delete(transition);
    }
}