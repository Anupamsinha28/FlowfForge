package com.flowforge.workflow.presentation.response;

import lombok.Builder;

@Builder
public record WorkflowTransitionResponse(

        Long id,

        Long sourceNodeId,

        Long targetNodeId,

        String label


) {
}