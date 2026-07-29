package com.flowforge.workflow.infrastructure.entity;

import com.flowforge.common.persistence.BaseEntity;
import com.flowforge.workflow.domain.enums.WorkflowStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "workflow_definition")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkflowDefinitionEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "workflow_key", nullable = false, unique = true, length = 100)
    private String workflowKey;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private WorkflowStatus status = WorkflowStatus.DRAFT;
}