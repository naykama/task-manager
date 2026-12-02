package com.nay.task_manager.task;

import com.nay.task_manager.shared.UserSummary;
import com.nay.task_manager.user.UserEntity;

public final class TaskResponseMapper {
    private TaskResponseMapper() {
    }

    public static TaskResponse toResponse(TaskEntity task) {
        UserEntity user = task.getUser();
        UserSummary userSummary = user == null
                ? null
                : new UserSummary(user.getId(), user.getName(), user.getEmail());

        return new TaskResponse(task.getId(), task.getTitle(), userSummary,
                task.getDescription(), task.getStatus(),
                task.getCreatedAt(), task.getUpdatedAt());
    }
}
