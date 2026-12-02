package com.nay.task_manager.task.assigntask;

import com.nay.task_manager.shared.outbox.OutboxEventWriter;
import com.nay.task_manager.task.TaskEntity;
import com.nay.task_manager.task.TaskRepository;
import com.nay.task_manager.task.TaskResponse;
import com.nay.task_manager.task.TaskResponseMapper;
import com.nay.task_manager.user.UserEntity;
import com.nay.task_manager.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class AssignTaskUseCase {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final OutboxEventWriter outboxEventWriter;

    @Transactional
    public TaskResponse execute(Integer taskId, Integer userId) {
        if (userId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "userId is required");
        }
        TaskEntity task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Task not found: " + taskId));
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found: " + userId));

        task.assignUser(user);
        outboxEventWriter.write("Task", task.getId(), "UserAssigned", task);
        return TaskResponseMapper.toResponse(task);
    }
}
