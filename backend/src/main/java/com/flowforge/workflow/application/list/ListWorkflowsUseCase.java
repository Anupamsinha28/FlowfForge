package com.flowforge.workflow.application.list;

import com.flowforge.workflow.infrastructure.repository.WorkflowDefinitionRepository;
import com.flowforge.workflow.presentation.response.WorkflowResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListWorkflowsUseCase {

    private final WorkflowDefinitionRepository repository;

    public List<WorkflowResponse> execute() {

        return repository.findAllByOrderByNameAsc()
                .stream()
                .map(entity -> new WorkflowResponse(
                        entity.getId(),
                        entity.getWorkflowKey(),
                        entity.getName(),
                        entity.getDescription(),
                        entity.getStatus()
                ))
                .toList();
    }
}
