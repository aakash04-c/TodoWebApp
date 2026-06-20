package com.aakash.todo.controllers;

import com.aakash.todo.model.Task;
import com.aakash.todo.services.TaskService;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class FrontController {

    private final TaskService service;

    // dependency injection
     public FrontController(TaskService service){
          this.service = service;
     }


    @GetMapping("/welcome")
    @ResponseBody
     public String welcome(){
          return "Todo application is running";
     }

     @GetMapping("/")
     public  String getTasks(Model model){

           List<Task> tasks = service.getTasks();
           model.addAttribute( "tasks" , tasks);
          return "tasks";
     }

     @PostMapping("/")
     public String addTask(@RequestParam String title){
           Task  task = new Task();
           task.setTask(title);
           task.setComplete(false);
           service.addTask(task);
           return "redirect:/";
     }

     @PostMapping("/toggle/{id}")
     public String updateTaskById(@PathVariable Long id){

          service.updateTask(id);
         return "redirect:/";
     }

    @PostMapping("/delete/{id}")
    public String deleteTaskById(@PathVariable Long id){
       service.deleteTask(id);
        return "redirect:/";
    }



}
