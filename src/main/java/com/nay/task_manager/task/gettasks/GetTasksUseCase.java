package com.nay.task_manager.task.gettasks;

import com.nay.task_manager.shared.PageResponse;
import com.nay.task_manager.task.TaskRepository;
import com.nay.task_manager.task.TaskResponse;
import com.nay.task_manager.task.TaskResponseMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GetTasksUseCase {

    private final TaskRepository taskRepository;

    @Transactional(readOnly = true)
    public PageResponse<TaskResponse> execute(int page, int size) {
        Pageable pageable = PageRequest.of(
                Math.max(page, 0),
                Math.min(Math.max(size, 1), 100),
                Sort.by(Sort.Direction.DESC, "createdAt"));
        return PageResponse.of(taskRepository.findAll(pageable)
                .map(TaskResponseMapper::toResponse));
    }
}
