package com.flowforge.workflow.presentation.controller;

import com.flowforge.workflow.application.create.CreateWorkflowNodeUseCase;
import com.flowforge.workflow.application.delete.DeleteWorkflowNodeUseCase;
import com.flowforge.workflow.application.list.ListWorkflowNodesUseCase;
import com.flowforge.workflow.application.update.UpdateWorkflowNodeUseCase;
import com.flowforge.workflow.presentation.request.CreateWorkflowNodeRequest;
import com.flowforge.workflow.presentation.request.UpdateWorkflowNodeRequest;
import com.flowforge.workflow.presentation.response.WorkflowNodeResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/workflows/{workflowId}/versions/{versionId}/nodes")
public class WorkflowNodeController {

    private final CreateWorkflowNodeUseCase createWorkflowNodeUseCase;
    private final ListWorkflowNodesUseCase listWorkflowNodesUseCase;
    private final UpdateWorkflowNodeUseCase updateWorkflowNodeUseCase;
    private final DeleteWorkflowNodeUseCase deleteWorkflowNodeUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public WorkflowNodeResponse createWorkflowNode(
            @PathVariable Long workflowId,
            @PathVariable Long versionId,
            @Valid @RequestBody CreateWorkflowNodeRequest request) {

        return createWorkflowNodeUseCase.execute(
                workflowId,
                versionId,
                request
        );
    }

    @GetMapping
    public List<WorkflowNodeResponse> listWorkflowNodes(
            @PathVariable Long workflowId,
            @PathVariable Long versionId) {

        return listWorkflowNodesUseCase.execute(
                workflowId,
                versionId
        );
    }

    @PutMapping("/{nodeId}")
    public WorkflowNodeResponse updateWorkflowNode(
            @PathVariable Long workflowId,
            @PathVariable Long versionId,
            @PathVariable Long nodeId,
            @Valid @RequestBody UpdateWorkflowNodeRequest request) {

        return updateWorkflowNodeUseCase.execute(
                workflowId,
                versionId,
                nodeId,
                request
        );
    }

    @DeleteMapping("/{nodeId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteWorkflowNode(
            @PathVariable Long workflowId,
            @PathVariable Long versionId,
            @PathVariable Long nodeId) {

        deleteWorkflowNodeUseCase.execute(
                workflowId,
                versionId,
                nodeId
        );
    }
}