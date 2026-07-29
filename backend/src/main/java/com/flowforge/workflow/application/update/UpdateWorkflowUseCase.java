package com.flowforge.workflow.application.update;

import com.flowforge.common.enums.ErrorCode;
import com.flowforge.common.exception.ConflictException;
import com.flowforge.common.exception.ResourceNotFoundException;
import com.flowforge.workflow.domain.enums.WorkflowStatus;
import com.flowforge.workflow.infrastructure.entity.WorkflowDefinitionEntity;
import com.flowforge.workflow.infrastructure.repository.WorkflowDefinitionRepository;
import com.flowforge.workflow.presentation.request.UpdateWorkflowRequest;
import com.flowforge.workflow.presentation.response.WorkflowResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UpdateWorkflowUseCase {

    private final WorkflowDefinitionRepository repository;

    @Transactional
    public WorkflowResponse execute(Long id, UpdateWorkflowRequest request) {

        WorkflowDefinitionEntity workflow = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        ErrorCode.WORKFLOW_NOT_FOUND,
                        "Workflow not found with id: " + id
                ));

        if (workflow.getStatus() != WorkflowStatus.DRAFT) {
            throw new ConflictException(
                    ErrorCode.INVALID_WORKFLOW_STATE,
                    "Only draft workflows can be updated."
            );
        }

        workflow.setName(request.name().trim());
        workflow.setDescription(request.description());

        WorkflowDefinitionEntity updatedWorkflow = repository.save(workflow);

        return new WorkflowResponse(
                updatedWorkflow.getId(),
                updatedWorkflow.getWorkflowKey(),
                updatedWorkflow.getName(),
                updatedWorkflow.getDescription(),
                updatedWorkflow.getStatus()
        );
    }
}
