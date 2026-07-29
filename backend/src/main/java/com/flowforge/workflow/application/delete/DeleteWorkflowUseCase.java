package com.flowforge.workflow.application.delete;

import com.flowforge.common.enums.ErrorCode;
import com.flowforge.common.exception.ConflictException;
import com.flowforge.common.exception.ResourceNotFoundException;
import com.flowforge.workflow.domain.enums.WorkflowStatus;
import com.flowforge.workflow.infrastructure.entity.WorkflowDefinitionEntity;
import com.flowforge.workflow.infrastructure.repository.WorkflowDefinitionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DeleteWorkflowUseCase {

    private final WorkflowDefinitionRepository repository;

    @Transactional
    public void execute(Long id) {

        WorkflowDefinitionEntity workflow = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        ErrorCode.WORKFLOW_NOT_FOUND,
                        "Workflow not found with id: " + id
                ));

        if (workflow.getStatus() != WorkflowStatus.DRAFT) {
            throw new ConflictException(
                    ErrorCode.INVALID_WORKFLOW_STATE,
                    "Only draft workflows can be deleted."
            );
        }

        repository.delete(workflow);
    }
}