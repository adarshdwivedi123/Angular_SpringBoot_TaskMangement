package com.taskMangement.Task_Mangement.services;

import com.taskMangement.Task_Mangement.entity.Task;
import com.taskMangement.Task_Mangement.repo.TaskRepo;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class TaskService {

    @Autowired
    private TaskRepo taskRepo;

  //    Save task
    public Task saveTask(Task task)
    {
        return taskRepo.save(task);
    }

  //   Get all the list of task
    public List<Task> getAllTask(){
        List<Task>list = taskRepo.findAll();
        return  list;
    }
    /*
    * Update krne ke liye
    * */

    public Task updateTask(Integer id, @RequestBody Task task)
    {
        Optional<Task> taskId= taskRepo.findById(id);
        Task task1 =null;
        if(taskId.isPresent())
        {
            Task dbTaskObject =taskId.get();
            dbTaskObject.setEmail(task.getEmail());
            dbTaskObject.setName(task.getName());
            dbTaskObject.setPhone(task.getPhone());
            // ✅ Save the updated entity
            return taskRepo.save(dbTaskObject);
        }
        else{
            System.out.println("Data is not present in db");
        }
        return  task1;
    }


    public void deleteStudent(Integer id){
        if(!taskRepo.existsById(id)){
            throw  new NoSuchElementException("Student not found");
        }
        taskRepo.deleteById(id);
    }
}
