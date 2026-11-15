package com.nay.task_manager.controller;

import com.nay.task_manager.dto.TaskCreateDto;
import com.nay.task_manager.dto.TaskDto;
import com.nay.task_manager.dto.UserCreateDto;
import com.nay.task_manager.dto.UserDto;
import com.nay.task_manager.service.TaskService;
import com.nay.task_manager.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@AllArgsConstructor
@Tag(name = "Users", description = "Управление пользователями")
public class UserController {
    private final UserService userService;

    private final TaskService taskService;

    @PostMapping
    @Operation(summary = "Создать пользователя")
    @ApiResponse(responseCode = "201")
    public ResponseEntity<UserDto> createTask(@RequestBody UserCreateDto request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userService.createUser(request));
    }
}
