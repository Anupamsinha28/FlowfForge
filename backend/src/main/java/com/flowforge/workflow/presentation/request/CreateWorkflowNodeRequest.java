package com.flowforge.workflow.presentation.request;

import com.flowforge.workflow.domain.enums.WorkflowNodeType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record CreateWorkflowNodeRequest(

        @NotBlank
        String nodeKey,

        @NotBlank
        String nodeName,

        @NotNull
        WorkflowNodeType nodeType,

        @NotNull
        Integer positionX,

        @NotNull
        Integer positionY

) {
}