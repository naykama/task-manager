package com.nay.task_manager.task.changetaskstatus;

import com.nay.task_manager.task.TaskResponse;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class ChangeTaskStatusController {

    private final ChangeTaskStatusUseCase changeTaskStatusUseCase;

    @PatchMapping("/{id}/status")
    @Operation(summary = "Сменить статус задачи")
    public TaskResponse changeStatus(@PathVariable Integer id,
                                     @RequestBody @Valid ChangeTaskStatusRequest request) {
        return changeTaskStatusUseCase.execute(id, request.status());
    }
}
