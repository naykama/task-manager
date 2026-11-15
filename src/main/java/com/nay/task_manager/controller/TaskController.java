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
    public PageResponse<TaskDto> getTasks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return taskService.getTasks(page, size);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить задачу по id")
    public TaskDto getTask(@PathVariable Integer id) {
        return taskService.getTask(id);
    }

//    @PatchMapping("/{id}/assignee")
//    @Operation(summary = "Назначить исполнителя")
//    public TaskDto assignUser(@PathVariable Integer id,
//                              @RequestBody TaskAssignDto request) {
//        return taskService.assignUser(id, request.userId());
//    }
//
//    @PatchMapping("/{id}/status")
//    @Operation(summary = "Сменить статус задачи")
//    public TaskDto changeStatus(@PathVariable Integer id,
//                                @RequestBody TaskStatusUpdateDto request) {
//        return taskService.changeStatus(id, request.status());
//    }


}
