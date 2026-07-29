package com.flowforge.workflow.presentation.controller;

import com.flowforge.workflow.application.create.CreateWorkflowTransitionUseCase;
import com.flowforge.workflow.application.delete.DeleteWorkflowTransitionUseCase;
import com.flowforge.workflow.application.list.ListWorkflowTransitionsUseCase;
import com.flowforge.workflow.presentation.request.CreateWorkflowTransitionRequest;
import com.flowforge.workflow.presentation.response.WorkflowTransitionResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/workflows/{workflowId}/versions/{versionId}/transitions")
public class WorkflowTransitionController {

    private final CreateWorkflowTransitionUseCase createWorkflowTransitionUseCase;
    private final ListWorkflowTransitionsUseCase listWorkflowTransitionsUseCase;
    private final DeleteWorkflowTransitionUseCase deleteWorkflowTransitionUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public WorkflowTransitionResponse createTransition(
            @PathVariable Long workflowId,
            @PathVariable Long versionId,
            @Valid @RequestBody CreateWorkflowTransitionRequest request) {

        return createWorkflowTransitionUseCase.execute(
                workflowId,
                versionId,
                request
        );
    }

    @GetMapping
    public List<WorkflowTransitionResponse> listTransitions(
            @PathVariable Long workflowId,
            @PathVariable Long versionId) {

        return listWorkflowTransitionsUseCase.execute(
                workflowId,
                versionId
        );
    }

    @DeleteMapping("/{transitionId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTransition(
            @PathVariable Long workflowId,
            @PathVariable Long versionId,
            @PathVariable Long transitionId) {

        deleteWorkflowTransitionUseCase.execute(
                workflowId,
                versionId,
                transitionId
        );
    }
}