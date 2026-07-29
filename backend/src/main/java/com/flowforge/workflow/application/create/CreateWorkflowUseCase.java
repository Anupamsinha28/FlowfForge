package com.flowforge.workflow.application.create;

import com.flowforge.common.enums.ErrorCode;
import com.flowforge.common.exception.ConflictException;
import com.flowforge.workflow.domain.enums.WorkflowStatus;
import com.flowforge.workflow.infrastructure.entity.WorkflowDefinitionEntity;
import com.flowforge.workflow.infrastructure.repository.WorkflowDefinitionRepository;
import com.flowforge.workflow.presentation.request.CreateWorkflowRequest;
import com.flowforge.workflow.presentation.response.WorkflowResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
@RequiredArgsConstructor
public class CreateWorkflowUseCase {

    private final WorkflowDefinitionRepository repository;

    public WorkflowResponse execute(CreateWorkflowRequest request) {

        String workflowKey = request.workflowKey()
                .trim()
                .toUpperCase(Locale.ROOT);

        if (repository.existsByWorkflowKey(workflowKey)) {
            throw new ConflictException(
                    ErrorCode.WORKFLOW_ALREADY_EXISTS,
                    "Workflow already exists with key: " + workflowKey
            );
        }

        WorkflowDefinitionEntity entity = WorkflowDefinitionEntity.builder()
                .workflowKey(workflowKey)
                .name(request.name().trim())
                .description(request.description())
                .status(WorkflowStatus.DRAFT)
                .build();

        WorkflowDefinitionEntity saved = repository.save(entity);

        return new WorkflowResponse(
                saved.getId(),
                saved.getWorkflowKey(),
                saved.getName(),
                saved.getDescription(),
                saved.getStatus()
        );
    }
}