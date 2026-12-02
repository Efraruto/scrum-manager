package com.example.demo.services;

import com.example.demo.exceptions.NotFoundException;
import com.example.demo.entites.ProductBacklog;
import com.example.demo.entites.SprintBacklog;
import com.example.demo.entites.Task;
import com.example.demo.entites.UserStory;
import com.example.demo.enums.Statut;
import com.example.demo.repositories.ProductBacklogRepository;
import com.example.demo.repositories.SprintBacklogRepository;
import com.example.demo.repositories.TaskRepository;
import com.example.demo.repositories.UserStoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class SprintBacklogService {

    private final SprintBacklogRepository sprintBacklogRepository;
    private final ProductBacklogRepository productBacklogRepository;
    private final TaskRepository taskRepository;
    private final UserStoryRepository userStoryRepository;

    public SprintBacklog createSprintBacklog(){
        int numero = sprintBacklogRepository.findAll().size() + 1;

        SprintBacklog sprintBacklog = new SprintBacklog();
        sprintBacklog.setNom("Sprint Backlog " + numero);
        return sprintBacklogRepository.save(sprintBacklog);
    }

    public SprintBacklog getSprintBacklogById(Long id){
        return sprintBacklogRepository.findById(id).orElseThrow(()-> new NotFoundException("SprintBacklog with id " + id + " not found"));
    }
    public List<SprintBacklog> getAllSprintBacklogs(){
        return sprintBacklogRepository.findAll();
    }

    public SprintBacklog updateSprintBacklog(SprintBacklog newSprintBacklog, Long id){
        SprintBacklog sprintBacklog=sprintBacklogRepository.findById(id).orElseThrow(()->new NotFoundException("Sprint with id "+id+" not found"));

        sprintBacklog.setNom(newSprintBacklog.getNom());
        return sprintBacklogRepository.save(sprintBacklog);
    }

    public void deleteSprintBacklog(Long id){
        sprintBacklogRepository.deleteById(id);
    }

    public SprintBacklog addUsFromPbToSprintBacklog(Long productBacklogId, Long sprintBacklogid){
        SprintBacklog sprintBacklog=sprintBacklogRepository.findById(sprintBacklogid).orElseThrow(()->new NotFoundException("SprintBacklog with id "+sprintBacklogid+" not found"));
        ProductBacklog productBacklog=productBacklogRepository.findById(productBacklogId).orElseThrow(()->new NotFoundException("ProductBacklog with id "+sprintBacklogid+" not found"));

        sprintBacklog.setUserStories(productBacklog.getUserStories());
        return sprintBacklogRepository.save(sprintBacklog);
    }

    public SprintBacklog addTaskToSprintBacklog(Long taskId, Long sprintBacklogId){

        Task task=taskRepository.findById(taskId).orElseThrow(()->new NotFoundException("Task with id "+taskId+" not found"));
        SprintBacklog sprintBacklog=sprintBacklogRepository.findById(sprintBacklogId).orElseThrow(()->new NotFoundException("SprintBacklog with id "+sprintBacklogId+" not found"));

        task.setSprintBacklog(sprintBacklog);
        return sprintBacklogRepository.save(sprintBacklog);

    }

    public List<Task> getAllTasksFromSprintBacklog(Long sprintBacklogId){

        SprintBacklog sprintBacklog=sprintBacklogRepository.findById(sprintBacklogId).orElseThrow(()->new NotFoundException("SprintBacklog with id "+sprintBacklogId+" not found"));
        return sprintBacklog.getTasks();
    }

    public Task getTaskById(Long taskId, Long sprintBacklogId){
        SprintBacklog sprintBacklog=sprintBacklogRepository.findById(sprintBacklogId).orElseThrow(()->new NotFoundException("SprintBacklog with id "+sprintBacklogId+" not found"));

        return taskRepository.findByIdAndSprintBacklogId(taskId,sprintBacklog.getId()).orElseThrow(()-> new NotFoundException("SprintBacklog with id "+sprintBacklogId+" doesn't contain task with id "+taskId+"."));
    }

    public Task updateTaskFromSprintBacklog(Task newTask, Long taskId, Long sprintBacklogId){

        Task task = getTaskById(taskId, sprintBacklogId);

        if (newTask.getTitre() != null && !newTask.getTitre().isEmpty()) {
            task.setTitre(newTask.getTitre());
        }

        if (newTask.getDescription() != null) {
            task.setDescription(newTask.getDescription());
        }

        return taskRepository.save(task);
    }

    public void deleteTaskFromSprintBacklog(Long taskId, Long sprintBacklogId){
        taskRepository.deleteById(getTaskById(taskId,sprintBacklogId).getId());
    }

    public Task defineTaskStatusFromSprint(Long taskId, Long sprintBacklogId, Statut statut) {
        Task task = getTaskById(taskId,sprintBacklogId);
        task.setStatut(statut);
        return taskRepository.save(task);
    }

    public UserStory getUserStoryById(Long UsId, Long sprintBacklogId){
        SprintBacklog sprintBacklog=sprintBacklogRepository.findById(sprintBacklogId).orElseThrow(()->new NotFoundException("SprintBacklog with id "+sprintBacklogId+" not found"));

        return userStoryRepository.findByIdAndSprintBacklogId(UsId,sprintBacklog.getId()).orElseThrow(()-> new NotFoundException("SprintBacklog with id "+sprintBacklogId+" doesn't contain task with id "+UsId+"."));
    }
    public UserStory defineUserStoryStatusFromSprint(Long userStoryId,Long sprintBacklogId, Statut statut) {
        UserStory userStory = getUserStoryById(userStoryId,sprintBacklogId);
        userStory.setStatut(statut);
        return userStoryRepository.save(userStory);
    }

}
