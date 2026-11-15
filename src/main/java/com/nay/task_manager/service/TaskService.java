package com.nay.task_manager.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.nay.task_manager.dto.PageResponse;
import com.nay.task_manager.dto.TaskCreateDto;
import com.nay.task_manager.dto.TaskDto;
import com.nay.task_manager.entity.OutboxEvent;
import com.nay.task_manager.entity.Task;
import com.nay.task_manager.mapper.TaskMapper;
import com.nay.task_manager.repository.OutboxEventRepository;
import com.nay.task_manager.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.json.JsonMapper;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final OutboxEventRepository outboxRepository;
    private final JsonMapper jsonMapper;


    @Transactional
    public TaskDto createTask(TaskCreateDto dto) {
        Task saved = taskRepository.save(TaskMapper.fromCreateDtoToTask(dto));
        OutboxEvent event = createOutboxEvent(saved);
        outboxRepository.save(event);
        return TaskMapper.fromTaskToDto(saved);
    }

    @Transactional(readOnly = true)
    public PageResponse<TaskDto> getTasks(int page, int size) {
        Pageable pageable = PageRequest.of(
                Math.max(page, 0),
                Math.min(Math.max(size, 1), 100),
                Sort.by(Sort.Direction.DESC, "createdAt"));
        return PageResponse.of(taskRepository.findAll(pageable)
                .map(TaskMapper::fromTaskToDto));
    }

    @Transactional(readOnly = true)
    public TaskDto getTask(Integer id) {
        return TaskMapper.fromTaskToDto(findTask(id));
    }

    private Task findTask(Integer id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Task not found: " + id));
    }

    private OutboxEvent createOutboxEvent(Task task) {
        return OutboxEvent.builder()
                .aggregateType("Task")
                .aggregateId(task.getId().toString())
                .eventType("TaskCreated")
                .payload(jsonMapper.writeValueAsString(task))
                .status(OutboxEvent.OutboxStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();
    }
}
