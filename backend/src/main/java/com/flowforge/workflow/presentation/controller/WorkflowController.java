package com.flowforge.workflow.presentation.controller;

import com.flowforge.common.response.ApiResponse;
import com.flowforge.workflow.application.create.CreateWorkflowUseCase;
import com.flowforge.workflow.application.delete.DeleteWorkflowUseCase;
import com.flowforge.workflow.application.list.ListWorkflowsUseCase;
import com.flowforge.workflow.application.update.UpdateWorkflowUseCase;
import com.flowforge.workflow.presentation.request.CreateWorkflowRequest;
import com.flowforge.workflow.presentation.request.UpdateWorkflowRequest;
import com.flowforge.workflow.presentation.response.WorkflowResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/workflows")
@RequiredArgsConstructor
public class WorkflowController {

    private final CreateWorkflowUseCase createWorkflowUseCase;
    private final ListWorkflowsUseCase listWorkflowsUseCase;
    private final UpdateWorkflowUseCase updateWorkflowUseCase;
    private final DeleteWorkflowUseCase deleteWorkflowUseCase;

    @PostMapping
    public ApiResponse<WorkflowResponse> create(
            @Valid @RequestBody CreateWorkflowRequest request) {

        return ApiResponse.success(
                "Workflow created successfully.",
                createWorkflowUseCase.execute(request)
        );
    }

    @GetMapping
    public ApiResponse<List<WorkflowResponse>> list() {

        return ApiResponse.success(
                "Workflows retrieved successfully.",
                listWorkflowsUseCase.execute()
        );
    }

    @PutMapping("/{id}")
    public ApiResponse<WorkflowResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateWorkflowRequest request) {

        return ApiResponse.success(
                "Workflow updated successfully.",
                updateWorkflowUseCase.execute(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {

        deleteWorkflowUseCase.execute(id);

        return ApiResponse.success(
                "Workflow deleted successfully.",
                null
        );
    }
}