package com.example.demo.repositories;

import com.example.demo.entites.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    Optional<Task> findByIdAndSprintBacklogId(Long id, Long sprintBacklogId);
}
