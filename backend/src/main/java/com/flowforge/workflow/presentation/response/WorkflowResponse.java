package com.flowforge.workflow.presentation.response;

import com.flowforge.workflow.domain.enums.WorkflowStatus;

public record WorkflowResponse(

        Long id,

        String workflowKey,

        String name,

        String description,

        WorkflowStatus status
) {
}