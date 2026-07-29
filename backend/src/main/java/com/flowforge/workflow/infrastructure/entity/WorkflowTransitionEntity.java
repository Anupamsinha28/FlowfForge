package com.flowforge.workflow.infrastructure.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "workflow_transition",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_workflow_version_transition",
                        columnNames = {
                                "workflow_version_id",
                                "source_node_id",
                                "target_node_id"
                        }
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkflowTransitionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Workflow Version to which this transition belongs.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "workflow_version_id")
    private WorkflowVersionEntity workflowVersion;

    /**
     * Source Node.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "source_node_id")
    private WorkflowNodeEntity sourceNode;

    /**
     * Target Node.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "target_node_id")
    private WorkflowNodeEntity targetNode;

    /**
     * Display name.
     * Examples:
     * Approve
     * Reject
     * Escalate
     */
    @Column(name = "label")
    private String label;

    /**
     * Execution priority.
     * Lower number = evaluated first.
     */


    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}