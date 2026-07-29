package com.flowforge.workflow.presentation.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateWorkflowRequest(

        @NotBlank(message = "Workflow name is required")
        @Size(max = 255)
        String name,

        @Size(max = 1000)
        String description

) {
}