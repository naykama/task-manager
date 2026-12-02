package com.nay.task_manager.task;

import com.nay.task_manager.shared.UserSummary;

import java.time.LocalDateTime;

public record TaskResponse(Integer id,
                           String title,
                           UserSummary user,
                           String description,
                           TaskStatus status,
                           LocalDateTime createdAt,
                           LocalDateTime updatedAt) {
}
