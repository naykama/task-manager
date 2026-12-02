package com.nay.task_manager.task;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TaskRepository extends JpaRepository<TaskEntity, Integer> {
    @EntityGraph(attributePaths = "user")
    Page<TaskEntity> findAll(Pageable pageable);

    @EntityGraph(attributePaths = "user")
    Optional<TaskEntity> findById(Integer id);
}
