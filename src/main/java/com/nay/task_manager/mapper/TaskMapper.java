package com.nay.task_manager.mapper;

import com.nay.task_manager.dto.TaskCreateDto;
import com.nay.task_manager.dto.TaskDto;
import com.nay.task_manager.dto.UserCreateDto;
import com.nay.task_manager.dto.UserDto;
import com.nay.task_manager.entity.Task;
import com.nay.task_manager.entity.TaskStatus;
import com.nay.task_manager.entity.User;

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
        User user = task.getUser();
        UserDto userDto = user == null
                ? null
                : new UserDto(user.getId(), user.getName(), user.getEmail());

        return new TaskDto(task.getId(), task.getTitle(), userDto,
                task.getDescription(), task.getStatus(),
                task.getCreatedAt(), task.getUpdatedAt());
    }

    public static User fromDtoToUser(UserCreateDto userDto) {
        return new User(null, userDto.name(), userDto.email());
    }
    public static UserDto fromUserToDto(User user) {
        return new UserDto(user.getId(), user.getName(), user.getEmail());
    }


}
