package com.flowforge.workflow.presentation.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateWorkflowTransitionRequest(

        @NotNull(message = "Source Node Id is required")
        Long sourceNodeId,

        @NotNull(message = "Target Node Id is required")
        Long targetNodeId,

        String label


) {
}