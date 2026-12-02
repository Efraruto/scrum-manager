package com.example.demo.services;

import com.example.demo.exceptions.NotFoundException;
import com.example.demo.entites.Task;
import com.example.demo.entites.UserStory;
import com.example.demo.enums.Statut;
import com.example.demo.repositories.TaskRepository;
import com.example.demo.repositories.UserStoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
@Transactional
public class TaskService {
    private final TaskRepository taskRepository;
    private final UserStoryRepository userStoryRepository;

    public Task createTask(Task task) {
        if (task.getTitre() == null || task.getTitre().isEmpty()) {
            throw new IllegalArgumentException("Le titre de la tâche ne peut pas être vide.");
        }

        return taskRepository.save(task);
    }

    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Tâche avec l'id " + id + " non trouvée"));
    }

    public Task addTaskToUserStory(Long taskId, Long userStoryId) {
        Task task = taskRepository.findById(taskId).orElseThrow(() -> new NotFoundException("Tâche avec id " + taskId + " non trouvée"));
        UserStory userStory = userStoryRepository.findById(userStoryId).orElseThrow(() -> new NotFoundException("UserStory with id " + userStoryId + " not found"));
        task.setUserStory(userStory);
        return taskRepository.save(task);
    }


    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Task updateTaskFromUserStory(Task newTask, Long id, Long userStoryId) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new NotFoundException("Tâche avec id " + id + " non trouvée"));
        UserStory userStory = userStoryRepository.findById(userStoryId).orElseThrow(() -> new NotFoundException("UserStory avec id " + id + " non trouvée"));
        if (task.getUserStory() == null || !task.getUserStory().equals(userStory)) {
            throw new RuntimeException("La tâche n'appartient pas à cette User Story.");
        }
        task.setTitre(newTask.getTitre());
        task.setDescription(newTask.getDescription());
        task.setStatut(newTask.getStatut());
        task.setUserStory(userStory);
        return taskRepository.save(task);
    }

    public void deleteTaskFromUserStory(Long id, Long userStoryId) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new NotFoundException("Tâche avec id " + id + " non trouvée"));
        UserStory userStory = userStoryRepository.findById(userStoryId).orElseThrow(() -> new NotFoundException("UserStory avec id " + id + " non trouvée"));
        if (!task.getUserStory().equals(userStory)) {
            throw new RuntimeException("La tâche n'appartient pas à cette User Story.");
        }
        taskRepository.deleteById(id);
        userStoryRepository.save(userStory);
    }

    public Task defineTaskStatus(Long taskId, Statut statut) {
        Task task = taskRepository.findById(taskId).orElseThrow(() -> new NotFoundException("Tâche avec id " + taskId + " non trouvée"));
        task.setStatut(statut);
        return taskRepository.save(task);
    }


}
