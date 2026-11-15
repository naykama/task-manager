package com.nay.task_manager.dto;

import com.nay.task_manager.entity.TaskStatus;
import jakarta.validation.constraints.NotNull;

public record TaskStatusUpdateDto(@NotNull(message = "Status (NEW / IN_PROGRESS / DONE / CANCELLED,) is required") TaskStatus status) {}
