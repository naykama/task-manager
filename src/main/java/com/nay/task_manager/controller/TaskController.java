package com.nay.task_manager.controller;

import com.nay.task_manager.dto.PageResponse;
import com.nay.task_manager.dto.TaskCreateDto;
import com.nay.task_manager.dto.TaskDto;
import com.nay.task_manager.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
@AllArgsConstructor
@Tag(name = "Tasks", description = "Управление задачами")
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    @Operation(summary = "Создать задачу")
    @ApiResponse(responseCode = "201")
    public ResponseEntity<TaskDto> createTask(@RequestBody TaskCreateDto request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(taskService.createTask(request));
    }

    @GetMapping
    @Operation(summary = "Получить задачи с пагинацией")
    public PageResponse<TaskDto> getTasks(
            @PageableDefault(size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable) {
        return taskService.getTasks(pageable);
    }


}
