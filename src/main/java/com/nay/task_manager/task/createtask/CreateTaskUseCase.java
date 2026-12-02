package com.nay.task_manager.task.createtask;

import com.nay.task_manager.shared.outbox.OutboxEventWriter;
import com.nay.task_manager.task.TaskEntity;
import com.nay.task_manager.task.TaskRepository;
import com.nay.task_manager.task.TaskResponse;
import com.nay.task_manager.task.TaskResponseMapper;
import com.nay.task_manager.task.TaskStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CreateTaskUseCase {

    private final TaskRepository taskRepository;
    private final OutboxEventWriter outboxEventWriter;

    @Transactional
    public TaskResponse execute(CreateTaskRequest request) {
        LocalDateTime now = LocalDateTime.now();
        TaskEntity task = TaskEntity.builder()
                .title(request.title())
                .description(request.description())
                .status(request.status() == null ? TaskStatus.NEW : request.status())
                .createdAt(now)
                .updatedAt(now)
                .build();

        TaskEntity saved = taskRepository.save(task);
        outboxEventWriter.write("Task", saved.getId(), "TaskCreated", saved);
        return TaskResponseMapper.toResponse(saved);
    }
}
