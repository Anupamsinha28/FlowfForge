package com.flowforge.workflow.presentation.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UpdateWorkflowNodeRequest(

        @NotBlank(message = "Node name is required")
        String nodeName,

        @NotNull(message = "Position X is required")
        Integer positionX,

        @NotNull(message = "Position Y is required")
        Integer positionY

) {
}