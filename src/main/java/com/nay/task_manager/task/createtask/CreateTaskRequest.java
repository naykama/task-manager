package com.nay.task_manager.task.createtask;

import com.nay.task_manager.task.TaskStatus;

public record CreateTaskRequest(String title, String description, TaskStatus status) {
}
