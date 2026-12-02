package com.example.demo.repositories;

import com.example.demo.entites.Task;
import com.example.demo.entites.UserStory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserStoryRepository extends JpaRepository<UserStory, Long> {
    Optional<UserStory> findByIdAndSprintBacklogId(Long id, Long sprintBacklogId);
}
