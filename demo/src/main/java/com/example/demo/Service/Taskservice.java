package com.example.demo.Service;


import com.example.demo.Entity.Task;
import com.example.demo.Repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Service
public class Taskservice {
    @Autowired
    private TaskRepository Taskrepo;

    public Taskservice (TaskRepository Taskreop){
        this.Taskrepo=Taskreop;
    }


    public List<Task> getAllTasks() {

        return  Taskrepo.findAll();
    }

    public Task savetask(Task task){

        return Taskrepo.save(task);
    }
    public void deleteById(Long id) {
        Taskrepo.deleteById(id);
    }


    public Task getById(Long id) {
        return Taskrepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
    }

    public Task updateTask(Long id, String title, boolean completed) {

        Task task = Taskrepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setTitle(title);
        task.setCompleted(completed);

        return Taskrepo.save(task);
    }
}
