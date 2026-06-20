package com.aakash.todo.services;

import com.aakash.todo.model.Task;
import com.aakash.todo.repository.TaskRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class TaskService {

          private final TaskRepository repo;


          // injection by con-ags
           public TaskService(TaskRepository repo){
                this.repo = repo;
           }


    public Task addTask(Task task) {
        return repo.save(task);
    }

    public List<Task> getTasks() {
        return repo.findAll();
    }

    public void updateTask(Long id) {
        Task task = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found"));
         task.setComplete(!task.isComplete());
         repo.save(task);
    }

    public  void deleteTask(Long id) {
        Task existingTask = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found"));

        repo.delete(existingTask);


    }
}
