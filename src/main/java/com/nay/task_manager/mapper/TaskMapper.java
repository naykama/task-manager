package com.nay.task_manager.mapper;

import com.nay.task_manager.dto.TaskCreateDto;
import com.nay.task_manager.dto.TaskDto;
import com.nay.task_manager.entity.Task;
import com.nay.task_manager.entity.TaskStatus;

import java.time.LocalDateTime;

public class TaskMapper {
    public static Task fromCreateDtoToTask(TaskCreateDto dto) {
        LocalDateTime createTime = LocalDateTime.now();
        return Task.builder()
                .title(dto.title())
                .description(dto.description())
                .status(dto.status() == null ? TaskStatus.NEW : dto.status())
                .createdAt(createTime)
                .updatedAt(createTime)
                .build();

    }

    public static TaskDto fromTaskToDto(Task task) {
        return new TaskDto(task.getId(), task.getTitle(), task.getUser(), task.getDescription(), task.getStatus(), task.getCreatedAt(), task.getUpdatedAt());
    }
}
