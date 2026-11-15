package com.nay.task_manager.dto;

import com.nay.task_manager.entity.TaskStatus;
import com.nay.task_manager.entity.User;

import java.time.LocalDateTime;

public record TaskDto(Integer id,
                      String title,
                      UserDto user,
                      String description,
                      TaskStatus status,
                      LocalDateTime createdAt,
                      LocalDateTime updatedAt
) {}
