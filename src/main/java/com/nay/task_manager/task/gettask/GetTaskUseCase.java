package com.nay.task_manager.task.gettask;

import com.nay.task_manager.task.TaskEntity;
import com.nay.task_manager.task.TaskRepository;
import com.nay.task_manager.task.TaskResponse;
import com.nay.task_manager.task.TaskResponseMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class GetTaskUseCase {

    private final TaskRepository taskRepository;

    @Transactional(readOnly = true)
    public TaskResponse execute(Integer id) {
        TaskEntity task = taskRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Task not found: " + id));
        return TaskResponseMapper.toResponse(task);
    }
}
