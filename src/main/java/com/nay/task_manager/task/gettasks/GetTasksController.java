package com.nay.task_manager.task.gettasks;

import com.nay.task_manager.shared.PageResponse;
import com.nay.task_manager.task.TaskResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class GetTasksController {

    private final GetTasksUseCase getTasksUseCase;

    @GetMapping
    public PageResponse<TaskResponse> getTasks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return getTasksUseCase.execute(page, size);
    }
}
