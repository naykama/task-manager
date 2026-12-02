package com.nay.task_manager.task.gettask;

import com.nay.task_manager.task.TaskResponse;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class GetTaskController {

    private final GetTaskUseCase getTaskUseCase;

    @GetMapping("/{id}")
    @Operation(summary = "Получить задачу по id")
    public TaskResponse getTask(@PathVariable Integer id) {
        return getTaskUseCase.execute(id);
    }
}
