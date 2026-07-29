package com.flowforge.workflow.presentation.response;

import com.flowforge.workflow.domain.enums.WorkflowVersionStatus;
import lombok.Builder;

@Builder
public record WorkflowVersionResponse(

        Long id,

        Integer versionNumber,

        WorkflowVersionStatus status

) {
}