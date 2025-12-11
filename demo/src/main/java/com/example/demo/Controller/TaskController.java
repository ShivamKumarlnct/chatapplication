package com.example.demo.Controller;


import com.example.demo.Entity.Task;
import com.example.demo.Repository.TaskRepository;
import com.example.demo.Service.Taskservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@Controller
@RequestMapping
public class TaskController {
    @Autowired
    private Taskservice taskservice;

    public TaskController(Taskservice taskservice){
        this.taskservice=taskservice;
    }
    @GetMapping("/")
    public String allTasks(Model model) {
        List<Task> tasks = taskservice.getAllTasks();
        model.addAttribute("tasks", tasks);
        return "tasks";
    }


    @PostMapping("/")
    public String saveTask(@RequestParam String title,
                           @RequestParam boolean completed) {

        Task task = new Task();
        task.setTitle(title);
        task.setCompleted(completed);

        taskservice.savetask(task);

        return "redirect:/";
    }
    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id) {
        taskservice.deleteById(id);
        return "redirect:/";
    }
    @GetMapping("/update/{id}")
    public String update(@PathVariable Long id,Model model){
        Task task=taskservice.getById(id);
        model.addAttribute("task",task);
        return "update";


    }
    @PostMapping("/update/{id}")
    public String updateTask(@PathVariable Long id,
                             @RequestParam String title,
                             @RequestParam boolean completed) {

        taskservice.updateTask(id, title, completed);

        return "redirect:/";
    }



}
