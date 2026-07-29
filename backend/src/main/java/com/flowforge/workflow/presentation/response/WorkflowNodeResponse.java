package com.flowforge.workflow.presentation.response;

import com.flowforge.workflow.domain.enums.WorkflowNodeType;
import lombok.Builder;

@Builder
public record WorkflowNodeResponse(

        Long id,

        String nodeKey,

        String nodeName,

        WorkflowNodeType nodeType,

        Integer positionX,

        Integer positionY

) {
}