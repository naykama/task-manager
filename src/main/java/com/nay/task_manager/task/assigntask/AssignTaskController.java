package com.nay.task_manager.task.assigntask;

import com.nay.task_manager.task.TaskResponse;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class AssignTaskController {

    private final AssignTaskUseCase assignTaskUseCase;

    @PatchMapping("/{id}/assignee")
    @Operation(summary = "Назначить исполнителя")
    public TaskResponse assignUser(@PathVariable Integer id,
                                   @RequestBody AssignTaskRequest request) {
        return assignTaskUseCase.execute(id, request.userId());
    }
}
