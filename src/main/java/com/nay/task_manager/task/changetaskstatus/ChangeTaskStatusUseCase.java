package com.nay.task_manager.task.changetaskstatus;

import com.nay.task_manager.task.TaskEntity;
import com.nay.task_manager.task.TaskRepository;
import com.nay.task_manager.task.TaskResponse;
import com.nay.task_manager.task.TaskResponseMapper;
import com.nay.task_manager.task.TaskStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class ChangeTaskStatusUseCase {

    private final TaskRepository taskRepository;

    @Transactional
    public TaskResponse execute(Integer taskId, TaskStatus status) {
        if (status == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "status is required");
        }
        TaskEntity task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Task not found: " + taskId));
        task.changeStatus(status);
        return TaskResponseMapper.toResponse(task);
    }
}
