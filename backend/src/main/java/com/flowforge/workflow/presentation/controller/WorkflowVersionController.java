package com.flowforge.workflow.presentation.controller;

import com.flowforge.common.response.ApiResponse;
import com.flowforge.workflow.application.create.CreateWorkflowVersionUseCase;
import com.flowforge.workflow.application.list.ListWorkflowVersionsUseCase;
import com.flowforge.workflow.presentation.response.WorkflowVersionResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/workflows/{workflowId}/versions")
@RequiredArgsConstructor
public class WorkflowVersionController {

    private final CreateWorkflowVersionUseCase createWorkflowVersionUseCase;
    private final ListWorkflowVersionsUseCase listWorkflowVersionsUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<WorkflowVersionResponse> createVersion(
            @PathVariable Long workflowId
    ) {

        return ApiResponse.success(
                createWorkflowVersionUseCase.execute(workflowId)
        );
    }

    @GetMapping
    public ApiResponse<List<WorkflowVersionResponse>> listVersions(
            @PathVariable Long workflowId) {

        List<WorkflowVersionResponse> response =
                listWorkflowVersionsUseCase.execute(workflowId);

        return ApiResponse.success(response);
    }
}
