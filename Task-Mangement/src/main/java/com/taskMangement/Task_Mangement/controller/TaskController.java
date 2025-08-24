package com.taskMangement.Task_Mangement.controller;

import com.taskMangement.Task_Mangement.entity.Task;
import com.taskMangement.Task_Mangement.services.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("api/std")
public class TaskController {

    @Autowired
    private TaskService service;

    @PostMapping("/save")
    public Task createTask(@RequestBody Task task)
    {
        return  service.saveTask(task);
    }

    @GetMapping("/all")
     public List<Task>getAllTasks()
    {
        List<Task>allTaskData =service.getAllTask();
        return  allTaskData;
    }
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Integer id, @RequestBody Task task )
    {
        Task updateTask=service.updateTask(id,task);
        return  updateTask;

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Integer id){
        try{
            service.deleteStudent(id);
            return ResponseEntity.ok("Student delete successfully");
        }catch(NoSuchElementException e){
            return (ResponseEntity<String>) ResponseEntity.status(HttpStatus.NOT_FOUND);

        }
    }



}
