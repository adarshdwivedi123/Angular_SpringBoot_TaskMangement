package com.taskMangement.Task_Mangement.repo;

import com.taskMangement.Task_Mangement.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface  TaskRepo extends JpaRepository<Task,Integer>{ }


