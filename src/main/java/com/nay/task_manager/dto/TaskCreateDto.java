package com.nay.task_manager.dto;

import com.nay.task_manager.entity.TaskStatus;

public record TaskCreateDto(String title, String description, TaskStatus status){}
