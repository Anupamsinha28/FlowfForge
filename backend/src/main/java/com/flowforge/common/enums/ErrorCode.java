package com.flowforge.common.enums;

public enum ErrorCode {
    // ==========================
    // Generic Errors
    // ==========================
    INTERNAL_SERVER_ERROR,
    INVALID_REQUEST,
    VALIDATION_FAILED,
    RESOURCE_NOT_FOUND,
    CONFLICT_OCCURRED,
    ACCESS_DENIED,
    UNAUTHORIZED,

    // ==========================
    // Workflow Errors
    // ==========================
    WORKFLOW_NOT_FOUND,
    WORKFLOW_ALREADY_EXISTS,
    WORKFLOW_ALREADY_PUBLISHED,
    WORKFLOW_NOT_PUBLISHED,
    INVALID_WORKFLOW_STATE,

    // ==========================
    // Workflow Version Errors
    // ==========================
    VERSION_NOT_FOUND,
    INVALID_VERSION,

    // ==========================
    // Node Errors
    // ==========================
    NODE_NOT_FOUND,
    START_NODE_NOT_FOUND,
    END_NODE_NOT_FOUND,
    INVALID_NODE_CONFIGURATION,
    NODE_KEY_ALREADY_EXISTS,
    START_NODE_ALREADY_EXISTS,
    END_NODE_ALREADY_EXISTS,

    // ==========================
    // Transition Errors
    // ==========================
    TRANSITION_NOT_FOUND,
    TRANSITION_ALREADY_EXISTS,
    INVALID_TRANSITION,

    // ==========================
    // Routing Errors
    // ==========================
    ROUTING_RULE_NOT_FOUND,
    ROUTING_EVALUATION_FAILED,

    // ==========================
    // Task Errors
    // ==========================
    TASK_NOT_FOUND,
    TASK_ALREADY_COMPLETED,
    TASK_ALREADY_ASSIGNED,
    INVALID_TASK_STATE,

    // ==========================
    // User Errors
    // ==========================
    USER_NOT_FOUND,
    USER_NOT_AUTHORIZED,

    // ==========================
    // Database Errors
    // ==========================
    DATABASE_ERROR;
}
