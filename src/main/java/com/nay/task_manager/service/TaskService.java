package com.nay.task_manager.service;

import com.nay.task_manager.dto.TaskCreateDto;
import com.nay.task_manager.dto.TaskDto;
import com.nay.task_manager.entity.Task;
import com.nay.task_manager.mapper.TaskMapper;
import com.nay.task_manager.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskDto createTask(TaskCreateDto dto) {
        Task savedTask = taskRepository.save(TaskMapper.fromCreateDtoToTask(dto));
        return TaskMapper.fromTaskToDto(savedTask);
    }
}
