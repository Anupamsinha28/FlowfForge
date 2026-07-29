package com.flowforge.workflow.presentation.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateWorkflowRequest(

        @NotBlank(message = "Workflow key is required")
        @Size(max = 100, message = "Workflow key must not exceed 100 characters")
        String workflowKey,

        @NotBlank(message = "Workflow name is required")
        @Size(max = 255, message = "Workflow name must not exceed 255 characters")
        String name,

        @Size(max = 1000, message = "Description must not exceed 1000 characters")
        String description
) {
}
