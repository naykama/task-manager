package com.nay.task_manager.task.changetaskstatus;

import com.nay.task_manager.task.TaskStatus;
import jakarta.validation.constraints.NotNull;

public record ChangeTaskStatusRequest(
        @NotNull(message = "Status (NEW / IN_PROGRESS / DONE / CANCELLED,) is required") TaskStatus status) {
}
